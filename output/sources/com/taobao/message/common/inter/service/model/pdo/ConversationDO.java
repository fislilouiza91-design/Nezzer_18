package com.taobao.message.common.inter.service.model.pdo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ConversationDO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Code code;
    public String entityId;
    public Map<String, String> extendData;
    public String iconUrl;
    public boolean isPush;
    public int lastMessageStyle;
    public String lastMessageUrl;
    public String latestMessageContent;
    public String latestMessageFullContent;
    public String latestMessageIcon;
    public String latestMessageId;
    public long latestMessageTime;
    public String latestMessageTimeFormat;
    public String latestMessageTitle;
    public Map<String, String> localData;
    public int mergeAccount;
    public int nonReadNumber;
    public boolean officialAccount = false;
    public String parentSessionId;
    public int remindType;
    public long serverTime;

    @Deprecated
    public Code sessionCode;
    public Map<String, Object> sessionData;
    public int sessionType;
    public int status;
    public Map<String, String> target;
    public String title;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126519358")) {
            return (String) iSurgeon.surgeon$dispatch("-2126519358", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ConversationDO{code=");
        sb2.append(this.code);
        sb2.append(", sessionCode=");
        sb2.append(this.sessionCode);
        sb2.append(", sessionType=");
        sb2.append(this.sessionType);
        sb2.append(", entityId='");
        sb2.append(this.entityId);
        sb2.append("', mergeAccount=");
        sb2.append(this.mergeAccount);
        sb2.append(", parentSessionId='");
        sb2.append(this.parentSessionId);
        sb2.append("', status=");
        sb2.append(this.status);
        sb2.append(", title='");
        sb2.append(this.title);
        sb2.append("', isPush=");
        sb2.append(this.isPush);
        sb2.append(", nonReadNumber=");
        sb2.append(this.nonReadNumber);
        sb2.append(", remindType=");
        sb2.append(this.remindType);
        sb2.append(", latestMessageId='");
        sb2.append(this.latestMessageId);
        sb2.append("', latestMessageContent='");
        sb2.append(this.latestMessageContent);
        sb2.append("', latestMessageTitle='");
        sb2.append(this.latestMessageTitle);
        sb2.append("', latestMessageIcon='");
        sb2.append(this.latestMessageIcon);
        sb2.append("', latestMessageTime=");
        sb2.append(this.latestMessageTime);
        sb2.append(", iconUrl='");
        sb2.append(this.iconUrl);
        sb2.append("', extendData=");
        sb2.append(this.extendData);
        sb2.append(", sessionData=");
        sb2.append(this.sessionData);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", localData=");
        sb2.append(this.localData);
        sb2.append(", serverTime=");
        sb2.append(this.serverTime);
        sb2.append(", lastMessageStyle=");
        sb2.append(this.lastMessageStyle);
        sb2.append(", lastMessageUrl='");
        return a0.b(sb2, this.lastMessageUrl, "'}");
    }
}
