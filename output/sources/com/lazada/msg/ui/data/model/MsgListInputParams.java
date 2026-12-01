package com.lazada.msg.ui.data.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageInfo;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.orm_common.constant.SessionModelKey;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR,\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001a\u00109\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105¨\u0006="}, d2 = {"Lcom/lazada/msg/ui/data/model/MsgListInputParams;", "Ljava/io/Serializable;", "()V", "bizContext", "", "getBizContext", "()Ljava/lang/String;", "setBizContext", "(Ljava/lang/String;)V", "conversationDO", "Lcom/taobao/message/common/inter/service/model/pdo/ConversationDO;", "getConversationDO", "()Lcom/taobao/message/common/inter/service/model/pdo/ConversationDO;", "setConversationDO", "(Lcom/taobao/message/common/inter/service/model/pdo/ConversationDO;)V", "digest", "getDigest", "setDigest", "ext", "Ljava/util/Map;", "", "getExt", "()Ljava/util/Map;", "setExt", "(Ljava/util/Map;)V", "fromCode", "getFromCode", "setFromCode", EventConstants.EVENT_KEY_IDENTIFIER, "getIdentifier", "setIdentifier", "isByUrl", "", "()Z", "setByUrl", "(Z)V", "locateMessageId", "getLocateMessageId", "setLocateMessageId", "outterDraft", "getOutterDraft", "setOutterDraft", "pageStageInfo", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "getPageStageInfo", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "setPageStageInfo", "(Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;)V", OfficialTabModelKey.SESSION_TYPE, "", "getSessionType", "()I", "setSessionType", "(I)V", SessionModelKey.TARGET_ACCOUNT_ID, "getTargetAccountId", "setTargetAccountId", SessionModelKey.TARGET_ACCOUNT_TYPE, "getTargetAccountType", "setTargetAccountType", "Companion", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MsgListInputParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long serialVersionUID = 9131615644753432997L;

    @Nullable
    private String bizContext;

    @Nullable
    private ConversationDO conversationDO;

    @Nullable
    private String digest;

    @Nullable
    private Map<String, Object> ext;

    @Nullable
    private String fromCode;

    @Nullable
    private String identifier;
    private boolean isByUrl;

    @Nullable
    private String locateMessageId;

    @Nullable
    private String outterDraft;

    @Nullable
    private PageStageInfo pageStageInfo;

    @Nullable
    private String targetAccountId;
    private int targetAccountType = -1;
    private int sessionType = 103;

    @Nullable
    public final String getBizContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1341433527") ? (String) iSurgeon.surgeon$dispatch("1341433527", new Object[]{this}) : this.bizContext;
    }

    @Nullable
    public final ConversationDO getConversationDO() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-813727952") ? (ConversationDO) iSurgeon.surgeon$dispatch("-813727952", new Object[]{this}) : this.conversationDO;
    }

    @Nullable
    public final String getDigest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-596917409") ? (String) iSurgeon.surgeon$dispatch("-596917409", new Object[]{this}) : this.digest;
    }

    @Nullable
    public final Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-210496839") ? (Map) iSurgeon.surgeon$dispatch("-210496839", new Object[]{this}) : this.ext;
    }

    @Nullable
    public final String getFromCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "253841106") ? (String) iSurgeon.surgeon$dispatch("253841106", new Object[]{this}) : this.fromCode;
    }

    @Nullable
    public final String getIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "628426180") ? (String) iSurgeon.surgeon$dispatch("628426180", new Object[]{this}) : this.identifier;
    }

    @Nullable
    public final String getLocateMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1602615733") ? (String) iSurgeon.surgeon$dispatch("-1602615733", new Object[]{this}) : this.locateMessageId;
    }

    @Nullable
    public final String getOutterDraft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-785114551") ? (String) iSurgeon.surgeon$dispatch("-785114551", new Object[]{this}) : this.outterDraft;
    }

    @Nullable
    public final PageStageInfo getPageStageInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1835014586") ? (PageStageInfo) iSurgeon.surgeon$dispatch("-1835014586", new Object[]{this}) : this.pageStageInfo;
    }

    public final int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "322895944") ? ((Integer) iSurgeon.surgeon$dispatch("322895944", new Object[]{this})).intValue() : this.sessionType;
    }

    @Nullable
    public final String getTargetAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "61139474") ? (String) iSurgeon.surgeon$dispatch("61139474", new Object[]{this}) : this.targetAccountId;
    }

    public final int getTargetAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "146186434") ? ((Integer) iSurgeon.surgeon$dispatch("146186434", new Object[]{this})).intValue() : this.targetAccountType;
    }

    public final boolean isByUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "257345169") ? ((Boolean) iSurgeon.surgeon$dispatch("257345169", new Object[]{this})).booleanValue() : this.isByUrl;
    }

    public final void setBizContext(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819850247")) {
            iSurgeon.surgeon$dispatch("819850247", new Object[]{this, str});
        } else {
            this.bizContext = str;
        }
    }

    public final void setByUrl(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147326523")) {
            iSurgeon.surgeon$dispatch("1147326523", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isByUrl = z12;
        }
    }

    public final void setConversationDO(@Nullable ConversationDO conversationDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011444380")) {
            iSurgeon.surgeon$dispatch("2011444380", new Object[]{this, conversationDO});
        } else {
            this.conversationDO = conversationDO;
        }
    }

    public final void setDigest(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575304799")) {
            iSurgeon.surgeon$dispatch("1575304799", new Object[]{this, str});
        } else {
            this.digest = str;
        }
    }

    public final void setExt(@Nullable Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122147829")) {
            iSurgeon.surgeon$dispatch("1122147829", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public final void setFromCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-603188148")) {
            iSurgeon.surgeon$dispatch("-603188148", new Object[]{this, str});
        } else {
            this.fromCode = str;
        }
    }

    public final void setIdentifier(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191458970")) {
            iSurgeon.surgeon$dispatch("191458970", new Object[]{this, str});
        } else {
            this.identifier = str;
        }
    }

    public final void setLocateMessageId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140333195")) {
            iSurgeon.surgeon$dispatch("2140333195", new Object[]{this, str});
        } else {
            this.locateMessageId = str;
        }
    }

    public final void setOutterDraft(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868698547")) {
            iSurgeon.surgeon$dispatch("-868698547", new Object[]{this, str});
        } else {
            this.outterDraft = str;
        }
    }

    public final void setPageStageInfo(@Nullable PageStageInfo pageStageInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719690246")) {
            iSurgeon.surgeon$dispatch("-1719690246", new Object[]{this, pageStageInfo});
        } else {
            this.pageStageInfo = pageStageInfo;
        }
    }

    public final void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955064126")) {
            iSurgeon.surgeon$dispatch("-1955064126", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public final void setTargetAccountId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117830236")) {
            iSurgeon.surgeon$dispatch("-2117830236", new Object[]{this, str});
        } else {
            this.targetAccountId = str;
        }
    }

    public final void setTargetAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567239032")) {
            iSurgeon.surgeon$dispatch("-567239032", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.targetAccountType = i12;
        }
    }
}
