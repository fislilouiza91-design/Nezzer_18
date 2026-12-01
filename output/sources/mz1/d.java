package mz1;

import androidx.room.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f62575a = 0;

    static {
        "0123456789ABCDEF".toCharArray();
    }

    public static void a(StringBuilder sb2, String str, String[] strArr) {
        for (int i12 = 0; i12 < strArr.length; i12++) {
            String str2 = strArr[i12];
            sb2.append(str);
            sb2.append(".\"");
            sb2.append(str2);
            sb2.append('\"');
            sb2.append("=?");
            if (i12 < strArr.length - 1) {
                sb2.append(',');
            }
        }
    }

    public static String b(String str, String[] strArr) {
        String strC = j.c('\"', "\"", str);
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(strC);
        if (strArr != null && strArr.length > 0) {
            sb2.append(" WHERE ");
            a(sb2, strC, strArr);
        }
        return sb2.toString();
    }

    public static String c(String str, String str2, String[] strArr) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('\"');
        sb2.append(str2);
        sb2.append("\" (");
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            sb2.append('\"');
            sb2.append(strArr[i12]);
            sb2.append('\"');
            if (i12 < length - 1) {
                sb2.append(',');
            }
        }
        sb2.append(") VALUES (");
        int length2 = strArr.length;
        for (int i13 = 0; i13 < length2; i13++) {
            if (i13 < length2 - 1) {
                sb2.append("?,");
            } else {
                sb2.append('?');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static String d(String str, String[] strArr) {
        StringBuilder sb2 = new StringBuilder("SELECT ");
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            String str2 = strArr[i12];
            sb2.append("T.\"");
            sb2.append(str2);
            sb2.append('\"');
            if (i12 < length - 1) {
                sb2.append(',');
            }
        }
        return b.b.a(" FROM \"", str, "\" T ", sb2);
    }
}
