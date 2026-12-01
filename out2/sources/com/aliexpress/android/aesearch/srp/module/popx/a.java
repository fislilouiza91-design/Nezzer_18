package com.aliexpress.android.aesearch.srp.module.popx;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import j00.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/popx/a;", "Lj00/b;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject d;
    public boolean g;
    public boolean h;

    @NotNull
    public final String c = "popx";

    @NotNull
    public JSONArray e = new JSONArray();

    @NotNull
    public JSONArray f = new JSONArray();

    @Override // j00.b
    public final void O0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815187551")) {
            iSurgeon.surgeon$dispatch("-1815187551", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        this.d = jSONObject.getJSONObject("content");
        this.e = new JSONArray();
        this.f = new JSONArray();
        JSONObject jSONObject2 = this.d;
        JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("activities") : null;
        if (jSONArray == null) {
            return;
        }
        for (Object obj : jSONArray) {
            JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject3 != null) {
                if (i.a(jSONObject3.getString("positionSign"), "SrpPoplayerSlide")) {
                    this.f.add(jSONObject3);
                } else {
                    this.e.add(jSONObject3);
                }
            }
        }
        V0();
    }

    @Nullable
    public final JSONObject P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946765365") ? (JSONObject) iSurgeon.surgeon$dispatch("-946765365", new Object[]{this}) : U0(this.e);
    }

    public final boolean S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148191289")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1148191289", new Object[]{this})).booleanValue();
        }
        if (this.g || this.e.isEmpty()) {
            return false;
        }
        this.g = true;
        return true;
    }

    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094188071")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1094188071", new Object[]{this})).booleanValue();
        }
        if (this.h || this.f.isEmpty()) {
            return false;
        }
        this.h = true;
        return true;
    }

    public final JSONObject U0(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910664750")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1910664750", new Object[]{this, jSONArray});
        }
        JSONObject jSONObject = this.d;
        if (jSONObject == null || jSONArray.isEmpty()) {
            return null;
        }
        Object objClone = jSONObject.clone();
        i.d(objClone, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
        JSONObject jSONObject2 = (JSONObject) objClone;
        jSONObject2.put("activities", jSONArray);
        return jSONObject2;
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817905507")) {
            iSurgeon.surgeon$dispatch("1817905507", new Object[]{this});
        } else {
            this.g = false;
            this.h = false;
        }
    }

    @Nullable
    public final JSONObject W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2073382359") ? (JSONObject) iSurgeon.surgeon$dispatch("2073382359", new Object[]{this}) : U0(this.f);
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1805091997") ? (String) iSurgeon.surgeon$dispatch("-1805091997", new Object[]{this}) : this.c;
    }
}
