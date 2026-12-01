package com.google.android.gms.internal.measurement;

import androidx.appcompat.view.menu.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzij {
    public static int zza(int i12, int i13, String str) {
        String strZza;
        if (i12 >= 0 && i12 < i13) {
            return i12;
        }
        if (i12 < 0) {
            strZza = zzil.zza("%s (%s) must not be negative", "index", Integer.valueOf(i12));
        } else {
            if (i13 < 0) {
                throw new IllegalArgumentException(c.a(i13, "negative size: "));
            }
            strZza = zzil.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i12), Integer.valueOf(i13));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i12, int i13, String str) {
        if (i12 < 0 || i12 > i13) {
            throw new IndexOutOfBoundsException(zzd(i12, i13, "index"));
        }
        return i12;
    }

    public static void zzc(int i12, int i13, int i14) {
        String strZzd;
        if (i12 < 0 || i13 < i12 || i13 > i14) {
            if (i12 < 0 || i12 > i14) {
                strZzd = zzd(i12, i14, "start index");
            } else {
                strZzd = (i13 < 0 || i13 > i14) ? zzd(i13, i14, "end index") : zzil.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i13), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strZzd);
        }
    }

    private static String zzd(int i12, int i13, String str) {
        if (i12 < 0) {
            return zzil.zza("%s (%s) must not be negative", str, Integer.valueOf(i12));
        }
        if (i13 >= 0) {
            return zzil.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i12), Integer.valueOf(i13));
        }
        throw new IllegalArgumentException(c.a(i13, "negative size: "));
    }
}
