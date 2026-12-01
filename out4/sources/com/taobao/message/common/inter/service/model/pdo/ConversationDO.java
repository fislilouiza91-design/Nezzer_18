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
        StringBuilder sb = new StringBuilder("ConversationDO{code=");
        sb.append(this.code);
        sb.append(", sessionCode=");
        sb.append(this.sessionCode);
        sb.append(", sessionType=");
        sb.append(this.sessionType);
        sb.append(", entityId='");
        sb.append(this.entityId);
        sb.append("', mergeAccount=");
        sb.append(this.mergeAccount);
        sb.append(", parentSessionId='");
        sb.append(this.parentSessionId);
        sb.append("', status=");
        sb.append(this.status);
        sb.append(", title='");
        sb.append(this.title);
        sb.append("', isPush=");
        sb.append(this.isPush);
        sb.append(", nonReadNumber=");
        sb.append(this.nonReadNumber);
        sb.append(", remindType=");
        sb.append(this.remindType);
        sb.append(", latestMessageId='");
        sb.append(this.latestMessageId);
        sb.append("', latestMessageContent='");
        sb.append(this.latestMessageContent);
        sb.append("', latestMessageTitle='");
        sb.append(this.latestMessageTitle);
        sb.append("', latestMessageIcon='");
        sb.append(this.latestMessageIcon);
        sb.append("', latestMessageTime=");
        sb.append(this.latestMessageTime);
        sb.append(", iconUrl='");
        sb.append(this.iconUrl);
        sb.append("', extendData=");
        sb.append(this.extendData);
        sb.append(", sessionData=");
        sb.append(this.sessionData);
        sb.append(", target=");
        sb.append(this.target);
        sb.append(", localData=");
        sb.append(this.localData);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(", lastMessageStyle=");
        sb.append(this.lastMessageStyle);
        sb.append(", lastMessageUrl='");
        return a0.b(sb, this.lastMessageUrl, "'}");
    }
}
