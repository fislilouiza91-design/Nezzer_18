package android.taobao.windvane.webview;

import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVWebView f599a;

    public l(WVWebView wVWebView) {
        this.f599a = wVWebView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult;
        WVWebView wVWebView = this.f599a;
        try {
            hitTestResult = wVWebView.getHitTestResult();
        } catch (Exception unused) {
            hitTestResult = null;
        }
        if (hitTestResult == null || !wVWebView.f566b) {
            return false;
        }
        if (c1.n.e()) {
            hitTestResult.getExtra();
            c1.n.a();
        }
        if (hitTestResult.getType() != 8 && hitTestResult.getType() != 5) {
            return false;
        }
        wVWebView.f576l = hitTestResult.getExtra();
        wVWebView.f574j = new android.taobao.windvane.view.c(wVWebView.context, wVWebView, wVWebView.f575k, wVWebView.f577m);
        wVWebView.f574j.b();
        return true;
    }
}
