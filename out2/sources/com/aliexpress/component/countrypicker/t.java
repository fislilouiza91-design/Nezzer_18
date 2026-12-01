package com.aliexpress.component.countrypicker;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.api.pojo.AddressNodesResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t implements d61.f.a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public t(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    public final Object run(d61.f.b bVar) {
        boolean z = true;
        ShippingAddressSelectActivity shippingAddressSelectActivity = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695612873")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1695612873", new Object[]{this, bVar});
        }
        try {
            shippingAddressSelectActivity.mCountryListJson = null;
            shippingAddressSelectActivity.mProvinceListJson = null;
            shippingAddressSelectActivity.mCityListJson = null;
            shippingAddressSelectActivity.l = null;
            shippingAddressSelectActivity.m = null;
            shippingAddressSelectActivity.n = null;
            try {
                String strK = tg0.e.q().k();
                if (TextUtils.isEmpty(strK)) {
                    shippingAddressSelectActivity.l = shippingAddressSelectActivity.getCountryListSync();
                    AddressNodesResult addressNodesResult = shippingAddressSelectActivity.l;
                    int i = ie.a.a;
                    shippingAddressSelectActivity.mCountryListJson = JSON.toJSONString(addressNodesResult);
                } else {
                    shippingAddressSelectActivity.mCountryListJson = strK;
                    int i2 = ie.a.a;
                    shippingAddressSelectActivity.l = (AddressNodesResult) JSON.parseObject(strK, AddressNodesResult.class);
                }
                if (!com.aliexpress.service.utils.x.c(shippingAddressSelectActivity.mCountryListJson) && shippingAddressSelectActivity.l.getResult() != null && shippingAddressSelectActivity.l.getResult().size() > 0) {
                    jb0.a.t().k(2, "ADDRESS", "COUNTRY", shippingAddressSelectActivity.mCountryListJson);
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
            }
            if (shippingAddressSelectActivity.l == null) {
                return Boolean.FALSE;
            }
            if (TextUtils.isEmpty(shippingAddressSelectActivity.o.countryId)) {
                return Boolean.TRUE;
            }
            try {
                shippingAddressSelectActivity.m = ShippingAddressSelectActivity.access$2200(shippingAddressSelectActivity, shippingAddressSelectActivity.o.countryId);
                if (shippingAddressSelectActivity.m != null && shippingAddressSelectActivity.m.result != null && shippingAddressSelectActivity.m.result.size() != 0 && shippingAddressSelectActivity.m.result.get(0) != null && ((AddressNode) shippingAddressSelectActivity.m.result.get(0)).children != null && ((AddressNode) shippingAddressSelectActivity.m.result.get(0)).children.size() != 0) {
                    shippingAddressSelectActivity.o.isHasProvince = true;
                    shippingAddressSelectActivity.m = shippingAddressSelectActivity.r(shippingAddressSelectActivity.m);
                    AddressNodesResult addressNodesResult2 = shippingAddressSelectActivity.m;
                    int i3 = ie.a.a;
                    shippingAddressSelectActivity.mProvinceListJson = JSON.toJSONString(addressNodesResult2);
                    if (shippingAddressSelectActivity.m != null) {
                        shippingAddressSelectActivity.t(shippingAddressSelectActivity.m.i18nMap);
                    }
                    if (com.aliexpress.service.utils.x.c(shippingAddressSelectActivity.mProvinceListJson)) {
                        return Boolean.FALSE;
                    }
                    if (TextUtils.isEmpty(shippingAddressSelectActivity.o.provinceId)) {
                        return Boolean.TRUE;
                    }
                    shippingAddressSelectActivity.o.isHasCity = ShippingAddressSelectActivity.access$2500(shippingAddressSelectActivity, shippingAddressSelectActivity.o.countryId, shippingAddressSelectActivity.o.provinceId);
                    if (!shippingAddressSelectActivity.o.isHasCity) {
                        return Boolean.TRUE;
                    }
                    try {
                        shippingAddressSelectActivity.n = ShippingAddressSelectActivity.access$2600(shippingAddressSelectActivity, shippingAddressSelectActivity.o.countryId, shippingAddressSelectActivity.o.provinceId);
                        shippingAddressSelectActivity.n = shippingAddressSelectActivity.q(shippingAddressSelectActivity.n);
                        AddressNode addressNode = shippingAddressSelectActivity.n;
                        int i4 = ie.a.a;
                        shippingAddressSelectActivity.mCityListJson = JSON.toJSONString(addressNode);
                        if (shippingAddressSelectActivity.n != null) {
                            ShippingAddressSelectActivity.access$2800(shippingAddressSelectActivity, shippingAddressSelectActivity.n.i18nMap);
                        }
                    } catch (Exception e2) {
                        com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                    }
                    if (com.aliexpress.service.utils.x.c(shippingAddressSelectActivity.mCityListJson)) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            } catch (Exception e3) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e3, new Object[0]);
            }
        } catch (Exception e4) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e4, new Object[0]);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
