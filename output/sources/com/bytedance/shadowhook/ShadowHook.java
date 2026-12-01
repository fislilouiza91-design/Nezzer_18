package com.bytedance.shadowhook;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ShadowHook {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f41905a = false;

    public enum Mode {
        SHARED(0),
        UNIQUE(1);

        private final int value;

        Mode(int i12) {
            this.value = i12;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum RecordItem {
        TIMESTAMP,
        CALLER_LIB_NAME,
        OP,
        LIB_NAME,
        SYM_NAME,
        SYM_ADDR,
        NEW_ADDR,
        BACKUP_LEN,
        ERRNO,
        STUB
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41906a;
    }

    static {
        Mode.SHARED.getValue();
    }

    public static synchronized void a(a aVar) {
        if (f41905a) {
            return;
        }
        f41905a = true;
        System.currentTimeMillis();
        try {
            System.loadLibrary("shadowhook");
            try {
                nativeInit(aVar.f41906a, false);
            } catch (Throwable unused) {
            }
            System.currentTimeMillis();
        } catch (Throwable unused2) {
            System.currentTimeMillis();
        }
    }

    private static native String nativeGetArch();

    private static native boolean nativeGetDebuggable();

    private static native int nativeGetInitErrno();

    private static native int nativeGetMode();

    private static native boolean nativeGetRecordable();

    private static native String nativeGetRecords(int i12);

    private static native String nativeGetVersion();

    private static native int nativeInit(int i12, boolean z12);

    private static native void nativeSetDebuggable(boolean z12);

    private static native void nativeSetRecordable(boolean z12);

    private static native String nativeToErrmsg(int i12);
}
