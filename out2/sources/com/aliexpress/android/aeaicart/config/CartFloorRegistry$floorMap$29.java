package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.i;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$29 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$29 INSTANCE = new CartFloorRegistry$floorMap$29();

    public CartFloorRegistry$floorMap$29() {
        super(2, i.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final i invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471508828")) {
            return (i) iSurgeon.surgeon$dispatch("471508828", new Object[]{this, iGalaxyComponent, bVar});
        }
        kotlin.jvm.internal.i.f(iGalaxyComponent, "p0");
        kotlin.jvm.internal.i.f(bVar, "p1");
        return new i(iGalaxyComponent, bVar);
    }
}
