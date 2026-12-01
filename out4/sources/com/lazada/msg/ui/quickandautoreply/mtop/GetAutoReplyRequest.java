package com.lazada.msg.ui.quickandautoreply.mtop;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import java.util.HashMap;
import java.util.Map;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetAutoReplyRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    private int groupId;
    private String sellerId;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620254938") ? (String) iSurgeon.surgeon$dispatch("1620254938", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1615678215") ? (String) iSurgeon.surgeon$dispatch("1615678215", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "623637089") ? (String) iSurgeon.surgeon$dispatch("623637089", new Object[]{this}) : this.accessToken;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "51878212") ? (String) iSurgeon.surgeon$dispatch("51878212", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188042799") ? ((Boolean) iSurgeon.surgeon$dispatch("1188042799", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "432215275") ? ((Boolean) iSurgeon.surgeon$dispatch("432215275", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194032316")) {
            iSurgeon.surgeon$dispatch("-1194032316", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876179535")) {
            iSurgeon.surgeon$dispatch("876179535", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147070667")) {
            iSurgeon.surgeon$dispatch("-147070667", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644419085")) {
            iSurgeon.surgeon$dispatch("-1644419085", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721339849")) {
            iSurgeon.surgeon$dispatch("-1721339849", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSellerId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916458470")) {
            iSurgeon.surgeon$dispatch("-1916458470", new Object[]{this, str});
        } else {
            this.sellerId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8029006")) {
            iSurgeon.surgeon$dispatch("-8029006", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646476299")) {
            return (Map) iSurgeon.surgeon$dispatch("646476299", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put("apiName", this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("groupId", 0);
        jSONObject.put("sellerId", this.sellerId);
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        return map;
    }
}
