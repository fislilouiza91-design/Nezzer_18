package ws1;

import aa0.z0;
import android.os.Bundle;
import android.os.Environment;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.CustomInfo;
import com.uc.crashsdk.export.ExitType;
import com.uc.crashsdk.export.VersionInfo;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public static CustomInfo a;
    public static VersionInfo b;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static final Object c = new Object();
    public static final Object h = new Object();

    public static boolean a() {
        CustomInfo customInfo = a;
        return customInfo == null || customInfo.mDebug;
    }

    public static String b() {
        if (xs1.f.l(b.mVersion)) {
            return a.e();
        }
        String str = b.mVersion;
        return (str == null || !str.contains("_")) ? str : str.replaceAll("_", "-");
    }

    public static String c() {
        return xs1.f.l(b.mSubVersion) ? "release" : b.mSubVersion;
    }

    public static String d() {
        ZipFile zipFile;
        Throwable th;
        if (!xs1.f.l(b.mBuildId)) {
            String str = b.mBuildId;
            return (str == null || !str.contains("_")) ? str : str.replaceAll("_", "-");
        }
        String str2 = d;
        if (str2 != null) {
            return str2;
        }
        try {
            zipFile = new ZipFile(xs1.f.c);
            try {
                d = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                l7.a.d("version unique build id: " + d);
            } catch (Throwable th2) {
                th = th2;
                try {
                    d = "";
                    xs1.f.h(false, th);
                    return d;
                } finally {
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            zipFile = null;
            th = th3;
        }
        return d;
    }

    public static String e() {
        if (e == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(xs1.f.b);
            char c2 = File.separatorChar;
            sb.append(c2);
            e = z0.b(sb, a.mTagFilesFolderName, c2);
        }
        return e;
    }

    public static String f() {
        if (f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(xs1.f.b);
            char c2 = File.separatorChar;
            sb.append(c2);
            f = z0.b(sb, a.mCrashLogsFolderName, c2);
        }
        return f;
    }

    public static String g() {
        String path;
        if (g == null) {
            if (xs1.f.l(a.mLogsBackupPathName)) {
                if (b.e()) {
                    path = "/sdcard";
                } else {
                    try {
                        path = Environment.getExternalStorageDirectory().getPath();
                    } catch (Throwable th) {
                        xs1.f.h(false, th);
                        path = "/sdcard";
                    }
                }
                StringBuilder sbA = m0.b.a(path);
                char c2 = File.separatorChar;
                sbA.append(c2);
                g = z0.b(sbA, a.mCrashLogsFolderName, c2);
            } else {
                String strTrim = a.mLogsBackupPathName.trim();
                String str = File.separator;
                if (!strTrim.endsWith(str)) {
                    strTrim = android.taobao.windvane.jsbridge.api.d.b(strTrim, str);
                }
                g = strTrim;
            }
        }
        return g;
    }

    public static CustomInfo h(CustomInfo customInfo, Bundle bundle) {
        if (customInfo == null) {
            CustomInfo customInfo2 = a;
            customInfo = customInfo2 == null ? new CustomInfo() : new CustomInfo(customInfo2);
        }
        Field[] fields = customInfo.getClass().getFields();
        for (String str : bundle.keySet()) {
            for (Field field : fields) {
                if (field.getName().equals(str)) {
                    Object obj = bundle.get(str);
                    try {
                        field.set(customInfo, obj);
                    } catch (Exception e2) {
                        xs1.f.h(false, e2);
                        StringBuilder sbA = androidx.appcompat.view.a.a("Field ", str, " must be a ");
                        sbA.append(field.getType().getName());
                        sbA.append(", but give a ");
                        sbA.append(obj != null ? obj.getClass().getName() : "(null)");
                        throw new IllegalArgumentException(sbA.toString());
                    }
                }
            }
        }
        return customInfo;
    }

    public static VersionInfo i(Bundle bundle) {
        VersionInfo versionInfo = b;
        VersionInfo versionInfo2 = versionInfo == null ? new VersionInfo() : new VersionInfo(versionInfo);
        String string = bundle.getString("mVersion");
        if (!xs1.f.l(string)) {
            versionInfo2.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!xs1.f.l(string2)) {
            versionInfo2.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!xs1.f.l(string3)) {
            versionInfo2.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!xs1.f.l(string4)) {
            a.b = string4;
            if (b.s) {
                JNIBridge.nativeSet(24, 1L, a.b, null);
            }
        }
        return versionInfo2;
    }

    public static void j() {
        String str = b.a;
        b.y(f());
        b.y(e());
        if (a.mBackupLogs) {
            File file = new File(g());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    public static boolean k(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static void l(CustomInfo customInfo) {
        if (customInfo.mZippedLogExtension == null) {
            customInfo.mZippedLogExtension = "";
        }
        if (customInfo.mZippedLogExtension.equals(".tmp")) {
            throw new IllegalArgumentException("mZippedLogExtension can not be '.tmp'!");
        }
        if (customInfo.mOmitJavaCrash) {
            customInfo.mCallJavaDefaultHandler = false;
        }
        if (customInfo.mOmitNativeCrash) {
            customInfo.mCallNativeDefaultHandler = false;
        }
        if (e.g == -1) {
            String str = b.a;
            e.g = e.g0("debug.crs.".concat(AgooConstants.MESSAGE_LOCAL));
        }
        long j = e.g;
        if (j >= 1) {
            customInfo.mMaxBuiltinLogFilesCount = 200;
            customInfo.mMaxCustomLogFilesCount = 100;
            customInfo.mMaxUploadBytesPerDay = 268435456L;
            customInfo.mMaxUploadBuiltinLogCountPerDay = 2000;
            customInfo.mMaxUploadCustomLogCountPerDay = 2000;
            customInfo.mMaxCustomLogCountPerTypePerDay = 100;
            customInfo.mMaxAnrLogCountPerProcess = 100;
            customInfo.mAnrTraceStrategy = 2;
            if (j >= 2) {
                customInfo.mSyncUploadSetupCrashLogs = true;
                customInfo.mSyncUploadLogs = true;
                if (j >= 3) {
                    customInfo.mBackupLogs = true;
                    customInfo.mPrintStackInfos = true;
                    customInfo.mDebug = true;
                }
            }
        }
    }

    public static void m() {
        String str;
        JNIBridge.set(23, a.mIsInternational);
        JNIBridge.set(37, a.mProductHardcode);
        if (b.g0) {
            JNIBridge.set(34, true);
        }
        if (e.d) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, a.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, a.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(b.a());
        JNIBridge.set(2, b.b());
        synchronized (a.c) {
            try {
                for (String str2 : a.d) {
                    JNIBridge.nativeAddHeaderInfo(str2, (String) a.c.get(str2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a.v();
        a.w();
        a.y();
        JNIBridge.set(ExitType.UNEXP_REASON_INITIALIZATION_FAILURE, a.a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, a.mThreadsDumpMinLimit);
        JNIBridge.set(ThreadSwitcher.WHAT_HITCH_RATE, a.e());
        if (a.g == -1) {
            a.B();
        }
        JNIBridge.set(33, a.g);
        if (b.s) {
            JNIBridge.nativeSet(24, 1L, a.b, null);
        }
        if (b.s) {
            JNIBridge.nativeSet(27, b.I, AgooConstants.ACK_PACK_NULL, null);
            JNIBridge.set(30, b.M);
        }
        if (b.s && (str = b.d0) != null) {
            JNIBridge.set(129, str);
        }
        if (b.s && xs1.f.g) {
            JNIBridge.set(123, xs1.f.e);
            JNIBridge.set(124, xs1.f.f);
        }
    }
}
