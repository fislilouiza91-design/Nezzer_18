package android.taobao.windvane.view;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebNaviBar f1089b;

    public d(WebNaviBar webNaviBar, int i12) {
        this.f1089b = webNaviBar;
        this.f1088a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WebNaviBar webNaviBar = this.f1089b;
        int i12 = this.f1088a;
        if (i12 == 4) {
            if (webNaviBar.f1068d.getDrawable() == webNaviBar.f1071g[1]) {
                webNaviBar.webview.reload();
                return;
            } else {
                webNaviBar.webview.stopLoading();
                return;
            }
        }
        if (i12 == 3) {
            if (webNaviBar.webview.canGoForward()) {
                webNaviBar.webview.goForward();
            }
        } else if (i12 == 2) {
            if (webNaviBar.webview.canGoBack()) {
                webNaviBar.webview.goBack();
            } else {
                ((Activity) webNaviBar.f1074j).finish();
            }
        }
    }
}
