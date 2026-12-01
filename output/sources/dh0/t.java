package dh0;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174697172")) {
            return ((Long) iSurgeon.surgeon$dispatch("-174697172", new Object[]{context})).longValue();
        }
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    long j12 = memoryInfo.availMem;
                    if (j12 > 0) {
                        return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public static long b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182539841")) {
            return ((Long) iSurgeon.surgeon$dispatch("182539841", new Object[]{context})).longValue();
        }
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    long j12 = memoryInfo.totalMem;
                    if (j12 > 0) {
                        return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }
}
