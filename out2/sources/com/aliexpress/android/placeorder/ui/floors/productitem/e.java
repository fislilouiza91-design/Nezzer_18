package com.aliexpress.android.placeorder.ui.floors.productitem;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.productitem.Product;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends com.aliexpress.android.placeorder.viewmodel.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.floors.h d;

    public static final class a implements jt.c.InterfaceC0150c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1296901008")) {
                return (jt.b) iSurgeon.surgeon$dispatch("1296901008", new Object[]{this, iGalaxyComponent});
            }
            if (!kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_product_checkout_std") || (kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), "native") && iGalaxyComponent.getExtension() == null)) {
                return null;
            }
            try {
                e eVar = new e(iGalaxyComponent);
                eVar.a1((Product) JSON.toJavaObject(iGalaxyComponent.getFields(), Product.class));
                obj = Result.constructor-impl(eVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            return (jt.b) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338286407")) {
            iSurgeon.surgeon$dispatch("-1338286407", new Object[]{this, gVar});
        } else {
            this.d = new com.aliexpress.android.placeorder.usecase.floors.h(gVar);
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        d80.c cVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089855627")) {
            return (d80.c) iSurgeon.surgeon$dispatch("2089855627", new Object[]{this});
        }
        com.aliexpress.android.placeorder.usecase.floors.h hVar = this.d;
        return (hVar == null || (cVarC = hVar.c()) == null) ? super.Y0() : cVarC;
    }

    public final void a1(@Nullable Product product) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972233495")) {
            iSurgeon.surgeon$dispatch("-1972233495", new Object[]{this, product});
        }
    }
}
