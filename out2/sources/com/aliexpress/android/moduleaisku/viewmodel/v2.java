package com.aliexpress.android.moduleaisku.viewmodel;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final JSONArray i;
    public final int j;
    public final int k;
    public final int l;

    @Nullable
    public final String m;

    @Nullable
    public final JSONArray n;

    @NotNull
    public final LiveData<GalaxySKUInfo> o;

    @Nullable
    public final String p;

    @NotNull
    public final androidx.lifecycle.d0<Integer> q;

    @NotNull
    public final LiveData<c2> r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        String string = fields != null ? fields.getString("firstLine") : null;
        String str = InitSecurityBridge.BLANK_STRING;
        this.e = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject fields2 = iGalaxyComponent.getFields();
        String string2 = fields2 != null ? fields2.getString("firstLineColor") : null;
        this.f = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        JSONObject fields3 = iGalaxyComponent.getFields();
        String string3 = fields3 != null ? fields3.getString("secondLine") : null;
        this.g = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        JSONObject fields4 = iGalaxyComponent.getFields();
        String string4 = fields4 != null ? fields4.getString("title") : null;
        this.h = string4 != null ? string4 : str;
        JSONObject fields5 = iGalaxyComponent.getFields();
        JSONArray jSONArray = fields5 != null ? fields5.getJSONArray("ladderQuantityList") : null;
        this.i = jSONArray == null ? new JSONArray() : jSONArray;
        JSONObject fields6 = iGalaxyComponent.getFields();
        this.j = fields6 != null ? fields6.getIntValue("currentCount") : 1;
        JSONObject fields7 = iGalaxyComponent.getFields();
        this.k = fields7 != null ? fields7.getIntValue("maxBuyCount") : Integer.MAX_VALUE;
        JSONObject fields8 = iGalaxyComponent.getFields();
        this.l = fields8 != null ? fields8.getIntValue("minBuyCount") : 1;
        JSONObject fields9 = iGalaxyComponent.getFields();
        this.m = fields9 != null ? fields9.getString("maxLimitCountToast") : null;
        JSONObject fields10 = iGalaxyComponent.getFields();
        this.n = fields10 != null ? fields10.getJSONArray("ladderPriceView") : null;
        this.o = aISkuPanelViewModel.Q2();
        JSONObject fields11 = iGalaxyComponent.getFields();
        this.p = fields11 != null ? fields11.getString("miniLimitCountToast") : null;
        this.q = aISkuPanelViewModel.H2();
        this.r = aISkuPanelViewModel.I2();
        aISkuPanelViewModel.X1();
        aISkuPanelViewModel.g3();
    }

    public final int O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2051276517") ? ((Integer) iSurgeon.surgeon$dispatch("2051276517", new Object[]{this})).intValue() : this.j;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "230425506") ? (String) iSurgeon.surgeon$dispatch("230425506", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-158749161") ? (String) iSurgeon.surgeon$dispatch("-158749161", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONArray T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1888122952") ? (JSONArray) iSurgeon.surgeon$dispatch("1888122952", new Object[]{this}) : this.n;
    }

    @NotNull
    public final JSONArray U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-647353343") ? (JSONArray) iSurgeon.surgeon$dispatch("-647353343", new Object[]{this}) : this.i;
    }

    public final int V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657140200") ? ((Integer) iSurgeon.surgeon$dispatch("1657140200", new Object[]{this})).intValue() : this.k;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-13669625") ? (String) iSurgeon.surgeon$dispatch("-13669625", new Object[]{this}) : this.m;
    }

    public final int X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1980911046") ? ((Integer) iSurgeon.surgeon$dispatch("-1980911046", new Object[]{this})).intValue() : this.l;
    }

    @NotNull
    public final androidx.lifecycle.d0<Integer> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2103568292") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("2103568292", new Object[]{this}) : this.q;
    }

    @NotNull
    public final LiveData<c2> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "71727446") ? (LiveData) iSurgeon.surgeon$dispatch("71727446", new Object[]{this}) : this.r;
    }

    @NotNull
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2032643680") ? (String) iSurgeon.surgeon$dispatch("-2032643680", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<GalaxySKUInfo> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-786118671") ? (LiveData) iSurgeon.surgeon$dispatch("-786118671", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887436105") ? (String) iSurgeon.surgeon$dispatch("-887436105", new Object[]{this}) : this.p;
    }

    @NotNull
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1904478538") ? (String) iSurgeon.surgeon$dispatch("-1904478538", new Object[]{this}) : this.h;
    }
}
