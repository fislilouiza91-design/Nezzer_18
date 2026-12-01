package com.aliexpress.component.countrypicker;

import com.alibaba.felin.core.toolbar.FakeActionBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q implements FakeActionBar.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectCountryFragment a;

    public q(SelectCountryFragment selectCountryFragment) {
        this.a = selectCountryFragment;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5182851")) {
            iSurgeon.surgeon$dispatch("5182851", new Object[]{this});
            return;
        }
        SelectCountryFragment selectCountryFragment = this.a;
        if (selectCountryFragment.isAlive()) {
            selectCountryFragment.getActivity().onBackPressed();
        }
    }
}
