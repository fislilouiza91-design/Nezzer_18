package com.uc.webview.export;

import android.view.View;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements View.OnLongClickListener {
    public final View.OnLongClickListener a;
    public final /* synthetic */ WebView b;

    public a(WebView webView, View.OnLongClickListener onLongClickListener) {
        this.b = webView;
        this.a = onLongClickListener;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.a != null) {
            return GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_PACKAGE_UPDATED) ? this.a.onLongClick(this.b) : this.a.onLongClick(view);
        }
        return false;
    }
}
