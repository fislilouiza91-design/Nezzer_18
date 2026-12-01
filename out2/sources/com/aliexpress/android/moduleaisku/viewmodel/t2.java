package com.aliexpress.android.moduleaisku.viewmodel;

import android.graphics.Color;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;
    public final int e;

    @Nullable
    public final String f;

    @Nullable
    public final Boolean g;

    @Nullable
    public final JSONArray h;

    @Nullable
    public final String i;

    @Nullable
    public final Integer j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        Object obj2;
        JSONObject fields;
        String string;
        Integer numH;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        this.d = iGalaxyComponent;
        JSONObject fields2 = iGalaxyComponent.getFields();
        this.e = (fields2 == null || (string = fields2.getString("maxLine")) == null || (numH = kotlin.text.s.h(string)) == null) ? 2 : numH.intValue();
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.f = fields3 != null ? fields3.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        JSONObject fields4 = iGalaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        }
        JSONObject fields5 = iGalaxyComponent.getFields();
        this.g = fields5 != null ? Boolean.valueOf(fields5.getBooleanValue("isBold")) : null;
        try {
            JSONObject fields6 = iGalaxyComponent.getFields();
            obj = Result.constructor-impl((fields6 == null || !fields6.containsKey("titleTagList") || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.getJSONArray("titleTagList"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.h = (JSONArray) (Result.isFailure-impl(obj) ? null : obj);
        JSONObject fields7 = this.d.getFields();
        this.i = fields7 != null ? fields7.getString("prefixTitleText") : null;
        try {
            JSONObject fields8 = this.d.getFields();
            String string2 = fields8 != null ? fields8.getString("prefixTitleTextColor") : null;
            obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(string2 == null ? "#000000" : string2)));
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.j = (Integer) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    public final int O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1613636817") ? ((Integer) iSurgeon.surgeon$dispatch("1613636817", new Object[]{this})).intValue() : this.e;
    }

    @Nullable
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824391357") ? (String) iSurgeon.surgeon$dispatch("824391357", new Object[]{this}) : this.i;
    }

    @Nullable
    public final Integer S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1108981909") ? (Integer) iSurgeon.surgeon$dispatch("-1108981909", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559287143") ? (String) iSurgeon.surgeon$dispatch("-559287143", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONArray U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "717109610") ? (JSONArray) iSurgeon.surgeon$dispatch("717109610", new Object[]{this}) : this.h;
    }

    @Nullable
    public final Boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1671721234") ? (Boolean) iSurgeon.surgeon$dispatch("-1671721234", new Object[]{this}) : this.g;
    }
}
