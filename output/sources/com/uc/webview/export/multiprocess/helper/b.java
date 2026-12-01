package com.uc.webview.export.multiprocess.helper;

import android.os.Process;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f49346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f49347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f49348c = new Object();

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:6:0x0007, B:23:0x0040, B:17:0x002b, B:26:0x0047), top: B:33:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    public static boolean a() {
        int iMyUid;
        boolean zBooleanValue;
        if (!f49347b) {
            synchronized (f49348c) {
                try {
                    if (!f49347b) {
                        try {
                            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", null);
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                                Object objInvoke = declaredMethod.invoke(null, null);
                                if (objInvoke == null || !(objInvoke instanceof Boolean)) {
                                    iMyUid = Process.myUid() % 100000;
                                    if (iMyUid >= 99000 || iMyUid > 99999) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = true;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } else {
                                iMyUid = Process.myUid() % 100000;
                                if (iMyUid >= 99000) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        f49346a = zBooleanValue;
                        f49347b = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f49346a;
    }
}
