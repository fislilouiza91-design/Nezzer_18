package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.product.service.pojo.ClothInfo;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o0 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final ClothInfo e;

    @Nullable
    public final JSONObject f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final String i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @NotNull
    public final String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        try {
            JSONObject fields = iGalaxyComponent.getFields();
            obj = Result.constructor-impl((ClothInfo.SizeChartReview) JSON.parseObject(fields != null ? fields.toJSONString() : null, ClothInfo.SizeChartReview.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        obj = Result.isFailure-impl(obj) ? null : obj;
        ClothInfo clothInfo = new ClothInfo();
        clothInfo.sizeChartReview = (ClothInfo.SizeChartReview) obj;
        this.e = clothInfo;
        this.f = this.d.getFields();
        JSONObject fields2 = this.d.getFields();
        String string = fields2 != null ? fields2.getString("dxName") : null;
        String str = InitSecurityBridge.BLANK_STRING;
        this.g = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject fields3 = this.d.getFields();
        String string2 = fields3 != null ? fields3.getString("dxUrl") : null;
        this.h = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        JSONObject fields4 = this.d.getFields();
        String string3 = fields4 != null ? fields4.getString("dxVersion") : null;
        this.i = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        JSONObject fields5 = this.d.getFields();
        String string4 = fields5 != null ? fields5.getString("aheName") : null;
        this.j = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
        JSONObject fields6 = this.d.getFields();
        String string5 = fields6 != null ? fields6.getString("aheUrl") : null;
        this.k = string5 == null ? InitSecurityBridge.BLANK_STRING : string5;
        JSONObject fields7 = this.d.getFields();
        String string6 = fields7 != null ? fields7.getString("aheVersion") : null;
        this.l = string6 != null ? string6 : str;
        JSONObject fields8 = this.d.getFields();
        if (fields8 != null) {
            fields8.getString("reviewUrl");
        }
        JSONObject fields9 = this.d.getFields();
        if (fields9 != null) {
            fields9.getLong("sellerAdminSeq");
        }
    }

    @NotNull
    public final ClothInfo O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2055392581") ? (ClothInfo) iSurgeon.surgeon$dispatch("2055392581", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1802515214") ? (String) iSurgeon.surgeon$dispatch("-1802515214", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1596923362") ? (String) iSurgeon.surgeon$dispatch("-1596923362", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1260689671") ? (String) iSurgeon.surgeon$dispatch("1260689671", new Object[]{this}) : this.i;
    }

    @Nullable
    public final JSONObject U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "818154753") ? (JSONObject) iSurgeon.surgeon$dispatch("818154753", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2146817620") ? (String) iSurgeon.surgeon$dispatch("-2146817620", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1855653412") ? (String) iSurgeon.surgeon$dispatch("1855653412", new Object[]{this}) : this.k;
    }

    @NotNull
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "529615373") ? (String) iSurgeon.surgeon$dispatch("529615373", new Object[]{this}) : this.l;
    }
}
