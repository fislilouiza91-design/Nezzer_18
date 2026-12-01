package com.aliexpress.w.library.page.rebind.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.aliexpress.w.library.widget.PhoneNumberAreaSelectView;
import hd1.d0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements he1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RebindVerifyFragment a;
    public final /* synthetic */ List<CountryConfig> b;
    public final /* synthetic */ Map<String, AreaCodeConfig> c;

    public a(RebindVerifyFragment rebindVerifyFragment, List<CountryConfig> list, Map<String, AreaCodeConfig> map) {
        this.a = rebindVerifyFragment;
        this.b = list;
        this.c = map;
    }

    @Override // he1.a
    public final void onItemClick(String str) {
        List<String> areaCodes;
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917249971")) {
            iSurgeon.surgeon$dispatch("917249971", new Object[]{this, str2});
            return;
        }
        i.f(str2, "itemData");
        List<CountryConfig> list = this.b;
        RebindVerifyFragment rebindVerifyFragment = this.a;
        CountryConfig countryConfigW3 = rebindVerifyFragment.w3(str2, list);
        if (countryConfigW3 == null || (areaCodes = countryConfigW3.getAreaCodes()) == null || areaCodes.isEmpty()) {
            return;
        }
        d0 d0Var = rebindVerifyFragment.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        PhoneNumberAreaSelectView.setData$default(d0Var.f, areaCodes, null, 2, null);
        rebindVerifyFragment.A3(null, areaCodes.get(0), this.c);
    }
}
