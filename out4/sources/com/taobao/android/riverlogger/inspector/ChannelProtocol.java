package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import com.taobao.analysis.v3.FalcoSpanStatus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ChannelProtocol {
    public static final String Code = "code";
    public static final String Error = "error";
    static final String Id = "id";
    public static final String Message = "message";
    public static final String Method = "method";
    public static final String Params = "params";
    public static final String ResponseId = "responseId";
    public static final String Result = "result";
    public static final String SessionId = "sessionId";

    public static JSONObject getError(int i, @NonNull String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i);
            if (str == null) {
                str = FalcoSpanStatus.FAILED;
            }
            jSONObject2.put("message", str);
            jSONObject.put("error", jSONObject2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
