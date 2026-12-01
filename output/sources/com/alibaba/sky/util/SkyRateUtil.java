package com.alibaba.sky.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SkyRateUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f14898a = new Random();

    public enum Rate {
        IMAGE_RECODE(100),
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

    public static boolean a(Rate rate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292259049")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1292259049", new Object[]{rate})).booleanValue();
        }
        return rate.getRate() > 0 && f14898a.nextInt(10000) / rate.getRate() == 0;
    }
}
