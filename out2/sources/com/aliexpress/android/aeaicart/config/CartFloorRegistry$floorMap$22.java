package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$22 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, CartSummaryModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$22 INSTANCE = new CartFloorRegistry$floorMap$22();

    public CartFloorRegistry$floorMap$22() {
        super(2, CartSummaryModel.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final CartSummaryModel invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266817973")) {
            return (CartSummaryModel) iSurgeon.surgeon$dispatch("-1266817973", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        return new CartSummaryModel(iGalaxyComponent, bVar);
    }
}
