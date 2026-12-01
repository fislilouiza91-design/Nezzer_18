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
public class BlackListDeleteRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;
    private String sellerUserAccountType;
    private String userId;
    private String userType;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-110708817") ? (String) iSurgeon.surgeon$dispatch("-110708817", new Object[]{this}) : this.API_NAME;
    }

    public String getSellerUserAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2112498228") ? (String) iSurgeon.surgeon$dispatch("2112498228", new Object[]{this}) : this.sellerUserAccountType;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558148657") ? (String) iSurgeon.surgeon$dispatch("-558148657", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "973994244") ? ((Boolean) iSurgeon.surgeon$dispatch("973994244", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "889984128") ? ((Boolean) iSurgeon.surgeon$dispatch("889984128", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980666127")) {
            iSurgeon.surgeon$dispatch("980666127", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186650232")) {
            iSurgeon.surgeon$dispatch("-1186650232", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107863692")) {
            iSurgeon.surgeon$dispatch("107863692", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSellerUserAccountType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598000834")) {
            iSurgeon.surgeon$dispatch("598000834", new Object[]{this, str});
        } else {
            this.sellerUserAccountType = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078500327")) {
            iSurgeon.surgeon$dispatch("-1078500327", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }

    public void setUserType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130221542")) {
            iSurgeon.surgeon$dispatch("-130221542", new Object[]{this, str});
        } else {
            this.userType = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738992761")) {
            iSurgeon.surgeon$dispatch("-1738992761", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343033312")) {
            return (Map) iSurgeon.surgeon$dispatch("-343033312", new Object[]{this});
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
