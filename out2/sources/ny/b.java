package ny;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h a;

    @NotNull
    public final a b;

    public b(@NotNull h hVar, @NotNull a aVar) {
        i.f(aVar, "cacheDataSource");
        this.a = hVar;
        this.b = aVar;
    }

    @Nullable
    public final JSONObject a(@NotNull oy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084585213")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2084585213", new Object[]{this, gVar});
        }
        i.f(gVar, "request");
        return this.b.b(gVar);
    }

    @NotNull
    public final oy.c b(@NotNull oy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731006061")) {
            return (oy.c) iSurgeon.surgeon$dispatch("731006061", new Object[]{this, gVar});
        }
        i.f(gVar, "request");
        oy.c cVarB = this.a.b(gVar);
        JSONObject jSONObjectB = cVarB.b();
        if (jSONObjectB != null) {
            this.b.c(gVar, jSONObjectB);
        }
        return cVarB;
    }
}
