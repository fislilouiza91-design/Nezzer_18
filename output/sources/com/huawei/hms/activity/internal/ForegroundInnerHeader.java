package com.huawei.hms.activity.internal;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ForegroundInnerHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f46757c;

    public void fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f46755a = JsonUtil.getIntValue(jSONObject, "apkVersion");
            this.f46756b = JsonUtil.getStringValue(jSONObject, "action");
            this.f46757c = JsonUtil.getStringValue(jSONObject, "responseCallbackKey");
        } catch (JSONException e12) {
            HMSLog.e("ForegroundInnerHeader", "fromJson failed: " + e12.getMessage());
        }
    }

    public String getAction() {
        return this.f46756b;
    }

    public int getApkVersion() {
        return this.f46755a;
    }

    public String getResponseCallbackKey() {
        return this.f46757c;
    }

    public void setAction(String str) {
        this.f46756b = str;
    }

    public void setApkVersion(int i12) {
        this.f46755a = i12;
    }

    public void setResponseCallbackKey(String str) {
        this.f46757c = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("apkVersion", this.f46755a);
            jSONObject.put("action", this.f46756b);
            jSONObject.put("responseCallbackKey", this.f46757c);
        } catch (JSONException e12) {
            HMSLog.e("ForegroundInnerHeader", "ForegroundInnerHeader toJson failed: " + e12.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "apkVersion:" + this.f46755a + ", action:" + this.f46756b + ", responseCallbackKey:" + this.f46757c;
    }
}
