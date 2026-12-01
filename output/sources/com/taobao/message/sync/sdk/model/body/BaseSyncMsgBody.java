package com.taobao.message.sync.sdk.model.body;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BaseSyncMsgBody {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private int accountType;
    private String buyerUserId;
    private String direction;
    private String messageId;
    private int namespace;
    private String sellerId;
    private long sendTime;
    private long serverTime;
    private String sessionId;

    public BaseSyncMsgBody() {
    }

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700026805") ? (String) iSurgeon.surgeon$dispatch("-1700026805", new Object[]{this}) : this.accountId;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80733783") ? ((Integer) iSurgeon.surgeon$dispatch("-80733783", new Object[]{this})).intValue() : this.accountType;
    }

    public String getBuyerUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "603995004") ? (String) iSurgeon.surgeon$dispatch("603995004", new Object[]{this}) : this.buyerUserId;
    }

    public String getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-417734622") ? (String) iSurgeon.surgeon$dispatch("-417734622", new Object[]{this}) : this.direction;
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2009717925") ? (String) iSurgeon.surgeon$dispatch("2009717925", new Object[]{this}) : this.messageId;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1298043691") ? ((Integer) iSurgeon.surgeon$dispatch("-1298043691", new Object[]{this})).intValue() : this.namespace;
    }

    public String getSellerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78193043") ? (String) iSurgeon.surgeon$dispatch("-78193043", new Object[]{this}) : this.sellerId;
    }

    public long getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1330600748") ? ((Long) iSurgeon.surgeon$dispatch("1330600748", new Object[]{this})).longValue() : this.sendTime;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1722372847") ? ((Long) iSurgeon.surgeon$dispatch("-1722372847", new Object[]{this})).longValue() : this.serverTime;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217479668") ? (String) iSurgeon.surgeon$dispatch("217479668", new Object[]{this}) : this.sessionId;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168539019")) {
            iSurgeon.surgeon$dispatch("1168539019", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582683775")) {
            iSurgeon.surgeon$dispatch("-1582683775", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setBuyerUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755975302")) {
            iSurgeon.surgeon$dispatch("-755975302", new Object[]{this, str});
        } else {
            this.buyerUserId = str;
        }
    }

    public void setDirection(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030076268")) {
            iSurgeon.surgeon$dispatch("-2030076268", new Object[]{this, str});
        } else {
            this.direction = str;
        }
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206508657")) {
            iSurgeon.surgeon$dispatch("206508657", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878905557")) {
            iSurgeon.surgeon$dispatch("878905557", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setSellerId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988655121")) {
            iSurgeon.surgeon$dispatch("1988655121", new Object[]{this, str});
        } else {
            this.sellerId = str;
        }
    }

    public void setSendTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790266472")) {
            iSurgeon.surgeon$dispatch("-790266472", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sendTime = j12;
        }
    }

    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500894547")) {
            iSurgeon.surgeon$dispatch("1500894547", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481697538")) {
            iSurgeon.surgeon$dispatch("481697538", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221017275")) {
            return (String) iSurgeon.surgeon$dispatch("-1221017275", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("BaseSyncMsgBody{namespace=");
        sb2.append(this.namespace);
        sb2.append(", accountId='");
        sb2.append(this.accountId);
        sb2.append("', accountType=");
        sb2.append(this.accountType);
        sb2.append(", buyerUserId='");
        sb2.append(this.buyerUserId);
        sb2.append("', direction='");
        sb2.append(this.direction);
        sb2.append("', messageId='");
        sb2.append(this.messageId);
        sb2.append("', sellerId='");
        sb2.append(this.sellerId);
        sb2.append("', sendTime=");
        sb2.append(this.sendTime);
        sb2.append(", sessionId='");
        sb2.append(this.sessionId);
        sb2.append("', serverTime=");
        return a.b(sb2, this.serverTime, '}');
    }

    public BaseSyncMsgBody(int i12, String str, int i13) {
        this.namespace = i12;
        this.accountId = str;
        this.accountType = i13;
    }
}
