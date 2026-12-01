package com.aliexpress.component.ahe.view;

import android.content.Context;
import com.ahe.android.hybridengine.view.AHENativeScrollerIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEAHENativeScrollerIndicator extends AHENativeScrollerIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean h;

    public AEAHENativeScrollerIndicator(Context context) {
        super(context);
        this.h = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a);
    }

    public void refreshScrollIndicator(double d, double d2, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353958368")) {
            iSurgeon.surgeon$dispatch("353958368", new Object[]{this, Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.h) {
            d = 1.0d - Math.abs(d);
        }
        super.refreshScrollIndicator(d, d2, i, i2);
    }
}
