package com.iap.ac.android.common.container.interceptor;

import com.iap.ac.android.common.log.ACLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BridgeResponse {
    public static final int ERROR_CODE_FORBIDDEN_ERROR = 4;
    public static final int ERROR_CODE_INVALID_PARAM = 2;
    public static final int ERROR_CODE_JAVA_EXCEPTION = 6;
    public static final int ERROR_CODE_NATIVE_NODE_NULL = 30;
    public static final int ERROR_CODE_NOT_FOUND = 1;
    public static final int ERROR_CODE_SUCCESS = 0;
    public static final int ERROR_CODE_SYSTEM_ERROR = 5;
    public static final int ERROR_CODE_UNAUTHORIZED_USERINFO = 10;
    public static final int ERROR_CODE_UNKNOWN_ERROR = 3;
    public static final int ERROR_CODE_USER_NOT_GRANT = 2001;
    private static final String KEY_SUCCESS = "success";
    private static final String TAG = "BridgeResponse";
    private JSONObject response;
    public static BridgeResponse SUCCESS = new BridgeResponse(null) { // from class: com.iap.ac.android.common.container.interceptor.BridgeResponse.1
        @Override // com.iap.ac.android.common.container.interceptor.BridgeResponse
        public JSONObject get() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("success", true);
                return jSONObject;
            } catch (JSONException e12) {
                ACLog.e(BridgeResponse.TAG, "put json failed", e12);
                return jSONObject;
            }
        }
    };
    public static BridgeResponse NOT_FOUND = new Error(1, "not implemented!");
    public static BridgeResponse INVALID_PARAM = new Error(2, "invalid parameter!");
    public static BridgeResponse UNKNOWN_ERROR = new Error(3, "unknown error!");
    public static BridgeResponse FORBIDDEN_ERROR = new Error(4, "forbidden error!");
    public static BridgeResponse UNAUTHORIZED_USERINFO_ERROR = new Error(10, "unauthorized error!");
    public static BridgeResponse NATIVE_NODE_NULL = new Error(10, "native node is null");

    public static class Error extends BridgeResponse {
        int errorCode;
        String errorMessage;

        public Error(int i12, String str) {
            super(null);
            this.errorCode = i12;
            this.errorMessage = str;
        }

        @Override // com.iap.ac.android.common.container.interceptor.BridgeResponse
        public JSONObject get() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error", this.errorCode);
                jSONObject.put("message", this.errorMessage);
                jSONObject.put("errorMessage", this.errorMessage);
                return jSONObject;
            } catch (JSONException e12) {
                ACLog.e(BridgeResponse.TAG, "put json failed", e12);
                return jSONObject;
            }
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }
    }

    public static class NamedValue extends BridgeResponse {
        JSONObject response;

        public NamedValue(String str, Object obj) {
            super(null);
            JSONObject jSONObject = new JSONObject();
            this.response = jSONObject;
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e12) {
                ACLog.e(BridgeResponse.TAG, "put json failed", e12);
            }
        }

        @Override // com.iap.ac.android.common.container.interceptor.BridgeResponse
        public JSONObject get() {
            return this.response;
        }
    }

    public BridgeResponse() {
    }

    public static Error newError(int i12, String str) {
        return new Error(i12, str);
    }

    public static NamedValue newValue(String str, Object obj) {
        return new NamedValue(str, obj);
    }

    public JSONObject get() {
        return this.response;
    }

    public BridgeResponse(JSONObject jSONObject) {
        this.response = jSONObject;
    }
}
