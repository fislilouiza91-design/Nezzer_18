package com.uc.webview.export.multiprocess.helper;

import android.os.Process;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static boolean a;
    public static boolean b;
    public static final Object c = new Object();

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:6:0x0007, B:23:0x0040, B:17:0x002b, B:26:0x0047), top: B:33:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    public static boolean a() {
        int iMyUid;
        boolean zBooleanValue;
        if (!b) {
            synchronized (c) {
                try {
                    if (!b) {
                        try {
                            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", null);
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                                Object objInvoke = declaredMethod.invoke(null, null);
                                if (objInvoke == null || !(objInvoke instanceof Boolean)) {
                                    iMyUid = Process.myUid() % NodeTaskType.EXTENT_BASE;
                                    if (iMyUid >= 99000 || iMyUid > 99999) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = true;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } else {
                                iMyUid = Process.myUid() % NodeTaskType.EXTENT_BASE;
                                if (iMyUid >= 99000) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        a = zBooleanValue;
                        b = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
