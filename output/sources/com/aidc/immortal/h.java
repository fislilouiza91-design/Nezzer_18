package com.aidc.immortal;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    public static void a(String str, String[] strArr) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            for (String str2 : strArr) {
                File file2 = new File(file, str2);
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                if (DaemonNative.nativeHoldFileLock(file2.getAbsolutePath()) != 1) {
                    KLog.e("h", "holdFileLock fail", new Object[0]);
                    return;
                }
                KLog.c("h", "holdFileLock success", new Object[0]);
            }
        } catch (Throwable th2) {
            KLog.d("h", "holdFileLock error", th2, new Object[0]);
        }
    }

    public static void b(String str, String str2) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str2);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (DaemonNative.nativeWaitOneFileLock(file2.getAbsolutePath()) != 1) {
                KLog.e("h", "waitFileLock fail", new Object[0]);
            }
            KLog.c("h", "waitFileLock success", new Object[0]);
        } catch (Throwable th2) {
            KLog.d("h", "waitFileLock error", th2, new Object[0]);
        }
    }
}
