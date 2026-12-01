package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.internal.oauth.OAuth1aService;
import com.twitter.sdk.android.core.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OAuthActivity extends Activity implements e.a {
    static final String EXTRA_AUTH_CONFIG = "auth_config";
    public ProgressBar a;
    public WebView b;
    e oAuthController;

    @Override // android.app.Activity
    public void onBackPressed() {
        this.oAuthController.a(0, new TwitterAuthException("Authorization failed, request was canceled."));
    }

    @Override // com.twitter.sdk.android.core.identity.e.a
    public void onComplete(int i, Intent intent) {
        setResult(i, intent);
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131560863);
        this.a = (ProgressBar) findViewById(2131368155);
        WebView webView = (WebView) findViewById(2131368156);
        this.b = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.a.setVisibility(bundle != null ? bundle.getBoolean("progress", false) : true ? 0 : 8);
        try {
            com.twitter.sdk.android.core.i.a();
        } catch (Exception e) {
            if (e instanceof IllegalStateException) {
                com.twitter.sdk.android.core.i.c(new com.twitter.sdk.android.core.k(getApplicationContext(), new TwitterAuthConfig("g6cvRBpK9GIO7QcZlhwwrQQGQ", "jvusmBmI1Nv5nrh7SOcTHM3Ti1hGqbpzExhDu3ubsmzXCEIFNs")));
            }
        }
        n nVarB = n.b();
        ProgressBar progressBar = this.a;
        WebView webView2 = this.b;
        TwitterAuthConfig twitterAuthConfig = (TwitterAuthConfig) getIntent().getParcelableExtra(EXTRA_AUTH_CONFIG);
        OAuth1aService oAuth1aService = new OAuth1aService(nVarB, new ts1.g());
        e eVar = new e(progressBar, webView2, twitterAuthConfig, oAuth1aService, this);
        this.oAuthController = eVar;
        com.twitter.sdk.android.core.i.b().getClass();
        oAuth1aService.d(new c(eVar));
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.a.getVisibility() == 0) {
            bundle.putBoolean("progress", true);
        }
        super.onSaveInstanceState(bundle);
    }
}
