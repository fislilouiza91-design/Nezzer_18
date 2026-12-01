package oe;

import android.content.Context;
import android.graphics.Bitmap;
import android.taobao.windvane.webview.m;
import android.webkit.WebView;
import aq0.a0;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class h extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f15081e;

    public h(Context context) {
        super(context);
        this.f15081e = null;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        l.e("WindVaneWebViewClient", this + " onLoadResource url: " + str, new Object[0]);
        f fVar = this.f15081e;
        if (fVar != null) {
            fVar.h(webView, str);
        }
    }

    @Override // android.taobao.windvane.webview.m, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        l.e("WindVaneWebViewClient", this + " onPageFinished url: " + str, new Object[0]);
        f fVar = this.f15081e;
        if (fVar != null) {
            fVar.d(webView, str);
        }
    }

    @Override // android.taobao.windvane.webview.m, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        l.e("WindVaneWebViewClient", this + " onPageStarted url: " + str, new Object[0]);
        f fVar = this.f15081e;
        if (fVar == null || !(fVar instanceof e)) {
            return;
        }
        ((e) fVar).a(webView, str, bitmap);
    }

    @Override // android.taobao.windvane.webview.m, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" onReceivedError errorCode: ");
        sb2.append(i10);
        sb2.append(" description: ");
        sb2.append(str);
        l.e("WindVaneWebViewClient", a0.b(sb2, " failingUrl: ", str2), new Object[0]);
        f fVar = this.f15081e;
        if (fVar != null) {
            fVar.g(webView, i10, str, str2);
        }
    }

    @Override // android.taobao.windvane.webview.m, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        l.e("WindVaneWebViewClient", this + " shouldOverrideUrlLoading url: " + str, new Object[0]);
        f fVar = this.f15081e;
        return fVar != null ? fVar.b(webView, str) : super.shouldOverrideUrlLoading(webView, str);
    }
}
