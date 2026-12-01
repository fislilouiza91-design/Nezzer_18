package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    public z(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent, "native", "app_om_notice_std", InitSecurityBridge.BLANK_STRING);
        JSONObject fields = iGalaxyComponent.getFields();
        this.a = fields != null ? fields.getString("scene") : null;
        if (fields != null) {
            fields.getString("content");
        }
        if (fields != null) {
            fields.getString("bgColor");
        }
    }

    public final boolean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1303236481") ? ((Boolean) iSurgeon.surgeon$dispatch("-1303236481", new Object[]{this})).booleanValue() : "reach".equals(this.a);
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516649504")) {
            iSurgeon.surgeon$dispatch("-516649504", new Object[]{this, Boolean.TRUE});
        }
    }
}
