package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "selectSKU", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "selectedSKUStock", InitSecurityBridge.BLANK_STRING, "invoke", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;Ljava/lang/Integer;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$skuStockText$1 extends Lambda implements kv1.p<GalaxySKUInfo, Integer, String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuMainScreenViewModel$skuStockText$1 INSTANCE = new AISkuMainScreenViewModel$skuStockText$1();

    public AISkuMainScreenViewModel$skuStockText$1() {
        super(2);
    }

    @Nullable
    public final String invoke(@Nullable GalaxySKUInfo galaxySKUInfo, @Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052250787")) {
            return (String) iSurgeon.surgeon$dispatch("-1052250787", new Object[]{this, galaxySKUInfo, num});
        }
        if (galaxySKUInfo == null) {
            return null;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        return iIntValue <= 0 ? com.aidc.immortal.a.a.getString(2131890944) : com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890945), String.valueOf(iIntValue));
    }
}
