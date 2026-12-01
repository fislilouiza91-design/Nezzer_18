package com.alibaba.global.verifysdk.sms;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SMSOTPVerifyFragment f12644a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SMSOTPVerifyFragment sMSOTPVerifyFragment, long j10) {
        super(j10, 1000L);
        this.f12644a = sMSOTPVerifyFragment;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895840283")) {
            iSurgeon.surgeon$dispatch("895840283", new Object[]{this});
            return;
        }
        SMSOTPVerifyFragment sMSOTPVerifyFragment = this.f12644a;
        tk.e eVar = sMSOTPVerifyFragment.f12615f;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        SMSPageData sMSPageDataC3 = sMSOTPVerifyFragment.c3();
        eVar.f16217a.setText(sMSPageDataC3 != null ? sMSPageDataC3.getSendBtnTxt() : null);
        tk.e eVar2 = sMSOTPVerifyFragment.f12615f;
        if (eVar2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar2.f16217a.setTextColor(SMSOTPVerifyFragment.Z2(sMSOTPVerifyFragment));
        tk.e eVar3 = sMSOTPVerifyFragment.f12615f;
        if (eVar3 != null) {
            eVar3.f16217a.setEnabled(true);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518350381")) {
            iSurgeon.surgeon$dispatch("-1518350381", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        int i10 = (int) (j10 / ((long) 1000));
        SMSOTPVerifyFragment sMSOTPVerifyFragment = this.f12644a;
        tk.e eVar = sMSOTPVerifyFragment.f12615f;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        eVar.f16217a.setText(SMSOTPVerifyFragment.a3(sMSOTPVerifyFragment, i10));
        tk.e eVar2 = sMSOTPVerifyFragment.f12615f;
        if (eVar2 != null) {
            eVar2.f16217a.setTextColor(SMSOTPVerifyFragment.b3(sMSOTPVerifyFragment));
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }
}
