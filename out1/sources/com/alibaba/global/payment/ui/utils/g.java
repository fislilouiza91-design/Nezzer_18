package com.alibaba.global.payment.ui.utils;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061296194")) {
            iSurgeon.surgeon$dispatch("2061296194", new Object[]{this, Boolean.TRUE});
        } else {
            System.currentTimeMillis();
            start();
        }
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031882755")) {
            iSurgeon.surgeon$dispatch("-2031882755", new Object[]{this});
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920056399")) {
            iSurgeon.surgeon$dispatch("-920056399", new Object[]{this, Long.valueOf(j10)});
        }
    }
}
