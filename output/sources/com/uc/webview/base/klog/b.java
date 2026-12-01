package com.uc.webview.base.klog;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements GlobalSettings.Observer {
    @Override // com.uc.webview.base.GlobalSettings.Observer
    public final void onValueChanged(int i12, String str) {
        if (i12 == 63) {
            c.f49201a = Boolean.valueOf(str).booleanValue();
        } else if (i12 == 99) {
            Log.a(Boolean.valueOf(str).booleanValue());
        }
    }
}
