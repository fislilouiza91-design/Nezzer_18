package com.aliexpress.module.message.dto;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ConversationProfileInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 8354706014691268798L;

    @Nullable
    public AccountInfo buyerInfo;

    @Nullable
    public AccountInfo sellerInfo;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756255693")) {
            return (String) iSurgeon.surgeon$dispatch("-756255693", new Object[]{this});
        }
        return "ConversationProfileInfo{sellerInfo=" + this.sellerInfo + ", buyerInfo=" + this.buyerInfo + '}';
    }
}
