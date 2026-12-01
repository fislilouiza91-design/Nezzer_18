package com.aliexpress.adc.ui.impl;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import pp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/adc/ui/impl/AdcFragment;", "Lcom/aliexpress/adc/ui/impl/page/AdcPageFragment;", "<init>", "()V", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcFragment extends AdcPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.adc.ui.impl.page.AdcPageFragment, com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2033611338")) {
            iSurgeon.surgeon$dispatch("2033611338", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            d.a.f();
        }
    }
}
