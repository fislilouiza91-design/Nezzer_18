package com.alibaba.sky.util;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SkyRateUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Random a = new Random();

    public enum Rate {
        IMAGE_RECODE(100),
        IMAGE_RECODE_ERR_B(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL),
        IMAGE_RECODE_ERR_A(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL),
        RATE_1(1),
        RATE_10(10),
        RATE_100(100),
        RATE_1000(SecExceptionCode.SEC_ERROR_ATLAS_ENC);

        int rate;

        Rate(int i) {
            this.rate = i;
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
        return rate.getRate() > 0 && a.nextInt(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL) / rate.getRate() == 0;
    }
}
