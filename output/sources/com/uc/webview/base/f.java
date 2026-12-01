package com.uc.webview.base;

import android.os.Bundle;
import com.uc.crashsdk.export.CrashApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f49165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Class f49166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Object f49167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Method f49168d;

    public static void a(e eVar) {
        try {
            StringBuffer stringBufferA = eVar.a();
            Bundle bundle = new Bundle();
            bundle.putBoolean("mAddLogcat", eVar.f49161a);
            bundle.putBoolean("mUploadNow", false);
            bundle.putBoolean("mAddThreadsDump", true);
            bundle.putBoolean("mAddBuildId", true);
            Object[] objArr = {stringBufferA, "exception", bundle};
            a();
            Method methodA = t.a(f49166b, "generateCustomLog", StringBuffer.class, String.class, Bundle.class);
            if (methodA != null) {
                methodA.invoke(f49167c, objArr);
            }
            Log.d("CrashSdkHelper", "generateCustomLog size:" + stringBufferA.length());
        } catch (Throwable th2) {
            Log.w("CrashSdkHelper", "generateCustomLog failed", th2);
        }
    }

    public static void a() {
        if (f49165a) {
            return;
        }
        synchronized (f.class) {
            try {
                if (f49165a) {
                    return;
                }
                f49165a = true;
                try {
                    f49166b = CrashApi.class;
                    f49167c = t.a(null, f49166b, "getInstance", null, null);
                } catch (Throwable unused) {
                }
                if (f49167c == null) {
                    try {
                        f49166b = Class.forName("com.uc2.crashsdk.export.CrashApi");
                        f49167c = t.a(null, f49166b, "getInstance", null, null);
                    } catch (Throwable unused2) {
                    }
                }
                if (f49167c == null) {
                    f49166b = null;
                }
                f49168d = t.a(f49166b, "addHeaderInfo", String.class, String.class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
