package com.uc.webview.export;

import android.view.MotionEvent;
import android.view.View;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements View.OnTouchListener {
    public final View.OnTouchListener a;
    public final /* synthetic */ WebView b;

    public b(WebView webView, View.OnTouchListener onTouchListener) {
        this.b = webView;
        this.a = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.a != null) {
            return GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_PACKAGE_UPDATED) ? this.a.onTouch(this.b, motionEvent) : this.a.onTouch(view, motionEvent);
        }
        return false;
    }
}
