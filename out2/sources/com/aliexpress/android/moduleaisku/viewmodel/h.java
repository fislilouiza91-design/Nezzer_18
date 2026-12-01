package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;
    public final boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        this.e = fields != null ? fields.getString("content") : null;
        this.f = fields != null ? fields.getString("title") : null;
        String string = fields != null ? fields.getString("originalPrice") : null;
        this.g = string;
        String string2 = fields != null ? fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        this.h = string2;
        this.i = (string2 == null || string2.length() == 0 || string == null || string.length() == 0) ? false : true;
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "695241055") ? (String) iSurgeon.surgeon$dispatch("695241055", new Object[]{this}) : this.g;
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1387726222") ? ((Boolean) iSurgeon.surgeon$dispatch("-1387726222", new Object[]{this})).booleanValue() : this.i;
    }

    @Nullable
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424814756") ? (String) iSurgeon.surgeon$dispatch("-1424814756", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1500109216") ? (String) iSurgeon.surgeon$dispatch("-1500109216", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1334483521") ? (String) iSurgeon.surgeon$dispatch("-1334483521", new Object[]{this}) : this.f;
    }
}
