package com.aliexpress.adc.ui.impl;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.AdcTabPageFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import rq.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/adc/ui/impl/AdcTabFragment;", "Lcom/aliexpress/adc/ui/impl/page/AdcTabPageFragment;", "<init>", "()V", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcTabFragment extends AdcTabPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.adc.ui.impl.page.AdcTabPageFragment, com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public final void onBindUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404733634")) {
            iSurgeon.surgeon$dispatch("-1404733634", new Object[]{this});
            return;
        }
        super.onBindUI();
        Bundle arguments = getArguments();
        d.b.c(arguments != null ? arguments.getInt("tabIndex") : -1);
    }

    @Override // com.aliexpress.adc.ui.impl.page.AdcPageFragment, com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002168831")) {
            iSurgeon.surgeon$dispatch("-2002168831", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            pp.d.a.f();
        }
    }
}
