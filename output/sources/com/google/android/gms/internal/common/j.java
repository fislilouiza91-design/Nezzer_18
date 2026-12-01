package com.google.android.gms.internal.common;

import android.taobao.windvane.extra.uc.m;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@NullMarked
public final class j {
    public static String a(@CheckForNull String str, @CheckForNull Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strA;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            length = objArr.length;
            if (i13 >= length) {
                break;
            }
            Object obj = objArr[i13];
            if (obj == null) {
                strA = "null";
            } else {
                try {
                    strA = obj.toString();
                } catch (Exception e12) {
                    String strA2 = com.aliexpress.framework.base.a.a(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strA2), (Throwable) e12);
                    strA = m.a("<", strA2, " threw ", e12.getClass().getName(), ">");
                }
            }
            objArr[i13] = strA;
            i13++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i14 = 0;
        while (true) {
            length2 = objArr.length;
            if (i12 >= length2 || (iIndexOf = str.indexOf("%s", i14)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i14, iIndexOf);
            sb2.append(objArr[i12]);
            i12++;
            i14 = iIndexOf + 2;
        }
        sb2.append((CharSequence) str, i14, str.length());
        if (i12 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i12]);
            for (int i15 = i12 + 1; i15 < objArr.length; i15++) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(objArr[i15]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
