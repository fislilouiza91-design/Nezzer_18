package com.twitter.sdk.android.core.identity;

import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.braintreepayments.api.l0;
import com.twitter.sdk.android.core.TwitterAuthException;
import java.net.URI;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends WebViewClient {
    public final String a;
    public final a b;

    public interface a {
    }

    public h(String str, a aVar) {
        this.a = str;
        this.b = aVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        ((e) this.b).c.setVisibility(8);
        webView.setVisibility(0);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        new WebViewException(i, str, str2);
        e eVar = (e) this.b;
        eVar.getClass();
        com.twitter.sdk.android.core.i.b().getClass();
        eVar.a(1, new TwitterAuthException("OAuth web view completed with an error"));
        eVar.d.stopLoading();
        eVar.c.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        new WebViewException(sslError.getPrimaryError(), null, null);
        e eVar = (e) this.b;
        eVar.getClass();
        com.twitter.sdk.android.core.i.b().getClass();
        eVar.a(1, new TwitterAuthException("OAuth web view completed with an error"));
        eVar.d.stopLoading();
        eVar.c.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.startsWith(this.a)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        TreeMap treeMapA = com.google.android.play.core.splitinstall.internal.g.a(URI.create(str).getRawQuery(), false);
        Bundle bundle = new Bundle(treeMapA.size());
        for (Map.Entry entry : treeMapA.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        e eVar = (e) this.b;
        eVar.getClass();
        com.twitter.sdk.android.core.i.b().getClass();
        String string = bundle.getString("oauth_verifier");
        if (string != null) {
            com.twitter.sdk.android.core.i.b().getClass();
            eVar.f.c(new d(eVar), eVar.b, string);
        } else {
            l0 l0VarB = com.twitter.sdk.android.core.i.b();
            Objects.toString(bundle);
            l0VarB.getClass();
            eVar.a(1, new TwitterAuthException("Failed to get authorization, bundle incomplete"));
        }
        eVar.d.stopLoading();
        eVar.c.setVisibility(8);
        return true;
    }
}
