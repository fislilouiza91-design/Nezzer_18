package com.google.android.gms.internal.measurement;

import androidx.appcompat.view.menu.c;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzjd {
    public static Object zza(@CheckForNull Object obj, int i12) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(c.a(i12, "at index "));
    }

    public static Object[] zzb(Object[] objArr, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            zza(objArr[i13], i13);
        }
        return objArr;
    }
}
