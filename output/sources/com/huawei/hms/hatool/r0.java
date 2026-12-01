package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class r0 {
    public static boolean a(Context context) {
        return System.currentTimeMillis() - h0.a(context, "Privacy_MY", "flashKeyTime", -1L) > 43200000;
    }

    public static boolean a(Context context, String str) {
        if (context == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                return false;
            }
            z.f("hmsSdk", "not have read phone permission!");
            return true;
        }
        if (context.checkSelfPermission(str) == 0) {
            return false;
        }
        z.f("hmsSdk", "not have read phone permission!");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    public static boolean a(Context context, String str, int i12) {
        long length = new File(context.getFilesDir(), android.taobao.windvane.embed.a.c("../shared_prefs/", h0.c(context, str) + ".xml")).length();
        if (length <= i12) {
            return false;
        }
        z.c("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i12)));
        return true;
    }

    public static boolean a(String str, long j12, long j13) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return j12 - Long.parseLong(str) > j13;
        } catch (NumberFormatException unused) {
            z.f("hmsSdk", "isTimeExpired(): Data type conversion error : number format !");
            return true;
        }
    }
}
