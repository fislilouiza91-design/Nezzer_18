package com.aliexpress.module.imsdk.agoo.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooPushMessageBoxExts implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 7088268390715191868L;
    private String bizId;
    private String cCode;
    private String channelId;
    private String extParam;
    private String msgBoxType;
    private String msgId;
    private String notifylog;
    private String subCode;
    private String userId;

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1968120393") ? (String) iSurgeon.surgeon$dispatch("-1968120393", new Object[]{this}) : this.bizId;
    }

    public String getChannelId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065525415") ? (String) iSurgeon.surgeon$dispatch("2065525415", new Object[]{this}) : this.channelId;
    }

    public String getExtParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1850456217") ? (String) iSurgeon.surgeon$dispatch("1850456217", new Object[]{this}) : this.extParam;
    }

    public String getMsgBoxType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1336189457") ? (String) iSurgeon.surgeon$dispatch("1336189457", new Object[]{this}) : this.msgBoxType;
    }

    public String getMsgId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893375579") ? (String) iSurgeon.surgeon$dispatch("-1893375579", new Object[]{this}) : this.msgId;
    }

    public String getNotifylog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1152752636") ? (String) iSurgeon.surgeon$dispatch("-1152752636", new Object[]{this}) : this.notifylog;
    }

    public String getSubCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507435658") ? (String) iSurgeon.surgeon$dispatch("-1507435658", new Object[]{this}) : this.subCode;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2007038835") ? (String) iSurgeon.surgeon$dispatch("2007038835", new Object[]{this}) : this.userId;
    }

    public String getcCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "960603193") ? (String) iSurgeon.surgeon$dispatch("960603193", new Object[]{this}) : this.cCode;
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609177503")) {
            iSurgeon.surgeon$dispatch("1609177503", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setChannelId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936540847")) {
            iSurgeon.surgeon$dispatch("1936540847", new Object[]{this, str});
        } else {
            this.channelId = str;
        }
    }

    public void setExtParam(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647240037")) {
            iSurgeon.surgeon$dispatch("1647240037", new Object[]{this, str});
        } else {
            this.extParam = str;
        }
    }

    public void setMsgBoxType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657284077")) {
            iSurgeon.surgeon$dispatch("657284077", new Object[]{this, str});
        } else {
            this.msgBoxType = str;
        }
    }

    public void setMsgId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368700559")) {
            iSurgeon.surgeon$dispatch("-368700559", new Object[]{this, str});
        } else {
            this.msgId = str;
        }
    }

    public void setNotifylog(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954169074")) {
            iSurgeon.surgeon$dispatch("954169074", new Object[]{this, str});
        } else {
            this.notifylog = str;
        }
    }

    public void setSubCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102118720")) {
            iSurgeon.surgeon$dispatch("-1102118720", new Object[]{this, str});
        } else {
            this.subCode = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693569739")) {
            iSurgeon.surgeon$dispatch("693569739", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }

    public void setcCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089671843")) {
            iSurgeon.surgeon$dispatch("-2089671843", new Object[]{this, str});
        } else {
            this.cCode = str;
        }
    }
}
