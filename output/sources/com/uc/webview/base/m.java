package com.uc.webview.base;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class m {
    protected static final String TAG = "GlobalSettings";
    protected static final AtomicReference<SdkGlobalSettings.Interface> sImpl;
    private static final int sSdkImplHashCode;

    static {
        AtomicReference<SdkGlobalSettings.Interface> atomicReference = new AtomicReference<>(new n());
        sImpl = atomicReference;
        sSdkImplHashCode = atomicReference.get().hashCode();
    }

    public static SdkGlobalSettings.Interface switchToCore(SdkGlobalSettings.Interface r6) {
        AtomicReference<SdkGlobalSettings.Interface> atomicReference = sImpl;
        if (atomicReference.get().hashCode() != sSdkImplHashCode) {
            Log.i(TAG, "sdk switch to core(U4Patch warmup mode)");
            return atomicReference.get();
        }
        Log.d(TAG, "sdk switch to core");
        return atomicReference.getAndSet(r6);
    }
}
