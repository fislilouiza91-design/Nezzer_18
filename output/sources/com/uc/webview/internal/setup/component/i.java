package com.uc.webview.internal.setup.component;

import java.util.Random;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f49509a;

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    static {
        long jNextInt;
        int iCurrentTimeMillis = (int) (((((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400) / 60) / 60);
        if (iCurrentTimeMillis < 0 || iCurrentTimeMillis > 23) {
            jNextInt = -1;
        } else if (j.f49541a[iCurrentTimeMillis]) {
            int i12 = iCurrentTimeMillis + 1;
            int i13 = iCurrentTimeMillis + 24;
            while (i12 < i13 && j.f49541a[i12 % 24]) {
                i12++;
            }
            if (i12 != i13) {
                jNextInt = (((((long) i12) * 3600) + ((long) new Random().nextInt(3600))) - (((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400)) * 1000;
            } else {
                jNextInt = -1;
            }
        } else {
            jNextInt = 0;
        }
        f49509a = jNextInt;
    }
}
