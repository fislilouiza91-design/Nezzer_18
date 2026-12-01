package com.uc.webview.export;

import android.view.KeyEvent;
import android.view.View;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements View.OnKeyListener {
    public final View.OnKeyListener a;
    public final /* synthetic */ WebView b;

    public c(WebView webView, View.OnKeyListener onKeyListener) {
        this.b = webView;
        this.a = onKeyListener;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.a != null) {
            return GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_PACKAGE_UPDATED) ? this.a.onKey(this.b, i, keyEvent) : this.a.onKey(view, i, keyEvent);
        }
        return false;
    }
}
