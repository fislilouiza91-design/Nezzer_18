package com.aliexpress.module.navigation.ahe;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f32990a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public List<? extends IAncItemModel> f32991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public JSONObject f32992c;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190518111")) {
            iSurgeon.surgeon$dispatch("190518111", new Object[]{this});
            return;
        }
        this.f32990a.clear();
        this.f32991b = null;
        this.f32992c = null;
    }

    @Nullable
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1179994407") ? (List) iSurgeon.surgeon$dispatch("1179994407", new Object[]{this}) : this.f32991b;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067591250") ? (JSONObject) iSurgeon.surgeon$dispatch("-2067591250", new Object[]{this}) : this.f32992c;
    }

    @NotNull
    public final List<IAncItemModel> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "607166807") ? (List) iSurgeon.surgeon$dispatch("607166807", new Object[]{this}) : this.f32990a;
    }

    public final void e(@Nullable List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825683741")) {
            iSurgeon.surgeon$dispatch("825683741", new Object[]{this, list});
        } else {
            this.f32991b = list;
        }
    }

    public final void f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609291158")) {
            iSurgeon.surgeon$dispatch("609291158", new Object[]{this, jSONObject});
        } else {
            this.f32992c = jSONObject;
        }
    }
}
