package com.lazada.msg.ui.component.combinepanel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import java.util.HashMap;
import java.util.Map;
import sx1.a;
import za0.e;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetBCIMBottomPlusMenuRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String targetAccountId;
    private String API_NAME = "mtop.global.im.app.buyer.button.menu";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809222851") ? (String) iSurgeon.surgeon$dispatch("-1809222851", new Object[]{this}) : this.API_NAME;
    }

    public String getTargetAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518606400") ? (String) iSurgeon.surgeon$dispatch("-1518606400", new Object[]{this}) : this.targetAccountId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772533889") ? (String) iSurgeon.surgeon$dispatch("772533889", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224030574") ? ((Boolean) iSurgeon.surgeon$dispatch("-224030574", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639369358") ? ((Boolean) iSurgeon.surgeon$dispatch("639369358", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133661375")) {
            iSurgeon.surgeon$dispatch("-133661375", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437265002")) {
            iSurgeon.surgeon$dispatch("-1437265002", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214761702")) {
            iSurgeon.surgeon$dispatch("-214761702", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setTargetAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449655222")) {
            iSurgeon.surgeon$dispatch("449655222", new Object[]{this, str});
        } else {
            this.targetAccountId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857460501")) {
            iSurgeon.surgeon$dispatch("857460501", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824128722")) {
            return (Map) iSurgeon.surgeon$dispatch("-1824128722", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put("apiName", this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("targetAccountId", this.targetAccountId);
        jSONObject.put("country", k.d(e.class).getCountryCode());
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        return map;
    }
}
