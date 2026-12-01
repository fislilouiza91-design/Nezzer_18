package com.uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.crashsdk.JNIBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import l7.a;
import org.android.agoo.common.AgooConstants;
import ws1.b;
import ws1.c;
import ws1.e;
import xs1.d;
import xs1.f;
import xs1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CrashApi {
    private static CrashApi a = null;
    private static boolean c = true;
    private static boolean d = false;
    private boolean b;

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        this.b = false;
        Context contextA = a(context);
        b(contextA);
        b.v = z2;
        b.w = z3;
        if (b.e()) {
            b(contextA);
            a(contextA, customInfo, versionInfo, iCrashClient);
            if (z) {
                a();
            }
            if (b.v && e.c0()) {
                b.u = true;
                b();
                return;
            }
            return;
        }
        if (customInfo == null || versionInfo == null) {
            a.h("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        }
        if (customInfo.mTagFilesFolderName.equals(customInfo.mCrashLogsFolderName)) {
            throw new IllegalArgumentException("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
        }
        try {
            a(contextA, customInfo, versionInfo, iCrashClient);
        } catch (Throwable th) {
            a(th);
        }
        if (z) {
            try {
                a();
            } catch (Throwable th2) {
                a(th2);
            }
        }
        try {
            b.f();
            Object obj = g.a;
            g.d(0, b.g0 ? 700000L : 70000L);
            xs1.e.f(0, new d(500), b.g0 ? 900000L : 90000L);
            xs1.e.f(0, new d(800), 15000L);
        } catch (Throwable th3) {
            f.h(false, th3);
        }
        try {
            Application application = (Application) contextA;
            try {
                c cVar = new c();
                cVar.a = false;
                cVar.b = false;
                application.registerActivityLifecycleCallbacks(cVar);
                if (ws1.g.a.mAutoDetectLifeCycle) {
                    xs1.e.c(2, new d(100));
                }
            } catch (Throwable th4) {
                f.h(false, th4);
                a.h("crashsdk", "registerLifecycleCallbacks failed!");
            }
        } catch (Throwable th5) {
            f.h(false, th5);
        }
        try {
            ws1.a.A();
            try {
                AtomicBoolean atomicBoolean = e.c;
                if (ws1.g.a.mBackupLogs) {
                    xs1.e.f(0, new d(403), 10000L);
                }
            } catch (Throwable th6) {
                f.h(true, th6);
            }
            e.a();
            xs1.e.c(1, new d(105));
        } catch (Throwable th7) {
            f.h(false, th7);
        }
        try {
            if (ws1.g.a.mSyncUploadSetupCrashLogs && b.b() && !this.b) {
                e.d();
                this.b = true;
            }
        } catch (Throwable th8) {
            f.h(true, th8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x006f, TryCatch #4 {all -> 0x006f, blocks: (B:17:0x005c, B:20:0x0066, B:28:0x0079, B:30:0x007f, B:32:0x0085, B:33:0x008a, B:35:0x0098, B:25:0x0072), top: B:57:0x005c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[Catch: all -> 0x006f, TryCatch #4 {all -> 0x006f, blocks: (B:17:0x005c, B:20:0x0066, B:28:0x0079, B:30:0x007f, B:32:0x0085, B:33:0x008a, B:35:0x0098, B:25:0x0072), top: B:57:0x005c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #4 {all -> 0x006f, blocks: (B:17:0x005c, B:20:0x0066, B:28:0x0079, B:30:0x007f, B:32:0x0085, B:33:0x008a, B:35:0x0098, B:25:0x0072), top: B:57:0x005c, inners: #3 }] */
    private static void a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        String string;
        ws1.d.a = iCrashClient;
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        ws1.g.a = customInfo2;
        ws1.g.l(customInfo2);
        ws1.g.b = new VersionInfo(versionInfo);
        if (!b.e()) {
            try {
                ws1.g.j();
            } catch (Throwable th) {
                f.h(false, th);
            }
        }
        if (b.e()) {
            return;
        }
        boolean z = true;
        if (f.l(e.B)) {
            try {
                File file = new File(ws1.g.e() + "unique");
                if (file.exists()) {
                    string = f.a(file, 48, false);
                    if (string != null) {
                        try {
                            try {
                                if (string.length() != 36) {
                                    string = null;
                                } else {
                                    string = string.replaceAll("[^0-9a-zA-Z-]", "-");
                                }
                            } catch (Exception e) {
                                f.h(false, e);
                            }
                            if (f.l(string)) {
                                b.g0 = true;
                                if (b.s) {
                                    JNIBridge.set(34, true);
                                }
                                string = UUID.randomUUID().toString();
                                if (!f.l(string)) {
                                    f.k(file, string.getBytes());
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            f.h(false, th);
                        }
                    } else if (f.l(string)) {
                        b.g0 = true;
                        if (b.s) {
                            JNIBridge.set(34, true);
                        }
                        string = UUID.randomUUID().toString();
                        if (!f.l(string)) {
                            f.k(file, string.getBytes());
                        }
                    }
                    e.B = string;
                } else {
                    string = null;
                    if (f.l(string)) {
                        b.g0 = true;
                        if (b.s) {
                            JNIBridge.set(34, true);
                        }
                        string = UUID.randomUUID().toString();
                        if (!f.l(string)) {
                            f.k(file, string.getBytes());
                        }
                    }
                    e.B = string;
                }
            } catch (Throwable th3) {
                th = th3;
                string = null;
            }
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                z = false;
            }
            if (z) {
                context.registerReceiver(new e.c(), new IntentFilter("android.intent.action.ANR"), null, xs1.e.a(3));
            }
        } catch (Throwable th4) {
            f.h(false, th4);
        }
        e.M(context);
    }

    private static void b() {
        synchronized (b.t) {
            try {
                if (b.v && b.u) {
                    if (b.q) {
                        a.e("Has enabled native log!");
                        return;
                    }
                    c();
                    e.b();
                    b.q = true;
                    JNIBridge.cmd(6);
                    ws1.g.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c() {
        if (b.s) {
            return;
        }
        JNIBridge.set(18, ws1.g.a());
        JNIBridge.set(103, f.b);
        JNIBridge.set(104, ws1.g.a.mTagFilesFolderName);
        JNIBridge.set(105, ws1.g.a.mCrashLogsFolderName);
        JNIBridge.set(106, ws1.g.g());
        JNIBridge.set(107, e.h0());
        JNIBridge.set(ExitType.UNEXP_REASON_CRASH_JAVA, b.k());
        JNIBridge.set(ExitType.UNEXP_REASON_CRASH_NATIVE, ws1.g.b());
        JNIBridge.set(110, ws1.g.c());
        JNIBridge.set(111, ws1.g.d());
        JNIBridge.set(ExitType.UNEXP_REASON_FREEZER, "260121105210");
        JNIBridge.set(ExitType.UNEXP_REASON_PACKAGE_UPDATED, Build.MODEL);
        JNIBridge.set(ExitType.UNEXP_REASON_PERMISSION_CHANGE, Build.VERSION.RELEASE);
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(ExitType.UNEXP_REASON_USER_REQUESTED, e.B);
        JNIBridge.set(5, ws1.g.a.mCallNativeDefaultHandler);
        JNIBridge.set(6, ws1.g.a.mDumpUserSolibBuildId);
        JNIBridge.set(7, ws1.g.a.mReservedNativeMemoryBytes);
        JNIBridge.set(100, ws1.g.a.mNativeCrashLogFileName);
        JNIBridge.set(101, ws1.g.a.mUnexpCrashLogFileName);
        JNIBridge.set(35, ws1.g.a.mEnableMemoryGroup);
        JNIBridge.set(36, ws1.g.a.mEnableLibcMallocDetail);
        JNIBridge.set(ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_START, ws1.g.a.mLibcMallocDetailConfig);
        JNIBridge.set(102, ws1.g.a.mAppId);
        JNIBridge.cmd(5);
        CustomInfo customInfo = ws1.g.a;
        JNIBridge.set(11, customInfo == null || customInfo.mPrintStackInfos);
        JNIBridge.set(12, ws1.g.a.mBackupLogs);
        JNIBridge.set(13, ws1.g.a.mCrashRestartInterval);
        JNIBridge.set(14, ws1.g.a.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, ws1.g.a.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, ws1.g.a.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, ws1.g.a.mMaxAnrLogcatLineCount);
        JNIBridge.set(21, ws1.g.a.mOmitNativeCrash);
        JNIBridge.set(32, ws1.g.a.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, ws1.g.a.mDisableSignals);
        JNIBridge.set(9, ws1.g.a.mDisableBackgroundSignals);
        CustomInfo customInfo2 = ws1.g.a;
        JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
        JNIBridge.set(4, ws1.g.a.mLogMaxBytesLimit);
        JNIBridge.set(ExitType.UNEXP_REASON_REASON_USER_STOPPED, Build.FINGERPRINT);
        JNIBridge.set(38, ws1.g.a.mAnrStackTraceDumpMethod);
        JNIBridge.set(39, ws1.g.a.mAnrTraceWithNativeStack);
        b.s = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        try {
            if (a == null) {
                a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z, z2, z3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z) {
        return createInstanceEx(context, str, z, null);
    }

    public static CrashApi getInstance() {
        return a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return ws1.a.p(str, str2);
    }

    public int addDumpFile(DumpFileInfo dumpFileInfo) {
        String str;
        dumpFileInfo.getClass();
        String str2 = dumpFileInfo.mCategory;
        if (str2 == null || (str = dumpFileInfo.mFileTobeDump) == null) {
            throw null;
        }
        int i = dumpFileInfo.mLogType;
        if ((1048849 & i) == 0) {
            return 0;
        }
        return ws1.a.d(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i, dumpFileInfo.mDeleteAfterDump);
    }

    public void addHeaderInfo(String str, String str2) {
        str.getClass();
        ws1.a.h(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (!a("addStatInfo")) {
            if (f.l(str)) {
                throw null;
            }
            if (str.length() > 32) {
                throw new IllegalArgumentException("key is too long!");
            }
            if (str2 != null && str2.length() > 2048) {
                str2 = str2.substring(0, 2048);
            }
            Object obj = g.a;
            try {
                String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
                String strReplaceAll = f.l(str2) ? "" : str2.replaceAll("[`=]", "-");
                HashMap map = g.b;
                synchronized (map) {
                    try {
                        if (map.get(str3) == null) {
                            int i = g.c;
                            if (i >= 64) {
                                return false;
                            }
                            g.c = i + 1;
                        }
                        map.put(str3, strReplaceAll);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                f.h(false, th2);
            }
        }
        return false;
    }

    public void crashSoLoaded() {
        if (a("crashSoLoaded") || b.u) {
            return;
        }
        b.u = true;
        b();
        synchronized (b.t) {
            try {
                if (b.w && b.u && !b.r) {
                    if (!b.s) {
                        c();
                        ws1.g.m();
                    }
                    AtomicBoolean atomicBoolean = e.c;
                    long j = ws1.g.a.mUnexpDelayMillSeconds;
                    if (j >= 0) {
                        boolean z = b.c() == 5;
                        xs1.e.c(0, new d(401));
                        if (z) {
                            d dVar = new d(402);
                            e.X = dVar;
                            xs1.e.f(0, dVar, j);
                        }
                    }
                    b.r = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ws1.a.A();
        if (e.g0) {
            return;
        }
        xs1.e.f(1, new d(411), 1000L);
    }

    public int createCachedInfo(String str, int i, int i2) {
        str.getClass();
        if (i <= 0) {
            throw new IllegalArgumentException("capacity must > 0!");
        }
        if ((1048849 & i2) == 0) {
            return 0;
        }
        return ws1.a.a(i, i2, str);
    }

    public void disableLog(int i) {
        synchronized (b.t) {
            try {
                b.I = i;
                if (b.s) {
                    JNIBridge.nativeSet(27, b.I, AgooConstants.ACK_PACK_NULL, null);
                    JNIBridge.set(30, b.M);
                }
                if (LogType.isForJava(i) && b.p) {
                    Thread.setDefaultUncaughtExceptionHandler(e.T);
                    b.p = false;
                }
                if (LogType.isForNative(i)) {
                    if (b.q) {
                        JNIBridge.cmd(9);
                        b.q = false;
                    } else {
                        b.v = false;
                    }
                }
                if (LogType.isForANR(i)) {
                    b.M = false;
                    if (b.s) {
                        JNIBridge.set(30, false);
                    }
                }
                if (LogType.isForUnexp(i)) {
                    if (!b.r) {
                        b.w = false;
                    } else if (e.v0()) {
                        b.r = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean generateCustomLog(CustomLogInfo customLogInfo) {
        String str;
        StringBuilder sb;
        customLogInfo.getClass();
        if (customLogInfo.mData == null || (str = customLogInfo.mLogType) == null) {
            throw new NullPointerException("mData or mLogType is null!");
        }
        if (str.contains("_") || customLogInfo.mLogType.contains(" ")) {
            throw new IllegalArgumentException("mLogType can not contain char '_' and ' '");
        }
        ArrayList<Integer> arrayList = customLogInfo.mDumpTids;
        if (arrayList == null || arrayList.size() <= 0) {
            sb = null;
        } else {
            sb = new StringBuilder();
            Iterator<Integer> it = customLogInfo.mDumpTids.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append(" ");
            }
        }
        long j = customLogInfo.mAddHeader ? 1L : 0L;
        if (customLogInfo.mAddFooter) {
            j |= 2;
        }
        if (customLogInfo.mAddLogcat) {
            j |= 4;
        }
        if (customLogInfo.mAddThreadsDump) {
            j |= 8;
        }
        if (customLogInfo.mAddBuildId) {
            j |= 16;
        }
        if (customLogInfo.mUploadNow) {
            j |= 32;
        }
        return e.J(customLogInfo.mData, customLogInfo.mLogType, j, customLogInfo.mDumpFiles, customLogInfo.mCallbacks, customLogInfo.mCachedInfos, sb != null ? sb.toString() : null);
    }

    public boolean generateTraces(String str, long j) {
        if (a("generateTraces")) {
            return false;
        }
        if (b.s) {
            return JNIBridge.nativeCmd(12, j, str, null) == 1;
        }
        a.h("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (a("getCrashLogUploadUrl")) {
            return null;
        }
        return e.k0();
    }

    public ParcelFileDescriptor getHostFd() {
        return e.c();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return e.c();
    }

    public String getLastExitExtraInfo(String str) {
        if (a("getLastExitExtraInfo")) {
            return null;
        }
        b.i();
        if (str != null && str.equals("nativeCrashLibName")) {
            return b.J;
        }
        return null;
    }

    public int getLastExitType() {
        if (a("getLastExitType")) {
            return 1;
        }
        return b.c();
    }

    public int getLastExitTypeEx() {
        if (a("getLastExitTypeEx")) {
            return 1;
        }
        return b.d();
    }

    public String getNativeStackTrace(int i, int i2) {
        if (b.s) {
            return JNIBridge.nativeGetStackTrace(i, i2);
        }
        a.h("crashsdk", "Crash so is not loaded!");
        return "";
    }

    public Throwable getUncaughtException() {
        return e.U;
    }

    public int getUnexpReason() {
        if (a("getUnexpReason")) {
            return 100;
        }
        AtomicBoolean atomicBoolean = e.c;
        if (b.c() == 5) {
            return e.Z;
        }
        return 100;
    }

    public void onExit() {
        b.B();
    }

    public boolean registerCallback(int i, ValueCallback<Bundle> valueCallback) {
        valueCallback.getClass();
        if (i == 1) {
            return ws1.d.d(valueCallback);
        }
        if (i == 2) {
            return ws1.d.e(valueCallback);
        }
        if (i == 3) {
            return ws1.d.f(valueCallback);
        }
        if (i != 4) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Unknown event type: "));
        }
        if (ws1.d.c == null) {
            synchronized (ws1.d.f) {
                try {
                    if (ws1.d.c == null) {
                        ws1.d.c = new ArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (ws1.d.c) {
            try {
                if (ws1.d.c.size() >= 3) {
                    return false;
                }
                ws1.d.c.add(valueCallback);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int registerInfoCallback(String str, int i) {
        str.getClass();
        if ((1048849 & i) == 0) {
            return 0;
        }
        return ws1.a.c(str, i, null, 0L, 0);
    }

    public int registerThread(int i, String str) {
        return ws1.a.b(i, str);
    }

    public int reportCrashStats(boolean z) {
        if (a("reportCrashStats")) {
            return 0;
        }
        if (ws1.g.a()) {
            a.b("CrashApi::reportCrashStats. currentProcessOnly: " + z);
        }
        e.X(z);
        return ws1.f.b(z);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    public int resetCrashStats(boolean z) {
        int i;
        int i2 = 1;
        if (a("resetCrashStats")) {
            return 0;
        }
        if (ws1.g.a()) {
            a.b("CrashApi::resetCrashStats. currentProcessOnly: " + z);
        }
        AtomicBoolean atomicBoolean = e.c;
        if (z) {
            String strV = b.v();
            if (b.o(ws1.f.a, strV, new d(753, new Object[]{strV}))) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            Object obj = ws1.f.a;
            File[] fileArrX = b.x(".st");
            if (fileArrX != null) {
                i = 0;
                for (File file : fileArrX) {
                    String absolutePath = file.getAbsolutePath();
                    if (b.o(ws1.f.a, absolutePath, new d(753, new Object[]{absolutePath}))) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
        }
        Object obj2 = ws1.f.a;
        if (z) {
            if (b.g == null) {
                b.g = b.w("stcb");
            }
            if (!ws1.f.n(b.g)) {
                i2 = 0;
            }
        } else {
            File[] fileArrX2 = b.x(".stcb");
            if (fileArrX2 != null) {
                int i3 = 0;
                for (File file2 : fileArrX2) {
                    if (ws1.f.n(file2.getAbsolutePath())) {
                        i3++;
                    }
                }
                i2 = i3;
            } else {
                i2 = 0;
            }
        }
        return i2 > i ? i2 : i;
    }

    public void setForeground(boolean z) {
        b.u(z);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return e.G(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return e.G(parcelFileDescriptor);
    }

    public void setNewInstall() {
        if (a("setNewInstall")) {
            return;
        }
        b.A();
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        int i;
        boolean z;
        boolean z2;
        customInfo.getClass();
        synchronized (ws1.g.h) {
            try {
                ws1.g.l(customInfo);
                if (ws1.g.a == null) {
                    ws1.g.a = new CustomInfo();
                }
                CustomInfo customInfo2 = ws1.g.a;
                if (ws1.g.k(customInfo.mAppId, customInfo2.mAppId)) {
                    i = 0;
                    z = false;
                } else {
                    String str = customInfo.mAppId;
                    customInfo2.mAppId = str;
                    if (b.s) {
                        JNIBridge.set(102, str);
                    }
                    i = 1;
                    z = true;
                }
                if (!ws1.g.k(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                    customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                    i++;
                }
                if (!ws1.g.k(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                    String str2 = customInfo.mNativeCrashLogFileName;
                    customInfo2.mNativeCrashLogFileName = str2;
                    if (b.s) {
                        JNIBridge.set(100, str2);
                    }
                    i++;
                    z = true;
                }
                if (!ws1.g.k(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                    String str3 = customInfo.mUnexpCrashLogFileName;
                    customInfo2.mUnexpCrashLogFileName = str3;
                    if (b.s) {
                        JNIBridge.set(101, str3);
                    }
                    i++;
                    z = true;
                }
                if (z) {
                    e.i = null;
                    if (b.s) {
                        JNIBridge.cmd(2);
                    }
                }
                boolean z3 = customInfo2.mPrintStackInfos;
                boolean z4 = customInfo.mPrintStackInfos;
                if (z3 != z4) {
                    customInfo2.mPrintStackInfos = z4;
                    if (b.s) {
                        JNIBridge.set(11, z4);
                    }
                    i++;
                }
                boolean z5 = customInfo2.mDebug;
                boolean z6 = customInfo.mDebug;
                if (z5 != z6) {
                    customInfo2.mDebug = z6;
                    if (b.s) {
                        JNIBridge.set(18, z6);
                    }
                    i++;
                }
                boolean z7 = customInfo2.mBackupLogs;
                boolean z8 = customInfo.mBackupLogs;
                if (z7 != z8) {
                    customInfo2.mBackupLogs = z8;
                    if (b.s) {
                        JNIBridge.set(12, z8);
                    }
                    i++;
                }
                boolean z9 = customInfo2.mOmitNativeCrash;
                boolean z10 = customInfo.mOmitNativeCrash;
                if (z9 != z10) {
                    customInfo2.mOmitNativeCrash = z10;
                    if (b.s) {
                        JNIBridge.set(21, z10);
                    }
                    i++;
                }
                int i2 = customInfo2.mCrashRestartInterval;
                int i3 = customInfo.mCrashRestartInterval;
                if (i2 != i3) {
                    customInfo2.mCrashRestartInterval = i3;
                    if (b.s) {
                        JNIBridge.set(13, i3);
                    }
                    if (customInfo2.mCrashRestartInterval >= 0) {
                        b.f();
                    }
                    i++;
                }
                int i4 = customInfo2.mMaxBuiltinLogFilesCount;
                int i5 = customInfo.mMaxBuiltinLogFilesCount;
                if (i4 != i5) {
                    customInfo2.mMaxBuiltinLogFilesCount = i5;
                    if (b.s) {
                        JNIBridge.set(14, i5);
                    }
                    i++;
                }
                int i6 = customInfo2.mMaxNativeLogcatLineCount;
                int i7 = customInfo.mMaxNativeLogcatLineCount;
                if (i6 != i7) {
                    customInfo2.mMaxNativeLogcatLineCount = i7;
                    if (b.s) {
                        JNIBridge.set(15, i7);
                    }
                    i++;
                }
                int i8 = customInfo2.mMaxJavaLogcatLineCount;
                int i9 = customInfo.mMaxJavaLogcatLineCount;
                if (i8 != i9) {
                    customInfo2.mMaxJavaLogcatLineCount = i9;
                    i++;
                }
                int i10 = customInfo2.mMaxUnexpLogcatLineCount;
                int i11 = customInfo.mMaxUnexpLogcatLineCount;
                if (i10 != i11) {
                    customInfo2.mMaxUnexpLogcatLineCount = i11;
                    if (b.s) {
                        JNIBridge.set(16, i11);
                    }
                    i++;
                }
                int i12 = customInfo2.mMaxAnrLogcatLineCount;
                int i13 = customInfo.mMaxAnrLogcatLineCount;
                if (i12 != i13) {
                    customInfo2.mMaxAnrLogcatLineCount = i13;
                    if (b.s) {
                        JNIBridge.set(31, i13);
                    }
                    i++;
                }
                boolean z11 = customInfo2.mZipLog;
                boolean z12 = customInfo.mZipLog;
                if (z11 != z12) {
                    customInfo2.mZipLog = z12;
                    i++;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!ws1.g.k(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                    customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                    i++;
                    z2 = true;
                }
                if (z2 && b.s) {
                    JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                }
                int i14 = customInfo2.mLogMaxBytesLimit;
                int i15 = customInfo.mLogMaxBytesLimit;
                if (i14 != i15) {
                    customInfo2.mLogMaxBytesLimit = i15;
                    if (b.s) {
                        JNIBridge.set(4, i15);
                    }
                    i++;
                }
                boolean z13 = customInfo2.mEncryptLog;
                boolean z14 = customInfo.mEncryptLog;
                if (z13 != z14) {
                    customInfo2.mEncryptLog = z14;
                    i++;
                }
                boolean z15 = customInfo2.mSyncUploadSetupCrashLogs;
                boolean z16 = customInfo.mSyncUploadSetupCrashLogs;
                if (z15 != z16) {
                    customInfo2.mSyncUploadSetupCrashLogs = z16;
                    i++;
                }
                boolean z17 = customInfo2.mSyncUploadLogs;
                boolean z18 = customInfo.mSyncUploadLogs;
                if (z17 != z18) {
                    customInfo2.mSyncUploadLogs = z18;
                    i++;
                }
                int i16 = customInfo2.mMaxCustomLogFilesCount;
                int i17 = customInfo.mMaxCustomLogFilesCount;
                if (i16 != i17) {
                    customInfo2.mMaxCustomLogFilesCount = i17;
                    i++;
                }
                boolean z19 = customInfo2.mOmitJavaCrash;
                boolean z20 = customInfo.mOmitJavaCrash;
                if (z19 != z20) {
                    customInfo2.mOmitJavaCrash = z20;
                    i++;
                }
                int i18 = customInfo2.mLogMaxUploadBytesLimit;
                int i19 = customInfo.mLogMaxUploadBytesLimit;
                if (i18 != i19) {
                    customInfo2.mLogMaxUploadBytesLimit = i19;
                    i++;
                }
                long j = customInfo2.mMaxUploadBytesPerDay;
                long j2 = customInfo.mMaxUploadBytesPerDay;
                if (j != j2) {
                    customInfo2.mMaxUploadBytesPerDay = j2;
                    i++;
                }
                int i20 = customInfo2.mMaxUploadBuiltinLogCountPerDay;
                int i21 = customInfo.mMaxUploadBuiltinLogCountPerDay;
                if (i20 != i21) {
                    customInfo2.mMaxUploadBuiltinLogCountPerDay = i21;
                    i++;
                }
                int i22 = customInfo2.mMaxUploadCustomLogCountPerDay;
                int i23 = customInfo.mMaxUploadCustomLogCountPerDay;
                if (i22 != i23) {
                    customInfo2.mMaxUploadCustomLogCountPerDay = i23;
                    i++;
                }
                int i24 = customInfo2.mMaxCustomLogCountPerTypePerDay;
                int i25 = customInfo.mMaxCustomLogCountPerTypePerDay;
                if (i24 != i25) {
                    customInfo2.mMaxCustomLogCountPerTypePerDay = i25;
                    i++;
                }
                int i26 = customInfo2.mMaxAnrLogCountPerProcess;
                int i27 = customInfo.mMaxAnrLogCountPerProcess;
                if (i26 != i27) {
                    customInfo2.mMaxAnrLogCountPerProcess = i27;
                    if (b.s) {
                        JNIBridge.set(32, ws1.g.a.mMaxAnrLogCountPerProcess);
                    }
                    i++;
                }
                boolean z21 = customInfo2.mCallJavaDefaultHandler;
                boolean z22 = customInfo.mCallJavaDefaultHandler;
                if (z21 != z22) {
                    customInfo2.mCallJavaDefaultHandler = z22;
                    i++;
                }
                boolean z23 = customInfo2.mCallNativeDefaultHandler;
                boolean z24 = customInfo.mCallNativeDefaultHandler;
                if (z23 != z24) {
                    customInfo2.mCallNativeDefaultHandler = z24;
                    i++;
                    if (b.s) {
                        JNIBridge.set(5, ws1.g.a.mCallNativeDefaultHandler);
                    }
                }
                boolean z25 = customInfo2.mDumpUserSolibBuildId;
                boolean z26 = customInfo.mDumpUserSolibBuildId;
                if (z25 != z26) {
                    customInfo2.mDumpUserSolibBuildId = z26;
                    i++;
                    if (b.s) {
                        JNIBridge.set(6, ws1.g.a.mDumpUserSolibBuildId);
                    }
                }
                boolean z27 = customInfo2.mDumpHprofDataForJavaOOM;
                boolean z28 = customInfo.mDumpHprofDataForJavaOOM;
                if (z27 != z28) {
                    customInfo2.mDumpHprofDataForJavaOOM = z28;
                    i++;
                }
                boolean z29 = customInfo2.mRenameFileToDefaultName;
                boolean z30 = customInfo.mRenameFileToDefaultName;
                if (z29 != z30) {
                    customInfo2.mRenameFileToDefaultName = z30;
                    i++;
                }
                boolean z31 = customInfo2.mAutoDeleteOldVersionStats;
                boolean z32 = customInfo.mAutoDeleteOldVersionStats;
                if (z31 != z32) {
                    customInfo2.mAutoDeleteOldVersionStats = z32;
                    i++;
                }
                int i28 = customInfo2.mFdDumpMinLimit;
                int i29 = customInfo.mFdDumpMinLimit;
                if (i28 != i29) {
                    customInfo2.mFdDumpMinLimit = i29;
                    if (b.s) {
                        JNIBridge.set(10, i29);
                    }
                    i++;
                }
                int i30 = customInfo2.mThreadsDumpMinLimit;
                int i31 = customInfo.mThreadsDumpMinLimit;
                if (i30 != i31) {
                    customInfo2.mThreadsDumpMinLimit = i31;
                    if (b.s) {
                        JNIBridge.set(22, i31);
                    }
                    i++;
                }
                int i32 = customInfo2.mInfoUpdateInterval;
                int i33 = customInfo.mInfoUpdateInterval;
                if (i32 != i33) {
                    if (i32 <= 0 && i33 > 0) {
                        ws1.a.m(false);
                    }
                    customInfo2.mInfoUpdateInterval = customInfo.mInfoUpdateInterval;
                    i++;
                }
                int i34 = customInfo2.mInfoSaveFrequency;
                int i35 = customInfo.mInfoSaveFrequency;
                if (i34 != i35) {
                    customInfo2.mInfoSaveFrequency = i35;
                    i++;
                }
                long j3 = customInfo2.mDisableBackgroundSignals;
                long j4 = customInfo.mDisableBackgroundSignals;
                if (j3 != j4) {
                    customInfo2.mDisableBackgroundSignals = j4;
                    if (b.s) {
                        JNIBridge.set(9, j4);
                    }
                    i++;
                }
                boolean z33 = customInfo2.mEnableStatReport;
                boolean z34 = customInfo.mEnableStatReport;
                if (z33 != z34) {
                    customInfo2.mEnableStatReport = z34;
                    if (z34) {
                        e.a();
                    }
                    i++;
                }
                boolean z35 = customInfo2.mEnableStatSyncReport;
                boolean z36 = customInfo.mEnableStatSyncReport;
                if (z35 != z36) {
                    customInfo2.mEnableStatSyncReport = z36;
                    i++;
                }
                boolean z37 = customInfo2.mIsInternational;
                boolean z38 = customInfo.mIsInternational;
                if (z37 != z38) {
                    customInfo2.mIsInternational = z38;
                    if (b.s) {
                        JNIBridge.set(23, z38);
                    }
                    e.m0();
                    xs1.c.c();
                    g.r();
                    i++;
                }
                int i36 = customInfo2.mProductHardcode;
                int i37 = customInfo.mProductHardcode;
                if (i36 != i37) {
                    customInfo2.mProductHardcode = i37;
                    if (b.s) {
                        JNIBridge.set(37, i37);
                    }
                    e.m0();
                    xs1.c.c();
                    g.r();
                    i++;
                }
                boolean z39 = customInfo2.mAutoDetectLifeCycle;
                boolean z40 = customInfo.mAutoDetectLifeCycle;
                if (z39 != z40) {
                    customInfo2.mAutoDetectLifeCycle = z40;
                    if (z40) {
                        String str4 = b.a;
                        xs1.e.c(2, new d(100));
                    }
                    i++;
                }
                boolean z41 = customInfo2.mMonitorBattery;
                boolean z42 = customInfo.mMonitorBattery;
                if (z41 != z42) {
                    customInfo2.mMonitorBattery = z42;
                    e.V(b.a());
                    i++;
                }
                int i38 = customInfo2.mUnexpSubTypes;
                int i39 = customInfo.mUnexpSubTypes;
                if (i38 != i39) {
                    customInfo2.mUnexpSubTypes = i39;
                    i++;
                }
                boolean z43 = customInfo2.mEnableMemoryGroup;
                boolean z44 = customInfo.mEnableMemoryGroup;
                if (z43 != z44) {
                    customInfo2.mEnableMemoryGroup = z44;
                    if (b.s) {
                        JNIBridge.set(35, z44);
                    }
                    i++;
                }
                boolean z45 = customInfo2.mEnableLibcMallocDetail;
                boolean z46 = customInfo.mEnableLibcMallocDetail;
                if (z45 != z46) {
                    customInfo2.mEnableLibcMallocDetail = z46;
                    if (b.s) {
                        JNIBridge.set(36, z46);
                    }
                    i++;
                }
                String str5 = customInfo2.mLibcMallocDetailConfig;
                String str6 = customInfo.mLibcMallocDetailConfig;
                if (str5 != str6) {
                    customInfo2.mLibcMallocDetailConfig = str6;
                    if (b.s) {
                        JNIBridge.set(ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_START, str6);
                    }
                    i++;
                }
                long j5 = customInfo2.mHotLaunchMinIntervalMillis;
                long j6 = customInfo.mHotLaunchMinIntervalMillis;
                if (j5 != j6) {
                    customInfo2.mHotLaunchMinIntervalMillis = j6;
                    i++;
                }
                long j7 = customInfo2.mAnrStackTraceDumpMethod;
                long j8 = customInfo.mAnrStackTraceDumpMethod;
                if (j7 != j8) {
                    customInfo2.mAnrStackTraceDumpMethod = j8;
                    if (b.s) {
                        JNIBridge.set(38, j8);
                    }
                    i++;
                }
                boolean z47 = customInfo2.mAnrTraceWithNativeStack;
                boolean z48 = customInfo.mAnrTraceWithNativeStack;
                if (z47 != z48) {
                    customInfo2.mAnrTraceWithNativeStack = z48;
                    if (b.s) {
                        JNIBridge.set(39, z48);
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public boolean updateUnexpInfo() {
        if (a("updateUnexpInfo")) {
            return false;
        }
        return ws1.a.m(true);
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        versionInfo.getClass();
        synchronized (ws1.g.c) {
            try {
                ws1.g.b = new VersionInfo(versionInfo);
                e.i = null;
                if (b.s) {
                    JNIBridge.set(ExitType.UNEXP_REASON_CRASH_NATIVE, ws1.g.b());
                    JNIBridge.set(110, ws1.g.c());
                    JNIBridge.set(111, ws1.g.d());
                    JNIBridge.set(ExitType.UNEXP_REASON_FREEZER, "260121105210");
                    JNIBridge.cmd(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void uploadCrashLogs() {
        if (a("uploadCrashLogs")) {
            return;
        }
        e.E(false, true);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle) {
        return createInstanceEx(context, str, z, bundle, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle, ICrashClient iCrashClient) {
        CrashApi crashApi = a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        c = bundle.getBoolean("useApplicationContext", true);
        Context contextA = a(context);
        b(contextA);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = true;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z;
        CustomInfo customInfoH = ws1.g.h(customInfo, bundle);
        VersionInfo versionInfoI = ws1.g.i(bundle);
        boolean z2 = bundle.getBoolean("enableJavaLog", true);
        boolean z3 = bundle.getBoolean("enableNativeLog", true);
        boolean z4 = bundle.getBoolean("enableUnexpLog", b.b());
        boolean z5 = bundle.getBoolean("enableANRLog", true);
        CrashApi crashApiCreateInstance = createInstance(contextA, customInfoH, versionInfoI, iCrashClient, z2, z3, z4);
        b.M = z5;
        if (b.s) {
            JNIBridge.set(30, z5);
        }
        if (z3 || z4) {
            if (e.c0()) {
                crashApiCreateInstance.crashSoLoaded();
            } else {
                a.h("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i >= 0 && b.b()) {
            AtomicBoolean atomicBoolean = e.c;
            xs1.e.f(0, new d(410), i * 1000);
        }
        return crashApiCreateInstance;
    }

    public int registerInfoCallback(String str, int i, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i) == 0) {
            return 0;
        }
        return ws1.a.c(str, i, callable, 0L, 0);
    }

    public boolean generateTraces(String str, long j, int i, boolean z) {
        if (a("generateTraces")) {
            return false;
        }
        if (!b.s) {
            a.h("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (j < 0) {
            j = 0;
        }
        return JNIBridge.nativeCmd(19, ((j << 3) | ((long) (i << 1))) | (z ? 1L : 0L), str, null) == 1;
    }

    public int addDumpFile(String str, String str2, int i, Bundle bundle) {
        DumpFileInfo dumpFileInfo = new DumpFileInfo(str, str2, i);
        if (bundle != null) {
            dumpFileInfo.mIsEncrypted = bundle.getBoolean("mIsEncrypted", dumpFileInfo.mIsEncrypted);
            dumpFileInfo.mWriteCategory = bundle.getBoolean("mWriteCategory", dumpFileInfo.mWriteCategory);
            dumpFileInfo.mDeleteAfterDump = bundle.getBoolean("mDeleteAfterDump", dumpFileInfo.mDeleteAfterDump);
        }
        return addDumpFile(dumpFileInfo);
    }

    public void updateVersionInfo(Bundle bundle) {
        bundle.getClass();
        updateVersionInfo(ws1.g.i(bundle));
    }

    public int updateCustomInfo(Bundle bundle) {
        bundle.getClass();
        return updateCustomInfo(ws1.g.h(null, bundle));
    }

    private static void b(Context context) {
        try {
            if (d) {
                return;
            }
            f.e(context);
            ws1.a.a = context.getPackageName();
            d = true;
            a.f("start init crashsdk. version: 3.6.5.3, javaseq: 260121105210, target: release");
        } catch (Throwable th) {
            a(th);
        }
    }

    public boolean generateCustomLog(StringBuffer stringBuffer, String str, Bundle bundle) {
        CustomLogInfo customLogInfo = new CustomLogInfo(stringBuffer, str);
        if (bundle != null) {
            customLogInfo.mAddHeader = bundle.getBoolean("mAddHeader", customLogInfo.mAddHeader);
            customLogInfo.mAddFooter = bundle.getBoolean("mAddFooter", customLogInfo.mAddFooter);
            customLogInfo.mAddLogcat = bundle.getBoolean("mAddLogcat", customLogInfo.mAddLogcat);
            customLogInfo.mUploadNow = bundle.getBoolean("mUploadNow", customLogInfo.mUploadNow);
            customLogInfo.mAddThreadsDump = bundle.getBoolean("mAddThreadsDump", customLogInfo.mAddThreadsDump);
            customLogInfo.mAddBuildId = bundle.getBoolean("mAddBuildId", customLogInfo.mAddBuildId);
            customLogInfo.mDumpFiles = bundle.getStringArrayList("mDumpFiles");
            customLogInfo.mCallbacks = bundle.getStringArrayList("mCallbacks");
            customLogInfo.mCachedInfos = bundle.getStringArrayList("mCachedInfos");
            customLogInfo.mDumpTids = bundle.getIntegerArrayList("mDumpTids");
        }
        return generateCustomLog(customLogInfo);
    }

    private static void a() {
        if (b.p) {
            a.e("Has enabled java log!");
            return;
        }
        AtomicBoolean atomicBoolean = e.c;
        e.T = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new e());
        e.b = System.currentTimeMillis();
        b.p = true;
    }

    private static Context a(Context context) {
        if (context == null) {
            a.h("crashsdk", "context can not be null!");
            throw null;
        }
        if (!c || (context instanceof Application)) {
            return context;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && (applicationContext instanceof Application)) {
            return applicationContext;
        }
        a.h("crashsdk", "Can not get Application context from given context!");
        throw new IllegalArgumentException("Can not get Application context from given context!");
    }

    private static void a(Throwable th) {
        new e().t(Thread.currentThread(), th, true);
    }

    private static boolean a(String str) {
        if (!b.e()) {
            return false;
        }
        a.h("crashsdk", "Can not call '" + str + "' in isolated process!");
        return true;
    }
}
