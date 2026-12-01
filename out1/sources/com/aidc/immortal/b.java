package com.aidc.immortal;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f6252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f6253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Uri f6254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Uri f6255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Uri f6256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Uri f6257g;

    public static void a(BaseInitApplication baseInitApplication) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(f6251a)) {
            f6251a = baseInitApplication.getDir("DaemonDir", 0).getAbsolutePath();
        }
        try {
            packageInfo = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (TextUtils.isEmpty(f6252b)) {
            if (packageInfo == null) {
                throw new IllegalArgumentException("so find path is not set");
            }
            f6252b = packageInfo.applicationInfo.nativeLibraryDir;
        }
        if (TextUtils.isEmpty(f6253c)) {
            if (packageInfo == null) {
                throw new IllegalArgumentException("class find path is not set");
            }
            f6253c = packageInfo.applicationInfo.publicSourceDir;
        }
        Uri uriA = f6254d;
        if (uriA == null) {
            uriA = t.a(baseInitApplication, "DaemonProvider");
        }
        f6254d = uriA;
        Uri uriA2 = f6255e;
        if (uriA2 == null) {
            uriA2 = t.a(baseInitApplication, "SupportProvider");
        }
        f6255e = uriA2;
        Uri uriA3 = f6256f;
        if (uriA3 == null) {
            uriA3 = t.a(baseInitApplication, "ToolProvider");
        }
        f6256f = uriA3;
        Uri uriA4 = f6257g;
        if (uriA4 == null) {
            uriA4 = t.a(baseInitApplication, "WorkProvider");
        }
        f6257g = uriA4;
    }

    public static String b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.update(str.getBytes(), 0, str.length());
            return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    public void c(int i10, String str, String str2, Throwable th2) {
        if (i10 == 1) {
            AdapterForTLog.logv(str, str2);
            return;
        }
        if (i10 == 2) {
            AdapterForTLog.logd(str, str2);
            return;
        }
        if (i10 == 4) {
            AdapterForTLog.logi(str, str2);
            return;
        }
        if (i10 == 8) {
            AdapterForTLog.logw(str, str2, th2);
        } else {
            if (i10 != 16) {
                return;
            }
            if (th2 == null) {
                AdapterForTLog.loge(str, str2);
            } else {
                AdapterForTLog.loge(str, str2, th2);
            }
        }
    }
}
