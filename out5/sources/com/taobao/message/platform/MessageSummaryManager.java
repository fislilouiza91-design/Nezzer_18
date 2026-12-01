package com.taobao.message.platform;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.ripple.IMessageSummaryTransform;
import com.taobao.message.ripple.RippleMessageSummaryManager;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSummaryManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class MessageSummaryAdapter implements IMessageSummaryTransform<Message, CallContext> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        private IMessageSummaryTransform<MessageDO, CallContext> realHook;

        public MessageSummaryAdapter(@NonNull IMessageSummaryTransform<MessageDO, CallContext> iMessageSummaryTransform) {
            this.realHook = iMessageSummaryTransform;
        }

        @Override // com.taobao.message.ripple.IMessageSummaryTransform
        public String getSummary(Message message, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-4133005") ? (String) iSurgeon.surgeon$dispatch("-4133005", new Object[]{this, message, callContext}) : this.realHook.getSummary(MessageConverter.convertMessageToMessageDO(message, callContext), callContext);
        }
    }

    public static void registerMessageSummaryTransform(@NonNull Integer num, @NonNull IMessageSummaryTransform<MessageDO, CallContext> iMessageSummaryTransform) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744148565")) {
            iSurgeon.surgeon$dispatch("1744148565", new Object[]{num, iMessageSummaryTransform});
        } else {
            RippleMessageSummaryManager.registerMessageSummaryTansform(num, new MessageSummaryAdapter(iMessageSummaryTransform));
        }
    }
}
