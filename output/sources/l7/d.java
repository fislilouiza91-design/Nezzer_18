package l7;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.os.l;
import java.io.FileInputStream;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f60598a;

    public static boolean a() throws Throwable {
        FileInputStream fileInputStream;
        int i12;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Application application = b.f60594a;
        if (application == null) {
            return false;
        }
        if (TextUtils.isEmpty(f60598a)) {
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream2 = null;
            str = null;
            String str = null;
            try {
                fileInputStream = new FileInputStream(l.c(Process.myPid(), "/proc/", "/cmdline"));
                try {
                    i12 = fileInputStream.read(bArr);
                    try {
                        fileInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    i12 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
            String strTrim = i12 > 0 ? new String(bArr, 0, i12).trim() : null;
            if (TextUtils.isEmpty(strTrim) && application != null) {
                String str2 = f60598a;
                if (str2 != null) {
                    str = str2;
                } else {
                    int iMyPid = Process.myPid();
                    ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                    if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                            if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                                f60598a = runningAppProcessInfo.processName;
                                break;
                            }
                        }
                        str = f60598a;
                    }
                }
                strTrim = str;
            }
            f60598a = strTrim;
        }
        String str3 = f60598a;
        return !TextUtils.isEmpty(str3) && str3.equals(b.f60594a.getPackageName());
    }
}
