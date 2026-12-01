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
    public static String f8355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f8356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f8357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Uri f8358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Uri f8359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Uri f8360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Uri f8361g;

    public static void a(BaseInitApplication baseInitApplication) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(f8355a)) {
            f8355a = baseInitApplication.getDir("DaemonDir", 0).getAbsolutePath();
        }
        try {
            packageInfo = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (TextUtils.isEmpty(f8356b)) {
            if (packageInfo == null) {
                throw new IllegalArgumentException("so find path is not set");
            }
            f8356b = packageInfo.applicationInfo.nativeLibraryDir;
        }
        if (TextUtils.isEmpty(f8357c)) {
            if (packageInfo == null) {
                throw new IllegalArgumentException("class find path is not set");
            }
            f8357c = packageInfo.applicationInfo.publicSourceDir;
        }
        Uri uriA = f8358d;
        if (uriA == null) {
            uriA = t.a(baseInitApplication, "DaemonProvider");
        }
        f8358d = uriA;
        Uri uriA2 = f8359e;
        if (uriA2 == null) {
            uriA2 = t.a(baseInitApplication, "SupportProvider");
        }
        f8359e = uriA2;
        Uri uriA3 = f8360f;
        if (uriA3 == null) {
            uriA3 = t.a(baseInitApplication, "ToolProvider");
        }
        f8360f = uriA3;
        Uri uriA4 = f8361g;
        if (uriA4 == null) {
            uriA4 = t.a(baseInitApplication, "WorkProvider");
        }
        f8361g = uriA4;
    }

    public static String b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.update(str.getBytes(), 0, str.length());
            return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
        } catch (NoSuchAlgorithmException e12) {
            e12.printStackTrace();
            return str;
        }
    }

    public void c(int i12, String str, String str2, Throwable th2) {
        if (i12 == 1) {
            AdapterForTLog.logv(str, str2);
            return;
        }
        if (i12 == 2) {
            AdapterForTLog.logd(str, str2);
            return;
        }
        if (i12 == 4) {
            AdapterForTLog.logi(str, str2);
            return;
        }
        if (i12 == 8) {
            AdapterForTLog.logw(str, str2, th2);
        } else {
            if (i12 != 16) {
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
