package com.aliexpress.android.moduleaidetail.legacy.detail.data.sku;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detail/data/sku/GalaxySKUInfo;", "Ljava/io/Serializable;", "()V", "skuId", InitSecurityBridge.BLANK_STRING, "getSkuId", "()Ljava/lang/Long;", "setSkuId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxySKUInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Long skuId;

    @Nullable
    public final Long getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868499956") ? (Long) iSurgeon.surgeon$dispatch("-1868499956", new Object[]{this}) : this.skuId;
    }

    public final void setSkuId(@Nullable Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "621897012")) {
            iSurgeon.surgeon$dispatch("621897012", new Object[]{this, l});
        } else {
            this.skuId = l;
        }
    }
}
