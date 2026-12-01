package com.alibaba.felin.feature.customtab;

import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinWebViewActivity extends AppCompatActivity {
    public static final String EXTRA_TITLE = FelinWebViewActivity.class.getName().concat(".EXTRA_TITLE");
    public static final String EXTRA_URL = FelinWebViewActivity.class.getName().concat(".EXTRA_URL");

    public class a extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionBar f10372a;

        public a(ActionBar actionBar) {
            this.f10372a = actionBar;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            ActionBar actionBar = this.f10372a;
            if (actionBar != null) {
                actionBar.setTitle(webView.getTitle());
                actionBar.setSubtitle(str);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131559036);
        String stringExtra = getIntent().getStringExtra(EXTRA_TITLE);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_URL);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            if (stringExtra != null) {
                supportActionBar.setTitle(stringExtra);
                supportActionBar.setSubtitle(stringExtra2);
            } else {
                supportActionBar.setTitle(stringExtra2);
            }
        }
        WebView webView = (WebView) findViewById(2131363421);
        webView.loadUrl(stringExtra2);
        if (stringExtra == null) {
            webView.setWebViewClient(new a(supportActionBar));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
