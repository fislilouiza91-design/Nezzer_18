package com.aliexpress.common.module.base.mvp;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PresenterProviders$1 implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void r(x xVar, Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058928702")) {
            iSurgeon.surgeon$dispatch("-2058928702", new Object[]{this, xVar, event});
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            throw null;
        }
    }
}
