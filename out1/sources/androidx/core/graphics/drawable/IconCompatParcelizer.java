package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1836a = versionedParcel.j(iconCompat.f1836a, 1);
        byte[] bArrF = iconCompat.f1838c;
        if (versionedParcel.h(2)) {
            bArrF = versionedParcel.f();
        }
        iconCompat.f1838c = bArrF;
        Parcelable parcelableK = iconCompat.f1839d;
        if (versionedParcel.h(3)) {
            parcelableK = versionedParcel.k();
        }
        iconCompat.f1839d = parcelableK;
        iconCompat.f1840e = versionedParcel.j(iconCompat.f1840e, 4);
        iconCompat.f1841f = versionedParcel.j(iconCompat.f1841f, 5);
        Parcelable parcelableK2 = iconCompat.f1842g;
        if (versionedParcel.h(6)) {
            parcelableK2 = versionedParcel.k();
        }
        iconCompat.f1842g = (ColorStateList) parcelableK2;
        String strL = iconCompat.f1844i;
        if (versionedParcel.h(7)) {
            strL = versionedParcel.l();
        }
        iconCompat.f1844i = strL;
        String strL2 = iconCompat.f1845j;
        if (versionedParcel.h(8)) {
            strL2 = versionedParcel.l();
        }
        iconCompat.f1845j = strL2;
        iconCompat.f1843h = PorterDuff.Mode.valueOf(iconCompat.f1844i);
        switch (iconCompat.f1836a) {
            case -1:
                Parcelable parcelable = iconCompat.f1839d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1837b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f1839d;
                if (parcelable2 != null) {
                    iconCompat.f1837b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr = iconCompat.f1838c;
                iconCompat.f1837b = bArr;
                iconCompat.f1836a = 3;
                iconCompat.f1840e = 0;
                iconCompat.f1841f = bArr.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1838c, Charset.forName("UTF-16"));
                iconCompat.f1837b = str;
                if (iconCompat.f1836a == 2 && iconCompat.f1845j == null) {
                    iconCompat.f1845j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1837b = iconCompat.f1838c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        iconCompat.f1844i = iconCompat.f1843h.name();
        switch (iconCompat.f1836a) {
            case -1:
                iconCompat.f1839d = (Parcelable) iconCompat.f1837b;
                break;
            case 1:
            case 5:
                iconCompat.f1839d = (Parcelable) iconCompat.f1837b;
                break;
            case 2:
                iconCompat.f1838c = ((String) iconCompat.f1837b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1838c = (byte[]) iconCompat.f1837b;
                break;
            case 4:
            case 6:
                iconCompat.f1838c = iconCompat.f1837b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i10 = iconCompat.f1836a;
        if (-1 != i10) {
            versionedParcel.s(i10, 1);
        }
        byte[] bArr = iconCompat.f1838c;
        if (bArr != null) {
            versionedParcel.n(2);
            versionedParcel.p(bArr);
        }
        Parcelable parcelable = iconCompat.f1839d;
        if (parcelable != null) {
            versionedParcel.n(3);
            versionedParcel.t(parcelable);
        }
        int i11 = iconCompat.f1840e;
        if (i11 != 0) {
            versionedParcel.s(i11, 4);
        }
        int i12 = iconCompat.f1841f;
        if (i12 != 0) {
            versionedParcel.s(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f1842g;
        if (colorStateList != null) {
            versionedParcel.n(6);
            versionedParcel.t(colorStateList);
        }
        String str = iconCompat.f1844i;
        if (str != null) {
            versionedParcel.n(7);
            versionedParcel.u(str);
        }
        String str2 = iconCompat.f1845j;
        if (str2 != null) {
            versionedParcel.n(8);
            versionedParcel.u(str2);
        }
    }
}
