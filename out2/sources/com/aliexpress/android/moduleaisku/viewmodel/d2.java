package com.aliexpress.android.moduleaisku.viewmodel;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;
    public final int h;
    public final int i;

    @NotNull
    public final LiveData<GalaxySKUInfo> j;

    @NotNull
    public final androidx.lifecycle.d0<Integer> k;

    @NotNull
    public final LiveData<c2> l;

    @NotNull
    public final LiveData<String> m;

    @NotNull
    public final LiveData<String> n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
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
        this.g = string3 != null ? string3 : str;
        JSONObject fields4 = iGalaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString("title");
        }
        JSONObject fields5 = iGalaxyComponent.getFields();
        this.h = fields5 != null ? fields5.getIntValue("currentCount") : 1;
        JSONObject fields6 = iGalaxyComponent.getFields();
        this.i = fields6 != null ? fields6.getIntValue("maxBuyCount") : Integer.MAX_VALUE;
        this.j = aISkuPanelViewModel.Q2();
        this.k = aISkuPanelViewModel.H2();
        this.l = aISkuPanelViewModel.I2();
        this.m = aISkuPanelViewModel.X1();
        this.n = aISkuPanelViewModel.g3();
    }

    @NotNull
    public final LiveData<String> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514210433") ? (LiveData) iSurgeon.surgeon$dispatch("-514210433", new Object[]{this}) : this.m;
    }

    public final int P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684141881") ? ((Integer) iSurgeon.surgeon$dispatch("-684141881", new Object[]{this})).intValue() : this.h;
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-604543996") ? (String) iSurgeon.surgeon$dispatch("-604543996", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1302674165") ? (String) iSurgeon.surgeon$dispatch("1302674165", new Object[]{this}) : this.f;
    }

    public final int U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1479140410") ? ((Integer) iSurgeon.surgeon$dispatch("-1479140410", new Object[]{this})).intValue() : this.i;
    }

    @NotNull
    public final androidx.lifecycle.d0<Integer> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-13782650") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-13782650", new Object[]{this}) : this.k;
    }

    @NotNull
    public final LiveData<c2> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030072648") ? (LiveData) iSurgeon.surgeon$dispatch("-1030072648", new Object[]{this}) : this.l;
    }

    @NotNull
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2146894466") ? (String) iSurgeon.surgeon$dispatch("-2146894466", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<GalaxySKUInfo> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-267471281") ? (LiveData) iSurgeon.surgeon$dispatch("-267471281", new Object[]{this}) : this.j;
    }

    @NotNull
    public final LiveData<String> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840362828") ? (LiveData) iSurgeon.surgeon$dispatch("-840362828", new Object[]{this}) : this.n;
    }
}
