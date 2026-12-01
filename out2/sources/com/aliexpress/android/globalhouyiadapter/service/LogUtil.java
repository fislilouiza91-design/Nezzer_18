package com.aliexpress.android.globalhouyiadapter.service;

import aj1.j;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.appcompat.view.menu.c;
import androidx.appcompat.widget.k;
import androidx.fragment.app.g0;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LogUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "GlobalHouyiSdk";
    private static String processName;

    public static void d(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197477050")) {
            iSurgeon.surgeon$dispatch("1197477050", new Object[]{str, str2, objArr});
        } else {
            l.a(getTag(str), getMsgWithThreadInfo(str2), objArr);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477826939")) {
            iSurgeon.surgeon$dispatch("1477826939", new Object[]{str, str2, objArr});
        } else {
            l.c(getTag(str), getMsgWithThreadInfo(str2), objArr);
        }
    }

    private static void ensureProcessName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206509675")) {
            iSurgeon.surgeon$dispatch("1206509675", new Object[0]);
            return;
        }
        if (processName != null) {
            return;
        }
        try {
            processName = u.c(a.a);
        } catch (Throwable th) {
            HashMap mapB = k.b("popTrackTag", "true");
            c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("LogUtil_ensureProcessName", mapB);
        }
    }

    private static String getMsg(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629113359")) {
            return (String) iSurgeon.surgeon$dispatch("-629113359", new Object[]{str, objArr});
        }
        if (objArr == null || objArr.length == 0) {
            return str;
        }
        try {
            return getMsgImpl(str, objArr);
        } catch (Throwable unused) {
            return str;
        }
    }

    private static String getMsgImpl(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578596815")) {
            return (String) iSurgeon.surgeon$dispatch("-1578596815", new Object[]{str, objArr});
        }
        StringBuilder sb = new StringBuilder();
        if (str == null || str.isEmpty() || !str.contains("%")) {
            sb.append(str);
            for (Object obj : objArr) {
                sb.append(" ");
                sb.append(obj);
            }
        } else {
            try {
                str = String.format(str, objArr);
            } catch (Throwable unused) {
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private static String getMsgWithThreadInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915219868")) {
            return (String) iSurgeon.surgeon$dispatch("915219868", new Object[]{str});
        }
        ensureProcessName();
        return "[" + processName + "," + Thread.currentThread().getName() + "] " + str;
    }

    private static String getTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490148649") ? (String) iSurgeon.surgeon$dispatch("-490148649", new Object[]{str}) : android.taobao.windvane.embed.a.c("GlobalHouyiSdk.", str);
    }

    public static void i(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695740801")) {
            iSurgeon.surgeon$dispatch("-1695740801", new Object[]{str, str2, objArr});
        } else {
            l.e(getTag(str), getMsgWithThreadInfo(str2), objArr);
        }
    }

    public static boolean isForeground(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561307254")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("561307254", new Object[]{context})).booleanValue();
        }
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(context.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        } catch (Throwable th) {
            HashMap mapB = k.b("popTrackTag", "true");
            c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("LogUtil_isForeground", mapB);
            l.d(getTag("LogUtil"), th, new Object[0]);
        }
        return false;
    }

    public static boolean isMainProcess(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400900925")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("400900925", new Object[]{Boolean.valueOf(z)})).booleanValue();
        }
        BaseInitApplication baseInitApplication = a.a;
        if (g0.b(baseInitApplication)) {
            return isMainProcess(baseInitApplication, z);
        }
        return false;
    }

    public static void json(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353591047")) {
            iSurgeon.surgeon$dispatch("-1353591047", new Object[]{str, str2, str3});
        } else {
            l.f(getTag(str), str2, str3);
        }
    }

    public static void sysOut(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655383163")) {
            iSurgeon.surgeon$dispatch("655383163", new Object[]{str, str2, objArr});
            return;
        }
        System.out.println(getTag(str) + ": " + getMsg(getMsgWithThreadInfo(str2), objArr));
    }

    public static void v(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948807756")) {
            iSurgeon.surgeon$dispatch("1948807756", new Object[]{str, str2, objArr});
        } else {
            l.h(getTag(str), getMsgWithThreadInfo(str2), objArr);
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065809651")) {
            iSurgeon.surgeon$dispatch("-2065809651", new Object[]{str, str2, objArr});
        } else {
            l.j(getTag(str), getMsgWithThreadInfo(str2), objArr);
        }
    }

    public static void xml(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589747836")) {
            iSurgeon.surgeon$dispatch("-589747836", new Object[]{str, str2});
        } else {
            l.k(getTag(str), str2);
        }
    }

    public static void e(String str, String str2, Throwable th, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696403218")) {
            iSurgeon.surgeon$dispatch("696403218", new Object[]{str, str2, th, objArr});
        } else {
            l.b(getTag(str), getMsgWithThreadInfo(str2), th, objArr);
        }
    }

    public static void v(String str, String str2, Throwable th, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424933151")) {
            iSurgeon.surgeon$dispatch("-424933151", new Object[]{str, str2, th, objArr});
        } else {
            l.g(getTag(str), getMsgWithThreadInfo(str2), th, objArr);
        }
    }

    public static void w(String str, String str2, Throwable th, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996184384")) {
            iSurgeon.surgeon$dispatch("-996184384", new Object[]{str, str2, th, objArr});
        } else {
            l.i(getTag(str), getMsgWithThreadInfo(str2), th, objArr);
        }
    }

    public static void e(String str, Throwable th, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493098424")) {
            iSurgeon.surgeon$dispatch("-1493098424", new Object[]{str, th, objArr});
        } else {
            l.d(getTag(str), th, objArr);
        }
    }

    public static boolean isMainProcess(Application application, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164430572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1164430572", new Object[]{application, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            String strC = u.c(application);
            String str = application.getApplicationInfo().processName;
            String str2 = "isMainProcess, processName: " + strC + ", appInfoProcessName: " + str;
            l.e(getTag("LogUtil"), str2, new Object[0]);
            if (z) {
                Throwable th = new Throwable("invoke-trace");
                l.a(getTag("LogUtil"), str2 + "\nstack:" + Log.getStackTraceString(th), new Object[0]);
            }
            return strC != null && strC.equals(str);
        } catch (Throwable th2) {
            HashMap mapB = k.b("popTrackTag", "true");
            c.c(th2, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("LogUtil_isMainProcess", mapB);
            return false;
        }
    }
}
