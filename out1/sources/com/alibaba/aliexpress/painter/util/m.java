package com.alibaba.aliexpress.painter.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f7998a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Boolean f8000c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f7999b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f8001d = new Object();

    public static boolean a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822331236")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("822331236", new Object[]{context})).booleanValue();
        }
        if (f8000c != null) {
            return f8000c.booleanValue();
        }
        synchronized (f8001d) {
            try {
                if (f8000c != null) {
                    return f8000c.booleanValue();
                }
                String strC = c(context);
                if (strC == null) {
                    return false;
                }
                f8000c = Boolean.valueOf(strC.equals(context.getApplicationInfo().processName));
                return f8000c.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753599021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("753599021", new Object[0])).booleanValue();
        }
        Looper mainLooper = Looper.getMainLooper();
        return mainLooper != null && mainLooper.getThread() == Thread.currentThread();
    }

    public static String c(Context context) {
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756755742")) {
            return (String) iSurgeon.surgeon$dispatch("1756755742", new Object[]{context});
        }
        if (f7998a != null) {
            return f7998a;
        }
        synchronized (f7999b) {
            try {
                if (f7998a != null) {
                    strD = f7998a;
                } else {
                    strD = d(context);
                    f7998a = strD;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strD;
    }

    public static String d(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296361065")) {
            return (String) iSurgeon.surgeon$dispatch("-296361065", new Object[]{context});
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
