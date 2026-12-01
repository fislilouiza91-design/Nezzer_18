package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "propList", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuProperty;", "priceList", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "invoke", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$isSPUProduct$1 extends Lambda implements kv1.p<List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySKUPrice>, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuMainScreenViewModel$isSPUProduct$1 INSTANCE = new AISkuMainScreenViewModel$isSPUProduct$1();

    public AISkuMainScreenViewModel$isSPUProduct$1() {
        super(2);
    }

    @Nullable
    public final Boolean invoke(@Nullable List<GalaxyProductDetail.GalaxySkuProperty> list, @Nullable List<GalaxySKUPrice> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002414784")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1002414784", new Object[]{this, list, list2});
        }
        List<GalaxyProductDetail.GalaxySkuProperty> list3 = list;
        return Boolean.valueOf((list3 == null || list3.isEmpty()) && list2 != null && (list2.isEmpty() ^ true));
    }
}
