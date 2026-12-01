package com.aliexpress.android.globalhouyiadapter.view;

import android.app.Activity;
import android.content.Context;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh0.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements oe.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Context a;

    public k(Context context) {
        this.a = context;
    }

    public final void c(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370433777")) {
            iSurgeon.surgeon$dispatch("1370433777", new Object[]{this, webView, str, null});
        }
    }

    public final boolean e(WebView webView, String str, String str2, JsResult jsResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4619897")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-4619897", new Object[]{this, webView, str, str2, jsResult, null})).booleanValue();
        }
        return false;
    }

    public final void f(WebView webView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071595104")) {
            iSurgeon.surgeon$dispatch("1071595104", new Object[]{this, webView, Integer.valueOf(i), null});
        }
    }

    public final boolean i(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879297429")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-879297429", new Object[]{this, webView, str, str2, str3, jsPromptResult, null})).booleanValue();
        }
        Context context = this.a;
        if (context instanceof Activity) {
            return c0.n(c0.c(webView), str, str2, str3, jsPromptResult, (Activity) context);
        }
        return false;
    }
}
