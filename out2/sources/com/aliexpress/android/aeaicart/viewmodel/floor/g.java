package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, Object> b1() {
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895920971")) {
            return (Map) iSurgeon.surgeon$dispatch("-1895920971", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        return (bVarU0 == null || (mapI = bVarU0.i()) == null) ? i0.e() : mapI;
    }

    @Nullable
    public final String c1() {
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152592906")) {
            return (String) iSurgeon.surgeon$dispatch("-1152592906", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        Object obj = (bVarU0 == null || (mapI = bVarU0.i()) == null) ? null : mapI.get("searchKeywords");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180329109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1180329109", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
