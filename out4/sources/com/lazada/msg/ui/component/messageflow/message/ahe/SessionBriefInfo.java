package com.lazada.msg.ui.component.messageflow.message.ahe;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/SessionBriefInfo;", "Ljava/io/Serializable;", "targetAccountId", "", "targetAccountType", "", "sessionType", "conversationId", "(Ljava/lang/String;IILjava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "getSessionType", "()I", "getTargetAccountId", "getTargetAccountType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SessionBriefInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String conversationId;
    private final int sessionType;

    @NotNull
    private final String targetAccountId;
    private final int targetAccountType;

    public SessionBriefInfo(@NotNull String str, int i, int i2, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, "targetAccountId");
        this.targetAccountId = str;
        this.targetAccountType = i;
        this.sessionType = i2;
        this.conversationId = str2;
    }

    public static /* synthetic */ SessionBriefInfo copy$default(SessionBriefInfo sessionBriefInfo, String str, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sessionBriefInfo.targetAccountId;
        }
        if ((i3 & 2) != 0) {
            i = sessionBriefInfo.targetAccountType;
        }
        if ((i3 & 4) != 0) {
            i2 = sessionBriefInfo.sessionType;
        }
        if ((i3 & 8) != 0) {
            str2 = sessionBriefInfo.conversationId;
        }
        return sessionBriefInfo.copy(str, i, i2, str2);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "909474216") ? (String) iSurgeon.surgeon$dispatch("909474216", new Object[]{this}) : this.targetAccountId;
    }

    public final int component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772151222") ? ((Integer) iSurgeon.surgeon$dispatch("-1772151222", new Object[]{this})).intValue() : this.targetAccountType;
    }

    public final int component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772121431") ? ((Integer) iSurgeon.surgeon$dispatch("-1772121431", new Object[]{this})).intValue() : this.sessionType;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1543526955") ? (String) iSurgeon.surgeon$dispatch("1543526955", new Object[]{this}) : this.conversationId;
    }

    @NotNull
    public final SessionBriefInfo copy(@NotNull String targetAccountId, int targetAccountType, int sessionType, @Nullable String conversationId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988472862")) {
            return (SessionBriefInfo) iSurgeon.surgeon$dispatch("1988472862", new Object[]{this, targetAccountId, Integer.valueOf(targetAccountType), Integer.valueOf(sessionType), conversationId});
        }
        kotlin.jvm.internal.i.f(targetAccountId, "targetAccountId");
        return new SessionBriefInfo(targetAccountId, targetAccountType, sessionType, conversationId);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223982259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1223982259", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionBriefInfo)) {
            return false;
        }
        SessionBriefInfo sessionBriefInfo = (SessionBriefInfo) other;
        return kotlin.jvm.internal.i.a(this.targetAccountId, sessionBriefInfo.targetAccountId) && this.targetAccountType == sessionBriefInfo.targetAccountType && this.sessionType == sessionBriefInfo.sessionType && kotlin.jvm.internal.i.a(this.conversationId, sessionBriefInfo.conversationId);
    }

    @Nullable
    public final String getConversationId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1021293930") ? (String) iSurgeon.surgeon$dispatch("-1021293930", new Object[]{this}) : this.conversationId;
    }

    public final int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1781619259") ? ((Integer) iSurgeon.surgeon$dispatch("-1781619259", new Object[]{this})).intValue() : this.sessionType;
    }

    @NotNull
    public final String getTargetAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-519404363") ? (String) iSurgeon.surgeon$dispatch("-519404363", new Object[]{this}) : this.targetAccountId;
    }

    public final int getTargetAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1554084991") ? ((Integer) iSurgeon.surgeon$dispatch("1554084991", new Object[]{this})).intValue() : this.targetAccountType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369026820")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1369026820", new Object[]{this})).intValue();
        }
        int iHashCode = ((((this.targetAccountId.hashCode() * 31) + this.targetAccountType) * 31) + this.sessionType) * 31;
        String str = this.conversationId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setConversationId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712447480")) {
            iSurgeon.surgeon$dispatch("-712447480", new Object[]{this, str});
        } else {
            this.conversationId = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822931840")) {
            return (String) iSurgeon.surgeon$dispatch("1822931840", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SessionBriefInfo(targetAccountId=");
        sb.append(this.targetAccountId);
        sb.append(", targetAccountType=");
        sb.append(this.targetAccountType);
        sb.append(", sessionType=");
        sb.append(this.sessionType);
        sb.append(", conversationId=");
        return z0.b(sb, this.conversationId, ')');
    }
}
