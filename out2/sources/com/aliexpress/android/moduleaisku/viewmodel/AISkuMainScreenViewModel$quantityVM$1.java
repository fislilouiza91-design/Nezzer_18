package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {InitSecurityBridge.BLANK_STRING, "selectedSKUStock", "maxBuyingLimit", "quantity", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "<anonymous parameter 3>", "Lcom/aliexpress/android/moduleaisku/viewmodel/c2;", "invoke", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;)Lcom/aliexpress/android/moduleaisku/viewmodel/c2;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AISkuMainScreenViewModel$quantityVM$1 extends Lambda implements kv1.r<Integer, Integer, Integer, GalaxySKUInfo, c2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuMainScreenViewModel$quantityVM$1 INSTANCE = new AISkuMainScreenViewModel$quantityVM$1();

    public AISkuMainScreenViewModel$quantityVM$1() {
        super(4);
    }

    @Nullable
    public final c2 invoke(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090867113")) {
            return (c2) iSurgeon.surgeon$dispatch("2090867113", new Object[]{this, num, num2, num3, galaxySKUInfo});
        }
        return new c2(num3 != null ? num3.intValue() : 1, num2 != null ? num2.intValue() : 0, 1, num != null ? num.intValue() : 0);
    }
}
