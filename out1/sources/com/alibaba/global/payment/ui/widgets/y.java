package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardCvvLayout f12497a;

    public y(CardCvvLayout cardCvvLayout) {
        this.f12497a = cardCvvLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753448498")) {
            iSurgeon.surgeon$dispatch("-1753448498", new Object[]{this, view});
        } else {
            try {
                this.f12497a.f11967g.a();
            } catch (Exception unused) {
            }
        }
    }
}
