package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$3 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, com.aliexpress.android.aeaicart.viewmodel.floor.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$3 INSTANCE = new CartFloorRegistry$floorMap$3();

    public CartFloorRegistry$floorMap$3() {
        super(2, com.aliexpress.android.aeaicart.viewmodel.floor.b.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final com.aliexpress.android.aeaicart.viewmodel.floor.b invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351106117")) {
            return (com.aliexpress.android.aeaicart.viewmodel.floor.b) iSurgeon.surgeon$dispatch("-1351106117", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        return new com.aliexpress.android.aeaicart.viewmodel.floor.b(iGalaxyComponent, bVar);
    }
}
