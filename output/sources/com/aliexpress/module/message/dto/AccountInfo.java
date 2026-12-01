package com.aliexpress.module.message.dto;

import androidx.annotation.Nullable;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AccountInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -8619413898951549372L;

    @Nullable
    public String accountId;

    @Nullable
    public String accountName;

    @Nullable
    public String iconUrl;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124392582")) {
            return (String) iSurgeon.surgeon$dispatch("-124392582", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AccountInfo{accountId='");
        sb2.append(this.accountId);
        sb2.append("', accountName='");
        sb2.append(this.accountName);
        sb2.append("', iconUrl='");
        return a0.b(sb2, this.iconUrl, "'}");
    }
}
