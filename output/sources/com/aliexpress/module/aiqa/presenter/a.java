package com.aliexpress.module.aiqa.presenter;

import bg0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QAFollowPresenter f28385a;

    public a(QAFollowPresenter qAFollowPresenter) {
        this.f28385a = qAFollowPresenter;
    }

    @Override // bg0.c
    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041291022")) {
            iSurgeon.surgeon$dispatch("2041291022", new Object[]{this});
        }
    }

    @Override // bg0.c
    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529532063")) {
            iSurgeon.surgeon$dispatch("529532063", new Object[]{this});
            return;
        }
        QAFollowPresenter qAFollowPresenter = this.f28385a;
        qAFollowPresenter.f28378c.postDelayed(qAFollowPresenter.f28379d, 300L);
        qAFollowPresenter.c();
    }
}
