package ws1;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.uc.crashsdk.JNIBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static boolean A = false;
    public static boolean B = false;
    public static boolean C = false;
    public static boolean D = false;
    public static boolean E = false;
    public static boolean F = false;
    public static String H = null;
    public static int I = 0;
    public static String J = null;
    public static boolean K = false;
    public static boolean L = false;
    public static boolean M = true;
    public static RandomAccessFile N = null;
    public static boolean O = false;
    public static String Q = null;
    public static boolean R = false;
    public static volatile Object[] S = null;
    public static String a = null;
    public static String b = null;
    public static String c = null;
    public static String d = null;
    public static String e = null;
    public static String f = null;
    public static String g = null;
    public static String h = null;
    public static String i = null;
    public static String j = null;
    public static String k = null;
    public static String l = null;
    public static String m = null;
    public static String n = null;
    public static String o = null;
    public static boolean p = false;
    public static boolean q = false;
    public static boolean r = false;
    public static boolean s = false;
    public static volatile boolean u = false;
    public static boolean v = true;
    public static boolean w = false;
    public static boolean x = false;
    public static boolean y = false;
    public static volatile boolean z = false;
    public static final Object t = new Object();
    public static final Object G = new Object();
    public static final Object P = new Object();
    public static final xs1.d T = new xs1.d(101);
    public static boolean U = false;
    public static long V = 0;
    public static final Object W = new Object();
    public static long X = 0;
    public static boolean Y = false;
    public static boolean Z = false;
    public static boolean a0 = false;
    public static long b0 = 0;
    public static final WeakHashMap<Activity, Integer> c0 = new WeakHashMap<>();
    public static String d0 = null;
    public static boolean e0 = false;
    public static boolean f0 = false;
    public static boolean g0 = false;
    public static boolean h0 = false;
    public static boolean i0 = false;
    public static final Object j0 = new Object();
    public static PendingIntent k0 = null;

    public static void A() {
        boolean z2;
        y(g.e());
        y = true;
        A = false;
        B = false;
        C = false;
        D = false;
        E = false;
        F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] fileArrListFiles = new File(g.e()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                int i2 = 0;
                while (true) {
                    if (i2 >= 7) {
                        z2 = false;
                        break;
                    } else {
                        if (name.endsWith(strArr[i2])) {
                            z2 = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (!z2) {
                    for (int i3 = 0; i3 < 4; i3++) {
                        if (name.equals(strArr2[i3])) {
                            z2 = true;
                            break;
                        }
                    }
                }
                if (z2) {
                    l7.a.d("delete file: " + file.getPath());
                    xs1.f.i(file);
                }
            }
        }
        p();
    }

    public static void B() {
        if (x) {
            return;
        }
        x = true;
        if (e() || e.u0()) {
            return;
        }
        y(g.e());
        if (s) {
            JNIBridge.set(26, x);
        }
        p();
    }

    public static boolean a() {
        return Z && !x;
    }

    public static boolean b() {
        if (!e0) {
            if (!xs1.f.l(a.a) && a.a.equals(e.h0())) {
                f0 = true;
                if (s) {
                    JNIBridge.set(2, true);
                }
            }
            e0 = true;
        }
        return f0;
    }

    public static int c() {
        i();
        boolean z2 = C;
        i();
        if (B) {
            return z2 ? 3 : 6;
        }
        i();
        if (A) {
            return z2 ? 2 : 5;
        }
        return z2 ? 4 : 1;
    }

    public static int d() {
        i();
        boolean z2 = D;
        i();
        boolean z3 = E;
        i();
        boolean z4 = F;
        i();
        if (B) {
            if (z2) {
                return 12;
            }
            if (z3) {
                return 14;
            }
            return z4 ? 16 : 98;
        }
        i();
        if (!A) {
            return 1;
        }
        if (z2) {
            return 11;
        }
        if (z3) {
            return 13;
        }
        return z4 ? 15 : 97;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:6:0x0007, B:24:0x0047, B:19:0x0034, B:18:0x0031, B:27:0x004e, B:9:0x000d, B:11:0x0019, B:13:0x0025, B:15:0x0029), top: B:35:0x0007, inners: #0 }] */
    public static boolean e() {
        int iMyUid;
        if (!i0) {
            synchronized (j0) {
                try {
                    if (!i0) {
                        boolean zBooleanValue = false;
                        try {
                            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", new Class[0]);
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                                if (objInvoke == null || !(objInvoke instanceof Boolean)) {
                                    iMyUid = Process.myUid() % NodeTaskType.EXTENT_BASE;
                                    if (iMyUid >= 99000 && iMyUid <= 99999) {
                                        zBooleanValue = true;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                                h0 = zBooleanValue;
                                i0 = true;
                            } else {
                                iMyUid = Process.myUid() % NodeTaskType.EXTENT_BASE;
                                if (iMyUid >= 99000) {
                                    zBooleanValue = true;
                                }
                                h0 = zBooleanValue;
                                i0 = true;
                            }
                        } catch (Throwable th) {
                            xs1.f.h(false, th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return h0;
    }

    public static void f() {
        if (e.g0 || e() || k0 != null || g.a.mCrashRestartInterval < 0) {
            return;
        }
        try {
            Context context = xs1.f.a;
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            k0 = PendingIntent.getActivity(context, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static void g() {
        if (k0 == null) {
            l7.a.e("Restart intent is null!");
            return;
        }
        try {
            l7.a.d("restarting ...");
            ((AlarmManager) xs1.f.a.getSystemService("alarm")).set(1, System.currentTimeMillis() + 200, k0);
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static void h() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        if (f == null) {
            f = w("exitextrainfo");
        }
        File file = new File(f);
        if (!file.exists()) {
            return;
        }
        try {
            fileReader = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i2 = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else if (line.startsWith("native_crash_lib_name:")) {
                            J = line.substring(line.indexOf(":") + 1).trim();
                            i2++;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            xs1.f.h(false, th);
                            return;
                        } finally {
                            xs1.f.f(fileReader);
                            xs1.f.f(bufferedReader);
                        }
                    }
                } while (i2 < 100);
                xs1.f.f(fileReader);
                xs1.f.f(bufferedReader);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public static void i() {
        if (z || y) {
            return;
        }
        synchronized (G) {
            try {
                if (z) {
                    return;
                }
                y(g.e());
                if (a == null) {
                    a = w("ss");
                }
                String strA = xs1.f.a(new File(a), 8, false);
                if (b == null) {
                    b = w("ctj");
                }
                File file = new File(b);
                if (c == null) {
                    c = w("ctn");
                }
                File file2 = new File(c);
                A = "f".equals(strA);
                B = "b".equals(strA);
                D = file.exists();
                E = file2.exists();
                h();
                boolean z2 = D || E;
                C = z2;
                if (!z2 && (A || B)) {
                    boolean z3 = z();
                    F = z3;
                    C = z3;
                }
                try {
                    if (Y || !s()) {
                        p();
                    }
                } catch (Throwable th) {
                    xs1.f.h(false, th);
                }
                z = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Object j(Class cls, Object obj, String str) {
        if (obj == null) {
            return null;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th) {
            xs1.f.h(false, th);
            return null;
        }
    }

    public static String k() {
        String str = H;
        if (str != null) {
            return str;
        }
        String strH0 = e.h0();
        if (xs1.f.l(strH0)) {
            H = "LLUN";
        } else {
            int i2 = 0;
            if (strH0.length() > 48) {
                int length = strH0.length() - 48;
                strH0 = strH0.substring(0, 48);
                i2 = length;
            }
            StringBuilder sb = new StringBuilder();
            byte[] bytes = strH0.getBytes();
            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                byte b2 = bytes[length2];
                if (b2 == 46) {
                    sb.append('0');
                } else if (b2 == 58) {
                    sb.append('1');
                } else if (b2 >= 97 && b2 <= 122) {
                    sb.append((char) (b2 - 32));
                } else if (b2 >= 65 && b2 <= 90) {
                    sb.append((char) b2);
                } else if (b2 < 48 || b2 > 57) {
                    sb.append('2');
                } else {
                    sb.append((char) b2);
                }
            }
            if (i2 > 0) {
                sb.append(String.valueOf(i2));
            }
            H = sb.toString();
        }
        return H;
    }

    public static String l(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        String strSubstring = str.substring(0, str.lastIndexOf(".st"));
        if (strSubstring.length() <= 0) {
            return null;
        }
        return strSubstring.concat(".stcb");
    }

    public static void m(int i2) {
        Object objInvoke;
        Object objJ;
        Activity activity;
        int i3;
        switch (i2) {
            case 100:
                Object objJ2 = j(Application.class, (Application) xs1.f.a, "mLoadedApk");
                if (objJ2 == null || (objInvoke = j(null, objJ2, "mActivityThread")) == null) {
                    try {
                        Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
                        if (declaredMethod != null) {
                            declaredMethod.setAccessible(true);
                            objInvoke = declaredMethod.invoke(null, new Object[0]);
                        } else {
                            objInvoke = null;
                        }
                    } catch (Throwable th) {
                        xs1.f.h(false, th);
                    }
                }
                if (objInvoke == null || (objJ = j(null, objInvoke, "mActivities")) == null) {
                    return;
                }
                try {
                    Iterator it = ((Map) objJ).entrySet().iterator();
                    boolean z2 = false;
                    boolean z3 = false;
                    while (it.hasNext()) {
                        Object value = ((Map.Entry) it.next()).getValue();
                        if (value != null && (activity = (Activity) j(null, value, "activity")) != null) {
                            boolean zBooleanValue = ((Boolean) j(null, value, "paused")).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) j(null, value, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = c0;
                            synchronized (weakHashMap) {
                                if (zBooleanValue || zBooleanValue2) {
                                    i3 = 2;
                                } else {
                                    i3 = 1;
                                    z3 = true;
                                }
                                weakHashMap.put(activity, Integer.valueOf(i3));
                                break;
                            }
                        }
                        z2 = true;
                    }
                    if (z2) {
                        u(z3);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    xs1.f.h(false, th2);
                    return;
                }
                break;
            case 101:
                try {
                    if (a == null) {
                        a = w("ss");
                    }
                    boolean zExists = new File(a).exists();
                    O = !zExists;
                    if (zExists && !R) {
                        return;
                    }
                    n(r());
                    R = false;
                    return;
                } catch (Throwable th3) {
                    xs1.f.h(false, th3);
                    return;
                }
            case 102:
                xs1.e.c(1, new xs1.d(103));
                return;
            case 103:
                try {
                    if (d == null) {
                        d = w("cta");
                    }
                    xs1.f.i(new File(d));
                    return;
                } catch (Throwable th4) {
                    xs1.f.h(false, th4);
                    return;
                }
            case 104:
                xs1.g.l(2, 2000L);
                xs1.g.d(1, 70000L);
                f.e(102, 1);
                if (b()) {
                    AtomicBoolean atomicBoolean = e.c;
                    xs1.e.f(1, new xs1.d(409), 7000L);
                    return;
                }
                return;
            case 105:
                if (!Y && s()) {
                    xs1.e.f(1, new xs1.d(105), 3000L);
                    return;
                } else {
                    i();
                    p();
                    return;
                }
            default:
                return;
        }
    }

    public static void n(Object[] objArr) {
        S = objArr;
        synchronized (P) {
            try {
                String str = (String) objArr[0];
                Long l2 = (Long) objArr[1];
                long jLongValue = l2.longValue();
                if (jLongValue < V) {
                    Locale locale = Locale.US;
                    l7.a.g("crashsdk", "Update state generation " + l2 + ", last is: " + V);
                    return;
                }
                V = jLongValue;
                if (a == null) {
                    a = w("ss");
                }
                String str2 = a;
                if (s) {
                    RandomAccessFile randomAccessFile = N;
                    if (randomAccessFile != null) {
                        xs1.f.f(randomAccessFile);
                        N = null;
                    }
                    boolean zNativeChangeState = JNIBridge.nativeChangeState(str2, str, O);
                    O = false;
                    if (!zNativeChangeState) {
                        l7.a.e("write state failed: " + str);
                    }
                } else {
                    RandomAccessFile randomAccessFile2 = N;
                    if (randomAccessFile2 == null || O) {
                        if (randomAccessFile2 != null) {
                            xs1.f.f(randomAccessFile2);
                            N = null;
                        }
                        try {
                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(str2, "rw");
                            N = randomAccessFile3;
                            randomAccessFile3.seek(0L);
                            O = false;
                        } catch (Exception e2) {
                            xs1.f.h(false, e2);
                        }
                    }
                    try {
                        N.write(str.getBytes());
                        N.seek(0L);
                    } catch (Exception e3) {
                        xs1.f.h(false, e3);
                    }
                }
                Q = str;
                S = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean o(Object obj, String str, xs1.d dVar) {
        FileChannel channel;
        boolean z2;
        boolean zA;
        synchronized (obj) {
            FileChannel fileChannel = null;
            fileLockLock = null;
            FileLock fileLockLock = null;
            FileChannel fileChannel2 = null;
            if (s) {
                int iNativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (iNativeOpenFile < 0) {
                    l7.a.c("Can not open file: " + str, (Exception) null);
                    return false;
                }
                try {
                    boolean zNativeLockFile = JNIBridge.nativeLockFile(iNativeOpenFile, true);
                    try {
                        zA = dVar.a();
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                        JNIBridge.nativeCloseFile(iNativeOpenFile);
                        return zA;
                    } catch (Throwable th) {
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    JNIBridge.nativeCloseFile(iNativeOpenFile);
                    throw th2;
                }
            }
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e2) {
                    xs1.f.h(false, e2);
                }
            }
            try {
                try {
                    channel = new RandomAccessFile(file, "rw").getChannel();
                } catch (Throwable th3) {
                    th = th3;
                    xs1.f.f(fileChannel2);
                    throw th;
                }
            } catch (Exception e3) {
                try {
                    xs1.f.h(false, e3);
                    channel = null;
                } catch (Exception e4) {
                    e = e4;
                    z2 = false;
                    xs1.f.h(false, e);
                    xs1.f.f(fileChannel);
                    zA = z2;
                    return zA;
                }
            }
            if (channel != null) {
                try {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e5) {
                        try {
                            xs1.f.h(false, e5);
                        } catch (Exception e6) {
                            e = e6;
                            fileChannel = channel;
                            z2 = false;
                            xs1.f.h(false, e);
                            xs1.f.f(fileChannel);
                            zA = z2;
                            return zA;
                        }
                    }
                } catch (Throwable th4) {
                    fileChannel2 = channel;
                    th = th4;
                    xs1.f.f(fileChannel2);
                    throw th;
                }
            }
            try {
                zA = dVar.a();
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e7) {
                        try {
                            xs1.f.h(false, e7);
                        } catch (Exception e8) {
                            fileChannel = channel;
                            z2 = zA;
                            e = e8;
                            xs1.f.h(false, e);
                            xs1.f.f(fileChannel);
                            zA = z2;
                        }
                    }
                }
                xs1.f.f(channel);
                return zA;
            } catch (Throwable th5) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e9) {
                        xs1.f.h(false, e9);
                    }
                }
                throw th5;
            }
        }
    }

    public static void p() {
        if (!U) {
            U = true;
            try {
                if (b == null) {
                    b = w("ctj");
                }
                new File(b).delete();
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
            try {
                if (c == null) {
                    c = w("ctn");
                }
                new File(c).delete();
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
            try {
                if (s) {
                    JNIBridge.cmd(16);
                } else {
                    if (d == null) {
                        d = w("cta");
                    }
                    new File(d).delete();
                }
            } catch (Throwable th3) {
                xs1.f.h(false, th3);
            }
            try {
                if (f == null) {
                    f = w("exitextrainfo");
                }
                new File(f).delete();
            } catch (Throwable th4) {
                xs1.f.h(false, th4);
            }
        }
        Object[] objArrR = r();
        if (!objArrR[0].equals(Q) && S == null) {
            n(objArrR);
        } else {
            R = true;
            q();
        }
    }

    public static void q() {
        xs1.d dVar = T;
        if (!xs1.e.h(dVar)) {
            xs1.e.c(1, dVar);
            return;
        }
        Object[] objArr = S;
        if (objArr == null || !r()[0].equals(objArr[0])) {
            xs1.e.e(dVar);
            xs1.e.c(1, dVar);
        }
    }

    public static Object[] r() {
        synchronized (W) {
            try {
                long j2 = X + 1;
                X = j2;
                if (x) {
                    return new Object[]{"e", Long.valueOf(j2)};
                }
                if (a()) {
                    return new Object[]{"f", Long.valueOf(X)};
                }
                return new Object[]{"b", Long.valueOf(X)};
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean s() {
        String strA = xs1.f.a(new File("/proc/self/cgroup"), 512, false);
        if (xs1.f.l(strA)) {
            return false;
        }
        return strA.contains("/bg_non_interactive") || strA.contains("/background");
    }

    public static void t(Context context) {
        long j2;
        boolean z2;
        l7.a.b("Restart APP");
        if (context == null) {
            return;
        }
        if (h == null) {
            h = w("rt");
        }
        File file = new File(h);
        try {
            j2 = Long.parseLong(xs1.f.a(file, 64, true));
        } catch (Throwable th) {
            xs1.f.h(false, th);
            j2 = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        int i2 = g.a.mCrashRestartInterval;
        if (i2 < 0 || (j2 > 0 && jCurrentTimeMillis - j2 <= i2)) {
            z2 = false;
        } else {
            y(g.e());
            xs1.f.j(file, String.valueOf(jCurrentTimeMillis));
            z2 = true;
        }
        StringBuilder sbA = androidx.concurrent.futures.a.a(j2, "lastTime: ", ", currentTime: ");
        sbA.append(jCurrentTimeMillis);
        sbA.append(", needRestart: ");
        sbA.append(z2);
        l7.a.b(sbA.toString());
        if (z2) {
            try {
                d.c(true);
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
            g();
        }
    }

    public static void u(boolean z2) {
        if (e.u0()) {
            return;
        }
        if (z2 && x) {
            if (g.a()) {
                l7.a.a(0, "crashsdk", "setForeground, reset sExited to false!!!", (Exception) null);
            }
            x = false;
            if (s) {
                JNIBridge.set(26, false);
            }
        }
        boolean z3 = e.g0 || e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = g.a.mHotLaunchMinIntervalMillis;
        if (Y && !Z && z2) {
            long j3 = b0;
            if (j3 != 0 && !z3 && jCurrentTimeMillis - j3 > j2) {
                xs1.e.f(1, new xs1.d(104), 1000L);
            }
        }
        b0 = jCurrentTimeMillis;
        Z = z2;
        if (z2) {
            Y = true;
        }
        if (s) {
            JNIBridge.nativeSetForeground(z2);
        }
        if (x || z3) {
            return;
        }
        i();
        p();
        if (z2) {
            a.m(false);
            if (!a0) {
                e.a();
                a0 = true;
            }
        }
        if (!O) {
            q();
        }
        e.V(z2);
    }

    public static String v() {
        if (e == null) {
            e = w("st");
        }
        return e;
    }

    public static String w(String str) {
        return g.e() + k() + "." + str;
    }

    public static File[] x(String str) {
        File[] fileArrListFiles = new File(g.e()).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getPath().endsWith(str)) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    public static boolean y(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        l7.a.c("Crash log directory was placed by a file!", (Exception) null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    public static boolean z() {
        if (!K) {
            if (s) {
                L = JNIBridge.cmd(15) == 1;
            } else {
                if (d == null) {
                    d = w("cta");
                }
                L = new File(d).exists();
            }
            K = true;
        }
        return L;
    }
}
