package com.huawei.hms.hwid;

import com.iap.ac.android.rpc.multigateway.RpcGatewayConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class s extends am {
    public static s a(String str) throws JSONException {
        return new s().a(new JSONObject(str));
    }

    public s a(JSONObject jSONObject) {
        this.f47376a = jSONObject.optString(RpcGatewayConstants.APP_ID, null);
        this.f47377b = jSONObject.optString("packageName", null);
        this.f47378c = jSONObject.optLong("hmsSdkVersion");
        this.f47379d = jSONObject.optString("subAppId", null);
        return this;
    }
}
