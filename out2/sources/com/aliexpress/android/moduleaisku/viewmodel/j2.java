package com.aliexpress.android.moduleaisku.viewmodel;

import android.graphics.Color;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @Nullable
    public final JSONArray e;

    @Nullable
    public final Integer f;

    @Nullable
    public final Integer g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        Object obj2;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        this.e = fields != null ? fields.getJSONArray("pushOrderPoints") : null;
        try {
            JSONObject fields2 = iGalaxyComponent.getFields();
            String string = fields2 != null ? fields2.getString("startColor") : null;
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(string == null ? "#FFDEE4" : string)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.f = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        try {
            JSONObject fields3 = this.d.getFields();
            String string2 = fields3 != null ? fields3.getString("endColor") : null;
            obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(string2 == null ? CommonSearchBar.FOREGROUND_LIGHT : string2)));
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.g = (Integer) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    @Nullable
    public final Integer O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1605257639") ? (Integer) iSurgeon.surgeon$dispatch("1605257639", new Object[]{this}) : this.g;
    }

    @Nullable
    public final Integer P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "296927662") ? (Integer) iSurgeon.surgeon$dispatch("296927662", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONArray S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1411342563") ? (JSONArray) iSurgeon.surgeon$dispatch("-1411342563", new Object[]{this}) : this.e;
    }
}
