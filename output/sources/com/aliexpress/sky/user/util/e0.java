package com.aliexpress.sky.user.util;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e0 extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f40176a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f40177b = true;

    public final void a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089490049")) {
            iSurgeon.surgeon$dispatch("1089490049", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            f40176a = System.currentTimeMillis();
        }
        f40177b = false;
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
    public void onTick(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043239056")) {
            iSurgeon.surgeon$dispatch("-1043239056", new Object[]{this, Long.valueOf(j12)});
        }
    }
}
