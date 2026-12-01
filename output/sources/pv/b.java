package pv;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.os.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f66003a;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171007612")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("171007612", new Object[0])).booleanValue();
        }
        String str = Build.VERSION.RELEASE;
        return !TextUtils.isEmpty(str) && str.startsWith("10");
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean b(@NonNull Application application) throws Throwable {
        FileInputStream fileInputStream;
        int i12;
        String strTrim;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59773500")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("59773500", new Object[]{application})).booleanValue();
        }
        String packageName = application.getPackageName();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2044934892")) {
            str = (String) iSurgeon2.surgeon$dispatch("-2044934892", new Object[]{application});
        } else {
            String str2 = f66003a;
            if (str2 == null || str2.isEmpty()) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                FileInputStream fileInputStream2 = null;
                str = null;
                str = null;
                String str3 = null;
                if (InstrumentAPI.support(iSurgeon3, "1639287252")) {
                    strTrim = (String) iSurgeon3.surgeon$dispatch("1639287252", new Object[0]);
                } else {
                    byte[] bArr = new byte[1024];
                    try {
                        fileInputStream = new FileInputStream(l.c(Process.myPid(), "/proc/", "/cmdline"));
                        try {
                            try {
                                i12 = fileInputStream.read(bArr);
                                try {
                                    fileInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            } catch (Exception e13) {
                                e = e13;
                                e.printStackTrace();
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                i12 = 0;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        throw th;
                    }
                    strTrim = i12 > 0 ? new String(bArr, 0, i12).trim() : null;
                }
                if (strTrim == null || strTrim.isEmpty()) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon4, "1205274614")) {
                        int iMyPid = Process.myPid();
                        ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                                    str3 = runningAppProcessInfo.processName;
                                    break;
                                }
                            }
                        }
                    } else {
                        str3 = (String) iSurgeon4.surgeon$dispatch("1205274614", new Object[]{application});
                    }
                    str = str3;
                } else {
                    str = strTrim;
                }
                f66003a = str;
            } else {
                str = f66003a;
            }
        }
        return packageName != null && packageName.equalsIgnoreCase(str);
    }
}
