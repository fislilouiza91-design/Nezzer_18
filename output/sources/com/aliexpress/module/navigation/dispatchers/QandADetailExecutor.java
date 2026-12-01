package com.aliexpress.module.navigation.dispatchers;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.navigation.AEExecutor;
import com.aliexpress.module.navigation.annotation.InnerSupport;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@InnerSupport(path = "QandADetail")
public class QandADetailExecutor extends AEExecutor.NavExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.navigation.AEExecutor.NavExecutor
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1200520779") ? (String) iSurgeon.surgeon$dispatch("1200520779", new Object[]{this}) : "https://m.aliexpress.com/app/question/questionDetail.html";
    }
}
