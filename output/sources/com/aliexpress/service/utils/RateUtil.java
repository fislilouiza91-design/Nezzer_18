package com.aliexpress.service.utils;

import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class RateUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f39279a = new Random();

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
}
