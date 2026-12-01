package c1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6246a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f6247b;

    public static String a(Context context) {
        try {
            String str = f6246a;
            if (str != null && str.length() > 0) {
                return f6246a;
            }
            if (context == null) {
                return null;
            }
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    f6246a = runningAppProcessInfo.processName;
                }
            }
            return f6246a;
        } catch (Exception e12) {
            e12.toString();
            n.g();
        }
    }

    public static boolean b(Context context) {
        if (f6247b == null) {
            f6247b = Boolean.valueOf(context != null && TextUtils.equals(a(context), context.getPackageName()));
        }
        return f6247b.booleanValue();
    }
}
