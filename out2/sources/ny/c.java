package ny;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final Map<String, String> a(@NotNull oy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081112477")) {
            return (Map) iSurgeon.surgeon$dispatch("1081112477", new Object[]{this, gVar});
        }
        i.f(gVar, "request");
        return i0.i(new Pair[]{new Pair("appId", "668"), new Pair("params", JSON.toJSONString(gVar.e())), new Pair("ttid", gVar.c().e()), new Pair("utd_id", gVar.c().f()), new Pair("os_version", gVar.c().c()), new Pair("app_client_v", gVar.c().a())});
    }
}
