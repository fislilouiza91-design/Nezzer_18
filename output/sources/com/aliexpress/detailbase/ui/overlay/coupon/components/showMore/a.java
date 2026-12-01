package com.aliexpress.detailbase.ui.overlay.coupon.components.showMore;

import android.view.View;
import b.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventCenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27245a = new a();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806670871")) {
            iSurgeon.surgeon$dispatch("1806670871", new Object[]{this, view});
        } else {
            b.b("showMore", 1, EventCenter.b());
        }
    }
}
