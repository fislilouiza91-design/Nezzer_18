package com.huawei.hms.hatool;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class g1 extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47211g = "";

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "1");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f47308d);
        jSONObject.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, this.f47305a);
        jSONObject.put("hmac", this.f47211g);
        jSONObject.put("chifer", this.f47310f);
        jSONObject.put("timestamp", this.f47306b);
        jSONObject.put("servicetag", this.f47307c);
        jSONObject.put("requestid", this.f47309e);
        return jSONObject;
    }

    public void g(String str) {
        this.f47211g = str;
    }
}
