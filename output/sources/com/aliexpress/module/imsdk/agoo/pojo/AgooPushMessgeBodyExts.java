package com.aliexpress.module.imsdk.agoo.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooPushMessgeBodyExts implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 9024972070463808268L;
    private String accountId;
    private String buyerAppUrl;
    private String buyerUserId;
    private String conversation;
    private String direction;
    private String from;
    private String messageId;
    private String msgType;
    private String notifylog;
    private String publicAccountId;
    private String secConversation;
    private String sellerId;
    private String sendTime;
    private int sessionType;
    private String sessionViewId;
    private String trace;
    private String type;
    private String userId;

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "987848869") ? (String) iSurgeon.surgeon$dispatch("987848869", new Object[]{this}) : this.accountId;
    }

    public String getBuyerAppUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "952809630") ? (String) iSurgeon.surgeon$dispatch("952809630", new Object[]{this}) : this.buyerAppUrl;
    }

    public String getBuyerUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1917794474") ? (String) iSurgeon.surgeon$dispatch("-1917794474", new Object[]{this}) : this.buyerUserId;
    }

    public String getConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-96369956") ? (String) iSurgeon.surgeon$dispatch("-96369956", new Object[]{this}) : this.conversation;
    }

    public String getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2024826244") ? (String) iSurgeon.surgeon$dispatch("-2024826244", new Object[]{this}) : this.direction;
    }

    public String getFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "259625603") ? (String) iSurgeon.surgeon$dispatch("259625603", new Object[]{this}) : this.from;
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "402626303") ? (String) iSurgeon.surgeon$dispatch("402626303", new Object[]{this}) : this.messageId;
    }

    public String getMsgType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874222552") ? (String) iSurgeon.surgeon$dispatch("874222552", new Object[]{this}) : this.msgType;
    }

    public String getNotifylog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1113253976") ? (String) iSurgeon.surgeon$dispatch("1113253976", new Object[]{this}) : this.notifylog;
    }

    public String getPublicAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117213892") ? (String) iSurgeon.surgeon$dispatch("-117213892", new Object[]{this}) : this.publicAccountId;
    }

    public String getSecConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "987083889") ? (String) iSurgeon.surgeon$dispatch("987083889", new Object[]{this}) : this.secConversation;
    }

    public String getSellerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-961318701") ? (String) iSurgeon.surgeon$dispatch("-961318701", new Object[]{this}) : this.sellerId;
    }

    public String getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1215431374") ? (String) iSurgeon.surgeon$dispatch("1215431374", new Object[]{this}) : this.sendTime;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269016070") ? ((Integer) iSurgeon.surgeon$dispatch("1269016070", new Object[]{this})).intValue() : this.sessionType;
    }

    public String getSessionViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2072620371") ? (String) iSurgeon.surgeon$dispatch("2072620371", new Object[]{this}) : this.sessionViewId;
    }

    public String getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "813829698") ? (String) iSurgeon.surgeon$dispatch("813829698", new Object[]{this}) : this.trace;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "11051539") ? (String) iSurgeon.surgeon$dispatch("11051539", new Object[]{this}) : this.type;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1368586143") ? (String) iSurgeon.surgeon$dispatch("1368586143", new Object[]{this}) : this.userId;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406661007")) {
            iSurgeon.surgeon$dispatch("-1406661007", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setBuyerAppUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467343512")) {
            iSurgeon.surgeon$dispatch("1467343512", new Object[]{this, str});
        } else {
            this.buyerAppUrl = str;
        }
    }

    public void setBuyerUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622037792")) {
            iSurgeon.surgeon$dispatch("-1622037792", new Object[]{this, str});
        } else {
            this.buyerUserId = str;
        }
    }

    public void setConversation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705379714")) {
            iSurgeon.surgeon$dispatch("1705379714", new Object[]{this, str});
        } else {
            this.conversation = str;
        }
    }

    public void setDirection(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310308998")) {
            iSurgeon.surgeon$dispatch("-310308998", new Object[]{this, str});
        } else {
            this.direction = str;
        }
    }

    public void setFrom(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834297669")) {
            iSurgeon.surgeon$dispatch("-834297669", new Object[]{this, str});
        } else {
            this.from = str;
        }
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926275927")) {
            iSurgeon.surgeon$dispatch("1926275927", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setMsgType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285158242")) {
            iSurgeon.surgeon$dispatch("-285158242", new Object[]{this, str});
        } else {
            this.msgType = str;
        }
    }

    public void setNotifylog(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814069986")) {
            iSurgeon.surgeon$dispatch("-1814069986", new Object[]{this, str});
        } else {
            this.notifylog = str;
        }
    }

    public void setPublicAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943150010")) {
            iSurgeon.surgeon$dispatch("943150010", new Object[]{this, str});
        } else {
            this.publicAccountId = str;
        }
    }

    public void setSecConversation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816642853")) {
            iSurgeon.surgeon$dispatch("816642853", new Object[]{this, str});
        } else {
            this.secConversation = str;
        }
    }

    public void setSellerId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381563499")) {
            iSurgeon.surgeon$dispatch("381563499", new Object[]{this, str});
        } else {
            this.sellerId = str;
        }
    }

    public void setSendTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858660912")) {
            iSurgeon.surgeon$dispatch("-858660912", new Object[]{this, str});
        } else {
            this.sendTime = str;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604856004")) {
            iSurgeon.surgeon$dispatch("1604856004", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setSessionViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041941629")) {
            iSurgeon.surgeon$dispatch("-2041941629", new Object[]{this, str});
        } else {
            this.sessionViewId = str;
        }
    }

    public void setTrace(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950284404")) {
            iSurgeon.surgeon$dispatch("1950284404", new Object[]{this, str});
        } else {
            this.trace = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49840939")) {
            iSurgeon.surgeon$dispatch("49840939", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1918594529")) {
            iSurgeon.surgeon$dispatch("-1918594529", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }
}
