package com.taobao.message.common.inter.service.model.pdo;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.layout.ChatMessageLayout;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageDO<T extends Serializable> implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Map<String, Object> bodyExt;
    public int burnable;
    public ChatMessageLayout chatMessageLayout;
    public T content;
    public Code conversationCode;
    public boolean createFromSession;
    public String desc;
    public Map<String, String> extendData;
    public String formatTime;
    public boolean generateFromLocal;
    public Map<String, Object> layoutData;
    public Map<String, String> localData;
    public Code messageCode;
    public Map<String, Object> messageData;
    public int messageDataType;
    public int messageLayoutType;
    public int messageType;
    public String officialMessageFormatTime;
    public int readStatus;
    public int receiverAccountType;
    public String receiverId;
    public int remindType;
    public long sendTime;
    public int senderAccountType;
    public String senderId;
    public long serverTime;
    public String summary;
    public String templateData;
    public String templateInfo;
    public int messageStatus = 0;
    public int toMessageReadStatus = 0;
    public boolean direction = false;

    public void copyFrom(MessageDO<T> messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112081696")) {
            iSurgeon.surgeon$dispatch("112081696", new Object[]{this, messageDO});
            return;
        }
        if (messageDO != null) {
            this.messageType = messageDO.messageType;
            this.messageCode = messageDO.messageCode;
            this.conversationCode = messageDO.conversationCode;
            this.toMessageReadStatus = messageDO.toMessageReadStatus;
            this.senderAccountType = messageDO.senderAccountType;
            this.senderId = messageDO.senderId;
            this.receiverAccountType = messageDO.receiverAccountType;
            this.receiverId = messageDO.receiverId;
            this.sendTime = messageDO.sendTime;
            this.messageStatus = messageDO.messageStatus;
            this.summary = messageDO.summary;
            this.messageDataType = messageDO.messageDataType;
            this.messageLayoutType = messageDO.messageLayoutType;
            this.chatMessageLayout = messageDO.chatMessageLayout;
            this.messageData = messageDO.messageData;
            this.extendData = messageDO.extendData;
            this.localData = messageDO.localData;
            this.serverTime = messageDO.serverTime;
            this.content = messageDO.content;
            this.readStatus = messageDO.readStatus;
            this.desc = messageDO.desc;
            this.templateInfo = messageDO.templateInfo;
            this.templateData = messageDO.templateData;
            this.remindType = messageDO.remindType;
            this.layoutData = messageDO.layoutData;
            this.bodyExt = messageDO.bodyExt;
            this.generateFromLocal = messageDO.generateFromLocal;
            this.burnable = messageDO.burnable;
            this.createFromSession = messageDO.createFromSession;
        }
    }

    public String getCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688806956")) {
            return (String) iSurgeon.surgeon$dispatch("-688806956", new Object[]{this});
        }
        Map<String, Object> map = this.layoutData;
        if (map == null) {
            return null;
        }
        Object obj = map.get("dxCard");
        if (obj != null) {
            return obj.toString();
        }
        Object obj2 = this.layoutData.get("card");
        if (obj2 == null) {
            obj2 = this.layoutData.get("cardType");
        }
        if (obj2 == null) {
            return null;
        }
        return obj2.toString();
    }

    public boolean isBurnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899299855")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("899299855", new Object[]{this})).booleanValue();
        }
        return this.burnable == 1;
    }

    public boolean isCMD() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145357888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1145357888", new Object[]{this})).booleanValue();
        }
        return this.messageStatus == 1 && (i12 = this.messageDataType) >= 90000 && i12 <= 99999;
    }

    public boolean isDxCard() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1205583404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1205583404", new Object[]{this})).booleanValue();
        }
        Map<String, Object> map = this.layoutData;
        if (map == null || (obj = map.get("dxCard")) == null) {
            return false;
        }
        return !obj.toString().isEmpty();
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052983470")) {
            return (String) iSurgeon.surgeon$dispatch("1052983470", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("MessageDO{messageType=");
        sb2.append(this.messageType);
        sb2.append(", messageCode=");
        sb2.append(this.messageCode);
        sb2.append(", conversationCode=");
        sb2.append(this.conversationCode);
        sb2.append(", senderAccountType=");
        sb2.append(this.senderAccountType);
        sb2.append(", senderId='");
        sb2.append(this.senderId);
        sb2.append("', receiverAccountType=");
        sb2.append(this.receiverAccountType);
        sb2.append(", receiverId='");
        sb2.append(this.receiverId);
        sb2.append("', sendTime=");
        sb2.append(this.sendTime);
        sb2.append(", messageStatus=");
        sb2.append(this.messageStatus);
        sb2.append(", toMessageReadStatus=");
        sb2.append(this.toMessageReadStatus);
        sb2.append(", summary='");
        sb2.append(this.summary);
        sb2.append("', messageDataType=");
        sb2.append(this.messageDataType);
        sb2.append(", messageLayoutType=");
        sb2.append(this.messageLayoutType);
        sb2.append(", chatMessageLayout=");
        sb2.append(this.chatMessageLayout);
        sb2.append(", messageData=");
        sb2.append(this.messageData);
        sb2.append(", extendData=");
        sb2.append(this.extendData);
        sb2.append(", localData=");
        sb2.append(this.localData);
        sb2.append(", serverTime=");
        sb2.append(this.serverTime);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", readStatus=");
        sb2.append(this.readStatus);
        sb2.append(", desc='");
        sb2.append(this.desc);
        sb2.append("', direction=");
        sb2.append(this.direction);
        sb2.append(", templateInfo='");
        sb2.append(this.templateInfo);
        sb2.append("', templateData='");
        sb2.append(this.templateData);
        sb2.append("', remindType=");
        sb2.append(this.remindType);
        sb2.append(", layoutData=");
        sb2.append(this.layoutData);
        sb2.append(", bodyExt=");
        sb2.append(this.bodyExt);
        sb2.append(", generateFromLocal=");
        sb2.append(this.generateFromLocal);
        sb2.append(", burnable=");
        sb2.append(this.burnable);
        sb2.append(", createFromSession=");
        return c.c(sb2, this.createFromSession, '}');
    }
}
