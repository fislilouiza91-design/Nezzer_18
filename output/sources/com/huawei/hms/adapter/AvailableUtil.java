package com.huawei.hms.adapter;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AvailableUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f46763a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f46764b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f46765c = false;

    public static boolean isInstallerLibExist(Context context) {
        Bundle bundle;
        Object obj;
        boolean z12;
        if (f46764b) {
            HMSLog.i("AvailableUtil", "installerInit exist: " + f46765c);
            return f46765c;
        }
        synchronized (f46763a) {
            if (!f46764b) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    HMSLog.e("AvailableUtil", "In isAvailableLibExist, Failed to get 'PackageManager' instance.");
                    try {
                        Class.forName("com.huawei.hms.update.manager.UpdateManager");
                        z12 = true;
                    } catch (ClassNotFoundException unused) {
                        HMSLog.e("AvailableUtil", "In isInstallerLibExist, Failed to find class UpdateManager.");
                        z12 = false;
                    }
                } else {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("availableHMSCoreInstaller")) == null || !String.valueOf(obj).equalsIgnoreCase("yes")) {
                            z12 = false;
                        } else {
                            HMSLog.i("AvailableUtil", "available exist: true");
                            z12 = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        HMSLog.e("AvailableUtil", "In isInstallerLibExist, Failed to read meta data for the availableHMSCoreInstaller.");
                    } catch (RuntimeException e12) {
                        HMSLog.e("AvailableUtil", "In isInstallerLibExist, Failed to read meta data for the availableHMSCoreInstaller.", e12);
                    }
                }
                f46765c = z12;
                f46764b = true;
            }
        }
        HMSLog.i("AvailableUtil", "available exist: " + f46765c);
        return f46765c;
    }
}
