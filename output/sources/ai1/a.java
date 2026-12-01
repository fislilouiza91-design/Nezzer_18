package ai1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static void a(@NonNull Parcel parcel, int i12, @NonNull Bundle bundle, boolean z12) {
        if (bundle == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcel.writeBundle(bundle);
            q(parcel, iP);
        }
    }

    public static void b(@NonNull Parcel parcel, int i12, @NonNull byte[] bArr, boolean z12) {
        if (bArr == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcel.writeByteArray(bArr);
            q(parcel, iP);
        }
    }

    public static void c(@NonNull Parcel parcel, int i12, @NonNull Double d12) {
        if (d12 == null) {
            return;
        }
        r(parcel, i12, 8);
        parcel.writeDouble(d12.doubleValue());
    }

    public static void d(@NonNull Parcel parcel, int i12, @NonNull Float f12) {
        if (f12 == null) {
            return;
        }
        r(parcel, i12, 4);
        parcel.writeFloat(f12.floatValue());
    }

    public static void e(@NonNull Parcel parcel, int i12, @NonNull IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iP = p(parcel, i12);
        parcel.writeStrongBinder(iBinder);
        q(parcel, iP);
    }

    public static void f(@NonNull Parcel parcel, int i12, @NonNull int[] iArr, boolean z12) {
        if (iArr == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcel.writeIntArray(iArr);
            q(parcel, iP);
        }
    }

    public static void g(@NonNull Parcel parcel, int i12, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(parcel, i12);
        int size = list.size();
        parcel.writeInt(size);
        for (int i13 = 0; i13 < size; i13++) {
            parcel.writeInt(((Integer) list.get(i13)).intValue());
        }
        q(parcel, iP);
    }

    public static void h(@NonNull Parcel parcel, int i12, @NonNull Integer num) {
        if (num == null) {
            return;
        }
        r(parcel, i12, 4);
        parcel.writeInt(num.intValue());
    }

    public static void i(@NonNull Parcel parcel, int i12, @NonNull Long l12) {
        if (l12 == null) {
            return;
        }
        r(parcel, i12, 8);
        parcel.writeLong(l12.longValue());
    }

    public static void j(@NonNull Parcel parcel, int i12, @NonNull Parcelable parcelable, int i13, boolean z12) {
        if (parcelable == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcelable.writeToParcel(parcel, i13);
            q(parcel, iP);
        }
    }

    public static void k(@NonNull Parcel parcel, int i12, @NonNull String str, boolean z12) {
        if (str == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcel.writeString(str);
            q(parcel, iP);
        }
    }

    public static void l(@NonNull Parcel parcel, int i12, @NonNull String[] strArr, boolean z12) {
        if (strArr == null) {
            if (z12) {
                r(parcel, i12, 0);
            }
        } else {
            int iP = p(parcel, i12);
            parcel.writeStringArray(strArr);
            q(parcel, iP);
        }
    }

    public static void m(@NonNull Parcel parcel, int i12, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(parcel, i12);
        parcel.writeStringList(list);
        q(parcel, iP);
    }

    public static void n(@NonNull Parcel parcel, int i12, @NonNull Parcelable[] parcelableArr, int i13) {
        if (parcelableArr == null) {
            return;
        }
        int iP = p(parcel, i12);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i13);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(parcel, iP);
    }

    public static <T extends Parcelable> void o(@NonNull Parcel parcel, int i12, @NonNull List<T> list, boolean z12) {
        if (list == null) {
            if (z12) {
                r(parcel, i12, 0);
                return;
            }
            return;
        }
        int iP = p(parcel, i12);
        int size = list.size();
        parcel.writeInt(size);
        for (int i13 = 0; i13 < size; i13++) {
            T t7 = list.get(i13);
            if (t7 == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                t7.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(parcel, iP);
    }

    public static int p(Parcel parcel, int i12) {
        parcel.writeInt(i12 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void q(Parcel parcel, int i12) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i12 - 4);
        parcel.writeInt(iDataPosition - i12);
        parcel.setDataPosition(iDataPosition);
    }

    public static void r(Parcel parcel, int i12, int i13) {
        parcel.writeInt(i12 | (i13 << 16));
    }
}
