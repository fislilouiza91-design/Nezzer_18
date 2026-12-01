package com.google.android.gms.common.internal;

import com.google.errorprone.annotations.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {
    public static final Object a = new Object();

    @GuardedBy("lock")
    public static boolean b;
    public static int c;
}
