package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h0 extends u implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    public h0(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        super(iGalaxyComponent, "native", "app_oml_search_recommend_std", InitSecurityBridge.BLANK_STRING);
        this.a = true;
        JSONObject fields = iGalaxyComponent.getFields();
        try {
            obj = Result.constructor-impl(JSON.parseObject(fields != null ? fields.getString("recommendInfo") : null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        JSONObject jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
        this.b = jSONObject != null ? jSONObject.getString("osf") : null;
        this.c = jSONObject != null ? jSONObject.getString("searchWord") : null;
    }

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129403838")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("129403838", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        return false;
    }

    @Nullable
    public final String N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-658716130") ? (String) iSurgeon.surgeon$dispatch("-658716130", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1088214572") ? (String) iSurgeon.surgeon$dispatch("1088214572", new Object[]{this}) : this.c;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341323455") ? ((Boolean) iSurgeon.surgeon$dispatch("-1341323455", new Object[]{this})).booleanValue() : this.a;
    }
}
