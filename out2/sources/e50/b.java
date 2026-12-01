package e50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final boolean a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763265303")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1763265303", new Object[]{this})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(true ^ "false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "bottomBarHalfRadiusVisibleCountEnable", "true"))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
