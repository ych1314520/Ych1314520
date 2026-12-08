import time
import socket
import struct
import datetime

# ---------- 1. NTP 校时（真正的网络时钟，不读本机时钟） ----------
NTP_SERVERS = [
    "ntp.aliyun.com",
    "cn.ntp.org.cn",
    "time1.cloud.tencent.com",
    "pool.ntp.org",
]

NTP_EPOCH = 2208988800  # 1900-01-01 到 1970-01-01 的秒数


def ntp_time(server="ntp.aliyun.com", timeout=2.0):
    """返回 (NTP 时间戳, 往返延迟)。失败抛异常。"""
    data = b"\x1b" + 47 * b"\0"
    t0 = time.monotonic()
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as s:
        s.settimeout(timeout)
        s.sendto(data, (server, 123))
        buf, _ = s.recvfrom(1024)
    delay = time.monotonic() - t0
    if len(buf) < 48:
        raise ValueError("NTP 响应过短")
    # 取服务器收发时间戳中的 transmit timestamp（第 40~44 字节）
    ts = struct.unpack("!I", buf[40:44])[0]
    return ts - NTP_EPOCH, delay


def sync_once():
    """逐个尝试 NTP 服务器，成功则返回 (基准 unix 时间, 基准单调时间)。"""
    for srv in NTP_SERVERS:
        try:
            unix_ts, delay = ntp_time(srv)
            return unix_ts + delay / 2, time.monotonic(), srv
        except Exception:
            continue
    raise RuntimeError("所有 NTP 服务器均不可用")


# ---------- 2. 北京时区（UTC+8）换算 ----------
BEIJING = datetime.timezone(datetime.timedelta(hours=8), "Asia/Shanghai")


def main():
    base_ts, base_mono, src = sync_once()
    print(f"已校准，时间源：{src}")

    try:
        while True:
            # 用单调时钟走秒，用户改系统时间也带偏不了
            now_ts = base_ts + (time.monotonic() - base_mono)
            bj = datetime.datetime.fromtimestamp(now_ts, BEIJING)
            print(f"\r{bj.hour:02d}:{bj.minute:02d}:{bj.second:02d}  "
                  f"{bj.year}年{bj.month:02d}月{bj.day:02d}日  "
                  f"星期{'一二三四五六日'[bj.weekday()]}  ", end="", flush=True)

            # 每 30 秒重新校准一次，抵消本机晶振漂移
            if int(now_ts) % 30 == 0:
                try:
                    base_ts, base_mono, src = sync_once()
                except RuntimeError:
                    pass
            time.sleep(0.2)
    except KeyboardInterrupt:
        print("\n已退出")


if __name__ == "__main__":
    main()
