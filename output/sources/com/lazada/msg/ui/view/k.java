package com.lazada.msg.ui.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StateView f48503a;

    public k(StateView stateView) {
        this.f48503a = stateView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80121002")) {
            iSurgeon.surgeon$dispatch("-80121002", new Object[]{this, view});
            return;
        }
        StateView stateView = this.f48503a;
        if (stateView.L != null) {
            stateView.L.onStateActionClick(view, stateView.f48335w);
        }
    }
}
