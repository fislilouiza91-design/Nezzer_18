package com.huawei.hms.aaid.encrypt;

import am1.d;
import android.content.Context;
import android.text.TextUtils;
import aq0.e;
import com.huawei.hms.opendevice.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PushEncrypter {
    public static String decrypter(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strB = o.b(context);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strB)) {
            return "";
        }
        byte[] bArrD = d.d(strB);
        return bArrD.length < 16 ? "" : e.a(str, bArrD);
    }

    public static String encrypter(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strB = o.b(context);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strB)) {
            return "";
        }
        byte[] bArrD = d.d(strB);
        return bArrD.length < 16 ? "" : e.c(str, bArrD);
    }

    public static String encrypterOld(Context context, String str) {
        return TextUtils.isEmpty(str) ? "" : e.c(str, o.a(context));
    }
}
