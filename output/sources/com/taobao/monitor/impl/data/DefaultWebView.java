package com.taobao.monitor.impl.data;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultWebView extends AbsWebView {
    public static final DefaultWebView INSTANCE = new DefaultWebView();
    private String lastUrl;

    private DefaultWebView() {
    }

    @Override // com.taobao.monitor.impl.data.AbsWebView
    public int getProgress(View view) {
        WebView webView = (WebView) view;
        String url = webView.getUrl();
        if (TextUtils.equals(this.lastUrl, url)) {
            return webView.getProgress();
        }
        this.lastUrl = url;
        return 0;
    }

    @Override // com.taobao.monitor.impl.data.AbsWebView, com.taobao.monitor.impl.data.IWebView
    public boolean isWebView(View view) {
        return view instanceof WebView;
    }
}
