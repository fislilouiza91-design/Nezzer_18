package com.uc.crashsdk;

import android.os.Build;
import android.os.Looper;
import android.os.Process;
import androidx.appcompat.view.menu.c;
import com.aliexpress.module.launcher.biz.task.s;
import com.uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import ws1.a;
import ws1.b;
import ws1.d;
import ws1.e;
import ws1.f;
import ws1.g;
import ws1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class JNIBridge {
    private static int addCachedInfo(String str, String str2) {
        return a.p(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        return a.d(str, str2, z, z2, i, z3);
    }

    private static void addHeaderInfo(String str, String str2) {
        a.h(str, str2);
    }

    public static long cmd(int i) {
        return nativeCmd(i, 0L, null, null);
    }

    private static int createCachedInfo(String str, int i, int i2) {
        return a.a(i, i2, str);
    }

    private static boolean generateCustomLog(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return e.J(stringBuffer, str2, j, a.t(str3), a.t(str4), a.t(str5), str6);
    }

    public static String getCallbackInfo(String str, boolean z) {
        return a.g(str, z);
    }

    private static String getDatasForClientJavaLog(int i, String str) {
        boolean zEquals = "$all$".equals(str);
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                return zEquals ? a.x() : a.g(str, true);
            }
            if (i == 3) {
                return zEquals ? a.z() : a.q(str);
            }
            if (i == 4) {
                return e.Z(str) ? "1" : "0";
            }
            return null;
        }
        if (!zEquals) {
            return a.f(str);
        }
        String str2 = a.a;
        StringBuilder sb = new StringBuilder();
        synchronized (a.i) {
            try {
                for (String str3 : a.j) {
                    if (LogType.isForJava(((Integer) a.i.get(str3)[0]).intValue())) {
                        if (!z) {
                            sb.append("`");
                        }
                        sb.append(str3);
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    private static String getJavaStackTrace(Thread thread, int i) {
        if (i != 0 && i == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return e.o(thread.getStackTrace(), "getJavaStackTrace").toString();
        }
        return null;
    }

    public static native boolean nativeAddCachedInfo(String str, String str2);

    public static native int nativeAddCallbackInfo(String str, int i, long j, int i2);

    public static native int nativeAddDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3);

    public static native void nativeAddHeaderInfo(String str, String str2);

    public static native boolean nativeChangeState(String str, String str2, boolean z);

    public static native void nativeClientCloseConnection(long j);

    public static native long nativeClientCreateConnection(String str, String str2, String str3, int i);

    public static native int nativeClientWriteData(long j, String str);

    public static native void nativeCloseFile(int i);

    public static native long nativeCmd(int i, long j, String str, Object[] objArr);

    public static native void nativeCrash(int i, int i2);

    public static native int nativeCreateCachedInfo(String str, int i, int i2);

    public static native String nativeDumpThreads(String str, long j);

    public static native int nativeGenerateUnexpLog(long j, int i);

    public static native String nativeGet(int i, long j, String str);

    public static native String nativeGetCallbackInfo(String str, long j, int i, boolean z);

    public static native String nativeGetStackTrace(int i, int i2);

    public static native boolean nativeIsCrashing();

    public static native boolean nativeLockFile(int i, boolean z);

    public static native int nativeLog(int i, String str, String str2);

    public static native int nativeOpenFile(String str);

    public static native long nativeSet(int i, long j, String str, Object[] objArr);

    public static native void nativeSetForeground(boolean z);

    private static void onCrashLogGenerated(String str, String str2, String str3, boolean z) {
        boolean zEquals = e.h0().equals(str2);
        boolean zEquals2 = LogType.NATIVE_TYPE.equals(str3);
        if (!e.g0) {
            if (zEquals && zEquals2) {
                try {
                    f.j(true);
                } catch (Throwable th) {
                    xs1.f.h(false, th);
                }
            }
            str = e.m(str);
        }
        d.b(str, str2, str3);
        if (e.g0) {
            return;
        }
        if (z || (!zEquals && g.a.mSyncUploadLogs)) {
            e.E(false, false);
        } else if (zEquals) {
            e.Q(zEquals2);
        }
    }

    private static void onCrashRestarting() {
        d.c(false);
        b.g();
    }

    private static void onKillProcess(String str, int i, int i2) {
        String strA = c.a(i2, "onKillProcess. SIG: ");
        if (e.F()) {
            l7.a.f(strA);
        } else {
            l7.a.d(strA);
        }
        StringBuilder sbO = e.o(Thread.currentThread().getStackTrace(), "onKillProcess");
        Locale locale = Locale.US;
        if (b.a == null) {
            b.a = b.w("ss");
        }
        sbO.insert(0, "State in disk: '" + xs1.f.a(new File(b.a), 8, false) + "'\n");
        sbO.insert(0, "SIG: " + i2 + ", fg: " + b.a() + ", exiting: " + b.x + ", main process: " + b.b() + ", time: " + e.o0() + "\n");
        String strK = e.k(i);
        int iMyPid = Process.myPid();
        String strK2 = e.k(Process.myPid());
        int iMyTid = Process.myTid();
        String name = Thread.currentThread().getName();
        StringBuilder sbB = s.b(i, "Kill PID: ", " (", strK, ") by pid: ");
        sbB.append(iMyPid);
        sbB.append(" (");
        sbB.append(strK2);
        sbB.append(") tid: ");
        sbB.append(iMyTid);
        sbB.append(" (");
        sbB.append(name);
        sbB.append(")\n");
        sbO.insert(0, sbB.toString());
        String string = sbO.toString();
        if (e.F()) {
            l7.a.f(string);
        } else {
            l7.a.d(string);
        }
        if (b.e()) {
            return;
        }
        xs1.f.k(new File(str), string.getBytes());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String onNativeEvent(int i, long j, Object[] objArr) {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        switch (i) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                String str = e.i;
                if (str != null) {
                    return str;
                }
                String strI0 = e.i0(null);
                e.i = strI0;
                return strI0;
            case 3:
                if (objArr != null && objArr.length == 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        Object obj2 = objArr[1];
                        if (obj2 instanceof String) {
                            String str2 = (String) obj;
                            String str3 = (String) obj2;
                            AtomicBoolean atomicBoolean = e.c;
                            try {
                                inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(Build.VERSION.SDK_INT >= 26 ? new String[]{"ps", "-ef"} : new String[]{"ps"}).getInputStream());
                                try {
                                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                                    try {
                                        boolean zM = xs1.f.m(str2);
                                        boolean zM2 = xs1.f.m(str3);
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        while (true) {
                                            String line = bufferedReader2.readLine();
                                            if (line == null) {
                                                String string = byteArrayOutputStream.toString("UTF-8");
                                                xs1.f.f(bufferedReader2);
                                                xs1.f.f(inputStreamReader);
                                                return string;
                                            }
                                            if (!zM || !line.contains(str2)) {
                                                if ((zM2 && line.contains(str3)) || (line.indexOf(47) < 0 && line.indexOf(46) > 0)) {
                                                }
                                            }
                                            byteArrayOutputStream.write(line.getBytes("UTF-8"));
                                            byteArrayOutputStream.write("\n".getBytes("UTF-8"));
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        try {
                                            xs1.f.h(false, th);
                                            return "exception exists.";
                                        } finally {
                                            xs1.f.f(bufferedReader);
                                            xs1.f.f(inputStreamReader);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStreamReader = null;
                            }
                        }
                    }
                }
                return null;
            case 4:
                return e.e0();
            case 5:
                a.m(true);
                return null;
            case 6:
                String str4 = xs1.f.d;
                return str4 != null ? str4 : "";
            case 7:
                xs1.e.f(2, new xs1.d(102), 8000L);
                e.O = false;
                if (!b.a()) {
                    xs1.e.f(3, new xs1.d(416), 23000L);
                }
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                e.N = 0;
                xs1.e.f(3, new xs1.d(414), 1000L);
                return null;
            case 8:
                AtomicBoolean atomicBoolean2 = e.c;
                try {
                    h hVarC = h.c((int) j);
                    if (hVarC != null) {
                        return hVarC.toString();
                    }
                } catch (Throwable th4) {
                    xs1.f.h(false, th4);
                }
                return "";
            case 9:
                AtomicBoolean atomicBoolean3 = e.c;
                try {
                    h hVarC2 = h.c((int) j);
                    if (hVarC2 == null) {
                        return "0";
                    }
                    l7.a.d("last exit type is " + hVarC2.a());
                    return String.valueOf(hVarC2.a());
                } catch (Throwable th5) {
                    xs1.f.h(false, th5);
                    return "0";
                }
            case 10:
                AtomicBoolean atomicBoolean4 = e.c;
                try {
                    h hVarC3 = h.c((int) j);
                    if (hVarC3 != null) {
                        return hVarC3.d();
                    }
                } catch (Throwable th6) {
                    xs1.f.h(false, th6);
                }
                return "";
            default:
                return null;
        }
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z) {
        g.j();
        e.D(false);
        if (e.I(str, str2, z)) {
            return 0;
        }
        xs1.g.i(str, str2, false, z);
        return 1;
    }

    private static int registerCurrentThread(String str, int i) {
        return a.b(i, str);
    }

    private static int registerInfoCallback(String str, int i, long j, int i2) {
        return a.c(str, i, null, j, i2);
    }

    public static long set(int i, boolean z) {
        return nativeSet(i, z ? 1L : 0L, null, null);
    }

    public static long cmd(int i, String str) {
        return nativeCmd(i, 0L, str, null);
    }

    public static long set(int i, long j) {
        return nativeSet(i, j, null, null);
    }

    public static long set(int i, String str) {
        return nativeSet(i, 0L, str, null);
    }
}
