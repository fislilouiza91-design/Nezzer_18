package com.taobao.message.common.inter.service.model;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SendMessage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Code conversationCode;
    private int dataType;
    private Map<String, String> ext;
    private int layoutCardType;
    private Map<String, String> localData;
    private Map<String, Object> messageData;
    private int receiverAccountType;
    private String receiverId;
    private int senderAccountType;
    private String senderId;

    @Nullable
    public Code getConversationCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606765231") ? (Code) iSurgeon.surgeon$dispatch("-606765231", new Object[]{this}) : this.conversationCode;
    }

    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1643560987") ? ((Integer) iSurgeon.surgeon$dispatch("-1643560987", new Object[]{this})).intValue() : this.dataType;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-907884280") ? (Map) iSurgeon.surgeon$dispatch("-907884280", new Object[]{this}) : this.ext;
    }

    public int getLayoutCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359060853") ? ((Integer) iSurgeon.surgeon$dispatch("1359060853", new Object[]{this})).intValue() : this.layoutCardType;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194839732") ? (Map) iSurgeon.surgeon$dispatch("194839732", new Object[]{this}) : this.localData;
    }

    public Map<String, Object> getMessageData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1198907864") ? (Map) iSurgeon.surgeon$dispatch("1198907864", new Object[]{this}) : this.messageData;
    }

    public int getReceiverAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007611601") ? ((Integer) iSurgeon.surgeon$dispatch("-2007611601", new Object[]{this})).intValue() : this.receiverAccountType;
    }

    public String getReceiverId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-120716908") ? (String) iSurgeon.surgeon$dispatch("-120716908", new Object[]{this}) : this.receiverId;
    }

    public int getSenderAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1982927029") ? ((Integer) iSurgeon.surgeon$dispatch("1982927029", new Object[]{this})).intValue() : this.senderAccountType;
    }

    public String getSenderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1012800230") ? (String) iSurgeon.surgeon$dispatch("-1012800230", new Object[]{this}) : this.senderId;
    }

    public void setConversationCode(@Nullable Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184274463")) {
            iSurgeon.surgeon$dispatch("-184274463", new Object[]{this, code});
        } else {
            this.conversationCode = code;
        }
    }

    public void setDataType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499999325")) {
            iSurgeon.surgeon$dispatch("1499999325", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.dataType = i12;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977973638")) {
            iSurgeon.surgeon$dispatch("977973638", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setLayoutCardType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717454285")) {
            iSurgeon.surgeon$dispatch("1717454285", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.layoutCardType = i12;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742554202")) {
            iSurgeon.surgeon$dispatch("1742554202", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setMessageData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21692086")) {
            iSurgeon.surgeon$dispatch("21692086", new Object[]{this, map});
        } else {
            this.messageData = map;
        }
    }

    public void setReceiverAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734149957")) {
            iSurgeon.surgeon$dispatch("-1734149957", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.receiverAccountType = i12;
        }
    }

    public void setReceiverId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557140278")) {
            iSurgeon.surgeon$dispatch("-1557140278", new Object[]{this, str});
        } else {
            this.receiverId = str;
        }
    }

    public void setSenderAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537144565")) {
            iSurgeon.surgeon$dispatch("537144565", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.senderAccountType = i12;
        }
    }

    public void setSenderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214363900")) {
            iSurgeon.surgeon$dispatch("-1214363900", new Object[]{this, str});
        } else {
            this.senderId = str;
        }
    }
}
