package com.google.android.gms.common.internal;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f43439a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy(OConstant.DIMEN_FILE_LOCK)
    public static boolean f43440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f43441c;
}
