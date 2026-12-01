package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardCvvLayout f14609a;

    public x(CardCvvLayout cardCvvLayout) {
        this.f14609a = cardCvvLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256655343")) {
            iSurgeon.surgeon$dispatch("256655343", new Object[]{this, view});
        } else {
            CardCvvLayout.access$100(this.f14609a);
        }
    }
}
