package com.alibaba.sdk.android.media.upload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class Upload$UploadImpl {
    public static volatile Upload$UploadImpl b;
    public d a;

    public enum UploadState {
        FAIL,
        SUCCESS,
        CANCEL,
        UPLOADING,
        PAUSE;

        public static UploadState valueOf(int i) {
            if (i < 0 || i >= values().length) {
                return null;
            }
            return values()[i];
        }
    }

    public static Upload$UploadImpl a() {
        if (b == null) {
            synchronized (Upload$UploadImpl.class) {
                try {
                    if (b == null) {
                        b = new Upload$UploadImpl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }
}
