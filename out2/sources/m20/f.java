package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final UTOriginalCustomHitBuilder a;

    public f(@Nullable String str, @Nullable String str2, @NotNull HashMap map) {
        map.put("api_cost_time", String.valueOf(c.b.a()));
        this.a = new UTOriginalCustomHitBuilder("AEDowngradeSDK", 19999, "AEDowngradeSDK.master", str, str2, map);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651297869")) {
            iSurgeon.surgeon$dispatch("651297869", new Object[]{this});
            return;
        }
        UTAnalytics uTAnalytics = UTAnalytics.getInstance();
        i.b(uTAnalytics, "UTAnalytics.getInstance()");
        uTAnalytics.getDefaultTracker().send(this.a.build());
    }
}
