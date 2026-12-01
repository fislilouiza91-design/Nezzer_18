package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Database extends NativeBridgedObject {
    public static Database c(DBConfig dBConfig) {
        if (!NativeBridgedObject.f6569a) {
            return null;
        }
        long jNativeOpenDatabase = nativeOpenDatabase(dBConfig);
        if (jNativeOpenDatabase == 0) {
            return null;
        }
        return new Database(jNativeOpenDatabase);
    }

    @Keep
    private native long nativeCreateStatement(String str);

    @Keep
    private native void nativeDeleteDatabase();

    @Keep
    private static native long nativeOpenDatabase(DBConfig dBConfig);

    @Keep
    private native long nativePrepareStatement(String str);

    public final CallableStatement b(String str) {
        if (!NativeBridgedObject.f6569a) {
            return null;
        }
        long jNativeCreateStatement = nativeCreateStatement(str);
        if (jNativeCreateStatement == 0) {
            return null;
        }
        return new CallableStatement(jNativeCreateStatement);
    }

    public final PreparedStatement d(String str) {
        if (!NativeBridgedObject.f6569a) {
            return null;
        }
        long jNativePrepareStatement = nativePrepareStatement(str);
        if (jNativePrepareStatement == 0) {
            return null;
        }
        return new PreparedStatement(jNativePrepareStatement);
    }
}
