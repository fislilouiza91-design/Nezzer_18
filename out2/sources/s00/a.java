package s00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q00.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    public a(@NotNull c cVar) {
        this.a = cVar;
    }

    public final void a(@Nullable JSONObject jSONObject, @Nullable String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718617352")) {
            iSurgeon.surgeon$dispatch("1718617352", new Object[]{this, jSONObject, str, map});
            return;
        }
        i.f(map, "extraParams");
        c cVar = this.a;
        cVar.d();
        cVar.c(jSONObject, str, map);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1335368300") ? ((Boolean) iSurgeon.surgeon$dispatch("1335368300", new Object[]{this})).booleanValue() : true ^ this.a.b();
    }
}
