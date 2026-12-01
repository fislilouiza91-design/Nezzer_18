package com.alibaba.aliexpress.masonry.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import java.util.HashMap;
import oe.a;
import oe.b;
import oe.c;
import oe.d;
import oe.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomWebView extends WebView {
    public CustomWebView(Context context) {
        super(context);
    }

    public void setChromeClient(d dVar) {
        a aVar = new a();
        aVar.f64189a = dVar;
        setWebChromeClient(aVar);
    }

    public void setClientSettings(f fVar) {
        b bVar = new b();
        bVar.f64190a = fVar;
        setWebViewClient(bVar);
    }

    public void setSettings(HashMap<String, String> map) {
        c.a(this, map);
    }

    public CustomWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomWebView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    @SuppressLint({"NewApi"})
    public CustomWebView(Context context, AttributeSet attributeSet, int i12, boolean z12) {
        super(context, attributeSet, i12, z12);
    }
}
