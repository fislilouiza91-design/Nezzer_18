package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.c;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$12 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$12 INSTANCE = new CartFloorRegistry$floorMap$12();

    public CartFloorRegistry$floorMap$12() {
        super(2, c.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final c invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060200898")) {
            return (c) iSurgeon.surgeon$dispatch("-1060200898", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        return new c(iGalaxyComponent, bVar);
    }
}
