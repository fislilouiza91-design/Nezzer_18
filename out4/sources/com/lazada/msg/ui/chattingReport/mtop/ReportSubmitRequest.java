package com.lazada.msg.ui.chattingReport.mtop;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.message.common.constant.EventConstants;
import java.util.HashMap;
import java.util.Map;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReportSubmitRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "mtop.global.ae.im.biz.buyer.report";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String reportDesc = null;
    private String sessionViewId = null;
    private String reportUserId = null;
    private String reportedUserId = null;
    private String reasonCategory = null;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1499391412") ? (String) iSurgeon.surgeon$dispatch("1499391412", new Object[]{this}) : this.API_NAME;
    }

    public String getReasonCategory() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "42507206") ? (String) iSurgeon.surgeon$dispatch("42507206", new Object[]{this}) : this.reasonCategory;
    }

    public String getReportDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "943050569") ? (String) iSurgeon.surgeon$dispatch("943050569", new Object[]{this}) : this.reportDesc;
    }

    public String getReportUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-331125954") ? (String) iSurgeon.surgeon$dispatch("-331125954", new Object[]{this}) : this.reportUserId;
    }

    public String getReportedUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1623027747") ? (String) iSurgeon.surgeon$dispatch("-1623027747", new Object[]{this}) : this.reportedUserId;
    }

    public String getSessionViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1506699496") ? (String) iSurgeon.surgeon$dispatch("1506699496", new Object[]{this}) : this.sessionViewId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1572000042") ? (String) iSurgeon.surgeon$dispatch("1572000042", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "526700809") ? ((Boolean) iSurgeon.surgeon$dispatch("526700809", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "537722693") ? ((Boolean) iSurgeon.surgeon$dispatch("537722693", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645834326")) {
            iSurgeon.surgeon$dispatch("-645834326", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538911667")) {
            iSurgeon.surgeon$dispatch("-1538911667", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887041041")) {
            iSurgeon.surgeon$dispatch("887041041", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setReasonCategory(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094350632")) {
            iSurgeon.surgeon$dispatch("-2094350632", new Object[]{this, str});
        } else {
            this.reasonCategory = str;
        }
    }

    public void setReportDesc(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354880437")) {
            iSurgeon.surgeon$dispatch("1354880437", new Object[]{this, str});
        } else {
            this.reportDesc = str;
        }
    }

    public void setReportUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277088928")) {
            iSurgeon.surgeon$dispatch("-1277088928", new Object[]{this, str});
        } else {
            this.reportUserId = str;
        }
    }

    public void setReportedUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108640673")) {
            iSurgeon.surgeon$dispatch("2108640673", new Object[]{this, str});
        } else {
            this.reportedUserId = str;
        }
    }

    public void setSessionViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889347726")) {
            iSurgeon.surgeon$dispatch("1889347726", new Object[]{this, str});
        } else {
            this.sessionViewId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128892532")) {
            iSurgeon.surgeon$dispatch("-128892532", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521244827")) {
            return (Map) iSurgeon.surgeon$dispatch("-1521244827", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put("apiName", this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reasonCategory", this.reasonCategory);
        jSONObject.put("reportDesc", this.reportDesc);
        jSONObject.put("reportUserId", this.reportUserId);
        jSONObject.put("reportedUserId", this.reportedUserId);
        jSONObject.put(EventConstants.EVENT_KEY_SESSION_VIEW_ID, this.sessionViewId);
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        return map;
    }
}
