package da;

import ca.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f12899b = "mtop.relationrecommend.aliexpressrecommend.recommend";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f12900c = "1.0";

    @Override // da.c
    @NotNull
    public final h.a e(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117033667")) {
            return (h.a) iSurgeon.surgeon$dispatch("1117033667", new Object[]{this, map});
        }
        i.f(map, "map");
        return new h.a(this.f12899b, this.f12900c, "aeGsearch");
    }

    @Override // da.c
    public final void f(@Nullable ba.d dVar, @Nullable JSONObject jSONObject) {
        String strG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583517942")) {
            iSurgeon.surgeon$dispatch("-1583517942", new Object[]{this, dVar, jSONObject});
            return;
        }
        super.f(dVar, jSONObject);
        if ((dVar != null ? dVar.f() : null) != null) {
            jSONObject.put("requestStartTime", (Object) dVar.f());
        }
        if ((dVar != null ? dVar.e() : null) != null) {
            jSONObject.put("requestEndTime", (Object) dVar.e());
        }
        if ((dVar != null ? dVar.g() : null) != null && (strG = dVar.g()) != null && strG.length() != 0) {
            jSONObject.put("traceId", (Object) dVar.g());
        }
        if ((dVar != null ? Long.valueOf(dVar.d()) : null) == null || dVar.d() == 0) {
            return;
        }
        jSONObject.put("receiveTime", (Object) Long.valueOf(dVar.d()));
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386185637")) {
            iSurgeon.surgeon$dispatch("386185637", new Object[]{this, str});
        } else {
            this.f12899b = str;
        }
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350755239")) {
            iSurgeon.surgeon$dispatch("350755239", new Object[]{this, str});
        } else {
            this.f12900c = str;
        }
    }
}
