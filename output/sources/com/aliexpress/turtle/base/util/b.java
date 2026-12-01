package com.aliexpress.turtle.base.util;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static long a(Context context) {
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
