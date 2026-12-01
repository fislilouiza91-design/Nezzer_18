package com.huawei.hms.support.api.hwid;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HuaweiIdGetTokenOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47622b;

    public HuaweiIdGetTokenOptions(String str, boolean z12) {
        this.f47621a = str;
        this.f47622b = z12;
    }

    public static HuaweiIdGetTokenOptions fromJsonObject(JSONObject jSONObject) throws JSONException {
        return new HuaweiIdGetTokenOptions(jSONObject.optString("accountName"), jSONObject.optBoolean("fromGetToken", false));
    }

    public String getAccountName() {
        return this.f47621a;
    }

    public boolean isFromGetToken() {
        return this.f47622b;
    }

    public void setAccountName(String str) {
        this.f47621a = str;
    }

    public void setFromGetToken(boolean z12) {
        this.f47622b = z12;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f47621a)) {
            jSONObject.put("accountName", this.f47621a);
        }
        jSONObject.put("fromGetToken", this.f47622b);
        return jSONObject;
    }
}
