package com.taobao.alivfssdk.fresco.common.internal;

import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.c;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Preconditions {
    private Preconditions() {
    }

    private static String badElementIndex(int i12, int i13, @Nullable String str) {
        if (i12 < 0) {
            return format("%s (%s) must not be negative", str, Integer.valueOf(i12));
        }
        if (i13 >= 0) {
            return format("%s (%s) must be less than size (%s)", str, Integer.valueOf(i12), Integer.valueOf(i13));
        }
        throw new IllegalArgumentException(c.a(i13, "negative size: "));
    }

    private static String badPositionIndex(int i12, int i13, @Nullable String str) {
        if (i12 < 0) {
            return format("%s (%s) must not be negative", str, Integer.valueOf(i12));
        }
        if (i13 >= 0) {
            return format("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i12), Integer.valueOf(i13));
        }
        throw new IllegalArgumentException(c.a(i13, "negative size: "));
    }

    private static String badPositionIndexes(int i12, int i13, int i14) {
        if (i12 < 0 || i12 > i14) {
            return badPositionIndex(i12, i14, "start index");
        }
        return (i13 < 0 || i13 > i14) ? badPositionIndex(i13, i14, "end index") : format("end index (%s) must not be less than start index (%s)", Integer.valueOf(i13), Integer.valueOf(i12));
    }

    public static void checkArgument(boolean z12) {
        if (!z12) {
            throw new IllegalArgumentException();
        }
    }

    public static int checkElementIndex(int i12, int i13) {
        return checkElementIndex(i12, i13, "index");
    }

    public static <T> T checkNotNull(T t7) {
        t7.getClass();
        return t7;
    }

    public static int checkPositionIndex(int i12, int i13) {
        return checkPositionIndex(i12, i13, "index");
    }

    public static void checkPositionIndexes(int i12, int i13, int i14) {
        if (i12 < 0 || i13 < i12 || i13 > i14) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i12, i13, i14));
        }
    }

    public static void checkState(boolean z12) {
        if (!z12) {
            throw new IllegalStateException();
        }
    }

    public static String format(@Nullable String str, @Nullable Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i12 = 0;
        int i13 = 0;
        while (i12 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i13)) != -1) {
            sb2.append(strValueOf.substring(i13, iIndexOf));
            sb2.append(objArr[i12]);
            i13 = iIndexOf + 2;
            i12++;
        }
        sb2.append(strValueOf.substring(i13));
        if (i12 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i12]);
            for (int i14 = i12 + 1; i14 < objArr.length; i14++) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(objArr[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static void checkArgument(boolean z12, @Nullable Object obj) {
        if (!z12) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static int checkElementIndex(int i12, int i13, @Nullable String str) {
        if (i12 < 0 || i12 >= i13) {
            throw new IndexOutOfBoundsException(badElementIndex(i12, i13, str));
        }
        return i12;
    }

    public static <T> T checkNotNull(T t7, @Nullable Object obj) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static int checkPositionIndex(int i12, int i13, @Nullable String str) {
        if (i12 < 0 || i12 > i13) {
            throw new IndexOutOfBoundsException(badPositionIndex(i12, i13, str));
        }
        return i12;
    }

    public static void checkState(boolean z12, @Nullable Object obj) {
        if (!z12) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z12, @Nullable String str, @Nullable Object... objArr) {
        if (!z12) {
            throw new IllegalArgumentException(format(str, objArr));
        }
    }

    public static <T> T checkNotNull(T t7, @Nullable String str, @Nullable Object... objArr) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(format(str, objArr));
    }

    public static void checkState(boolean z12, @Nullable String str, @Nullable Object... objArr) {
        if (!z12) {
            throw new IllegalStateException(format(str, objArr));
        }
    }
}
