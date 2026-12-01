package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final IGalaxyComponent f23562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f23563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f23565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f23566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f23567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f23568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f23569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f23570l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel skuViewModel) {
        super(iGalaxyComponent, skuViewModel);
        kotlin.jvm.internal.i.f(skuViewModel, "skuViewModel");
        this.f23562d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        this.f23563e = fields != null ? fields.getString("status") : null;
        JSONObject fields2 = iGalaxyComponent.getFields();
        Boolean bool = fields2 != null ? fields2.getBoolean("match") : null;
        this.f23564f = bool == null ? false : bool.booleanValue();
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.f23565g = fields3 != null ? fields3.getString("matchText") : null;
        JSONObject fields4 = iGalaxyComponent.getFields();
        this.f23566h = fields4 != null ? fields4.getString("modifyIcon") : null;
        JSONObject fields5 = iGalaxyComponent.getFields();
        this.f23567i = fields5 != null ? fields5.getString("findSimilarUrl") : null;
        JSONObject fields6 = iGalaxyComponent.getFields();
        this.f23568j = fields6 != null ? fields6.getString("findSimilarText") : null;
        JSONObject fields7 = iGalaxyComponent.getFields();
        this.f23569k = fields7 != null ? fields7.getString("vehicleSelectUrl") : null;
        JSONObject fields8 = iGalaxyComponent.getFields();
        this.f23570l = fields8 != null ? fields8.getString("carAdditionalInfo") : null;
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478240003") ? (String) iSurgeon.surgeon$dispatch("-1478240003", new Object[]{this}) : this.f23570l;
    }

    @Nullable
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1401559059") ? (String) iSurgeon.surgeon$dispatch("1401559059", new Object[]{this}) : this.f23568j;
    }

    @Nullable
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881749825") ? (String) iSurgeon.surgeon$dispatch("-881749825", new Object[]{this}) : this.f23567i;
    }

    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-972033109") ? ((Boolean) iSurgeon.surgeon$dispatch("-972033109", new Object[]{this})).booleanValue() : this.f23564f;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1433943462") ? (String) iSurgeon.surgeon$dispatch("1433943462", new Object[]{this}) : this.f23565g;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901596811") ? (String) iSurgeon.surgeon$dispatch("-1901596811", new Object[]{this}) : this.f23566h;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1034190572") ? (String) iSurgeon.surgeon$dispatch("-1034190572", new Object[]{this}) : this.f23563e;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-732685079") ? (String) iSurgeon.surgeon$dispatch("-732685079", new Object[]{this}) : this.f23569k;
    }
}
