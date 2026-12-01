package com.google.android.gms.internal.fido;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f43786a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(e0.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            enumConstants.getClass();
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = zzcm.INSTANCE;
        }
        f43786a = comparator;
    }
}
