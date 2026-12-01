package com.aliexpress.android.moduleaisku.usecase.p001bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/moduleaisku/usecase/bottombar/AISkuAddToShopcartResultPdpExtend;", "Lcom/aliexpress/module/shopcart/service/pojo/AddToShopcartResult;", "()V", "detailDealToast", InitSecurityBridge.BLANK_STRING, "getDetailDealToast", "()Z", "setDetailDealToast", "(Z)V", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAddToShopcartResultPdpExtend extends AddToShopcartResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean detailDealToast;

    public final boolean getDetailDealToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-788603352") ? ((Boolean) iSurgeon.surgeon$dispatch("-788603352", new Object[]{this})).booleanValue() : this.detailDealToast;
    }

    public final void setDetailDealToast(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658693468")) {
            iSurgeon.surgeon$dispatch("-1658693468", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.detailDealToast = z;
        }
    }
}
