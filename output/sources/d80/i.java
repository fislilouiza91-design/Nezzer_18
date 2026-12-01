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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final JSONObject f51085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f51086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f51089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f51090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final JSONObject f51091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f51092h;

    public i(@Nullable JSONObject jSONObject, @NotNull ArrayList arrayList, boolean z12, boolean z13, @NotNull String str, @Nullable String str2, @Nullable JSONObject jSONObject2, @Nullable String str3) {
        this.f51085a = jSONObject;
        this.f51086b = arrayList;
        this.f51087c = z12;
        this.f51088d = z13;
        this.f51089e = str;
        this.f51090f = str2;
        this.f51091g = jSONObject2;
        this.f51092h = str3;
    }

    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-550396202") ? (List) iSurgeon.surgeon$dispatch("-550396202", new Object[]{this}) : this.f51086b;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163543163") ? (JSONObject) iSurgeon.surgeon$dispatch("1163543163", new Object[]{this}) : this.f51085a;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063191782") ? (JSONObject) iSurgeon.surgeon$dispatch("1063191782", new Object[]{this}) : this.f51091g;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056230506") ? (String) iSurgeon.surgeon$dispatch("2056230506", new Object[]{this}) : this.f51089e;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1250794454") ? (String) iSurgeon.surgeon$dispatch("-1250794454", new Object[]{this}) : this.f51090f;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-945804285") ? (String) iSurgeon.surgeon$dispatch("-945804285", new Object[]{this}) : this.f51092h;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2081744396") ? ((Boolean) iSurgeon.surgeon$dispatch("2081744396", new Object[]{this})).booleanValue() : this.f51087c;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859610") ? ((Boolean) iSurgeon.surgeon$dispatch("859610", new Object[]{this})).booleanValue() : this.f51088d;
    }
}
