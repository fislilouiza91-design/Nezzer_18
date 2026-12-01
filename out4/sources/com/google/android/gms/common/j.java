package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends k {
    public static final /* synthetic */ int e = 0;

    @Nullable
    @Deprecated
    public static AlertDialog e(int i, int i2, @NonNull Activity activity) {
        boolean zD;
        if (i == 18) {
            zD = true;
        } else {
            zD = i == 1 ? k.d(activity) : false;
        }
        if (true == zD) {
            i = 18;
        }
        return h.d.c(activity, i, i2, null);
    }
}
