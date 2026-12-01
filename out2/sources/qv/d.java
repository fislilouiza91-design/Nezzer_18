package qv;

import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    public d(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    public final void a(@NotNull List list, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237653526")) {
            iSurgeon.surgeon$dispatch("237653526", new Object[]{this, map, list});
            return;
        }
        i.f(map, "templateMap");
        i.f(list, "forceTemplateList");
        b.a.b(this.a, map, list);
    }
}
