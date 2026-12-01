package com.uc.webview.base.klog;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f49201a = GlobalSettings.getBoolValue(63);

    static {
        GlobalSettings.addObserver(new b());
        Log.a(GlobalSettings.getBoolValue(99));
    }
}
