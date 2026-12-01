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
    public final String f15052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f15053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ShadingDTO f15054c;

    public e(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable ShadingDTO shadingDTO) {
        this.f15052a = str;
        this.f15053b = jSONObject;
        this.f15054c = shadingDTO;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "439831473") ? (String) iSurgeon.surgeon$dispatch("439831473", new Object[]{this}) : this.f15052a;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1792988641") ? (JSONObject) iSurgeon.surgeon$dispatch("1792988641", new Object[]{this}) : this.f15053b;
    }

    @Nullable
    public final ShadingDTO c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1505380233") ? (ShadingDTO) iSurgeon.surgeon$dispatch("1505380233", new Object[]{this}) : this.f15054c;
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
        return i.a(this.f15052a, eVar.f15052a) && i.a(this.f15053b, eVar.f15053b) && i.a(this.f15054c, eVar.f15054c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274901115")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1274901115", new Object[]{this})).intValue();
        }
        int iHashCode = this.f15052a.hashCode() * 31;
        JSONObject jSONObject = this.f15053b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        ShadingDTO shadingDTO = this.f15054c;
        return iHashCode2 + (shadingDTO != null ? shadingDTO.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827319521")) {
            return (String) iSurgeon.surgeon$dispatch("-1827319521", new Object[]{this});
        }
        return "ShadingResult(language=" + this.f15052a + ", origin=" + this.f15053b + ", shading=" + this.f15054c + ')';
    }
}
