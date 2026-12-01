package gp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522719686")) {
            return (Map) iSurgeon.surgeon$dispatch("522719686", new Object[]{this});
        }
        HashMap map = new HashMap();
        try {
            map.putAll(a.a.a());
            Result.constructor-impl(l.a);
            return map;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return map;
        }
    }
}
