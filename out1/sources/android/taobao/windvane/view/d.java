package android.taobao.windvane.view;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebNaviBar f563b;

    public d(WebNaviBar webNaviBar, int i10) {
        this.f563b = webNaviBar;
        this.f562a = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WebNaviBar webNaviBar = this.f563b;
        int i10 = this.f562a;
        if (i10 == 4) {
            if (webNaviBar.f542d.getDrawable() == webNaviBar.f545g[1]) {
                webNaviBar.webview.reload();
                return;
            } else {
                webNaviBar.webview.stopLoading();
                return;
            }
        }
        if (i10 == 3) {
            if (webNaviBar.webview.canGoForward()) {
                webNaviBar.webview.goForward();
            }
        } else if (i10 == 2) {
            if (webNaviBar.webview.canGoBack()) {
                webNaviBar.webview.goBack();
            } else {
                ((Activity) webNaviBar.f548j).finish();
            }
        }
    }
}
