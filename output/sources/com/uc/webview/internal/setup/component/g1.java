package com.uc.webview.internal.setup.component;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49505c;

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    public g1(Object obj) {
        String str;
        String str2;
        Object objA = com.uc.webview.base.t.a(obj, "getPath", (Class[]) null, new Object[0]);
        String str3 = "";
        this.f49503a = objA instanceof String ? (String) objA : "";
        Object objA2 = com.uc.webview.base.t.a(obj, "getRawHeader", (Class[]) null, new Object[0]);
        String str4 = objA2 instanceof String ? (String) objA2 : "";
        if (str4 != null) {
            String[] strArrSplit = str4.split("\r\n");
            if (strArrSplit.length == 0) {
                str = "";
            } else {
                String strTrim = "";
                str = strTrim;
                for (String str5 : strArrSplit) {
                    if (str5.startsWith("x-pars-fname:")) {
                        strTrim = str5.substring(13).trim();
                    } else if (str5.startsWith("x-version:")) {
                        String strTrim2 = str5.substring(10).trim();
                        if (TextUtils.isEmpty(strTrim2)) {
                            str2 = "";
                        } else {
                            String[] strArrSplit2 = strTrim2.split("-");
                            if (strArrSplit2.length == 2) {
                                strTrim2 = strArrSplit2[0];
                                str2 = strArrSplit2[1];
                            } else {
                                str2 = "";
                            }
                        }
                        str = new String[]{strTrim2, str2}[1];
                    }
                }
                str3 = strTrim;
            }
        } else {
            str = "";
        }
        String[] strArr = {str3, str};
        this.f49504b = strArr[0];
        this.f49505c = strArr[1];
    }

    public final String toString() {
        return this.f49504b;
    }
}
