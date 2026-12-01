package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class d0 {
    public final String a(String str) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strA = new com.uc.webview.base.a("MD5", "%032x").a(a() + str + strValueOf + "AppChk#2014").a();
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return b() + "?uc_param_str=&chk=" + strA.substring(strA.length() - 8, strA.length()) + "&vno=" + strValueOf + "&uuid=" + str + "&app=" + a() + "&zip=gzip&enc=aes";
    }

    public String b() {
        return GlobalSettings.getStringValue(250);
    }

    public String a() {
        return "27120f2b4115";
    }
}
