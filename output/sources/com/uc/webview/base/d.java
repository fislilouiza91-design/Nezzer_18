package com.uc.webview.base;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f49159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f49160b;

    public d(String str, String str2) {
        this.f49159a = str;
        this.f49160b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            f.a();
            Method method = f.f49168d;
            Object[] objArr = {this.f49159a, this.f49160b};
            if (method != null) {
                method.invoke(f.f49167c, objArr);
            }
            Log.d("CrashSdkHelper", "addHeaderInfo: " + this.f49159a + "=" + this.f49160b);
        } catch (Throwable th2) {
            Log.w("CrashSdkHelper", "addHeaderInfo failed", th2);
        }
    }
}
