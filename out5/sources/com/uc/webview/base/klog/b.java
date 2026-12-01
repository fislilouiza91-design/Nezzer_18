package com.uc.webview.base.klog;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements GlobalSettings.Observer {
    @Override // com.uc.webview.base.GlobalSettings.Observer
    public final void onValueChanged(int i, String str) {
        if (i == 63) {
            c.a = Boolean.valueOf(str).booleanValue();
        } else if (i == 99) {
            Log.a(Boolean.valueOf(str).booleanValue());
        }
    }
}
