package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$bundleFactory$1;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$loadingDialogFactory$1;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$navigator$1;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$shippingNavigator$1;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$2 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, ProductAHEFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$2 INSTANCE = new CartFloorRegistry$floorMap$2();

    public CartFloorRegistry$floorMap$2() {
        super(2, ProductAHEFloorViewModel.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$couponRefreshDelegate$1] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$couponCheckboxDelegate$1] */
    @NotNull
    public final ProductAHEFloorViewModel invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064522665")) {
            return (ProductAHEFloorViewModel) iSurgeon.surgeon$dispatch("-2064522665", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        final ProductAHEFloorViewModel productAHEFloorViewModel = new ProductAHEFloorViewModel(iGalaxyComponent, bVar);
        productAHEFloorViewModel.g = ProductAHEFloorViewModel$navigator$1.INSTANCE;
        productAHEFloorViewModel.i = new a<l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$couponRefreshDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m144invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m144invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "547180450")) {
                    iSurgeon2.surgeon$dispatch("547180450", new Object[]{this});
                } else {
                    ProductAHEFloorViewModel.c1(productAHEFloorViewModel);
                }
            }
        };
        productAHEFloorViewModel.j = new kv1.l<Boolean, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$couponCheckboxDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1931399680")) {
                    iSurgeon2.surgeon$dispatch("-1931399680", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    ProductAHEFloorViewModel.b1(productAHEFloorViewModel, z);
                }
            }
        };
        productAHEFloorViewModel.k = ProductAHEFloorViewModel$loadingDialogFactory$1.INSTANCE;
        productAHEFloorViewModel.l = ProductAHEFloorViewModel$shippingNavigator$1.INSTANCE;
        productAHEFloorViewModel.m = ProductAHEFloorViewModel$bundleFactory$1.INSTANCE;
        return productAHEFloorViewModel;
    }
}
