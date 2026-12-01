package com.uc.webview.export;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements Runnable {
    public final /* synthetic */ WebView a;

    public g(WebView webView) {
        this.a = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isDestroied()) {
            return;
        }
        Log.rInfo("export.WebViewClient", "onRenderProcessGone: reload");
        this.a.reload();
    }
}
