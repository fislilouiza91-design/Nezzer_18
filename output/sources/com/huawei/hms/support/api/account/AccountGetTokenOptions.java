package com.huawei.hms.support.api.account;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AccountGetTokenOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47600b;

    public AccountGetTokenOptions(String str, boolean z12) {
        this.f47599a = str;
        this.f47600b = z12;
    }

    public static AccountGetTokenOptions fromJsonObject(JSONObject jSONObject) throws JSONException {
        return new AccountGetTokenOptions(jSONObject.optString("accountName"), jSONObject.optBoolean("fromGetToken", false));
    }

    public String getAccountName() {
        return this.f47599a;
    }

    public boolean isFromGetToken() {
        return this.f47600b;
    }

    public void setAccountName(String str) {
        this.f47599a = str;
    }

    public void setFromGetToken(boolean z12) {
        this.f47600b = z12;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f47599a)) {
            jSONObject.put("accountName", this.f47599a);
        }
        jSONObject.put("fromGetToken", this.f47600b);
        return jSONObject;
    }
}
