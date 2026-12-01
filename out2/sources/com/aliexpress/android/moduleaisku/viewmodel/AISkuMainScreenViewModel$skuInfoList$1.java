package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "priceList", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "propListDTO", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuProperty;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$skuInfoList$1 extends Lambda implements kv1.p<List<? extends GalaxySKUPrice>, List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySKUInfo>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ n0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuMainScreenViewModel$skuInfoList$1(n0 n0Var) {
        super(2);
        this.this$0 = n0Var;
    }

    @Nullable
    public final List<GalaxySKUInfo> invoke(@Nullable List<GalaxySKUPrice> list, @Nullable List<GalaxyProductDetail.GalaxySkuProperty> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492084206")) {
            return (List) iSurgeon.surgeon$dispatch("-492084206", new Object[]{this, list, list2});
        }
        if (list == null) {
            return EmptyList.INSTANCE;
        }
        List<GalaxySKUPrice> list3 = list;
        n0 n0Var = this.this$0;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list3));
        for (GalaxySKUPrice galaxySKUPrice : list3) {
            com.aliexpress.android.moduleaisku.util.x xVar = com.aliexpress.android.moduleaisku.util.x.a;
            n0Var.getClass();
            List<GalaxyProductDetail.GalaxySkuProperty> list4 = list2;
            arrayList.add(xVar.a(galaxySKUPrice, list4, null, com.aliexpress.android.moduleaisku.util.t.a.b(null), null));
            list2 = list4;
        }
        return arrayList;
    }
}
