package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324384769")) {
            iSurgeon.surgeon$dispatch("-1324384769", new Object[]{this, str, str2});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        iGalaxyComponent.writeFields("invoiceAddressId", str);
        iGalaxyComponent.writeFields("invoiceType", str2);
        this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "invoice")));
    }

    public final boolean b() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295845776")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-295845776", new Object[]{this})).booleanValue();
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        JSONObject fields = iGalaxyComponent.getFields();
        Integer numH = (fields == null || (string = fields.getString("invoiceStatus")) == null) ? null : s.h(string);
        JSONObject fields2 = iGalaxyComponent.getFields();
        String string2 = fields2 != null ? fields2.getString("invoice") : null;
        return numH != null && numH.intValue() == 1 && (string2 == null || w.E(string2));
    }
}
