package com.alibaba.aliexpresshd.notification;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TraceMap implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizTrackInfo;
    private String configId;
    private String contentFromTag;
    private String language;
    private String mainTitKey;
    private String mutiMTrace;
    private String pgBkId;
    private String pgNm;
    private String pushUuid;
    private String rmBkId;
    private String rmNm;
    private String subTitKey;
    private String t_b_t;
    private String traceId;

    public String getBizTrackInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1963858621") ? (String) iSurgeon.surgeon$dispatch("1963858621", new Object[]{this}) : this.bizTrackInfo;
    }

    public String getConfigId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575861876") ? (String) iSurgeon.surgeon$dispatch("1575861876", new Object[]{this}) : this.configId;
    }

    public String getContentFromTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1022142798") ? (String) iSurgeon.surgeon$dispatch("1022142798", new Object[]{this}) : this.contentFromTag;
    }

    public String getLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "439767631") ? (String) iSurgeon.surgeon$dispatch("439767631", new Object[]{this}) : this.language;
    }

    public String getMainTitKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "701450704") ? (String) iSurgeon.surgeon$dispatch("701450704", new Object[]{this}) : this.mainTitKey;
    }

    public String getMutiMTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "416085196") ? (String) iSurgeon.surgeon$dispatch("416085196", new Object[]{this}) : this.mutiMTrace;
    }

    public String getPgBkId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "248942674") ? (String) iSurgeon.surgeon$dispatch("248942674", new Object[]{this}) : this.pgBkId;
    }

    public String getPgNm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1235542029") ? (String) iSurgeon.surgeon$dispatch("1235542029", new Object[]{this}) : this.pgNm;
    }

    public String getPushUuid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828328044") ? (String) iSurgeon.surgeon$dispatch("828328044", new Object[]{this}) : this.pushUuid;
    }

    public String getRmBkId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "732628118") ? (String) iSurgeon.surgeon$dispatch("732628118", new Object[]{this}) : this.rmBkId;
    }

    public String getRmNm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19819183") ? (String) iSurgeon.surgeon$dispatch("-19819183", new Object[]{this}) : this.rmNm;
    }

    public String getSubTitKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "295634367") ? (String) iSurgeon.surgeon$dispatch("295634367", new Object[]{this}) : this.subTitKey;
    }

    @JSONField(name = "t_b_t")
    public String getT_b_t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1354314837") ? (String) iSurgeon.surgeon$dispatch("-1354314837", new Object[]{this}) : this.t_b_t;
    }

    public String getTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774967391") ? (String) iSurgeon.surgeon$dispatch("774967391", new Object[]{this}) : this.traceId;
    }

    public void setBizTrackInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147956161")) {
            iSurgeon.surgeon$dispatch("1147956161", new Object[]{this, str});
        } else {
            this.bizTrackInfo = str;
        }
    }

    public void setConfigId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724750058")) {
            iSurgeon.surgeon$dispatch("1724750058", new Object[]{this, str});
        } else {
            this.configId = str;
        }
    }

    public void setContentFromTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790418352")) {
            iSurgeon.surgeon$dispatch("-1790418352", new Object[]{this, str});
        } else {
            this.contentFromTag = str;
        }
    }

    public void setLanguage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865566831")) {
            iSurgeon.surgeon$dispatch("865566831", new Object[]{this, str});
        } else {
            this.language = str;
        }
    }

    public void setMainTitKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839748082")) {
            iSurgeon.surgeon$dispatch("-1839748082", new Object[]{this, str});
        } else {
            this.mainTitKey = str;
        }
    }

    public void setMutiMTrace(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2096144238")) {
            iSurgeon.surgeon$dispatch("-2096144238", new Object[]{this, str});
        } else {
            this.mutiMTrace = str;
        }
    }

    public void setPgBkId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027163596")) {
            iSurgeon.surgeon$dispatch("2027163596", new Object[]{this, str});
        } else {
            this.pgBkId = str;
        }
    }

    public void setPgNm(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645659535")) {
            iSurgeon.surgeon$dispatch("-645659535", new Object[]{this, str});
        } else {
            this.pgNm = str;
        }
    }

    public void setPushUuid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26037746")) {
            iSurgeon.surgeon$dispatch("26037746", new Object[]{this, str});
        } else {
            this.pushUuid = str;
        }
    }

    public void setRmBkId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158456824")) {
            iSurgeon.surgeon$dispatch("-158456824", new Object[]{this, str});
        } else {
            this.rmBkId = str;
        }
    }

    public void setRmNm(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907151443")) {
            iSurgeon.surgeon$dispatch("-907151443", new Object[]{this, str});
        } else {
            this.rmNm = str;
        }
    }

    public void setSubTitKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390474089")) {
            iSurgeon.surgeon$dispatch("-1390474089", new Object[]{this, str});
        } else {
            this.subTitKey = str;
        }
    }

    public void setT_b_t(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837686741")) {
            iSurgeon.surgeon$dispatch("-837686741", new Object[]{this, str});
        } else {
            this.t_b_t = str;
        }
    }

    public void setTraceId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932899063")) {
            iSurgeon.surgeon$dispatch("932899063", new Object[]{this, str});
        } else {
            this.traceId = str;
        }
    }
}
