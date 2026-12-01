package com.uc.webview.base;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public d(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            f.a();
            Method method = f.d;
            Object[] objArr = {this.a, this.b};
            if (method != null) {
                method.invoke(f.c, objArr);
            }
            Log.d("CrashSdkHelper", "addHeaderInfo: " + this.a + "=" + this.b);
        } catch (Throwable th) {
            Log.w("CrashSdkHelper", "addHeaderInfo failed", th);
        }
    }
}
