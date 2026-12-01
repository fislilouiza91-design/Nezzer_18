package com.lazada.msg.ui.chatsetting.black;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import java.util.HashMap;
import java.util.Map;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BlackListAddRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    private String userId;
    private String userType;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-543031713") ? (String) iSurgeon.surgeon$dispatch("-543031713", new Object[]{this}) : this.API_NAME;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-710641889") ? (String) iSurgeon.surgeon$dispatch("-710641889", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1099734964") ? ((Boolean) iSurgeon.surgeon$dispatch("1099734964", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467731760") ? ((Boolean) iSurgeon.surgeon$dispatch("1467731760", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463558239")) {
            iSurgeon.surgeon$dispatch("463558239", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608902600")) {
            iSurgeon.surgeon$dispatch("-608902600", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272556860")) {
            iSurgeon.surgeon$dispatch("1272556860", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230993559")) {
            iSurgeon.surgeon$dispatch("-1230993559", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }

    public void setUserType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647329430")) {
            iSurgeon.surgeon$dispatch("-647329430", new Object[]{this, str});
        } else {
            this.userType = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123651639")) {
            iSurgeon.surgeon$dispatch("2123651639", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206236880")) {
            return (Map) iSurgeon.surgeon$dispatch("206236880", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put("apiName", this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put(CommonConstant.KEY_ACCESS_TOKEN, this.accessToken);
        jSONObject.put("buyerUserId", this.userId);
        jSONObject.put("buyerUserAccountType", "AE_BUYER");
        jSONObject.put("sellerUserAccountType", "AE_SELLER");
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        return map;
    }
}
