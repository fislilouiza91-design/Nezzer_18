package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class NativeBridgedObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f6569a;

    @Keep
    private long mNativePointer;

    static {
        try {
            System.loadLibrary("sqlite3");
            System.loadLibrary("AliDatabaseES");
            f6569a = true;
        } catch (Throwable unused) {
            f6569a = false;
        }
    }

    public NativeBridgedObject(long j10) {
        this.mNativePointer = j10;
    }

    @Keep
    private native void freeNativeObject();

    public final synchronized void a() {
        freeNativeObject();
        this.mNativePointer = 0L;
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (!f6569a || this.mNativePointer == 0) {
            return;
        }
        a();
    }
}
