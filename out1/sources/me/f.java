package me;

import android.content.Context;
import android.graphics.Bitmap;
import android.taobao.windvane.extra.uc.w;
import aq0.a0;
import com.aliexpress.service.utils.l;
import com.uc.webview.export.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f14731b;

    public f(Context context) {
        super(context);
        this.f14731b = null;
    }

    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        l.e("WindVaneWebViewClient", this + " onLoadResource url: " + str, new Object[0]);
        d dVar = this.f14731b;
        if (dVar != null) {
            dVar.e1(webView, str);
        }
    }

    @Override // android.taobao.windvane.extra.uc.w
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        l.e("WindVaneWebViewClient", this + " onPageFinished url: " + str, new Object[0]);
        d dVar = this.f14731b;
        if (dVar != null) {
            dVar.x0(webView, str);
        }
    }

    @Override // android.taobao.windvane.extra.uc.w
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        l.e("WindVaneWebViewClient", this + " onPageStarted url: " + str, new Object[0]);
        d dVar = this.f14731b;
        if (dVar == null || !(dVar instanceof c)) {
            return;
        }
        ((c) dVar).S1(webView, str, bitmap);
    }

    @Override // android.taobao.windvane.extra.uc.w
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" onReceivedError errorCode: ");
        sb2.append(i10);
        sb2.append(" description: ");
        sb2.append(str);
        l.e("WindVaneWebViewClient", a0.b(sb2, " failingUrl: ", str2), new Object[0]);
        d dVar = this.f14731b;
        if (dVar != null) {
            dVar.p1(webView, i10, str, str2);
        }
    }

    @Override // android.taobao.windvane.extra.uc.w
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        l.e("WindVaneWebViewClient", this + " shouldOverrideUrlLoading url: " + str, new Object[0]);
        d dVar = this.f14731b;
        return dVar != null ? dVar.y2(webView, str) : super.shouldOverrideUrlLoading(webView, str);
    }
}
