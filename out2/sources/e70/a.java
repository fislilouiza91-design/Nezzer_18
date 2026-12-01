package e70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-395764405") ? ((Boolean) iSurgeon.surgeon$dispatch("-395764405", new Object[]{this})).booleanValue() : b("adjustTradeParamsSyncEnable");
    }

    public final boolean b(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970323109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("970323109", new Object[]{this, str})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(!"false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", str, "true"))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910856100") ? ((Boolean) iSurgeon.surgeon$dispatch("910856100", new Object[]{this})).booleanValue() : b("skuWarehouseCacheIsolationEnable");
    }
}
