package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public static void a(int i12, int i13) {
        String strA;
        if (i12 < 0 || i12 >= i13) {
            if (i12 < 0) {
                strA = k.a("%s (%s) must not be negative", "index", Integer.valueOf(i12));
            } else {
                if (i13 < 0) {
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i13, "negative size: "));
                }
                strA = k.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i12), Integer.valueOf(i13));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void b(int i12, int i13, int i14) {
        String strC;
        if (i12 < 0 || i13 < i12 || i13 > i14) {
            if (i12 < 0 || i12 > i14) {
                strC = c(i12, i14, "start index");
            } else {
                strC = (i13 < 0 || i13 > i14) ? c(i13, i14, "end index") : k.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i13), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static String c(int i12, int i13, String str) {
        if (i12 < 0) {
            return k.a("%s (%s) must not be negative", str, Integer.valueOf(i12));
        }
        if (i13 >= 0) {
            return k.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i12), Integer.valueOf(i13));
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i13, "negative size: "));
    }
}
