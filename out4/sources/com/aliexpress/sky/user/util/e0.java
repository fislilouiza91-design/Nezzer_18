package com.aliexpress.sky.user.util;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e0 extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static long a = 0;
    public static boolean b = true;

    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089490049")) {
            iSurgeon.surgeon$dispatch("1089490049", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            a = System.currentTimeMillis();
        }
        b = false;
        start();
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555577826")) {
            iSurgeon.surgeon$dispatch("-1555577826", new Object[]{this});
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043239056")) {
            iSurgeon.surgeon$dispatch("-1043239056", new Object[]{this, Long.valueOf(j)});
        }
    }
}
