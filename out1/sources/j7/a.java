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
                for (int i10 = 0; i10 < 4; i10++) {
                    jArr[i10] = jArr2[i10];
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        long j10 = jArr[0];
        return new long[]{j10, j10 - ((jArr[1] + jArr[2]) + jArr[3])};
    }

    public static long[] b(Application application, int i10) {
        long[] jArr = new long[3];
        try {
            if (i10 < 0) {
                jArr[0] = 0;
                jArr[1] = 0;
                jArr[2] = 0;
                return jArr;
            }
            Debug.MemoryInfo memoryInfo = ((ActivityManager) application.getSystemService("activity")).getProcessMemoryInfo(new int[]{i10})[0];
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
