package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import android.os.Process;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UserTrackMethodJniBridge {
    private static Context a;
    private static String b;
    private static volatile int c;
    private static volatile int d;
    private static volatile int e;
    private static volatile int f;
    private static Class g;
    private static Class h;
    private static Class i;
    private static Constructor j;
    private static Method k;
    private static Method l;
    private static Method m;
    private static Method n;
    private static String o;
    private static final char[] p = "0123456789abcdef".toCharArray();

    private static String a() {
        String str = o;
        if (str != null) {
            return str;
        }
        try {
            o = a.a(new File(a.getDir("SGLib", 0), ".mwua"));
        } catch (Exception unused) {
        }
        if (o == null) {
            o = InitSecurityBridge.BLANK_STRING;
        }
        return o;
    }

    public static void addCustomRecord(String str, int i2, String str2, String str3, String str4, Map<String, String> map) {
        Object objInvoke;
        Object objInvoke2;
        if (utAvaiable() == 0 || str == null || str.length() == 0) {
            return;
        }
        try {
            Map map2 = (Map) k.invoke(j.newInstance(str, Integer.valueOf(i2), str2, str3, str4, map), new Object[0]);
            if (map2 != null && !map2.isEmpty() && (objInvoke = l.invoke(h, new Object[0])) != null && (objInvoke2 = m.invoke(objInvoke, new Object[0])) != null) {
                n.invoke(objInvoke2, map2);
            }
        } catch (Exception unused) {
        }
    }

    public static int addUtRecord(String str, int i2, int i3, String str2, long j2, String str3, String str4, String str5, String str6, String str7) {
        if (utAvaiable() != 0 && str != null && str.length() != 0) {
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            try {
                String strValueOf = String.valueOf(i2);
                HashMap map = new HashMap();
                map.put("plugin", String.valueOf(i3));
                map.put("pid", String.valueOf(Process.myPid()));
                map.put(InitSecurityBridge.ARGS_TID, String.valueOf(Thread.currentThread().getId()));
                map.put("time", String.valueOf(j2));
                if (d == 0) {
                    c = e.b(a) ? 1 : 0;
                    d = 1;
                }
                map.put("ui", String.valueOf(c));
                map.put("sid", b());
                map.put("uuid", c());
                map.put("msg", a(str3));
                map.put("rsv1", a(str4));
                map.put("rsv2", a(str5));
                map.put("rsv3", a(str6));
                map.put("rsv4", a(str7));
                map.put("mwua", a());
                addCustomRecord("Page_SecurityGuardSDK", 19997, str, str2, strValueOf, map);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private static synchronized String b() {
        String str;
        try {
            String str2 = b;
            if (str2 == null || str2.length() == 0) {
                b = c();
            }
            str = b;
        } catch (Throwable th) {
            throw th;
        }
        return str.substring(0, str.length() / 8);
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = p;
            cArr[i3] = cArr2[(b2 & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    private static String c() {
        try {
            String string = UUID.randomUUID().toString();
            String strValueOf = String.valueOf(System.nanoTime());
            return bytesToHex(MessageDigest.getInstance("SHA-1").digest((string + strValueOf).getBytes("UTF-8")));
        } catch (Exception unused) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public static String getStackTrace(int i2, int i3) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0 || i2 <= 0 || i3 <= 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < stackTrace.length && i4 < i3 && sb.length() < i2; i5++) {
            if (i5 > 1) {
                i4++;
                StackTraceElement stackTraceElement = stackTrace[i5];
                sb.append(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName());
                if (i5 < stackTrace.length - 1) {
                    sb.append("#");
                }
            }
        }
        return sb.toString();
    }

    public static void init(Context context) {
        if (context != null) {
            a = context;
        }
    }

    public static int utAvaiable() {
        if (f == 0) {
            synchronized (UserTrackMethodJniBridge.class) {
                try {
                    if (f == 0) {
                        try {
                            g = UTOriginalCustomHitBuilder.class;
                            int i2 = UTAnalytics.a;
                            h = UTAnalytics.class;
                            int i3 = UTTracker.PAGE_STATUS_CODE_302;
                            i = UTTracker.class;
                            j = g.getConstructor(String.class, Integer.TYPE, String.class, String.class, String.class, Map.class);
                            k = g.getMethod("build", new Class[0]);
                            l = h.getMethod("getInstance", new Class[0]);
                            m = h.getMethod("getDefaultTracker", new Class[0]);
                            n = i.getMethod("send", Map.class);
                            e = 1;
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                        f = 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    private static String a(String str) {
        if (str == null || str.length() == 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
