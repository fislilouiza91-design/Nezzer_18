package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import com.taobao.analysis.v3.Constants;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2364a = versionedParcel.j(iconCompat.f2364a, 1);
        byte[] bArrF = iconCompat.f2366c;
        if (versionedParcel.h(2)) {
            bArrF = versionedParcel.f();
        }
        iconCompat.f2366c = bArrF;
        Parcelable parcelableK = iconCompat.f2367d;
        if (versionedParcel.h(3)) {
            parcelableK = versionedParcel.k();
        }
        iconCompat.f2367d = parcelableK;
        iconCompat.f2368e = versionedParcel.j(iconCompat.f2368e, 4);
        iconCompat.f2369f = versionedParcel.j(iconCompat.f2369f, 5);
        Parcelable parcelableK2 = iconCompat.f2370g;
        if (versionedParcel.h(6)) {
            parcelableK2 = versionedParcel.k();
        }
        iconCompat.f2370g = (ColorStateList) parcelableK2;
        String strL = iconCompat.f2372i;
        if (versionedParcel.h(7)) {
            strL = versionedParcel.l();
        }
        iconCompat.f2372i = strL;
        String strL2 = iconCompat.f2373j;
        if (versionedParcel.h(8)) {
            strL2 = versionedParcel.l();
        }
        iconCompat.f2373j = strL2;
        iconCompat.f2371h = PorterDuff.Mode.valueOf(iconCompat.f2372i);
        switch (iconCompat.f2364a) {
            case -1:
                Parcelable parcelable = iconCompat.f2367d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f2365b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f2367d;
                if (parcelable2 != null) {
                    iconCompat.f2365b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr = iconCompat.f2366c;
                iconCompat.f2365b = bArr;
                iconCompat.f2364a = 3;
                iconCompat.f2368e = 0;
                iconCompat.f2369f = bArr.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f2366c, Charset.forName("UTF-16"));
                iconCompat.f2365b = str;
                if (iconCompat.f2364a == 2 && iconCompat.f2373j == null) {
                    iconCompat.f2373j = str.split(Constants.Symbol.COLON, -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f2365b = iconCompat.f2366c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        iconCompat.f2372i = iconCompat.f2371h.name();
        switch (iconCompat.f2364a) {
            case -1:
                iconCompat.f2367d = (Parcelable) iconCompat.f2365b;
                break;
            case 1:
            case 5:
                iconCompat.f2367d = (Parcelable) iconCompat.f2365b;
                break;
            case 2:
                iconCompat.f2366c = ((String) iconCompat.f2365b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f2366c = (byte[]) iconCompat.f2365b;
                break;
            case 4:
            case 6:
                iconCompat.f2366c = iconCompat.f2365b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i12 = iconCompat.f2364a;
        if (-1 != i12) {
            versionedParcel.s(i12, 1);
        }
        byte[] bArr = iconCompat.f2366c;
        if (bArr != null) {
            versionedParcel.n(2);
            versionedParcel.p(bArr);
        }
        Parcelable parcelable = iconCompat.f2367d;
        if (parcelable != null) {
            versionedParcel.n(3);
            versionedParcel.t(parcelable);
        }
        int i13 = iconCompat.f2368e;
        if (i13 != 0) {
            versionedParcel.s(i13, 4);
        }
        int i14 = iconCompat.f2369f;
        if (i14 != 0) {
            versionedParcel.s(i14, 5);
        }
        ColorStateList colorStateList = iconCompat.f2370g;
        if (colorStateList != null) {
            versionedParcel.n(6);
            versionedParcel.t(colorStateList);
        }
        String str = iconCompat.f2372i;
        if (str != null) {
            versionedParcel.n(7);
            versionedParcel.u(str);
        }
        String str2 = iconCompat.f2373j;
        if (str2 != null) {
            versionedParcel.n(8);
            versionedParcel.u(str2);
        }
    }
}
