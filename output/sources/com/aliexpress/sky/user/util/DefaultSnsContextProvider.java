package com.aliexpress.sky.user.util;

import androidx.annotation.NonNull;
import com.alibaba.sky.auth.snsuser.interf.SnsContextProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DefaultSnsContextProvider implements SnsContextProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String parentPage;

    public DefaultSnsContextProvider(String str) {
        this.parentPage = c0.a(str);
    }

    @Override // com.alibaba.sky.auth.snsuser.interf.SnsContextProvider
    @NonNull
    public String getParentPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1765308261") ? (String) iSurgeon.surgeon$dispatch("1765308261", new Object[]{this}) : this.parentPage;
    }
}
