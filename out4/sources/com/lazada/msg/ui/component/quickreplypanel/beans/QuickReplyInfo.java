package com.lazada.msg.ui.component.quickreplypanel.beans;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class QuickReplyInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ACTION_TYPE_DIALOG = "dialog";
    public static final String ACTION_TYPE_HREF = "href";
    private String actionCode;
    private String actionType;
    private JSONObject ext;
    private String href;
    private String iconUrl;
    private String id;
    private String mdsCode;
    private String txt;

    public QuickReplyInfo() {
    }

    public String getActionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1720416224") ? (String) iSurgeon.surgeon$dispatch("1720416224", new Object[]{this}) : this.actionCode;
    }

    public String getActionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1457172653") ? (String) iSurgeon.surgeon$dispatch("1457172653", new Object[]{this}) : this.actionType;
    }

    public JSONObject getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426199846") ? (JSONObject) iSurgeon.surgeon$dispatch("426199846", new Object[]{this}) : this.ext;
    }

    public String getHref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752038584") ? (String) iSurgeon.surgeon$dispatch("-1752038584", new Object[]{this}) : this.href;
    }

    public String getIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "279219695") ? (String) iSurgeon.surgeon$dispatch("279219695", new Object[]{this}) : this.iconUrl;
    }

    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588645816") ? (String) iSurgeon.surgeon$dispatch("588645816", new Object[]{this}) : this.id;
    }

    public String getMdsCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1983185406") ? (String) iSurgeon.surgeon$dispatch("-1983185406", new Object[]{this}) : this.mdsCode;
    }

    public String getTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "357172265") ? (String) iSurgeon.surgeon$dispatch("357172265", new Object[]{this}) : this.txt;
    }

    public void setActionCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316588034")) {
            iSurgeon.surgeon$dispatch("-316588034", new Object[]{this, str});
        } else {
            this.actionCode = str;
        }
    }

    public void setActionType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112795857")) {
            iSurgeon.surgeon$dispatch("112795857", new Object[]{this, str});
        } else {
            this.actionType = str;
        }
    }

    public void setExt(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883418850")) {
            iSurgeon.surgeon$dispatch("-883418850", new Object[]{this, jSONObject});
        } else {
            this.ext = jSONObject;
        }
    }

    public void setHref(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228621974")) {
            iSurgeon.surgeon$dispatch("1228621974", new Object[]{this, str});
        } else {
            this.href = str;
        }
    }

    public void setIconUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550377625")) {
            iSurgeon.surgeon$dispatch("-1550377625", new Object[]{this, str});
        } else {
            this.iconUrl = str;
        }
    }

    public void setId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90496730")) {
            iSurgeon.surgeon$dispatch("-90496730", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public void setMdsCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329508276")) {
            iSurgeon.surgeon$dispatch("1329508276", new Object[]{this, str});
        } else {
            this.mdsCode = str;
        }
    }

    public void setTxt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394013587")) {
            iSurgeon.surgeon$dispatch("-394013587", new Object[]{this, str});
        } else {
            this.txt = str;
        }
    }

    public QuickReplyInfo(JSONObject jSONObject) {
        this.iconUrl = jSONObject.getString("iconUrl");
        this.txt = jSONObject.getString("txt");
        this.actionCode = jSONObject.getString("actionCode");
        this.mdsCode = jSONObject.getString("mdsCode");
        this.id = jSONObject.getString(ProtocolConst.KEY_ID);
        this.actionType = jSONObject.getString("actionType");
        this.href = jSONObject.getString(ACTION_TYPE_HREF);
        this.ext = jSONObject.getJSONObject("ext");
    }
}
