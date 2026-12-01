package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.huawei.hms.base.log.a;
import com.huawei.hms.base.log.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HMSLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f47669a = new a();

    public static String a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 16384);
                return "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            }
        }
        return "HMS-[unknown-version]";
    }

    public static void d(String str, String str2) {
        f47669a.a(3, str, str2);
    }

    public static void e(String str, String str2) {
        f47669a.a(6, str, str2);
    }

    public static void i(String str, String str2) {
        f47669a.a(4, str, str2);
    }

    public static void init(Context context, int i12, String str) {
        a aVar = f47669a;
        aVar.a(context, i12, str);
        aVar.a(str, "============================================================================\n====== " + a(context) + "\n============================================================================");
    }

    public static boolean isErrorEnable() {
        return f47669a.a(6);
    }

    public static boolean isInfoEnable() {
        return f47669a.a(4);
    }

    public static boolean isWarnEnable() {
        return f47669a.a(5);
    }

    public static void setExtLogger(HMSExtLogger hMSExtLogger, boolean z12) throws IllegalArgumentException {
        if (hMSExtLogger == null) {
            throw new IllegalArgumentException("extLogger is not able to be null");
        }
        d dVar = new d(hMSExtLogger);
        if (z12) {
            f47669a.a(dVar);
        } else {
            f47669a.a().a(dVar);
        }
    }

    public static void w(String str, String str2) {
        f47669a.a(5, str, str2);
    }

    public static void e(String str, String str2, Throwable th2) {
        f47669a.b(6, str, str2, th2);
    }

    public static void e(String str, long j12, String str2) {
        f47669a.a(6, str, "[" + j12 + "] " + str2);
    }

    public static void e(String str, long j12, String str2, Throwable th2) {
        f47669a.b(6, str, "[" + j12 + "] " + str2, th2);
    }
}
