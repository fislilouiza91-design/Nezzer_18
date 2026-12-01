package com.alibaba.global.payment.ui.widgets;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l1 implements DialogInterface.OnCancelListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f12382a;

    public l1(m1 m1Var) {
        this.f12382a = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164530450")) {
            iSurgeon.surgeon$dispatch("164530450", new Object[]{this, dialogInterface});
            return;
        }
        AddCardView.n nVar = this.f12382a.f12388c;
        if (nVar != null) {
            nVar.a();
        }
    }
}
