package com.uc.webview.base;

import android.os.Bundle;
import com.uc.crashsdk.export.CrashApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f {
    public static volatile boolean a;
    public static volatile Class b;
    public static volatile Object c;
    public static volatile Method d;

    public static void a(e eVar) {
        try {
            StringBuffer stringBufferA = eVar.a();
            Bundle bundle = new Bundle();
            bundle.putBoolean("mAddLogcat", eVar.a);
            bundle.putBoolean("mUploadNow", false);
            bundle.putBoolean("mAddThreadsDump", true);
            bundle.putBoolean("mAddBuildId", true);
            Object[] objArr = {stringBufferA, "exception", bundle};
            a();
            Method methodA = t.a(b, "generateCustomLog", StringBuffer.class, String.class, Bundle.class);
            if (methodA != null) {
                methodA.invoke(c, objArr);
            }
            Log.d("CrashSdkHelper", "generateCustomLog size:" + stringBufferA.length());
        } catch (Throwable th) {
            Log.w("CrashSdkHelper", "generateCustomLog failed", th);
        }
    }

    public static void a() {
        if (a) {
            return;
        }
        synchronized (f.class) {
            try {
                if (a) {
                    return;
                }
                a = true;
                try {
                    b = CrashApi.class;
                    c = t.a(null, b, "getInstance", null, null);
                } catch (Throwable unused) {
                }
                if (c == null) {
                    try {
                        b = Class.forName("com.uc2.crashsdk.export.CrashApi");
                        c = t.a(null, b, "getInstance", null, null);
                    } catch (Throwable unused2) {
                    }
                }
                if (c == null) {
                    b = null;
                }
                d = t.a(b, "addHeaderInfo", String.class, String.class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
