package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxySKUPrice;", "skuPriceDTOList", InitSecurityBridge.BLANK_STRING, "selectSKU", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$notifySelectedSKUInfo$1 extends Lambda implements kv1.p<List<? extends GalaxySKUPrice>, GalaxySKUInfo, GalaxySKUPrice> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuMainScreenViewModel$notifySelectedSKUInfo$1 INSTANCE = new AISkuMainScreenViewModel$notifySelectedSKUInfo$1();

    public AISkuMainScreenViewModel$notifySelectedSKUInfo$1() {
        super(2);
    }

    @Nullable
    public final GalaxySKUPrice invoke(@Nullable List<GalaxySKUPrice> list, @Nullable GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804191336")) {
            return (GalaxySKUPrice) iSurgeon.surgeon$dispatch("-1804191336", new Object[]{this, list, galaxySKUInfo});
        }
        Object obj = null;
        if (list == null || galaxySKUInfo == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((GalaxySKUPrice) obj2).skuId == galaxySKUInfo.getSkuId()) {
                obj = obj2;
                break;
            }
        }
        return (GalaxySKUPrice) obj;
    }
}
