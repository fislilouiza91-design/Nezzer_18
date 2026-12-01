package com.aliexpress.component.countrypickerv3.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.HierarchyNode;
import com.aliexpress.service.task.task.BusinessResult;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CountrySelectEngine a;
    public final /* synthetic */ HierarchyNode b;
    public final /* synthetic */ CountrySelectEngine.a c;
    public final /* synthetic */ l d;

    public a(CountrySelectEngine countrySelectEngine, HierarchyNode hierarchyNode, CountrySelectEngine.a aVar, l lVar) {
        this.a = countrySelectEngine;
        this.b = hierarchyNode;
        this.c = aVar;
        this.d = lVar;
    }

    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216955081")) {
            iSurgeon.surgeon$dispatch("216955081", new Object[]{this, businessResult});
        } else {
            CountrySelectEngine.a(this.a, businessResult, this.b, this.c, this.d);
        }
    }
}
