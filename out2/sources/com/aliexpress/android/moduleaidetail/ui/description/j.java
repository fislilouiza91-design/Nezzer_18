package com.aliexpress.android.moduleaidetail.ui.description;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.ui.k1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends c0 implements k1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public List<? extends jt.b> g;

    @Nullable
    public String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull IGalaxyComponent iGalaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
    }

    @Nullable
    public final List<jt.b> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "547392581") ? (List) iSurgeon.surgeon$dispatch("547392581", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1077061722") ? (String) iSurgeon.surgeon$dispatch("1077061722", new Object[]{this}) : this.h;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1085479981")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1085479981", new Object[]{this})).booleanValue();
        }
        JSONObject dataRoot = getDataRoot();
        return !(dataRoot != null ? kotlin.jvm.internal.i.a(dataRoot.get("descFolded"), Boolean.FALSE) : false);
    }

    public final void W0(@Nullable List<? extends jt.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700244441")) {
            iSurgeon.surgeon$dispatch("-700244441", new Object[]{this, list});
        } else {
            this.g = list;
        }
    }

    public final void X0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853152828")) {
            iSurgeon.surgeon$dispatch("-853152828", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726867003")) {
            iSurgeon.surgeon$dispatch("1726867003", new Object[]{this});
            return;
        }
        boolean zV0 = V0();
        JSONObject dataRoot = getDataRoot();
        if (dataRoot != null) {
            dataRoot.put("descFolded", Boolean.FALSE);
        }
        N0().y4();
        if (zV0) {
            N0().w3();
        }
    }
}
