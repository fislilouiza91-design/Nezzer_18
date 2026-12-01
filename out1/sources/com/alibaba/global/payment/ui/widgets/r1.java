package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483265550")) {
            iSurgeon.surgeon$dispatch("1483265550", new Object[]{this, view});
        }
    }
}
