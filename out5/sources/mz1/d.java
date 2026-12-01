package mz1;

import androidx.room.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static final /* synthetic */ int a = 0;

    static {
        "0123456789ABCDEF".toCharArray();
    }

    public static void a(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            sb.append(str);
            sb.append(".\"");
            sb.append(str2);
            sb.append('\"');
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
    }

    public static String b(String str, String[] strArr) {
        String strC = j.c('\"', "\"", str);
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(strC);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            a(sb, strC, strArr);
        }
        return sb.toString();
    }

    public static String c(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append("\" (");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(',');
            }
        }
        sb.append(") VALUES (");
        int length2 = strArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            if (i2 < length2 - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static String d(String str, String[] strArr) {
        StringBuilder sb = new StringBuilder("SELECT ");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            sb.append("T.\"");
            sb.append(str2);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return b.b.a(" FROM \"", str, "\" T ", sb);
    }
}
