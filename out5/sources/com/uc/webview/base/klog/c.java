package com.uc.webview.base.klog;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {
    public static volatile boolean a = GlobalSettings.getBoolValue(63);

    static {
        GlobalSettings.addObserver(new b());
        Log.a(GlobalSettings.getBoolValue(99));
    }
}
