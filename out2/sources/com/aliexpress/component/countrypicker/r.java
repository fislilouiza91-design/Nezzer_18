package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectCountryFragment a;

    public r(SelectCountryFragment selectCountryFragment) {
        this.a = selectCountryFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493451383")) {
            iSurgeon.surgeon$dispatch("-493451383", new Object[]{this});
            return;
        }
        SelectCountryFragment selectCountryFragment = this.a;
        if (selectCountryFragment.h <= selectCountryFragment.b.getFirstVisiblePosition()) {
            selectCountryFragment.b.smoothScrollBy(-1, 1);
            selectCountryFragment.b.smoothScrollToPosition(selectCountryFragment.h);
        } else if (selectCountryFragment.h >= selectCountryFragment.b.getLastVisiblePosition()) {
            selectCountryFragment.b.smoothScrollBy(1, 1);
            selectCountryFragment.b.smoothScrollToPosition(selectCountryFragment.h);
        }
    }
}
