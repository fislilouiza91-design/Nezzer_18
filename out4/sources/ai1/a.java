package ai1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static void a(@NonNull Parcel parcel, int i, @NonNull Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcel.writeBundle(bundle);
            q(parcel, iP);
        }
    }

    public static void b(@NonNull Parcel parcel, int i, @NonNull byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcel.writeByteArray(bArr);
            q(parcel, iP);
        }
    }

    public static void c(@NonNull Parcel parcel, int i, @NonNull Double d) {
        if (d == null) {
            return;
        }
        r(parcel, i, 8);
        parcel.writeDouble(d.doubleValue());
    }

    public static void d(@NonNull Parcel parcel, int i, @NonNull Float f) {
        if (f == null) {
            return;
        }
        r(parcel, i, 4);
        parcel.writeFloat(f.floatValue());
    }

    public static void e(@NonNull Parcel parcel, int i, @NonNull IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iP = p(parcel, i);
        parcel.writeStrongBinder(iBinder);
        q(parcel, iP);
    }

    public static void f(@NonNull Parcel parcel, int i, @NonNull int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcel.writeIntArray(iArr);
            q(parcel, iP);
        }
    }

    public static void g(@NonNull Parcel parcel, int i, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(((Integer) list.get(i2)).intValue());
        }
        q(parcel, iP);
    }

    public static void h(@NonNull Parcel parcel, int i, @NonNull Integer num) {
        if (num == null) {
            return;
        }
        r(parcel, i, 4);
        parcel.writeInt(num.intValue());
    }

    public static void i(@NonNull Parcel parcel, int i, @NonNull Long l) {
        if (l == null) {
            return;
        }
        r(parcel, i, 8);
        parcel.writeLong(l.longValue());
    }

    public static void j(@NonNull Parcel parcel, int i, @NonNull Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            q(parcel, iP);
        }
    }

    public static void k(@NonNull Parcel parcel, int i, @NonNull String str, boolean z) {
        if (str == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcel.writeString(str);
            q(parcel, iP);
        }
    }

    public static void l(@NonNull Parcel parcel, int i, @NonNull String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                r(parcel, i, 0);
            }
        } else {
            int iP = p(parcel, i);
            parcel.writeStringArray(strArr);
            q(parcel, iP);
        }
    }

    public static void m(@NonNull Parcel parcel, int i, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(parcel, i);
        parcel.writeStringList(list);
        q(parcel, iP);
    }

    public static void n(@NonNull Parcel parcel, int i, @NonNull Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iP = p(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(parcel, iP);
    }

    public static <T extends Parcelable> void o(@NonNull Parcel parcel, int i, @NonNull List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                r(parcel, i, 0);
                return;
            }
            return;
        }
        int iP = p(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t = list.get(i2);
            if (t == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                t.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(parcel, iP);
    }

    public static int p(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void q(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void r(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }
}
