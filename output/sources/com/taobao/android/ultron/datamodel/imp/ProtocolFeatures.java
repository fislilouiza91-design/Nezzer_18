package com.taobao.android.ultron.datamodel.imp;

import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProtocolFeatures {
    public static final BigInteger FEATURE_TAG_ID = new BigInteger("1");
    public static final BigInteger FEATURE_CONTAINER_CACHE = new BigInteger("2");
    public static final BigInteger FEATURE_SIMPLE_POPUP = new BigInteger("4");

    public static BigInteger getMixFeature(BigInteger... bigIntegerArr) {
        BigInteger bigIntegerOr = null;
        if (bigIntegerArr != null && bigIntegerArr.length > 0) {
            int i12 = 0;
            while (i12 < bigIntegerArr.length) {
                bigIntegerOr = i12 == 0 ? bigIntegerArr[i12] : bigIntegerOr.or(bigIntegerArr[i12]);
                i12++;
            }
        }
        return bigIntegerOr;
    }

    public static boolean hasFeature(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger == null || bigInteger2 == null) {
            return false;
        }
        return bigInteger2.equals(bigInteger.and(bigInteger2));
    }

    public static BigInteger removeFeature(BigInteger bigInteger, BigInteger bigInteger2) {
        return (bigInteger == null || bigInteger2 == null || !hasFeature(bigInteger, bigInteger2)) ? bigInteger : bigInteger.xor(bigInteger2);
    }
}
