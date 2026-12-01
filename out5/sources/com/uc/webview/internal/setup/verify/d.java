package com.uc.webview.internal.setup.verify;

import android.text.TextUtils;
import com.facebook.m;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d {
    public static boolean a(File file, File file2, ClassLoader classLoader, boolean z, Object[] objArr) {
        long j;
        String str;
        com.uc.webview.base.a aVar;
        File file3 = file;
        char c = 1;
        if (file3 == null) {
            return true;
        }
        String[][] strArrA = EnvInfo.a(classLoader);
        int i = 2;
        char c2 = 0;
        if (strArrA == null || strArrA.length == 0) {
            if (objArr.length > 0) {
                objArr[0] = 2;
            }
            ErrorCode.NATIVE_LIBRARIES_MISSING.report();
        }
        String name = file2 != null ? file2.getName() : null;
        int length = strArrA.length;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < length) {
            String[] strArr = strArrA[i2];
            if (strArr == null || strArr.length < i) {
                Log.d("Verifier.lib", "library is invalid");
                if (objArr.length > 0) {
                    objArr[0] = 3;
                }
                return false;
            }
            String str2 = strArr[c2];
            if (TextUtils.isEmpty(name) || name.equals(str2)) {
                try {
                    j = Long.parseLong(strArr[c]);
                } catch (Exception unused) {
                    j = 0;
                }
                int intValue = GlobalSettings.getIntValue(182);
                if (intValue < i || intValue > strArr.length) {
                    Log.w("Verifier.lib", "invalid algorithm " + intValue + ", use md5 by default");
                    intValue = 2;
                }
                File file4 = new File(file3, str2);
                String str3 = strArr[intValue];
                boolean z3 = file4.length() == j;
                StringBuilder sb = new StringBuilder("size ");
                if (z3) {
                    str = "ok";
                } else {
                    str = "failed, real:" + file4.length() + ", expect:" + j;
                }
                sb.append(str);
                sb.append(", [");
                sb.append(file4.getAbsolutePath());
                sb.append("]");
                Log.w("Verifier.lib", sb.toString());
                if (!z3 && objArr.length > 0) {
                    objArr[0] = 4;
                }
                if (z3 && !z) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (intValue != 2) {
                        aVar = intValue != 4 ? new com.uc.webview.base.a("SHA-1", "%040x") : new com.uc.webview.base.a("SHA-256", "%064x");
                    } else {
                        aVar = new com.uc.webview.base.a("MD5", "%032x");
                    }
                    aVar.d = file4;
                    String strA = aVar.a();
                    boolean z4 = !TextUtils.isEmpty(strA) && strA.equals(str3);
                    StringBuilder sb2 = new StringBuilder("content ");
                    sb2.append(z4 ? "ok" : m.c("failed, real:", strA, ", expect:", str3));
                    sb2.append(", cost:");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(", [");
                    sb2.append(file4.getAbsolutePath());
                    sb2.append("]");
                    Log.w("Verifier.lib", sb2.toString());
                    if (!z4 && objArr.length > 0) {
                        objArr[0] = 5;
                    }
                    z3 = z4;
                }
                if (!z3) {
                    return false;
                }
                z2 = true;
            } else {
                Log.d("Verifier.lib", "ingore " + str2 + ", target:" + name);
                length = length;
                i2 = i2;
            }
            i2++;
            file3 = file;
            length = length;
            c = 1;
            i = 2;
            c2 = 0;
        }
        if (z2) {
            return true;
        }
        Log.w("Verifier.lib", "no verification for " + name);
        if (objArr.length > 0) {
            objArr[0] = 6;
        }
        return false;
    }
}
