package com.twitter.sdk.android.core.identity;

import android.net.Uri;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.internal.oauth.OAuthResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends com.twitter.sdk.android.core.c<OAuthResponse> {
    public final /* synthetic */ e a;

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // com.twitter.sdk.android.core.c
    public final void c(TwitterException twitterException) {
        com.twitter.sdk.android.core.i.b().getClass();
        this.a.a(1, new TwitterAuthException("Failed to get request token"));
    }

    @Override // com.twitter.sdk.android.core.c
    public final void d(com.twitter.sdk.android.core.g gVar) {
        TwitterAuthToken twitterAuthToken = ((OAuthResponse) gVar.a).authToken;
        e eVar = this.a;
        eVar.b = twitterAuthToken;
        String[] strArr = {"oauth", "authorize"};
        Uri.Builder builderBuildUpon = Uri.parse("https://api.twitter.com").buildUpon();
        for (int i = 0; i < 2; i++) {
            builderBuildUpon.appendPath(strArr[i]);
        }
        String string = builderBuildUpon.appendQueryParameter("oauth_token", twitterAuthToken.token).build().toString();
        com.twitter.sdk.android.core.i.b().getClass();
        h hVar = new h(eVar.f.a(eVar.e), eVar);
        g gVar2 = new g();
        WebView webView = eVar.d;
        WebSettings settings = webView.getSettings();
        settings.setAllowFileAccess(false);
        settings.setSaveFormData(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setWebViewClient(hVar);
        webView.loadUrl(string);
        webView.setVisibility(4);
        webView.setWebChromeClient(gVar2);
    }
}
