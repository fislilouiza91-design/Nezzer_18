package ws1;

import android.content.pm.PackageInfo;
import android.util.Log;
import android.util.SparseArray;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.ICrashClient;
import com.uc.crashsdk.export.LogType;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static String a = "";
    public static String b = "";
    public static final HashMap c = new HashMap();
    public static final ArrayList d = new ArrayList();
    public static String e = "";
    public static String f = null;
    public static int g = -1;
    public static long h = 0;
    public static final HashMap<String, Object[]> i = new HashMap<>();
    public static final ArrayList j = new ArrayList();
    public static int k = 0;
    public static int l = 0;
    public static int m = 0;
    public static int n = 0;
    public static final HashMap<String, Object[]> o = new HashMap<>();
    public static final ArrayList p = new ArrayList();
    public static int q = 0;
    public static int r = 0;
    public static int s = 0;
    public static int t = 0;
    public static int u = 0;
    public static int v = 0;
    public static final SparseArray<Object[]> w = new SparseArray<>();
    public static final ArrayList x = new ArrayList();
    public static final HashMap<String, Object[]> y = new HashMap<>();
    public static final ArrayList z = new ArrayList();
    public static int A = 0;
    public static int B = 0;
    public static int C = 0;
    public static boolean D = false;
    public static final xs1.d E = new xs1.d(201);
    public static boolean F = false;
    public static boolean G = false;
    public static boolean H = false;

    public static void A() {
        C();
        if (!G) {
            G = true;
            xs1.e.c(0, new xs1.d(SpdySession.CUSTOM_FRAME_QUIC_DGRAM_UNRELIABLE_CHANNEL_TYPE));
        } else if (b.s) {
            JNIBridge.set(128, e);
        }
    }

    public static boolean B() {
        try {
            PackageInfo packageInfo = xs1.f.a.getPackageManager().getPackageInfo(a, 0);
            f = packageInfo.versionName;
            h = packageInfo.lastUpdateTime;
            g = packageInfo.versionCode;
            return true;
        } catch (Throwable th) {
            xs1.f.h(true, th);
            return false;
        }
    }

    public static void C() {
        if (!H && e.F()) {
            if (b.s || !b.v) {
                Locale locale = Locale.US;
                String str = g.b() + "/" + g.c() + "/" + g.d();
                l7.a.f("UUID: " + e.B);
                l7.a.f("Version: ".concat(str));
                l7.a.f("Process Name: " + e.h0());
                H = true;
            }
        }
    }

    public static int a(int i2, int i3, String str) {
        int iRemoveType;
        int iIntValue;
        if (str == null || i2 <= 0) {
            return 0;
        }
        if (i2 > 1500) {
            l7.a.c("createCachedInfo: capacity is too large!", (Exception) null);
            return 0;
        }
        HashMap<String, Object[]> map = y;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[1]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i3);
                } else {
                    iRemoveType = i3;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i4 = A;
                    if (i4 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        A = i4 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i5 = B;
                    if (i5 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        B = i5 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i6 = C;
                    if (i6 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        C = i6 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    z.add(str);
                }
                if (b.s && (i3 & 1048577) != 0) {
                    int iNativeCreateCachedInfo = JNIBridge.nativeCreateCachedInfo(str, i2, iRemoveType);
                    if (!LogType.isForNative(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForANR(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(i2), Integer.valueOf(iRemoveType), new ArrayList()});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static int b(int i2, String str) {
        ?? r0;
        if (xs1.f.l(str)) {
            str = Thread.currentThread().getName();
        }
        if (!LogType.isForNative(i2) && !LogType.isForANR(i2)) {
            r0 = 0;
        } else if (b.s) {
            synchronized (w) {
                JNIBridge.nativeCmd(4, i2, str, null);
            }
            boolean zIsForNative = LogType.isForNative(i2);
            r0 = zIsForNative;
            if (LogType.isForANR(i2)) {
                r0 = (zIsForNative ? 1 : 0) | 1048576;
            }
        } else {
            l7.a.c("crashsdk so has not loaded!", (Exception) null);
            r0 = 0;
        }
        if (!LogType.isForJava(i2)) {
            return r0;
        }
        i(str, Thread.currentThread());
        return r0 | 16;
    }

    public static int c(String str, int i2, Callable<String> callable, long j2, int i3) {
        int iRemoveType;
        int iIntValue;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i4;
        boolean z6;
        if (str == null) {
            return 0;
        }
        HashMap<String, Object[]> map = o;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i2);
                    if (iIntValue == iRemoveType) {
                        return iIntValue;
                    }
                } else {
                    iRemoveType = i2;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i5 = q;
                    if (i5 < 8) {
                        if (j2 != 0) {
                            int i6 = u;
                            if (i6 < 6) {
                                u = i6 + 1;
                                q = i5 + 1;
                            }
                        } else if (i5 - u < 6) {
                            q = i5 + 1;
                        }
                    }
                    iRemoveType = LogType.removeType(iRemoveType, 16);
                }
                if (!LogType.isForNative(iRemoveType) || LogType.isForNative(iIntValue)) {
                    z2 = false;
                    z3 = false;
                } else {
                    int i7 = r;
                    if (i7 < 6) {
                        if (j2 != 0) {
                            int i8 = v;
                            if (i8 < 4) {
                                v = i8 + 1;
                                r = i7 + 1;
                                z6 = false;
                                z2 = true;
                                z3 = true;
                            }
                        } else {
                            if (i7 - v < 4) {
                                r = i7 + 1;
                                z6 = false;
                                z2 = true;
                            }
                            z3 = false;
                        }
                        z6 = true;
                        z2 = false;
                        z3 = false;
                    } else {
                        z6 = true;
                        z2 = false;
                        z3 = false;
                    }
                    if (z6) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                }
                if (!LogType.isForANR(iRemoveType) || LogType.isForANR(iIntValue)) {
                    z4 = false;
                } else {
                    int i9 = t;
                    if (i9 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        z4 = false;
                    } else {
                        t = i9 + 1;
                        z4 = true;
                    }
                }
                if (!LogType.isForUnexp(iRemoveType) || LogType.isForUnexp(iIntValue)) {
                    z5 = false;
                } else {
                    int i10 = s;
                    if (i10 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        z5 = false;
                    } else {
                        s = i10 + 1;
                        z5 = true;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    p.add(str);
                }
                if (!b.s || (1048833 & i2) == 0) {
                    i4 = i3;
                } else {
                    i4 = i3;
                    int iNativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i2, j2, i4);
                    if (!LogType.isForNative(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                        if (z2) {
                            r--;
                        }
                        if (z3) {
                            v--;
                        }
                    }
                    if (!LogType.isForANR(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        if (z4) {
                            t--;
                        }
                    }
                    if (!LogType.isForUnexp(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        if (z5) {
                            s--;
                        }
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), callable, Long.valueOf(j2), Integer.valueOf(i4)});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int d(String str, String str2, boolean z2, boolean z3, int i2, boolean z4) {
        int iRemoveType;
        int iIntValue;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            l7.a.c("addDumpFile: description is too long!", (Exception) null);
            return 0;
        }
        HashMap<String, Object[]> map = i;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i2);
                } else {
                    iRemoveType = i2;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i3 = k;
                    if (i3 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        k = i3 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i4 = l;
                    if (i4 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        l = i4 + 1;
                    }
                }
                if (LogType.isForUnexp(iRemoveType) && !LogType.isForUnexp(iIntValue)) {
                    int i5 = m;
                    if (i5 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    } else {
                        m = i5 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i6 = n;
                    if (i6 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        n = i6 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    j.add(str);
                }
                if (b.s && (1048833 & i2) != 0) {
                    int iNativeAddDumpFile = JNIBridge.nativeAddDumpFile(str, str2, z2, z3, i2, z4);
                    if (!LogType.isForNative(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForUnexp(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    }
                    if (!LogType.isForANR(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), str2, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4)});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String e() {
        String str = f;
        if (str != null) {
            return str;
        }
        return B() ? f : "";
    }

    public static String f(String str) {
        HashMap<String, Object[]> map = i;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr == null) {
                    return null;
                }
                String str2 = (String) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
                Locale locale = Locale.US;
                return str2 + "`" + (zBooleanValue ? 1 : 0) + (zBooleanValue2 ? 1 : 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String g(String str, boolean z2) {
        String strNativeGetCallbackInfo;
        HashMap<String, Object[]> map = o;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                long jLongValue = ((Long) objArr[2]).longValue();
                strNativeGetCallbackInfo = jLongValue != 0 ? JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), z2) : r(str, z2).toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return strNativeGetCallbackInfo;
    }

    public static void h(String str, String str2) {
        HashMap map = c;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    d.add(str);
                }
                map.put(str, str2);
                if (b.s) {
                    JNIBridge.nativeAddHeaderInfo(str, str2);
                }
                AtomicBoolean atomicBoolean = e.c;
                if (b.r && D) {
                    xs1.d dVar = e.a0;
                    if (!xs1.e.h(dVar)) {
                        xs1.e.f(0, dVar, 1000L);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(String str, Thread thread) {
        if (thread == null) {
            return;
        }
        SparseArray<Object[]> sparseArray = w;
        synchronized (sparseArray) {
            try {
                int id = (int) thread.getId();
                if (sparseArray.get(id) == null) {
                    x.add(Integer.valueOf(id));
                }
                sparseArray.put(id, new Object[]{new WeakReference(thread), str});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j(e.a aVar) {
        synchronized (c) {
            try {
                for (String str : d) {
                    try {
                        StringBuilder sb = new StringBuilder(11);
                        sb.append(str);
                        sb.append(": ");
                        String str2 = (String) c.get(str);
                        if (str2 != null) {
                            sb.append(str2);
                        }
                        sb.append("\n");
                        aVar.write(sb.toString().getBytes("UTF-8"));
                    } catch (Throwable th) {
                        e.v(th, aVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:12:0x0021, B:14:0x002b, B:22:0x0044, B:24:0x004f, B:28:0x006f, B:30:0x008e, B:32:0x0096, B:40:0x00ad, B:42:0x00b8, B:34:0x009c, B:35:0x00a0, B:36:0x00a2, B:19:0x003d), top: B:61:0x0021, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:12:0x0021, B:14:0x002b, B:22:0x0044, B:24:0x004f, B:28:0x006f, B:30:0x008e, B:32:0x0096, B:40:0x00ad, B:42:0x00b8, B:34:0x009c, B:35:0x00a0, B:36:0x00a2, B:19:0x003d), top: B:61:0x0021, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:12:0x0021, B:14:0x002b, B:22:0x0044, B:24:0x004f, B:28:0x006f, B:30:0x008e, B:32:0x0096, B:40:0x00ad, B:42:0x00b8, B:34:0x009c, B:35:0x00a0, B:36:0x00a2, B:19:0x003d), top: B:61:0x0021, outer: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x004f, please report this as an issue */
    public static void k(e.a aVar, ArrayList arrayList) {
        int iMin;
        boolean zBooleanValue;
        String str;
        boolean zBooleanValue2;
        int iL;
        boolean z2 = arrayList == null;
        boolean z3 = e.g0;
        synchronized (i) {
            try {
                int i2 = 0;
                for (String str2 : j) {
                    try {
                        Object[] objArr = i.get(str2);
                        if (arrayList == null) {
                            if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                                if (((Boolean) objArr[3]).booleanValue()) {
                                    aVar.write((str2 + "\n").getBytes("UTF-8"));
                                }
                                if (i2 > 153600) {
                                    i2 = 153600;
                                }
                                iMin = Math.min(20480, 153600 - i2);
                                zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                                str = (String) objArr[1];
                                zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                if (z3 || str.startsWith("/proc/")) {
                                    if (zBooleanValue) {
                                        iL = e.i(aVar, str, iMin);
                                    } else {
                                        iL = e.L(aVar, str, iMin);
                                    }
                                    i2 += iL;
                                } else {
                                    e.z(aVar, str, iMin, zBooleanValue, zBooleanValue2);
                                }
                                if (!zBooleanValue2 && z2 && !z3) {
                                    File file = new File(str);
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                }
                            }
                        } else if (l(str2, arrayList)) {
                            if (((Boolean) objArr[3]).booleanValue()) {
                                aVar.write((str2 + "\n").getBytes("UTF-8"));
                            }
                            if (i2 > 153600) {
                                i2 = 153600;
                            }
                            iMin = Math.min(20480, 153600 - i2);
                            zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                            str = (String) objArr[1];
                            zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                            if (z3) {
                                if (zBooleanValue) {
                                    iL = e.i(aVar, str, iMin);
                                } else {
                                    iL = e.L(aVar, str, iMin);
                                }
                                i2 += iL;
                            } else {
                                if (zBooleanValue) {
                                    iL = e.i(aVar, str, iMin);
                                } else {
                                    iL = e.L(aVar, str, iMin);
                                }
                                i2 += iL;
                            }
                            if (!zBooleanValue2) {
                            }
                        }
                    } catch (Throwable th) {
                        e.v(th, aVar);
                    }
                }
                if (arrayList != null && z3) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (!l(str3, j)) {
                            e.B(aVar, "CUSTOMDUMPFILE", str3);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean l(String str, ArrayList arrayList) {
        if (xs1.f.l(str)) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(boolean z2) {
        int i2;
        if (!b.r) {
            l7.a.d("Unexp log not enabled, skip update unexp info!");
            return false;
        }
        if (!e.g0 && !b.e()) {
            xs1.d dVar = E;
            if (z2) {
                xs1.e.e(dVar);
                i2 = 0;
            } else {
                if (!b.a()) {
                    l7.a.d("Stop update unexp info in background!");
                    return false;
                }
                if (g.a.mInfoUpdateInterval > 0) {
                    if (xs1.e.h(dVar)) {
                        return true;
                    }
                    i2 = g.a.mInfoUpdateInterval * 1000;
                }
            }
            xs1.e.f(0, dVar, i2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0 A[Catch: all -> 0x00fa, TryCatch #4 {all -> 0x00fa, blocks: (B:36:0x00e9, B:38:0x00f0, B:41:0x00fc, B:43:0x0100, B:45:0x0104, B:46:0x010d), top: B:67:0x00e9, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0100 A[Catch: all -> 0x00fa, TryCatch #4 {all -> 0x00fa, blocks: (B:36:0x00e9, B:38:0x00f0, B:41:0x00fc, B:43:0x0100, B:45:0x0104, B:46:0x010d), top: B:67:0x00e9, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0104 A[Catch: all -> 0x00fa, TryCatch #4 {all -> 0x00fa, blocks: (B:36:0x00e9, B:38:0x00f0, B:41:0x00fc, B:43:0x0100, B:45:0x0104, B:46:0x010d), top: B:67:0x00e9, outer: #5 }] */
    public static void n(e.a aVar) {
        Thread thread;
        StackTraceElement[] stackTrace;
        int length;
        int i2;
        String str;
        synchronized (w) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                for (Integer num : x) {
                    int iIntValue = num.intValue();
                    boolean z2 = true;
                    String str2 = null;
                    try {
                        Object[] objArr = w.get(iIntValue);
                        if (objArr != null) {
                            thread = (Thread) ((WeakReference) objArr[0]).get();
                            try {
                                String str3 = (String) objArr[1];
                                if (thread == null) {
                                    try {
                                        l7.a.e("Thread (" + str3 + ", " + iIntValue + ") has exited!");
                                    } catch (Throwable th) {
                                        th = th;
                                        str2 = str3;
                                        e.v(th, aVar);
                                        str3 = str2;
                                        try {
                                            Locale locale = Locale.US;
                                            aVar.write(("Thread Name: '" + str3 + "'\n").getBytes("UTF-8"));
                                            if (thread.isDaemon()) {
                                                str = " daemon";
                                            } else {
                                                str = "";
                                            }
                                            aVar.write(("\"" + thread.getName() + "\"" + str + " prio=" + thread.getPriority() + " tid=" + num + " " + thread.getState().toString() + "\n").getBytes("UTF-8"));
                                        } catch (Throwable th2) {
                                            e.v(th2, aVar);
                                        }
                                        try {
                                            stackTrace = thread.getStackTrace();
                                            if (stackTrace.length == 0) {
                                                aVar.write("  (no stack frames)".getBytes("UTF-8"));
                                            }
                                            length = stackTrace.length;
                                            i2 = 0;
                                            while (i2 < length) {
                                                StackTraceElement stackTraceElement = stackTrace[i2];
                                                if (!z2) {
                                                    aVar.write("\n".getBytes("UTF-8"));
                                                }
                                                Locale locale2 = Locale.US;
                                                aVar.write(("  at " + stackTraceElement.toString()).getBytes("UTF-8"));
                                                i2++;
                                                z2 = false;
                                            }
                                        } catch (Throwable th3) {
                                            e.v(th3, aVar);
                                        }
                                        try {
                                            aVar.write("\n".getBytes("UTF-8"));
                                            aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                                        } catch (Throwable th4) {
                                            e.v(th4, aVar);
                                        }
                                    }
                                } else if (threadCurrentThread != thread) {
                                    Locale locale3 = Locale.US;
                                    aVar.write(("Thread Name: '" + str3 + "'\n").getBytes("UTF-8"));
                                    if (thread.isDaemon()) {
                                        str = " daemon";
                                    } else {
                                        str = "";
                                    }
                                    aVar.write(("\"" + thread.getName() + "\"" + str + " prio=" + thread.getPriority() + " tid=" + num + " " + thread.getState().toString() + "\n").getBytes("UTF-8"));
                                    stackTrace = thread.getStackTrace();
                                    if (stackTrace.length == 0) {
                                        aVar.write("  (no stack frames)".getBytes("UTF-8"));
                                    }
                                    length = stackTrace.length;
                                    i2 = 0;
                                    while (i2 < length) {
                                        StackTraceElement stackTraceElement2 = stackTrace[i2];
                                        if (!z2) {
                                            aVar.write("\n".getBytes("UTF-8"));
                                        }
                                        Locale locale4 = Locale.US;
                                        aVar.write(("  at " + stackTraceElement2.toString()).getBytes("UTF-8"));
                                        i2++;
                                        z2 = false;
                                    }
                                    aVar.write("\n".getBytes("UTF-8"));
                                    aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        thread = null;
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:8:0x0019, B:10:0x002c, B:18:0x003c, B:20:0x0063, B:23:0x007b, B:25:0x0081, B:26:0x0089, B:21:0x0071, B:15:0x0035), top: B:48:0x0019, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0071 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:8:0x0019, B:10:0x002c, B:18:0x003c, B:20:0x0063, B:23:0x007b, B:25:0x0081, B:26:0x0089, B:21:0x0071, B:15:0x0035), top: B:48:0x0019, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:8:0x0019, B:10:0x002c, B:18:0x003c, B:20:0x0063, B:23:0x007b, B:25:0x0081, B:26:0x0089, B:21:0x0071, B:15:0x0035), top: B:48:0x0019, outer: #2 }] */
    public static void o(e.a aVar, ArrayList arrayList) {
        long jLongValue;
        String string;
        synchronized (o) {
            try {
                for (String str : p) {
                    try {
                        Object[] objArr = o.get(str);
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (arrayList == null) {
                            if (LogType.isForJava(iIntValue)) {
                                aVar.write((str + "\n").getBytes("UTF-8"));
                                jLongValue = ((Long) objArr[2]).longValue();
                                if (jLongValue != 0) {
                                    string = JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), false);
                                } else {
                                    string = r(str, false).toString();
                                }
                                if (string != null || string.length() <= 0) {
                                    aVar.write("(data is null)\n".getBytes("UTF-8"));
                                } else {
                                    aVar.write(string.getBytes("UTF-8"));
                                }
                                try {
                                    aVar.write("\n".getBytes("UTF-8"));
                                    aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                                } catch (Throwable th) {
                                    e.v(th, aVar);
                                }
                            }
                        } else if (l(str, arrayList)) {
                            aVar.write((str + "\n").getBytes("UTF-8"));
                            jLongValue = ((Long) objArr[2]).longValue();
                            if (jLongValue != 0) {
                                string = JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), false);
                            } else {
                                string = r(str, false).toString();
                            }
                            if (string != null) {
                                aVar.write("(data is null)\n".getBytes("UTF-8"));
                            } else {
                                aVar.write("(data is null)\n".getBytes("UTF-8"));
                            }
                            aVar.write("\n".getBytes("UTF-8"));
                            aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                        }
                    } catch (Throwable th2) {
                        e.v(th2, aVar);
                    }
                }
                if (arrayList != null && e.g0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (!l(str2, p)) {
                            e.B(aVar, "CUSTOMCALLBACKINFO", str2);
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static int p(String str, String str2) {
        int iAddType;
        int iAddType2 = 0;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, 2048);
        }
        HashMap<String, Object[]> map = y;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr != null) {
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (list.size() >= iIntValue) {
                        list.remove(0);
                    }
                    list.add(str2);
                    iAddType2 = LogType.isForJava(iIntValue2) ? LogType.addType(0, 16) : 0;
                    if (!b.s) {
                        if (LogType.isForNative(iIntValue2)) {
                            iAddType2 = LogType.addType(iAddType2, 1);
                        }
                        if (LogType.isForANR(iIntValue2)) {
                            iAddType2 = LogType.addType(iAddType2, 1048576);
                        }
                    }
                    iAddType = iAddType2;
                    iAddType2 = iIntValue2;
                } else {
                    iAddType = 0;
                }
                if (b.s && JNIBridge.nativeAddCachedInfo(str, str2)) {
                    if (LogType.isForNative(iAddType2)) {
                        iAddType = LogType.addType(iAddType, 1);
                    }
                    if (LogType.isForANR(iAddType2)) {
                        iAddType = LogType.addType(iAddType, 1048576);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iAddType;
    }

    public static String q(String str) {
        StringBuilder sb = new StringBuilder();
        HashMap<String, Object[]> map = y;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                Integer num = (Integer) objArr[0];
                num.intValue();
                List list = (List) objArr[2];
                Locale locale = Locale.US;
                sb.append(str + " (" + list.size() + "/" + num + ")\n");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    public static StringBuilder r(String str, boolean z2) {
        String strOnGetCallbackInfo;
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr = o.get(str);
            try {
                if (objArr == null) {
                    strOnGetCallbackInfo = "Unknown callback: " + str;
                } else {
                    Callable callable = (Callable) objArr[1];
                    if (callable != null) {
                        strOnGetCallbackInfo = (String) callable.call();
                    } else {
                        ICrashClient iCrashClient = d.a;
                        strOnGetCallbackInfo = iCrashClient != null ? iCrashClient.onGetCallbackInfo(str, z2) : "";
                    }
                }
                if (strOnGetCallbackInfo != null) {
                    sb.append(strOnGetCallbackInfo);
                }
            } catch (Throwable th) {
                sb.append("[DEBUG] Callback occurred new exception:\n");
                sb.append(Log.getStackTraceString(th));
            }
        } catch (Throwable th2) {
            xs1.f.h(false, th2);
        }
        try {
            if (sb.length() == 0) {
                sb.append("(data is null)\n");
            }
        } catch (Throwable th3) {
            xs1.f.h(false, th3);
        }
        return sb;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #3 {all -> 0x009d, blocks: (B:20:0x007c, B:21:0x0080, B:23:0x0086), top: B:50:0x007c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void s(e.a aVar, ArrayList arrayList) {
        Iterator it;
        synchronized (y) {
            try {
                for (String str : z) {
                    Object[] objArr = y.get(str);
                    Integer num = (Integer) objArr[0];
                    num.getClass();
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            try {
                                Locale locale = Locale.US;
                                aVar.write((str + " (" + list.size() + "/" + num + ")\n").getBytes("UTF-8"));
                            } catch (Throwable th) {
                                e.v(th, aVar);
                            }
                            try {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    aVar.write(((String) it.next()).getBytes("UTF-8"));
                                    aVar.write("\n".getBytes("UTF-8"));
                                }
                            } catch (Throwable th2) {
                                e.v(th2, aVar);
                            }
                            try {
                                aVar.write("\n".getBytes("UTF-8"));
                                aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                            } catch (Throwable th3) {
                                e.v(th3, aVar);
                            }
                        }
                    } else if (l(str, arrayList)) {
                        Locale locale2 = Locale.US;
                        aVar.write((str + " (" + list.size() + "/" + num + ")\n").getBytes("UTF-8"));
                        it = list.iterator();
                        while (it.hasNext()) {
                            aVar.write(((String) it.next()).getBytes("UTF-8"));
                            aVar.write("\n".getBytes("UTF-8"));
                        }
                        aVar.write("\n".getBytes("UTF-8"));
                        aVar.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
                    }
                }
                if (arrayList != null && e.g0) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        if (!l(str2, z)) {
                            e.B(aVar, "CUSTOMCACHEDINFO", str2);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static ArrayList<String> t(String str) {
        if (xs1.f.l(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : strArrSplit) {
            if (!xs1.f.l(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static void u() {
        StringBuilder sb = new StringBuilder();
        synchronized (c) {
            try {
                for (String str : d) {
                    String str2 = (String) c.get(str);
                    sb.append(str);
                    sb.append(": ");
                    if (str2 != null) {
                        sb.append(str2);
                    }
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Locale locale = Locale.US;
        sb.append("(saved at " + e.o0() + ")\n");
        if (b.o == null) {
            b.o = b.w("hdr");
        }
        xs1.a.b(b.o, sb.toString());
    }

    public static void v() {
        synchronized (i) {
            try {
                for (String str : j) {
                    Object[] objArr = i.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddDumpFile(str, (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), iIntValue, ((Boolean) objArr[4]).booleanValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void w() {
        synchronized (o) {
            try {
                for (String str : p) {
                    Object[] objArr = o.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddCallbackInfo(str, iIntValue, ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String x() {
        String string;
        synchronized (o) {
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList<String> arrayList = p;
                synchronized (arrayList) {
                    try {
                        boolean z2 = true;
                        for (String str : arrayList) {
                            if (LogType.isForJava(((Integer) o.get(str)[0]).intValue())) {
                                if (!z2) {
                                    sb.append("`");
                                }
                                sb.append(str);
                                z2 = false;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                string = sb.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    public static void y() {
        synchronized (y) {
            try {
                for (String str : z) {
                    Object[] objArr = y.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if ((1048577 & iIntValue2) != 0 && JNIBridge.nativeCreateCachedInfo(str, iIntValue, iIntValue2) != 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext() && JNIBridge.nativeAddCachedInfo(str, (String) it.next())) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String z() {
        StringBuilder sb = new StringBuilder();
        synchronized (y) {
            try {
                boolean z2 = true;
                for (String str : z) {
                    if (LogType.isForJava(((Integer) y.get(str)[1]).intValue())) {
                        if (!z2) {
                            sb.append("`");
                        }
                        sb.append(str);
                        z2 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }
}
