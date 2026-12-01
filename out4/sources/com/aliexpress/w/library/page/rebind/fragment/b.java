package com.aliexpress.w.library.page.rebind.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import java.util.Map;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements he1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RebindVerifyFragment a;
    public final /* synthetic */ Map<String, AreaCodeConfig> b;

    public b(RebindVerifyFragment rebindVerifyFragment, Map<String, AreaCodeConfig> map) {
        this.a = rebindVerifyFragment;
        this.b = map;
    }

    @Override // he1.a
    public final void onItemClick(String str) {
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652236428")) {
            iSurgeon.surgeon$dispatch("-1652236428", new Object[]{this, str2});
        } else {
            i.f(str2, "itemData");
            this.a.A3(null, str2, this.b);
        }
    }
}
