package j7;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Debug;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static long[] a() {
        long[] jArr = new long[4];
        try {
            Method method = Class.forName("android.os.Process").getMethod("readProcLines", String.class, String[].class, long[].class);
            long[] jArr2 = {30, -30, 0, 0};
            Object[] objArr = {"/proc/meminfo", new String[]{"MemTotal:", "MemFree:", "Buffers:", "Cached:"}, jArr2};
            if (method != null) {
                method.invoke(null, objArr);
                for (int i12 = 0; i12 < 4; i12++) {
                    jArr[i12] = jArr2[i12];
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        long j12 = jArr[0];
        return new long[]{j12, j12 - ((jArr[1] + jArr[2]) + jArr[3])};
    }

    public static long[] b(Application application, int i12) {
        long[] jArr = new long[3];
        try {
            if (i12 < 0) {
                jArr[0] = 0;
                jArr[1] = 0;
                jArr[2] = 0;
                return jArr;
            }
            Debug.MemoryInfo memoryInfo = ((ActivityManager) application.getSystemService("activity")).getProcessMemoryInfo(new int[]{i12})[0];
            jArr[0] = memoryInfo.dalvikPss;
            jArr[1] = memoryInfo.nativePss;
            jArr[2] = memoryInfo.getTotalPss();
            return jArr;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return jArr;
        }
    }
}
