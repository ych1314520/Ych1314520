package com.ych.wenhao;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private static final String PREF = "wenhao";
    private static final String KEY_CODE = "code";

    private EditText codeView;
    private TextView outputView;
    private View outputWrap;
    private WebView web;
    private TextView screenHint;
    private MaterialButton btnScreen;
    private MaterialButton btnOut;
    private SharedPreferences prefs;

    private boolean showingScreen = true;
    private String lastHtml;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences(PREF, MODE_PRIVATE);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        codeView = findViewById(R.id.code);
        outputView = findViewById(R.id.output);
        outputWrap = findViewById(R.id.outputWrap);
        web = findViewById(R.id.web);
        screenHint = findViewById(R.id.screenHint);
        btnScreen = findViewById(R.id.btnScreen);
        btnOut = findViewById(R.id.btnOut);

        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setSupportZoom(false);
        ws.setBuiltInZoomControls(false);
        web.setBackgroundColor(Color.parseColor("#F6F5FB"));
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());

        String saved = prefs.getString(KEY_CODE, null);
        codeView.setText(saved != null ? saved : Examples.CODES[Examples.DEFAULT]);

        codeView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {
            }

            @Override
            public void onTextChanged(CharSequence s, int st, int b, int c) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                prefs.edit().putString(KEY_CODE, s.toString()).apply();
            }
        });

        MaterialButton run = findViewById(R.id.btnRun);
        run.setOnClickListener(v -> runCode());

        btnScreen.setOnClickListener(v -> showScreen());
        btnOut.setOnClickListener(v -> showOutput());

        MaterialButton examples = findViewById(R.id.btnExamples);
        examples.setOnClickListener(v -> showExamples());

        MaterialButton syntax = findViewById(R.id.btnSyntax);
        syntax.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("问号语言 · 语法")
                .setMessage(Syntax.TEXT)
                .setPositiveButton("懂了", null)
                .show());

        MaterialButton clear = findViewById(R.id.btnClear);
        clear.setOnClickListener(v -> {
            outputView.setText("");
            web.loadUrl("about:blank");
            lastHtml = null;
            screenHint.setVisibility(View.VISIBLE);
            Toast.makeText(this, "清空了", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "清空代码");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 1) {
            codeView.setText("");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showScreen() {
        showingScreen = true;
        outputWrap.setVisibility(View.GONE);
        if (lastHtml != null) {
            web.setVisibility(View.VISIBLE);
            screenHint.setVisibility(View.GONE);
        } else {
            web.setVisibility(View.GONE);
            screenHint.setVisibility(View.VISIBLE);
        }
        btnScreen.setAlpha(1f);
        btnOut.setAlpha(0.6f);
    }

    private void showOutput() {
        showingScreen = false;
        outputWrap.setVisibility(View.VISIBLE);
        web.setVisibility(View.GONE);
        screenHint.setVisibility(View.GONE);
        btnScreen.setAlpha(0.6f);
        btnOut.setAlpha(1f);
    }

    private void runCode() {
        String src = codeView.getText().toString();
        new Thread(() -> {
            final Wenhao.Result r = Wenhao.run(src);
            runOnUiThread(() -> {
                StringBuilder sb = new StringBuilder();
                if (r.error != null) {
                    sb.append("× ").append(r.error).append("\n\n");
                }
                if (r.hasHtml()) {
                    lastHtml = r.html;
                    web.loadDataWithBaseURL(null, r.html, "text/html", "utf-8", null);
                }
                if (r.output.isEmpty() && r.hasHtml()) {
                    sb.append("这个程序只画了画面，没打印文字。");
                } else {
                    sb.append(r.output);
                }
                if (r.error == null && r.lines > 0) {
                    sb.append("\n—— 共打出 ").append(r.lines).append(" 行 ——");
                }
                outputView.setText(sb.toString());

                if (r.hasHtml()) {
                    showScreen();
                } else {
                    lastHtml = null;
                    screenHint.setVisibility(View.VISIBLE);
                    showOutput();
                }
            });
        }).start();
    }

    private void showExamples() {
        new AlertDialog.Builder(this)
                .setTitle("示例")
                .setItems(Examples.NAMES, (d, which) -> codeView.setText(Examples.CODES[which]))
                .setNegativeButton("取消", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
            return;
        }
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
