package com.alipay.alipaysecuritysdk.apdid.attack;

import android.content.Context;
import android.util.Base64;
import b.a;
import b.c;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import o.b;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanAttack {
    public static int CHECK_ALL = -1;
    public static int CHECK_DEBUG = 2;
    public static int CHECK_HOOK = 1;
    public static int CHECK_VIRTUAL = 4;
    public static int MODE_DETAIL = 1;
    public static int MODE_SIMPLE;
    private static volatile ScanAttack mInstance;

    private ScanAttack() {
    }

    public static boolean cy1(Context context) {
        return scanPackage(context, new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGU=", 2)));
    }

    public static boolean cy2(Context context) {
        context.getFilesDir();
        try {
            throw new Exception("凸一_一凸");
        } catch (Exception e12) {
            e12.getMessage();
            boolean z12 = false;
            int i12 = 0;
            for (StackTraceElement stackTraceElement : e12.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("Y29tLmFuZHJvaWQuaW50ZXJuYWwub3MuWnlnb3RlSW5pdA==", 2))) && (i12 = i12 + 1) == 2) {
                    z12 = true;
                }
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGUuTVMkMg==", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("aW52b2tlZA==", 2)))) {
                    z12 = true;
                }
            }
            return z12;
        }
    }

    public static boolean cy3(Context context) {
        Class<?> clsLoadClass;
        context.getFilesDir();
        try {
            clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGUuU3Vic3RyYXRlQ2xhc3NMb2FkZXI=", 2)));
        } catch (Exception unused) {
            clsLoadClass = null;
        }
        return clsLoadClass != null;
    }

    public static ScanAttack getInstance() {
        if (mInstance == null) {
            synchronized (ScanAttack.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new ScanAttack();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    public static JSONArray methodToNative() {
        a aVar = new a(2);
        for (c.a aVar2 : c.f5521a) {
            try {
                String str = aVar2.f5522a;
                String str2 = aVar2.f5523b;
                if (Modifier.isNative(Class.forName(str).getMethod(str2, aVar2.f5524c).getModifiers())) {
                    aVar.b("native", aVar2.f5522a + "#" + str2);
                }
            } catch (Exception e12) {
                b.e("SEC_SDK-tool", e12);
            }
        }
        return aVar.a();
    }

    public static boolean scanPackage(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).packageName.equals(str);
        } catch (Exception e12) {
            e12.getMessage();
            return false;
        }
    }

    public static String vir1(Context context) {
        try {
            String str = new String(Base64.decode("L2RhdGEvZGF0YS8=", 2));
            String str2 = new String(Base64.decode("L2RhdGEvdXNlci8=", 2));
            String packageName = context.getPackageName();
            String absolutePath = context.getFilesDir().getAbsolutePath();
            if (absolutePath.startsWith(str2) && !absolutePath.substring(absolutePath.indexOf(47, str2.length()) + 1).startsWith(packageName)) {
                absolutePath = "^^^".concat(absolutePath);
            }
            return (!absolutePath.startsWith(str) || absolutePath.substring(str.length()).startsWith(packageName)) ? absolutePath : "^^^".concat(absolutePath);
        } catch (Exception e12) {
            b.e("SEC_SDK-tool", e12);
            return "";
        }
    }

    public static boolean xp1(Context context) {
        return scanPackage(context, new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=", 2)));
    }

    public static boolean xp2(Context context) {
        context.getFilesDir();
        try {
            throw new Exception("凸一_一凸");
        } catch (Exception e12) {
            e12.getMessage();
            boolean z12 = false;
            for (StackTraceElement stackTraceElement : e12.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("bWFpbg==", 2)))) {
                    z12 = true;
                }
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("aGFuZGxlSG9va2VkTWV0aG9k", 2)))) {
                    z12 = true;
                }
            }
            return z12;
        }
    }

    public static String xp3(Context context) {
        context.getFilesDir();
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRIZWxwZXJz", 2))).getDeclaredField(new String(Base64.decode("ZmllbGRDYWNoZQ==", 2)));
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(null);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(map.keySet());
            return new JSONArray((Collection) arrayList).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String xp4(Context context) {
        context.getFilesDir();
        a aVar = new a(1);
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))).getDeclaredField(new String(Base64.decode("c0hvb2tlZE1ldGhvZENhbGxiYWNrcw==", 2)));
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(null);
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2UkQ29weU9uV3JpdGVTb3J0ZWRTZXQ=", 2)));
            Method declaredMethod = clsLoadClass.getDeclaredMethod(new String(Base64.decode("Z2V0U25hcHNob3Q=", 2)), new Class[0]);
            for (Map.Entry entry : map.entrySet()) {
                Member member = (Member) entry.getKey();
                Object value = entry.getValue();
                String strA = c.a(member.toString());
                if (!"".equals(strA) && clsLoadClass.isInstance(value)) {
                    for (Object obj : (Object[]) declaredMethod.invoke(value, new Object[0])) {
                        String[] strArrSplit = obj.getClass().getClassLoader().toString().split("\"");
                        if (strArrSplit.length > 1) {
                            aVar.b(strArrSplit.length > 1 ? strArrSplit[1] : "", strA);
                        }
                    }
                }
            }
            JSONArray jSONArrayA = aVar.a();
            JSONArray jSONArrayMethodToNative = methodToNative();
            if (jSONArrayA == null) {
                if (jSONArrayMethodToNative != null) {
                    return jSONArrayMethodToNative.toString();
                }
                return null;
            }
            if (jSONArrayMethodToNative != null) {
                for (int i12 = 0; i12 < jSONArrayMethodToNative.length(); i12++) {
                    jSONArrayA.put(jSONArrayMethodToNative.getJSONObject(i12));
                }
            }
            return jSONArrayA.toString();
        } catch (Exception unused) {
        }
    }
}
