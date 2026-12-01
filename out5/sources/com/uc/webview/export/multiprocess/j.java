package com.uc.webview.export.multiprocess;

import android.os.Handler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {
    public final Object a;
    public final i b;
    public final Handler c;

    public j(String str) {
        Object obj = new Object();
        this.a = obj;
        i iVar = new i(this, str);
        this.b = iVar;
        iVar.start();
        if (iVar.getLooper() == null) {
            try {
                synchronized (obj) {
                    try {
                        if (iVar.getLooper() == null) {
                            obj.wait(10000L);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                com.uc.webview.export.multiprocess.helper.d.a(6, "PreStartup", "mThread.getLooper() failed", th2);
            }
        }
        this.c = new Handler(this.b.getLooper());
    }
}
