package com.taobao.pexode.entity;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IncrementalStaging {
    private final Bitmap mInterBitmap;
    private long mNativeConfigOut;
    private final NativeDestructor mNativeDestructor;

    public interface NativeDestructor {
        void destruct(long j12);
    }

    public IncrementalStaging(Bitmap bitmap, long j12, NativeDestructor nativeDestructor) {
        this.mInterBitmap = bitmap;
        this.mNativeConfigOut = j12;
        this.mNativeDestructor = nativeDestructor;
    }

    public void finalize() {
        try {
            release();
            super.finalize();
        } catch (Throwable unused) {
        }
    }

    public Bitmap getInterBitmap() {
        return this.mInterBitmap;
    }

    public long getNativeConfigOut() {
        return this.mNativeConfigOut;
    }

    public synchronized void release() {
        long j12 = this.mNativeConfigOut;
        if (j12 != 0) {
            this.mNativeDestructor.destruct(j12);
            this.mNativeConfigOut = 0L;
        }
    }
}
