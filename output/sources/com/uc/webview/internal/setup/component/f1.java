package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f49488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49491d;

    public f1(Object obj) {
        this.f49488a = obj;
        if (obj == null) {
            this.f49491d = "";
            this.f49490c = "";
            this.f49489b = "";
        } else {
            this.f49489b = (String) com.uc.webview.base.t.a(obj, "getName");
            this.f49490c = (String) com.uc.webview.base.t.a(obj, "getPath");
            this.f49491d = (String) com.uc.webview.base.t.a(obj, "getBundleUrl");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[PHI: r3
      0x0046: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v3 java.lang.String) binds: [B:14:0x0031, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    public final String toString() {
        String str;
        String strSubstring;
        int iLastIndexOf;
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(this.f49491d)) {
            str = this.f49489b;
        } else {
            str = this.f49491d;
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
        sb2.append(str);
        if (!TextUtils.isEmpty(this.f49490c)) {
            sb2.append((char) 8595);
        }
        return sb2.toString();
    }
}
