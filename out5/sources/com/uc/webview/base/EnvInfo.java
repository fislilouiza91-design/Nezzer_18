package com.uc.webview.base;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.taobao.orange.OConstant;
import com.uc.webview.base.annotations.Reflection;
import com.uc.webview.base.build.CoreType;
import com.uc.webview.export.extension.UCCore;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class EnvInfo {
    private static final Object a = new Object();
    private static volatile Context b;
    private static volatile Context c;
    private static volatile Boolean d;
    private static volatile Pair e;

    public static void b(Context context) {
        if (b != null || context == null) {
            return;
        }
        b = context.getApplicationContext();
        if (c == null || b.equals(c)) {
            return;
        }
        Objects.toString(b);
        Objects.toString(c);
    }

    public static String c() {
        return getContext().getApplicationInfo().nativeLibraryDir;
    }

    public static String d() {
        if (TextUtils.isEmpty(k.a) && b != null) {
            synchronized (k.class) {
                try {
                    if (TextUtils.isEmpty(k.a)) {
                        String strA = w.a("uuid", "");
                        if (TextUtils.isEmpty(strA)) {
                            strA = UUID.randomUUID().toString();
                            v vVarA = w.a();
                            if (vVarA != null) {
                                vVarA.a("uuid", strA).a();
                            }
                        }
                        k.a = strA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k.a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    public static String e() {
        String str;
        if (TextUtils.isEmpty(l.a)) {
            synchronized (l.class) {
                try {
                    if (TextUtils.isEmpty(l.a)) {
                        String stringValue = GlobalSettings.getStringValue(207);
                        if (!TextUtils.isEmpty(stringValue)) {
                            l.a = stringValue;
                        } else if (b != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                str = (String) t.a(OConstant.REFLECT_UTDID, "getUtdid", new Class[]{Context.class}, new Object[]{b});
                                if (TextUtils.isEmpty(str)) {
                                    str = "null";
                                }
                            } catch (Throwable unused) {
                                str = null;
                                try {
                                    Log.d("EnvInfo", "initUtdid reflect failed");
                                    if (TextUtils.isEmpty(null)) {
                                        str = "null";
                                    }
                                } catch (Throwable th) {
                                    TextUtils.isEmpty(null);
                                    throw th;
                                }
                            }
                            Log.d("EnvInfo", "initUtdid:" + str + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            l.a = str;
                            if (!"null".equals(l.a)) {
                                GlobalSettings.setValue(207, l.a);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return l.a;
    }

    public static boolean f() {
        if (b == null) {
            return false;
        }
        switch (b.getPackageName().hashCode()) {
            case -2086095549:
            case 270694045:
            case 1191029559:
            case 1335515207:
            case 1855462465:
            case 2049668591:
                return true;
            default:
                return false;
        }
    }

    public static boolean g() {
        boolean zBooleanValue;
        if (e != null) {
            return ((Boolean) e.first).booleanValue();
        }
        synchronized (a) {
            try {
                if (e == null) {
                    h hVar = new h();
                    e = new Pair(Boolean.valueOf(hVar.a()), hVar.b);
                }
                zBooleanValue = ((Boolean) e.first).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    @Reflection
    public static Context getContext() {
        if (b != null) {
            return b;
        }
        if (c == null) {
            try {
                c = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Throwable unused) {
            }
        }
        Objects.toString(c);
        return c;
    }

    @Reflection
    public static String getProcessName() {
        return j.a;
    }

    public static boolean h() {
        int i = CoreType.CORE_THICK;
        int i2 = CoreType.Type;
        return i == i2 || CoreType.CORE_THICK_7Z == i2 || CoreType.CORE_THICK_ZIP == i2;
    }

    public static String i() {
        if (e != null) {
            return (String) e.second;
        }
        return null;
    }

    @Reflection
    public static boolean is64Bit() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        if (d != null) {
            return d.booleanValue();
        }
        synchronized (a) {
            if (d == null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    zBooleanValue2 = android.taobao.windvane.extra.uc.r.b();
                } else {
                    zBooleanValue2 = false;
                    try {
                        Object objA = t.a("dalvik.system.VMRuntime", "getRuntime", (Class[]) null, (Object[]) null);
                        Boolean bool = objA != null ? (Boolean) t.a(objA, "is64Bit", (Class[]) null, new Object[0]) : null;
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                        } else {
                            String str = Build.CPU_ABI;
                            if (!TextUtils.isEmpty(str) && str.contains("64")) {
                                zBooleanValue2 = true;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                d = Boolean.valueOf(zBooleanValue2);
                StringBuilder sb = new StringBuilder("runningIn: ");
                sb.append(d.booleanValue() ? "64" : "32");
                sb.append("bit");
                Log.d("EnvInfo", sb.toString());
            }
            zBooleanValue = d.booleanValue();
        }
        return zBooleanValue;
    }

    @Reflection
    public static boolean isSupportedCoreVersion(String str, String str2, String str3, String str4, String str5) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        try {
            Log.d(str, "sdkVer: " + str2 + " (minSupportCoreVer: " + str3 + ")");
            Log.d(str, "coreVer: " + str4 + " (minSupportSdkVer: " + str5 + ")");
            int[] iArrA = a(str4);
            int[] iArrA2 = a(str3);
            if (iArrA != null && iArrA2 != null) {
                int i9 = iArrA[0];
                int i10 = iArrA2[0];
                if (i9 >= i10 && (i9 != i10 || ((i5 = iArrA[1]) >= (i6 = iArrA2[1]) && (i5 != i6 || ((i7 = iArrA[2]) >= (i8 = iArrA2[2]) && (i7 != i8 || iArrA[3] >= iArrA2[3])))))) {
                    int[] iArrA3 = a(str2);
                    int[] iArrA4 = a(str5);
                    if (iArrA3 != null && iArrA4 != null) {
                        int i11 = iArrA3[0];
                        int i12 = iArrA4[0];
                        if (i11 >= i12 && (i11 != i12 || ((i = iArrA3[1]) >= (i2 = iArrA4[1]) && (i != i2 || ((i3 = iArrA3[2]) >= (i4 = iArrA4[2]) && (i3 != i4 || iArrA3[3] >= iArrA4[3])))))) {
                            return true;
                        }
                        Log.d(str, "minSupportSdkVer failed");
                    }
                    return false;
                }
                Log.d(str, "minSupportCoreVer failed");
            }
            return false;
        } catch (Throwable th) {
            Log.w(str, "parseVer failed", th);
            return false;
        }
    }

    public static boolean a(Context context) {
        return context == null || (context.getApplicationInfo().flags & UCCore.VERIFY_POLICY_SO_QUICK) != 0;
    }

    public static final int[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 3) {
            return new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3])};
        }
        return null;
    }

    public static String b() {
        if (b != null) {
            return b.getPackageName();
        }
        return null;
    }

    public static String[][] a(ClassLoader classLoader) {
        String strConcat = "com.uc.webview.base.build.NativeLibrariesArm".concat(is64Bit() ? "64" : "32");
        try {
            ClassLoader classLoader2 = t.a;
            return (String[][]) Class.forName(strConcat, true, classLoader).getField("LIBRARIES").get(null);
        } catch (Throwable th) {
            ErrorCode.NATIVE_LIBRARIES_MISSING.report(th);
            return null;
        }
    }
}
