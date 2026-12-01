package c1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4574a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f4575b;

    public static String a(Context context) {
        try {
            String str = f4574a;
            if (str != null && str.length() > 0) {
                return f4574a;
            }
            if (context == null) {
                return null;
            }
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    f4574a = runningAppProcessInfo.processName;
                }
            }
            return f4574a;
        } catch (Exception e10) {
            e10.toString();
            n.g();
        }
    }

    public static boolean b(Context context) {
        if (f4575b == null) {
            f4575b = Boolean.valueOf(context != null && TextUtils.equals(a(context), context.getPackageName()));
        }
        return f4575b.booleanValue();
    }
}
