package com.google.gson.internal;

/* JADX INFO: renamed from: com.google.gson.internal.$Gson$Preconditions, reason: invalid class name */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class C$Gson$Preconditions {
    private C$Gson$Preconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z12) {
        if (!z12) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T checkNotNull(T t7) {
        t7.getClass();
        return t7;
    }
}
