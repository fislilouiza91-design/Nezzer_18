package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.order.viewmodel.s
    public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1349841991") ? ((Boolean) iSurgeon.surgeon$dispatch("1349841991", new Object[]{this, iGalaxyComponent})).booleanValue() : kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_om_notice_std");
    }

    @Override // com.aliexpress.android.order.viewmodel.s
    @NotNull
    public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433235110")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-433235110", new Object[]{this, iGalaxyComponent});
        }
        JSONObject fields = iGalaxyComponent.getFields();
        return "reach".equals(fields != null ? fields.getString("scene") : null) ? new z(iGalaxyComponent) : new h(iGalaxyComponent);
    }
}
