package qh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.biz.util.OPainterConfigManager$Companion$checkOrangeConfig$3;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull OPainterConfigManager$Companion$checkOrangeConfig$3 abtestGetter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364564909")) {
            iSurgeon.surgeon$dispatch("-1364564909", new Object[]{this, abtestGetter});
        } else {
            i.f(abtestGetter, "abtestGetter");
        }
    }
}
