package com.taobao.message.kit.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ClientCodeUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String CODE_SEPRATOR = "_";
    private static Random mRandom;

    public static String createClientCode(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964323586")) {
            return (String) iSurgeon.surgeon$dispatch("1964323586", new Object[]{str, Long.valueOf(j12)});
        }
        if (TextUtils.isEmpty(str) || j12 == 0) {
            return null;
        }
        return str + "_" + j12 + "_" + get3RandomIndex();
    }

    public static long get3RandomIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-341070340") ? ((Long) iSurgeon.surgeon$dispatch("-341070340", new Object[0])).longValue() : getRandomInstance().nextInt(90000) + 10000;
    }

    public static Random getRandomInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836084746")) {
            return (Random) iSurgeon.surgeon$dispatch("-836084746", new Object[0]);
        }
        if (mRandom == null) {
            mRandom = new Random();
        }
        return mRandom;
    }
}
