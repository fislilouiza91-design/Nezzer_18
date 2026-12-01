package com.iap.ac.android.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.iap.ac.android.common.log.ACLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MiscUtils {
    private static final String TAG = "MiscUtils";

    private MiscUtils() {
    }

    public static void close(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e12) {
            ACLog.w(TAG, "Take it easy, just cannot close stream.", e12);
        }
    }

    @Nullable
    public static String getApkSignatureMd5(@NonNull Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                return md5(signatureArr[0].toByteArray());
            }
            return null;
        } catch (Exception e12) {
            ACLog.e(TAG, "getApkSignatureMd5 error!", e12);
            return null;
        }
    }

    @NonNull
    public static String getAssetContent(@NonNull Context context, @NonNull String str) throws Throwable {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append("\r\n");
                    } catch (IOException e12) {
                        e = e12;
                        bufferedReader = bufferedReader2;
                        ACLog.e(TAG, "getAssetContent Error!", e);
                        close(bufferedReader);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        close(bufferedReader);
                        throw th;
                    }
                }
                close(bufferedReader2);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
        }
        return sb2.toString();
    }

    @Nullable
    public static String getCurrentProcessName(@NonNull Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static int getVersionCode(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e12) {
            ACLog.e(TAG, "getVersionCode error! message: " + e12.getMessage());
            return 0;
        }
    }

    @Nullable
    public static String getVersionName(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            ACLog.e(TAG, "getVersionName error! message: " + e12.getMessage());
            return null;
        }
    }

    public static boolean isClassValid(@NonNull String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            ACLog.d(TAG, "Take it easy, class " + str + " not found!");
            return false;
        }
    }

    public static boolean isDebuggable(@NonNull Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            return (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true;
        } catch (PackageManager.NameNotFoundException e12) {
            ACLog.e(TAG, "isDebuggable error: " + e12.getMessage());
            return false;
        }
    }

    public static boolean isMainProcess(@NonNull Context context) {
        try {
            return context.getPackageName().equals(getCurrentProcessName(context));
        } catch (Throwable th2) {
            ACLog.e(TAG, "isMainProcess error: " + th2.toString());
            return false;
        }
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @NonNull
    public static String md5(@Nullable String str) {
        return TextUtils.isEmpty(str) ? "" : md5(str.getBytes());
    }

    @NonNull
    public static String md5(@Nullable byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
                StringBuilder sb2 = new StringBuilder();
                for (byte b12 : bArrDigest) {
                    String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
                    if (hexString.length() == 1) {
                        sb2.append('0');
                    }
                    sb2.append(hexString);
                }
                return sb2.toString();
            } catch (NoSuchAlgorithmException e12) {
                ACLog.e(TAG, "Calculate MD5 Error!", e12);
            }
        }
        return "";
    }
}
