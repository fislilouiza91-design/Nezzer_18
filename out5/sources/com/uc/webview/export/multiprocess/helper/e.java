package com.uc.webview.export.multiprocess.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e {
    public static WeakReference a;

    public static Context a() {
        WeakReference weakReference = a;
        if (weakReference == null) {
            return null;
        }
        return (Context) weakReference.get();
    }

    public static void a(String str, String str2) {
        Context contextA = a();
        if (contextA == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextA.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable th) {
            d.a("u4proc.Utils", "SharedPreferences.putString(%s, %s) failure", str, str2, th);
        }
    }

    public static void a(String str, boolean z) {
        Context contextA = a();
        if (contextA == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextA.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        } catch (Throwable th) {
            d.a("u4proc.Utils", "SharedPreferences.putBoolean(%s, %b) failure", str, Boolean.valueOf(z), th);
        }
    }

    public static String a(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Throwable unused) {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }
    }

    public static String a(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        if (bundle == null) {
            sb.append("null");
        } else {
            sb.append('[');
            for (String str : bundle.keySet()) {
                sb.append(str);
                sb.append('=');
                sb.append(bundle.get(str));
                sb.append(", ");
            }
            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String a(ParcelFileDescriptor[] parcelFileDescriptorArr) {
        if (parcelFileDescriptorArr == null) {
            return "null";
        }
        int length = parcelFileDescriptorArr.length - 1;
        if (length == -1) {
            return "[fd: null]";
        }
        StringBuilder sb = new StringBuilder("[fd: ");
        int i = 0;
        while (true) {
            sb.append(parcelFileDescriptorArr[i].getFd());
            if (i == length) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            i++;
        }
    }

    public static String a(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return "[fd: null]";
        }
        return "[fd: " + parcelFileDescriptor.getFd() + "]";
    }
}
