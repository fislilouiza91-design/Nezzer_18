package com.alibaba.global.verifysdk.password;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements uk.a.InterfaceC0213a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f12610a;

    public h(f fVar) {
        this.f12610a = fVar;
    }

    @Override // uk.a.InterfaceC0213a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257118483")) {
            iSurgeon.surgeon$dispatch("-257118483", new Object[]{this, str});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            f fVar2 = this.f12610a;
            fVar.a(fVar2.getPage(), "PW_challenge_forget_pw_click", a0.b(new StringBuilder(), fVar2.f12609k, ".forget_pw.0"), fVar2.getKvMap());
        }
    }
}
