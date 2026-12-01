package com.aliexpress.w.library.page.open.fragment;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OpenWalletVerifySMSCodeFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment, long j) {
        super(j, 1000L);
        this.a = openWalletVerifySMSCodeFragment;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636783532")) {
            iSurgeon.surgeon$dispatch("636783532", new Object[]{this});
            return;
        }
        OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment = this.a;
        b0 b0Var = openWalletVerifySMSCodeFragment.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var.b.setText(openWalletVerifySMSCodeFragment.v3());
        b0 b0Var2 = openWalletVerifySMSCodeFragment.n;
        if (b0Var2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var2.b.setTextColor(openWalletVerifySMSCodeFragment.w3());
        b0 b0Var3 = openWalletVerifySMSCodeFragment.n;
        if (b0Var3 != null) {
            b0Var3.b.setEnabled(true);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111065054")) {
            iSurgeon.surgeon$dispatch("-1111065054", new Object[]{this, Long.valueOf(j)});
            return;
        }
        int i = (int) (j / ((long) 1000));
        OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment = this.a;
        b0 b0Var = openWalletVerifySMSCodeFragment.n;
        if (b0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        b0Var.b.setText(OpenWalletVerifySMSCodeFragment.s3(openWalletVerifySMSCodeFragment, i));
        b0 b0Var2 = openWalletVerifySMSCodeFragment.n;
        if (b0Var2 != null) {
            b0Var2.b.setTextColor(OpenWalletVerifySMSCodeFragment.t3(openWalletVerifySMSCodeFragment));
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }
}
