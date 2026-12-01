package com.aliexpress.w.library.page.rebind.fragment;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.rebind.data.RebindWallet;
import hd1.d0;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RebindVerifyFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RebindVerifyFragment rebindVerifyFragment, long j) {
        super(j, 1000L);
        this.a = rebindVerifyFragment;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230327855")) {
            iSurgeon.surgeon$dispatch("-230327855", new Object[]{this});
            return;
        }
        RebindVerifyFragment rebindVerifyFragment = this.a;
        d0 d0Var = rebindVerifyFragment.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        RebindWallet rebindWallet = rebindVerifyFragment.s;
        d0Var.e.setText(rebindWallet != null ? rebindWallet.getResendCodeBtnName() : null);
        d0 d0Var2 = rebindVerifyFragment.o;
        if (d0Var2 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var2.e.setTextColor(rebindVerifyFragment.x3());
        d0 d0Var3 = rebindVerifyFragment.o;
        if (d0Var3 != null) {
            d0Var3.e.setEnabled(true);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077720925")) {
            iSurgeon.surgeon$dispatch("1077720925", new Object[]{this, Long.valueOf(j)});
            return;
        }
        int i = (int) (j / ((long) 1000));
        RebindVerifyFragment rebindVerifyFragment = this.a;
        d0 d0Var = rebindVerifyFragment.o;
        if (d0Var != null) {
            d0Var.e.setText(RebindVerifyFragment.t3(rebindVerifyFragment, i));
        } else {
            i.o("mBinding");
            throw null;
        }
    }
}
