package com.aliexpress.component.photopicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300400267")) {
            iSurgeon.surgeon$dispatch("-300400267", new Object[]{this, view});
        }
    }
}
