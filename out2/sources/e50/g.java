package e50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    public final boolean a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865565428")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-865565428", new Object[]{this})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(true ^ "false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuPanelReturnSingleAdjustEnable", "true"))));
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
