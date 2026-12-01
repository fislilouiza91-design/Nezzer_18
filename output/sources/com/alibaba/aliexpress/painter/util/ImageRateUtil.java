package com.alibaba.aliexpress.painter.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ImageRateUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f10072a = new Random();

    public enum Rate {
        IMAGE_RECODE(1000),
        IMAGE_DECIDE_URL(3000),
        IMAGE_RECODE_ERR_B(10000),
        IMAGE_RECODE_ERR_A(10000),
        RATE_1(1),
        RATE_10(10),
        RATE_100(100),
        RATE_1000(1000);

        int rate;

        Rate(int i12) {
            this.rate = i12;
        }

        public int getRate() {
            return this.rate;
        }
    }

    public static boolean a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122154296")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2122154296", new Object[]{Integer.valueOf(i12)})).booleanValue();
        }
        return i12 > 0 && f10072a.nextInt(1000) < i12;
    }

    public static boolean b(Rate rate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165800814")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1165800814", new Object[]{rate})).booleanValue();
        }
        return rate.getRate() > 0 && f10072a.nextInt(10000) / rate.getRate() == 0;
    }
}
