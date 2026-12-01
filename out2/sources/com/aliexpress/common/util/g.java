package com.aliexpress.common.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.pojo.Country;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Country a(String str) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078238507")) {
            return (Country) iSurgeon.surgeon$dispatch("1078238507", new Object[]{this, str});
        }
        JSONObject jSONObject = new JSONObject(str);
        Country country = new Country();
        country.setC(jSONObject.getString("c"));
        country.setN(jSONObject.getString("n"));
        return country;
    }
}
