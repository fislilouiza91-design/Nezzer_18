package com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SellerQuickReplyPanel a;

    public a(SellerQuickReplyPanel sellerQuickReplyPanel) {
        this.a = sellerQuickReplyPanel;
    }

    public final void a(SellerQuickReplyInfo sellerQuickReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961303219")) {
            iSurgeon.surgeon$dispatch("1961303219", new Object[]{this, sellerQuickReplyInfo});
            return;
        }
        if (sellerQuickReplyInfo == null || TextUtils.isEmpty(sellerQuickReplyInfo.value)) {
            return;
        }
        SellerQuickReplyPanel sellerQuickReplyPanel = this.a;
        if (sellerQuickReplyPanel.e != null) {
            ((MessagePanel.f) sellerQuickReplyPanel.e).a(sellerQuickReplyInfo.value);
        }
    }
}
