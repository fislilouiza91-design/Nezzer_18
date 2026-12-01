package com.google.android.gms.internal.auth;

import android.os.Build;
import android.os.UserManager;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("DirectBootUtils.class")
    public static UserManager f43744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f43745b;

    static {
        f43745b = !(Build.VERSION.SDK_INT >= 24);
    }
}
