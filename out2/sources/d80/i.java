package d80;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @NotNull
    public final ArrayList b;
    public final boolean c;
    public final boolean d;

    @NotNull
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final JSONObject g;

    @Nullable
    public final String h;

    public i(@Nullable JSONObject jSONObject, @NotNull ArrayList arrayList, boolean z, boolean z2, @NotNull String str, @Nullable String str2, @Nullable JSONObject jSONObject2, @Nullable String str3) {
        this.a = jSONObject;
        this.b = arrayList;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = str2;
        this.g = jSONObject2;
        this.h = str3;
    }

    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-550396202") ? (List) iSurgeon.surgeon$dispatch("-550396202", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163543163") ? (JSONObject) iSurgeon.surgeon$dispatch("1163543163", new Object[]{this}) : this.a;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063191782") ? (JSONObject) iSurgeon.surgeon$dispatch("1063191782", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056230506") ? (String) iSurgeon.surgeon$dispatch("2056230506", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1250794454") ? (String) iSurgeon.surgeon$dispatch("-1250794454", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-945804285") ? (String) iSurgeon.surgeon$dispatch("-945804285", new Object[]{this}) : this.h;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2081744396") ? ((Boolean) iSurgeon.surgeon$dispatch("2081744396", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859610") ? ((Boolean) iSurgeon.surgeon$dispatch("859610", new Object[]{this})).booleanValue() : this.d;
    }
}
