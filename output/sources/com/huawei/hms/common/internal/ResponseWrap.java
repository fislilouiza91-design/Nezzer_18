package com.huawei.hms.common.internal;

import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ResponseWrap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ResponseHeader f47010b;

    public ResponseWrap(ResponseHeader responseHeader) {
        this.f47010b = responseHeader;
    }

    public boolean fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f47010b.setStatusCode(JsonUtil.getIntValue(jSONObject, "status_code"));
            this.f47010b.setErrorCode(JsonUtil.getIntValue(jSONObject, "error_code"));
            this.f47010b.setErrorReason(JsonUtil.getStringValue(jSONObject, "error_reason"));
            this.f47010b.setSrvName(JsonUtil.getStringValue(jSONObject, "srv_name"));
            this.f47010b.setApiName(JsonUtil.getStringValue(jSONObject, "api_name"));
            this.f47010b.setAppID(JsonUtil.getStringValue(jSONObject, HiAnalyticsConstant.BI_KEY_APP_ID));
            this.f47010b.setPkgName(JsonUtil.getStringValue(jSONObject, "pkg_name"));
            this.f47010b.setSessionId(JsonUtil.getStringValue(jSONObject, UTDataCollectorNodeColumn.SESSION_ID));
            this.f47010b.setTransactionId(JsonUtil.getStringValue(jSONObject, "transaction_id"));
            this.f47010b.setResolution(JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.HAS_RESOLUTION));
            this.f47009a = JsonUtil.getStringValue(jSONObject, "body");
            return true;
        } catch (JSONException e12) {
            HMSLog.e("ResponseWrap", "fromJson failed: " + e12.getMessage());
            return false;
        }
    }

    public String getBody() {
        if (TextUtils.isEmpty(this.f47009a)) {
            this.f47009a = new JSONObject().toString();
        }
        return this.f47009a;
    }

    public ResponseHeader getResponseHeader() {
        return this.f47010b;
    }

    public void setBody(String str) {
        this.f47009a = str;
    }

    public void setResponseHeader(ResponseHeader responseHeader) {
        this.f47010b = responseHeader;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f47010b.getStatusCode());
            jSONObject.put("error_code", this.f47010b.getErrorCode());
            jSONObject.put("error_reason", this.f47010b.getErrorReason());
            jSONObject.put("srv_name", this.f47010b.getSrvName());
            jSONObject.put("api_name", this.f47010b.getApiName());
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.f47010b.getAppID());
            jSONObject.put("pkg_name", this.f47010b.getPkgName());
            jSONObject.put("transaction_id", this.f47010b.getTransactionId());
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, this.f47010b.getResolution());
            String sessionId = this.f47010b.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                jSONObject.put(UTDataCollectorNodeColumn.SESSION_ID, sessionId);
            }
            if (!TextUtils.isEmpty(this.f47009a)) {
                jSONObject.put("body", this.f47009a);
            }
        } catch (JSONException e12) {
            HMSLog.e("ResponseWrap", "toJson failed: " + e12.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "ResponseWrap{body='" + this.f47009a + "', responseHeader=" + this.f47010b + '}';
    }
}
