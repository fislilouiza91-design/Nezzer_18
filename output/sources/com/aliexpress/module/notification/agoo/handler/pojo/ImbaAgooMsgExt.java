package com.aliexpress.module.notification.agoo.handler.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImbaAgooMsgExt implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 5942013111981410890L;
    private String accountId;
    private String buyerUserId;
    private String conversation;
    private String direction;
    private String messageId;
    private String msgType;
    private String publicAccountId;
    private String redirectUrl;
    private String secConversation;
    private String sellerId;
    private String sendTime;
    private int sessionType;
    private String type;
    private String userId;

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1105198011") ? (String) iSurgeon.surgeon$dispatch("-1105198011", new Object[]{this}) : this.accountId;
    }

    public String getBuyerUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003815670") ? (String) iSurgeon.surgeon$dispatch("1003815670", new Object[]{this}) : this.buyerUserId;
    }

    public String getConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "279231292") ? (String) iSurgeon.surgeon$dispatch("279231292", new Object[]{this}) : this.conversation;
    }

    public String getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177094172") ? (String) iSurgeon.surgeon$dispatch("177094172", new Object[]{this}) : this.direction;
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1690420577") ? (String) iSurgeon.surgeon$dispatch("-1690420577", new Object[]{this}) : this.messageId;
    }

    public String getMsgType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1609473912") ? (String) iSurgeon.surgeon$dispatch("1609473912", new Object[]{this}) : this.msgType;
    }

    public String getPublicAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029759196") ? (String) iSurgeon.surgeon$dispatch("1029759196", new Object[]{this}) : this.publicAccountId;
    }

    public String getRedirectUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "109649936") ? (String) iSurgeon.surgeon$dispatch("109649936", new Object[]{this}) : this.redirectUrl;
    }

    public String getSecConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2134056977") ? (String) iSurgeon.surgeon$dispatch("2134056977", new Object[]{this}) : this.secConversation;
    }

    public String getSellerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "356636979") ? (String) iSurgeon.surgeon$dispatch("356636979", new Object[]{this}) : this.sellerId;
    }

    public String getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761580242") ? (String) iSurgeon.surgeon$dispatch("-1761580242", new Object[]{this}) : this.sendTime;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1482279322") ? ((Integer) iSurgeon.surgeon$dispatch("-1482279322", new Object[]{this})).intValue() : this.sessionType;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1014643315") ? (String) iSurgeon.surgeon$dispatch("1014643315", new Object[]{this}) : this.type;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-547358721") ? (String) iSurgeon.surgeon$dispatch("-547358721", new Object[]{this}) : this.userId;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866604847")) {
            iSurgeon.surgeon$dispatch("-1866604847", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setBuyerUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246436544")) {
            iSurgeon.surgeon$dispatch("-1246436544", new Object[]{this, str});
        } else {
            this.buyerUserId = str;
        }
    }

    public void setConversation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464116514")) {
            iSurgeon.surgeon$dispatch("464116514", new Object[]{this, str});
        } else {
            this.conversation = str;
        }
    }

    public void setDirection(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770252838")) {
            iSurgeon.surgeon$dispatch("-770252838", new Object[]{this, str});
        } else {
            this.direction = str;
        }
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466332087")) {
            iSurgeon.surgeon$dispatch("1466332087", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setMsgType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032797438")) {
            iSurgeon.surgeon$dispatch("1032797438", new Object[]{this, str});
        } else {
            this.msgType = str;
        }
    }

    public void setPublicAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139577370")) {
            iSurgeon.surgeon$dispatch("2139577370", new Object[]{this, str});
        } else {
            this.publicAccountId = str;
        }
    }

    public void setRedirectUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099196774")) {
            iSurgeon.surgeon$dispatch("1099196774", new Object[]{this, str});
        } else {
            this.redirectUrl = str;
        }
    }

    public void setSecConversation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013070213")) {
            iSurgeon.surgeon$dispatch("2013070213", new Object[]{this, str});
        } else {
            this.secConversation = str;
        }
    }

    public void setSellerId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711483381")) {
            iSurgeon.surgeon$dispatch("-1711483381", new Object[]{this, str});
        } else {
            this.sellerId = str;
        }
    }

    public void setSendTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343259504")) {
            iSurgeon.surgeon$dispatch("1343259504", new Object[]{this, str});
        } else {
            this.sendTime = str;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080922524")) {
            iSurgeon.surgeon$dispatch("-2080922524", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096414923")) {
            iSurgeon.surgeon$dispatch("1096414923", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183343169")) {
            iSurgeon.surgeon$dispatch("-1183343169", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }
}
