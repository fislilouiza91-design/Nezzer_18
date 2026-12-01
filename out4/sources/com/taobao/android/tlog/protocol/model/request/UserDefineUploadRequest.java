package com.taobao.android.tlog.protocol.model.request;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UserDefineUploadRequest {
    private String TAG = "TLOG.Protocol.UserDefineUploadRequest";
    public String bizCode;
    public String bizType;
    public Map<String, String> extraInfo;

    public void parse(JSON json, CommandInfo commandInfo) throws Exception {
        JSONObject jSONObject;
        JSONObject jSONObject2 = (JSONObject) json;
        if (jSONObject2.containsKey("bizType")) {
            this.bizType = jSONObject2.getString("bizType");
        }
        if (jSONObject2.containsKey(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE)) {
            this.bizCode = jSONObject2.getString(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE);
        }
        if (!jSONObject2.containsKey("extraInfo") || (jSONObject = jSONObject2.getJSONObject("extraInfo")) == null) {
            return;
        }
        try {
            if (jSONObject.size() > 0) {
                this.extraInfo = new HashMap();
                for (Map.Entry entry : jSONObject.entrySet()) {
                    this.extraInfo.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Exception unused) {
        }
    }
}
