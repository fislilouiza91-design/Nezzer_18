package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import androidx.emoji2.text.flatbuffer.d;
import androidx.recyclerview.widget.b;
import aq0.a0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static void A(Parcel parcel, int i12, int i13) {
        if (i12 == i13) {
            return;
        }
        throw new ParseException(a0.b(b.b(i13, "Expected size ", i12, " got ", " (0x"), Integer.toHexString(i12), ")"), parcel);
    }

    public static void B(Parcel parcel, int i12, int i13) {
        int iX = x(parcel, i12);
        if (iX == i13) {
            return;
        }
        throw new ParseException(a0.b(b.b(i13, "Expected size ", iX, " got ", " (0x"), Integer.toHexString(iX), ")"), parcel);
    }

    @NonNull
    public static BigDecimal a(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i13 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iX);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i13);
    }

    @NonNull
    public static Bundle b(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iX);
        return bundle;
    }

    @NonNull
    public static byte[] c(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iX);
        return bArrCreateByteArray;
    }

    @NonNull
    public static int[] d(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iX);
        return iArrCreateIntArray;
    }

    @NonNull
    public static ArrayList<Integer> e(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i13 = parcel.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iX);
        return arrayList;
    }

    @NonNull
    public static <T extends Parcelable> T f(@NonNull Parcel parcel, int i12, @NonNull Parcelable.Creator<T> creator) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iX);
        return tCreateFromParcel;
    }

    @NonNull
    public static String g(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iX);
        return string;
    }

    @NonNull
    public static String[] h(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iX);
        return strArrCreateStringArray;
    }

    @NonNull
    public static ArrayList<String> i(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iX);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    public static <T> T[] j(@NonNull Parcel parcel, int i12, @NonNull Parcelable.Creator<T> creator) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iX);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> k(@NonNull Parcel parcel, int i12, @NonNull Parcelable.Creator<T> creator) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iX);
        return arrayListCreateTypedArrayList;
    }

    public static void l(@NonNull Parcel parcel, int i12) {
        if (parcel.dataPosition() != i12) {
            throw new ParseException(c.a(i12, "Overread allowed size end="), parcel);
        }
    }

    public static boolean m(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 4);
        return parcel.readInt() != 0;
    }

    public static byte n(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 4);
        return (byte) parcel.readInt();
    }

    public static double o(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 8);
        return parcel.readDouble();
    }

    @NonNull
    public static Double p(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        if (iX == 0) {
            return null;
        }
        A(parcel, iX, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float q(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 4);
        return parcel.readFloat();
    }

    @NonNull
    public static Float r(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        if (iX == 0) {
            return null;
        }
        A(parcel, iX, 4);
        return Float.valueOf(parcel.readFloat());
    }

    @NonNull
    public static IBinder s(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        int iDataPosition = parcel.dataPosition();
        if (iX == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iX);
        return strongBinder;
    }

    public static int t(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 4);
        return parcel.readInt();
    }

    @NonNull
    public static Integer u(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        if (iX == 0) {
            return null;
        }
        A(parcel, iX, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long v(@NonNull Parcel parcel, int i12) {
        B(parcel, i12, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long w(@NonNull Parcel parcel, int i12) {
        int iX = x(parcel, i12);
        if (iX == 0) {
            return null;
        }
        A(parcel, iX, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int x(@NonNull Parcel parcel, int i12) {
        return (i12 & (-65536)) != -65536 ? (char) (i12 >> 16) : parcel.readInt();
    }

    public static void y(@NonNull Parcel parcel, int i12) {
        parcel.setDataPosition(parcel.dataPosition() + x(parcel, i12));
    }

    public static int z(@NonNull Parcel parcel) {
        int i12 = parcel.readInt();
        int iX = x(parcel, i12);
        char c12 = (char) i12;
        int iDataPosition = parcel.dataPosition();
        if (c12 != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i12))), parcel);
        }
        int i13 = iX + iDataPosition;
        if (i13 < iDataPosition || i13 > parcel.dataSize()) {
            throw new ParseException(d.a(iDataPosition, i13, "Size read is invalid start=", " end="), parcel);
        }
        return i13;
    }
}
