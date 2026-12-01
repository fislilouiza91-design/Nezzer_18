package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;

    public f1(Object obj) {
        this.a = obj;
        if (obj == null) {
            this.d = "";
            this.c = "";
            this.b = "";
        } else {
            this.b = (String) com.uc.webview.base.t.a(obj, "getName");
            this.c = (String) com.uc.webview.base.t.a(obj, "getPath");
            this.d = (String) com.uc.webview.base.t.a(obj, "getBundleUrl");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[PHI: r3
      0x0046: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v3 java.lang.String) binds: [B:14:0x0031, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    public final String toString() {
        String str;
        String strSubstring;
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(this.d)) {
            str = this.b;
        } else {
            str = this.d;
            try {
                strSubstring = new URL(str).getPath();
                if (strSubstring != null && (iLastIndexOf = strSubstring.lastIndexOf(47)) >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
            } catch (Throwable unused) {
                strSubstring = null;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                str = strSubstring;
            } else {
                int iLastIndexOf2 = strSubstring.lastIndexOf(47);
                if (iLastIndexOf2 > 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf2 + 1);
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    str = strSubstring;
                }
            }
        }
        sb.append(str);
        if (!TextUtils.isEmpty(this.c)) {
            sb.append((char) 8595);
        }
        return sb.toString();
    }
}
