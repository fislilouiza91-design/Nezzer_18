package com.uc.webview.base.klog;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class ILogger implements IExtender {

    @Api
    public static final class Instance {
        private static volatile ILogger sInstance;

        public static ILogger get() {
            return sInstance;
        }

        public static void set(ILogger iLogger) {
            sInstance = iLogger;
        }
    }

    public abstract void d(String str, String str2, Throwable th);

    public abstract void e(String str, String str2, Throwable th);

    public abstract void i(String str, String str2, Throwable th);

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract void w(String str, String str2, Throwable th);
}
