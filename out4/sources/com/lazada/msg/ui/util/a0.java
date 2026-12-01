package com.lazada.msg.ui.util;

import aa0.z0;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageInfo;
import com.lazada.msg.ui.data.model.MsgListInputParams;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.sessionid.DigestChatSwitch;
import com.taobao.message.kit.util.Env;
import java.io.Serializable;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a0 a = new a0();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public a(boolean z, @Nullable String str, @Nullable String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1234810322") ? (String) iSurgeon.surgeon$dispatch("-1234810322", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1697193298") ? (String) iSurgeon.surgeon$dispatch("1697193298", new Object[]{this}) : this.b;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1211330974") ? ((Boolean) iSurgeon.surgeon$dispatch("-1211330974", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "332095995")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("332095995", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1273451598")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1273451598", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            int i = (z ? 1 : z) * 31;
            String str = this.b;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1478249838")) {
                return (String) iSurgeon.surgeon$dispatch("-1478249838", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ValidResult(isValid=");
            sb.append(this.a);
            sb.append(", errorType=");
            sb.append(this.b);
            sb.append(", errorExtra=");
            return z0.b(sb, this.c, ')');
        }
    }

    @NotNull
    public final a a(@Nullable MsgListInputParams msgListInputParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977046453")) {
            return (a) iSurgeon.surgeon$dispatch("1977046453", new Object[]{this, msgListInputParams});
        }
        if (msgListInputParams == null) {
            return new a(false, "parseError", "parseError");
        }
        if (msgListInputParams.getSessionType() != 103) {
            return new a(false, "sessionType", String.valueOf(msgListInputParams.getSessionType()));
        }
        if (msgListInputParams.getTargetAccountType() < 0) {
            return new a(false, "targetAccountType", String.valueOf(msgListInputParams.getTargetAccountType()));
        }
        return (TextUtils.isEmpty(msgListInputParams.getTargetAccountId()) && TextUtils.isEmpty(msgListInputParams.getDigest())) ? new a(false, "targetAccountId", String.valueOf(msgListInputParams.getTargetAccountId())) : new a(true, null, null);
    }

    @Nullable
    public final MsgListInputParams b(@Nullable Bundle bundle) throws Exception {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406398254")) {
            return (MsgListInputParams) iSurgeon.surgeon$dispatch("-406398254", new Object[]{this, bundle});
        }
        if (bundle == null) {
            return null;
        }
        MsgListInputParams msgListInputParams = new MsgListInputParams();
        msgListInputParams.setByUrl(bundle.getBoolean("isUrl", false));
        msgListInputParams.setIdentifier(bundle.getString(EventConstants.EVENT_KEY_IDENTIFIER));
        msgListInputParams.setFromCode(bundle.getString("fromCode"));
        msgListInputParams.setBizContext(bundle.getString("bizContext"));
        msgListInputParams.setOutterDraft(bundle.getString("draft"));
        Serializable serializable = bundle.getSerializable("ext");
        msgListInputParams.setExt(serializable instanceof Map ? (Map) serializable : null);
        if (msgListInputParams.isByUrl()) {
            msgListInputParams.setDigest(null);
            if (DigestChatSwitch.isEnabled() && (string = bundle.getString("digest")) != null && string.length() != 0) {
                msgListInputParams.setDigest(string);
            }
            msgListInputParams.setTargetAccountId(bundle.getString("accountid"));
            msgListInputParams.setTargetAccountType(bundle.getInt("targettype"));
            msgListInputParams.setSessionType(bundle.getInt("type", 103));
            msgListInputParams.setLocateMessageId(bundle.getString("locateMessageId"));
        } else {
            Serializable serializable2 = bundle.getSerializable("conversationDO");
            msgListInputParams.setConversationDO(serializable2 instanceof ConversationDO ? (ConversationDO) serializable2 : null);
            msgListInputParams.setLocateMessageId(bundle.getString("locateMessageId"));
            if (msgListInputParams.getConversationDO() != null) {
                ConversationDO conversationDO = msgListInputParams.getConversationDO();
                kotlin.jvm.internal.i.c(conversationDO);
                if (conversationDO.target != null) {
                    try {
                        ConversationDO conversationDO2 = msgListInputParams.getConversationDO();
                        kotlin.jvm.internal.i.c(conversationDO2);
                        String str = conversationDO2.target.get("userAccountType");
                        kotlin.jvm.internal.i.c(str);
                        msgListInputParams.setTargetAccountType(Integer.parseInt(str));
                        ConversationDO conversationDO3 = msgListInputParams.getConversationDO();
                        kotlin.jvm.internal.i.c(conversationDO3);
                        msgListInputParams.setTargetAccountId(conversationDO3.target.get("targetId"));
                        ConversationDO conversationDO4 = msgListInputParams.getConversationDO();
                        kotlin.jvm.internal.i.c(conversationDO4);
                        msgListInputParams.setSessionType(conversationDO4.sessionType);
                    } catch (Exception e) {
                        if (Env.isDebug()) {
                            throw e;
                        }
                    }
                }
            }
        }
        Serializable serializable3 = bundle.getSerializable("_key_page_appear_stage_info");
        msgListInputParams.setPageStageInfo(serializable3 instanceof PageStageInfo ? (PageStageInfo) serializable3 : null);
        return msgListInputParams;
    }
}
