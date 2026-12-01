package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.sdk.model.UltronParser;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d0 implements UltronParser.b {
    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    public final hk.a b(IDMComponent iDMComponent) {
        if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$placeOrderResultAction")) {
            return new e0(iDMComponent, "native$placeOrderResultAction");
        }
        return null;
    }
}
