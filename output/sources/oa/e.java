package oa;

import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShadingDTO;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f64117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f64118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ShadingDTO f64119c;

    public e(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable ShadingDTO shadingDTO) {
        this.f64117a = str;
        this.f64118b = jSONObject;
        this.f64119c = shadingDTO;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "439831473") ? (String) iSurgeon.surgeon$dispatch("439831473", new Object[]{this}) : this.f64117a;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1792988641") ? (JSONObject) iSurgeon.surgeon$dispatch("1792988641", new Object[]{this}) : this.f64118b;
    }

    @Nullable
    public final ShadingDTO c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1505380233") ? (ShadingDTO) iSurgeon.surgeon$dispatch("1505380233", new Object[]{this}) : this.f64119c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371900978")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-371900978", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.f64117a, eVar.f64117a) && i.a(this.f64118b, eVar.f64118b) && i.a(this.f64119c, eVar.f64119c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274901115")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1274901115", new Object[]{this})).intValue();
        }
        int iHashCode = this.f64117a.hashCode() * 31;
        JSONObject jSONObject = this.f64118b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        ShadingDTO shadingDTO = this.f64119c;
        return iHashCode2 + (shadingDTO != null ? shadingDTO.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827319521")) {
            return (String) iSurgeon.surgeon$dispatch("-1827319521", new Object[]{this});
        }
        return "ShadingResult(language=" + this.f64117a + ", origin=" + this.f64118b + ", shading=" + this.f64119c + ')';
    }
}
