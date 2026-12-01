package com.aliexpress.component.countrypickerv3.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CountrySelectEngine a;
    public final /* synthetic */ String b;

    public b(CountrySelectEngine countrySelectEngine, String str) {
        this.a = countrySelectEngine;
        this.b = str;
    }

    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120704888")) {
            iSurgeon.surgeon$dispatch("-1120704888", new Object[]{this, businessResult});
            return;
        }
        CountrySelectEngine countrySelectEngine = this.a;
        if (i.a(this.b, countrySelectEngine.q)) {
            CountrySelectEngine.b(countrySelectEngine, businessResult);
        }
    }
}
