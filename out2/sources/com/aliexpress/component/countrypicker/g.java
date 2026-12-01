package com.aliexpress.component.countrypicker;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.AddressNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements d61.f.a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public g(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    public final Object run(d61.f.b bVar) {
        boolean z = true;
        ProvinceCitySelectActivity provinceCitySelectActivity = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850666002")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1850666002", new Object[]{this, bVar});
        }
        try {
            provinceCitySelectActivity.mProvinceListJson = null;
            provinceCitySelectActivity.mCityListJson = null;
            provinceCitySelectActivity.k = null;
            provinceCitySelectActivity.l = null;
            if (!TextUtils.isEmpty(provinceCitySelectActivity.m.countryId) && !provinceCitySelectActivity.m.isHasProvince) {
                return Boolean.FALSE;
            }
            try {
                provinceCitySelectActivity.k = ProvinceCitySelectActivity.access$1900(provinceCitySelectActivity, provinceCitySelectActivity.m.countryId);
                provinceCitySelectActivity.k = provinceCitySelectActivity.r(provinceCitySelectActivity.k);
                AddressNode addressNode = provinceCitySelectActivity.k;
                int i = ie.a.a;
                provinceCitySelectActivity.mProvinceListJson = JSON.toJSONString(addressNode);
                if (provinceCitySelectActivity.k != null) {
                    provinceCitySelectActivity.t(provinceCitySelectActivity.k.i18nMap);
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
            }
            if (provinceCitySelectActivity.k != null && !com.aliexpress.service.utils.x.c(provinceCitySelectActivity.mProvinceListJson)) {
                if (TextUtils.isEmpty(provinceCitySelectActivity.m.provinceId)) {
                    return Boolean.TRUE;
                }
                provinceCitySelectActivity.m.isHasCity = ProvinceCitySelectActivity.access$2200(provinceCitySelectActivity, provinceCitySelectActivity.m.countryId, provinceCitySelectActivity.m.provinceId);
                if (!provinceCitySelectActivity.m.isHasCity) {
                    return Boolean.TRUE;
                }
                try {
                    provinceCitySelectActivity.l = ProvinceCitySelectActivity.access$2300(provinceCitySelectActivity, provinceCitySelectActivity.m.countryId, provinceCitySelectActivity.m.provinceId);
                    provinceCitySelectActivity.l = provinceCitySelectActivity.q(provinceCitySelectActivity.l);
                    AddressNode addressNode2 = provinceCitySelectActivity.l;
                    int i2 = ie.a.a;
                    provinceCitySelectActivity.mCityListJson = JSON.toJSONString(addressNode2);
                    if (provinceCitySelectActivity.l != null) {
                        ProvinceCitySelectActivity.access$2500(provinceCitySelectActivity, provinceCitySelectActivity.l.i18nMap);
                    }
                } catch (Exception e2) {
                    com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                }
                if (provinceCitySelectActivity.l == null || com.aliexpress.service.utils.x.c(provinceCitySelectActivity.mCityListJson)) {
                    provinceCitySelectActivity.F = true;
                    return Boolean.FALSE;
                }
            }
            provinceCitySelectActivity.E = true;
            return Boolean.FALSE;
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
