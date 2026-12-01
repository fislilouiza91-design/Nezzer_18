package com.uc.webview.export.multiprocess;

import android.os.Handler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f49355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f49356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f49357c;

    public j(String str) {
        Object obj = new Object();
        this.f49355a = obj;
        i iVar = new i(this, str);
        this.f49356b = iVar;
        iVar.start();
        if (iVar.getLooper() == null) {
            try {
                synchronized (obj) {
                    try {
                        if (iVar.getLooper() == null) {
                            obj.wait(10000L);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                com.uc.webview.export.multiprocess.helper.d.a(6, "PreStartup", "mThread.getLooper() failed", th3);
            }
        }
        this.f49357c = new Handler(this.f49356b.getLooper());
    }
}
