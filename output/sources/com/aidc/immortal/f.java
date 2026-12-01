package com.aidc.immortal;

import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f8368a;

    public f(String[] strArr) {
        this.f8368a = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String strA = k.a();
            DaemonParams daemonParams = new DaemonParams();
            daemonParams.fileList = this.f8368a;
            daemonParams.processName = strA;
            daemonParams.tmpDirPath = b.f8355a;
            if (strA.endsWith(":channel")) {
                daemonParams.contentUri = b.f8358d;
            } else if (strA.endsWith(":tool")) {
                daemonParams.contentUri = b.f8360f;
            } else if (strA.endsWith(":support")) {
                daemonParams.contentUri = b.f8359e;
            }
            daemonParams.apiLevel = Build.VERSION.SDK_INT;
            DaemonEntry.main(new String[]{daemonParams.toString()});
        } catch (Throwable th2) {
            KLog.d("e", "start process main error", th2, new Object[0]);
        }
    }
}
