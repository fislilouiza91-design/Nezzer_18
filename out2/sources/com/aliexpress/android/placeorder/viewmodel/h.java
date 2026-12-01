package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import java.util.List;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends jt.c.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.b
    @Nullable
    public final List<jt.b> b(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781916156")) {
            return (List) iSurgeon.surgeon$dispatch("-1781916156", new Object[]{this, iGalaxyComponent});
        }
        String engineType = iGalaxyComponent.getEngineType();
        if (kotlin.jvm.internal.i.a(engineType, IGlobalHouyiService.Constant.TYPE_AHE) ? true : kotlin.jvm.internal.i.a(engineType, "native")) {
            return q.b(new e(iGalaxyComponent));
        }
        return null;
    }
}
