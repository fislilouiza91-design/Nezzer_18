package com.alibaba.sdk.android.media.upload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class Upload$UploadImpl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Upload$UploadImpl f14795b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f14796a;

    public enum UploadState {
        FAIL,
        SUCCESS,
        CANCEL,
        UPLOADING,
        PAUSE;

        public static UploadState valueOf(int i12) {
            if (i12 < 0 || i12 >= values().length) {
                return null;
            }
            return values()[i12];
        }
    }

    public static Upload$UploadImpl a() {
        if (f14795b == null) {
            synchronized (Upload$UploadImpl.class) {
                try {
                    if (f14795b == null) {
                        f14795b = new Upload$UploadImpl();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14795b;
    }
}
