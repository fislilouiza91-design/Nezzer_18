package com.aliexpress.w.library.page.open.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements he1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OpenWalletBindPhoneFragment a;
    public final /* synthetic */ Map<String, AreaCodeConfig> b;

    public f(OpenWalletBindPhoneFragment openWalletBindPhoneFragment, Map<String, AreaCodeConfig> map) {
        this.a = openWalletBindPhoneFragment;
        this.b = map;
    }

    @Override // he1.a
    public final void onItemClick(String str) {
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675434699")) {
            iSurgeon.surgeon$dispatch("-1675434699", new Object[]{this, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, "itemData");
            this.a.w3(null, str2, this.b);
        }
    }
}
