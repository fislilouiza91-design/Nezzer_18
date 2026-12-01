package com.huawei.hms.support.api.entity.account;

import android.text.TextUtils;
import com.huawei.hms.support.feature.result.CommonConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetAssistTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47608c;

    public GetAssistTokenRequest(String str) {
        this.f47606a = str;
    }

    public String getSessionId() {
        return this.f47608c;
    }

    public String getUserIdentify() {
        return this.f47607b;
    }

    public void setSessionId(String str) {
        this.f47608c = str;
    }

    public void setUserIdentify(String str) {
        this.f47607b = str;
    }

    public String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f47606a)) {
            jSONObject.putOpt(CommonConstant.KEY_ACCESS_TOKEN, this.f47606a);
        }
        if (!TextUtils.isEmpty(this.f47607b)) {
            jSONObject.putOpt(CommonConstant.KEY_USER_IDENTIFY, this.f47607b);
        }
        if (!TextUtils.isEmpty(this.f47608c)) {
            jSONObject.putOpt("sessionId", this.f47608c);
        }
        return jSONObject.toString();
    }
}
