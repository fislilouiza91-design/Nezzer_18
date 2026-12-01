package com.aliexpress.w.library.page.open.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.aliexpress.w.library.widget.PhoneNumberAreaSelectView;
import hd1.x;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements he1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OpenWalletBindPhoneFragment a;
    public final /* synthetic */ List<CountryConfig> b;
    public final /* synthetic */ Map<String, AreaCodeConfig> c;

    public e(OpenWalletBindPhoneFragment openWalletBindPhoneFragment, List<CountryConfig> list, Map<String, AreaCodeConfig> map) {
        this.a = openWalletBindPhoneFragment;
        this.b = list;
        this.c = map;
    }

    @Override // he1.a
    public final void onItemClick(String str) {
        List<String> areaCodes;
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894051700")) {
            iSurgeon.surgeon$dispatch("894051700", new Object[]{this, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "itemData");
        List<CountryConfig> list = this.b;
        OpenWalletBindPhoneFragment openWalletBindPhoneFragment = this.a;
        CountryConfig countryConfigT3 = openWalletBindPhoneFragment.t3(str2, list);
        if (countryConfigT3 == null || (areaCodes = countryConfigT3.getAreaCodes()) == null || areaCodes.isEmpty()) {
            return;
        }
        x xVar = openWalletBindPhoneFragment.p;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        PhoneNumberAreaSelectView.setData$default(xVar.d, areaCodes, null, 2, null);
        openWalletBindPhoneFragment.w3(null, areaCodes.get(0), this.c);
    }
}
