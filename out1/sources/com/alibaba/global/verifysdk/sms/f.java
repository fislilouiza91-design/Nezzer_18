package com.alibaba.global.verifysdk.sms;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements uk.a.InterfaceC0213a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SMSOTPVerifyFragment f12643a;

    public f(SMSOTPVerifyFragment sMSOTPVerifyFragment) {
        this.f12643a = sMSOTPVerifyFragment;
    }

    @Override // uk.a.InterfaceC0213a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718896038")) {
            iSurgeon.surgeon$dispatch("-718896038", new Object[]{this, str});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            SMSOTPVerifyFragment sMSOTPVerifyFragment = this.f12643a;
            fVar.a(sMSOTPVerifyFragment.getPage(), "forget_phoneno_click", "otp_challenge_verification.forget_phoneno.0", sMSOTPVerifyFragment.getKvMap());
        }
    }
}
