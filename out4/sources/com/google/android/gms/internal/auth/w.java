package com.google.android.gms.internal.auth;

import android.os.Build;
import android.os.UserManager;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    @GuardedBy("DirectBootUtils.class")
    public static UserManager a;
    public static volatile boolean b;

    static {
        b = !(Build.VERSION.SDK_INT >= 24);
    }
}
