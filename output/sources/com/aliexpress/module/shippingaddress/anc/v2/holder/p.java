package com.aliexpress.module.shippingaddress.anc.v2.holder;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.util.HtmlUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p implements HtmlUtils.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.shippingaddress.util.HtmlUtils.a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399033855")) {
            iSurgeon.surgeon$dispatch("-1399033855", new Object[]{this, str});
        }
    }
}
