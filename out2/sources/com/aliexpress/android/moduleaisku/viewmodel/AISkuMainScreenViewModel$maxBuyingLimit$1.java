package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "_selectedSKUStock", "selectSKU", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "invoke", "(Ljava/lang/Integer;Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$maxBuyingLimit$1 extends Lambda implements kv1.p<Integer, GalaxySKUInfo, Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ n0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuMainScreenViewModel$maxBuyingLimit$1(n0 n0Var) {
        super(2);
        this.this$0 = n0Var;
    }

    @Nullable
    public final Integer invoke(@Nullable Integer num, @Nullable GalaxySKUInfo galaxySKUInfo) {
        JSONObject jSONObjectN0;
        JSONObject jSONObject;
        String string;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102500423")) {
            return (Integer) iSurgeon.surgeon$dispatch("102500423", new Object[]{this, num, galaxySKUInfo});
        }
        return (galaxySKUInfo == null || (jSONObjectN0 = this.this$0.N0()) == null || (jSONObject = jSONObjectN0.getJSONObject(String.valueOf(galaxySKUInfo.getSkuId()))) == null || (string = jSONObject.getString("maxBuyCount")) == null || (numH = kotlin.text.s.h(string)) == null) ? num : numH;
    }
}
