package com.uc.webview.internal.setup.component;

import java.util.Random;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i {
    public static final long a;

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    static {
        long jNextInt;
        int iCurrentTimeMillis = (int) (((((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400) / 60) / 60);
        if (iCurrentTimeMillis < 0 || iCurrentTimeMillis > 23) {
            jNextInt = -1;
        } else if (j.a[iCurrentTimeMillis]) {
            int i = iCurrentTimeMillis + 1;
            int i2 = iCurrentTimeMillis + 24;
            while (i < i2 && j.a[i % 24]) {
                i++;
            }
            if (i != i2) {
                jNextInt = (((((long) i) * 3600) + ((long) new Random().nextInt(3600))) - (((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400)) * 1000;
            } else {
                jNextInt = -1;
            }
        } else {
            jNextInt = 0;
        }
        a = jNextInt;
    }
}
