package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SummaryInfoLayout f12451a;

    public q1(SummaryInfoLayout summaryInfoLayout) {
        this.f12451a = summaryInfoLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801597905")) {
            iSurgeon.surgeon$dispatch("-801597905", new Object[]{this, view});
            return;
        }
        SummaryInfoLayout summaryInfoLayout = this.f12451a;
        if (summaryInfoLayout.f12233c != null) {
            BottomSectionView.d(((v) summaryInfoLayout.f12233c).f12482a);
        }
    }
}
