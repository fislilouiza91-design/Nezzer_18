package com.aliexpress.app.util;

import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.os.Build;
import android.text.format.Formatter;
import androidx.appcompat.app.h;
import androidx.appcompat.app.i;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.u;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PackageSizeUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(final Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893789334")) {
            iSurgeon.surgeon$dispatch("-1893789334", new Object[]{context});
        } else {
            if (context == null || !u.a(context)) {
                return;
            }
            new Thread() { // from class: com.aliexpress.app.util.PackageSizeUtil.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1916376991")) {
                        iSurgeon2.surgeon$dispatch("-1916376991", new Object[]{this});
                        return;
                    }
                    try {
                        int i = Build.VERSION.SDK_INT;
                        Context context2 = context;
                        if (i >= 26) {
                            StorageStatsManager storageStatsManagerA = f.a(context2.getSystemService("storagestats"));
                            ApplicationInfo applicationInfo = context2.getApplicationInfo();
                            long appBytes = i.a(storageStatsManagerA, h.c(applicationInfo), applicationInfo.uid).getAppBytes();
                            String fileSize = Formatter.formatFileSize(context2, appBytes);
                            try {
                                HashMap map = new HashMap();
                                map.put("codeSize", InitSecurityBridge.BLANK_STRING + appBytes);
                                ke.i.u("AE_getNewInstalledApkSize_success", map);
                            } catch (Throwable unused) {
                            }
                            com.aliexpress.module.launcher.monitor.util.a.d("PackageSizeUtil", "API >= 26, APK size: " + appBytes + ", formatSize: " + fileSize, new Object[0]);
                        } else {
                            PackageManager packageManager = context2.getPackageManager();
                            packageManager.getClass().getMethod("getPackageSizeInfo", String.class, IPackageStatsObserver.class).invoke(packageManager, context2.getPackageName(), new IPackageStatsObserver.Stub() { // from class: com.aliexpress.app.util.PackageSizeUtil.1.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1183155614")) {
                                        iSurgeon3.surgeon$dispatch("1183155614", new Object[]{this, packageStats, Boolean.valueOf(z)});
                                        return;
                                    }
                                    if (!z || packageStats == null) {
                                        try {
                                            HashMap map2 = new HashMap();
                                            map2.put("type", "API_less_26_not_success");
                                            ke.i.u("AE_getNewInstalledApkSize_failed", map2);
                                        } catch (Throwable unused2) {
                                        }
                                        com.aliexpress.module.launcher.monitor.util.a.d("PackageSizeUtil", "API < 26, not success, pStats: " + packageStats + ", succeeded: " + z, new Object[0]);
                                        return;
                                    }
                                    long j = packageStats.codeSize;
                                    long j2 = packageStats.externalCodeSize;
                                    String fileSize2 = Formatter.formatFileSize(context, j);
                                    String fileSize3 = Formatter.formatFileSize(context, j2);
                                    try {
                                        HashMap map3 = new HashMap();
                                        map3.put("codeSize", InitSecurityBridge.BLANK_STRING + j);
                                        map3.put("externalCodeSize", InitSecurityBridge.BLANK_STRING + j2);
                                        ke.i.u("AE_getNewInstalledApkSize_success", map3);
                                    } catch (Throwable unused3) {
                                    }
                                    StringBuilder sbA = androidx.concurrent.futures.a.a(j, "API < 26, codeSize: ", ", externalCodeSize: ");
                                    sbA.append(j2);
                                    com.aliexpress.module.launcher.monitor.util.a.d("PackageSizeUtil", sbA.toString(), new Object[0]);
                                    StringBuilder sb = new StringBuilder("API < 26, formatCodeSize: ");
                                    sb.append(fileSize2);
                                    com.aliexpress.module.launcher.monitor.util.a.d("PackageSizeUtil", a0.b(sb, ", formatExternalCodeSize: ", fileSize3), new Object[0]);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.aliexpress.module.launcher.monitor.util.a.c("PackageSizeUtil", "getApkSize occur error", new Object[]{th.toString()});
                        try {
                            HashMap map2 = new HashMap();
                            map2.put("type", "exception");
                            ke.i.u("AE_getNewInstalledApkSize_failed", map2);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }.start();
        }
    }
}
