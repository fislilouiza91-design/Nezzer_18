package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

    public final boolean a(@Nullable ProductUltronDetail productUltronDetail) {
        boolean zA;
        ProductUltronDetail.ProductTagInfo productTagInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332468738")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1332468738", new Object[]{this, productUltronDetail})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-358346072")) {
            zA = ((Boolean) iSurgeon2.surgeon$dispatch("-358346072", new Object[]{this, productUltronDetail})).booleanValue();
        } else {
            zA = kotlin.jvm.internal.i.a((productUltronDetail == null || (productTagInfo = productUltronDetail.productTagInfo) == null) ? null : productTagInfo.uniformScene, "choiceDetail");
        }
        return zA && z.a.p1(productUltronDetail);
    }

    public final boolean b(@Nullable ProductUltronDetail productUltronDetail) {
        ProductUltronDetail.ProductTagInfo productTagInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048001575")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1048001575", new Object[]{this, productUltronDetail})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((productUltronDetail == null || (productTagInfo = productUltronDetail.productTagInfo) == null) ? null : productTagInfo.recBizScene, "app#ChoiceDetail#ES");
    }

    public final boolean c(@Nullable ProductUltronDetail productUltronDetail) {
        ProductUltronDetail.ProductTagInfo productTagInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304046401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-304046401", new Object[]{this, productUltronDetail})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((productUltronDetail == null || (productTagInfo = productUltronDetail.productTagInfo) == null) ? null : productTagInfo.recBizScene, "app#ChoiceDetail#JP");
    }

    public final boolean d(@Nullable ProductUltronDetail productUltronDetail) {
        ProductUltronDetail.ProductTagInfo productTagInfo;
        ProductUltronDetail.AppSwitchInfo appSwitchInfo;
        ProductUltronDetail.ProductTagInfo productTagInfo2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756094048")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1756094048", new Object[]{this, productUltronDetail})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((productUltronDetail == null || (productTagInfo2 = productUltronDetail.productTagInfo) == null) ? null : productTagInfo2.recBizScene, "app#ChoiceDetail#KR") || !(productUltronDetail == null || (productTagInfo = productUltronDetail.productTagInfo) == null || (appSwitchInfo = productTagInfo.appSwitchInfo) == null || !appSwitchInfo.krNew);
    }

    public final boolean e(@Nullable ProductUltronDetail productUltronDetail) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2118427771") ? ((Boolean) iSurgeon.surgeon$dispatch("-2118427771", new Object[]{this, productUltronDetail})).booleanValue() : z.a.g(productUltronDetail);
    }
}
