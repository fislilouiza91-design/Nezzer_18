package com.taobao.android.protodb;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class NativeBridgedObject {

    @Keep
    private final long mNativePointer;

    public NativeBridgedObject(long j12) {
        this.mNativePointer = j12;
    }

    @Keep
    private native void freeNativeObject(long j12);

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (NativeLibLoader.isNativeLibraryLoaded()) {
            freeNativeObject(getNativePointer());
        }
    }

    public long getNativePointer() {
        return this.mNativePointer;
    }
}
