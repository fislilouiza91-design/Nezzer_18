package com.taobao.message.platform;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook;
import com.taobao.message.ripple.datasource.impl.sendmessage.RippleMessageSendHookManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendMessageHookManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class MessageHookAdapter implements ISendMessageHook<List<Message>, CallContext> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        private ISendMessageHook<List<MessageDO>, CallContext> realHook;

        public MessageHookAdapter(@NonNull ISendMessageHook<List<MessageDO>, CallContext> iSendMessageHook) {
            this.realHook = iSendMessageHook;
        }

        @Override // com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook
        public /* bridge */ /* synthetic */ List<Message> hookBeforeSaveToLocalDB(@NonNull List<Message> list, @NonNull CallContext callContext, Map map) {
            return hookBeforeSaveToLocalDB2(list, callContext, (Map<String, Object>) map);
        }

        @Override // com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook
        public /* bridge */ /* synthetic */ List<Message> hookBeforeSendRemote(@NonNull List<Message> list, @NonNull CallContext callContext, Map map) {
            return hookBeforeSendRemote2(list, callContext, (Map<String, Object>) map);
        }

        @Override // com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook
        public /* bridge */ /* synthetic */ List<Message> hookBeforeUpdateRemoteData(@NonNull List<Message> list, @NonNull CallContext callContext, Map map) {
            return hookBeforeUpdateRemoteData2(list, callContext, (Map<String, Object>) map);
        }

        /* JADX INFO: renamed from: hookBeforeSaveToLocalDB, reason: avoid collision after fix types in other method */
        public List<Message> hookBeforeSaveToLocalDB2(@NonNull List<Message> list, @NonNull CallContext callContext, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1870269609") ? (List) iSurgeon.surgeon$dispatch("1870269609", new Object[]{this, list, callContext, map}) : MessageConverter.listConvertMessageDOToMessage(this.realHook.hookBeforeSaveToLocalDB(MessageConverter.listConvertMessageToMessageDO(list, callContext), callContext, map), callContext);
        }

        /* JADX INFO: renamed from: hookBeforeSendRemote, reason: avoid collision after fix types in other method */
        public List<Message> hookBeforeSendRemote2(@NonNull List<Message> list, @NonNull CallContext callContext, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "897676230") ? (List) iSurgeon.surgeon$dispatch("897676230", new Object[]{this, list, callContext, map}) : MessageConverter.listConvertMessageDOToMessage(this.realHook.hookBeforeSendRemote(MessageConverter.listConvertMessageToMessageDO(list, callContext), callContext, map), callContext);
        }

        /* JADX INFO: renamed from: hookBeforeUpdateRemoteData, reason: avoid collision after fix types in other method */
        public List<Message> hookBeforeUpdateRemoteData2(@NonNull List<Message> list, @NonNull CallContext callContext, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "352218129") ? (List) iSurgeon.surgeon$dispatch("352218129", new Object[]{this, list, callContext, map}) : MessageConverter.listConvertMessageDOToMessage(this.realHook.hookBeforeUpdateRemoteData(MessageConverter.listConvertMessageToMessageDO(list, callContext), callContext, map), callContext);
        }
    }

    public void registerMessageHook(@NonNull Integer num, @NonNull ISendMessageHook<List<MessageDO>, CallContext> iSendMessageHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534440503")) {
            iSurgeon.surgeon$dispatch("-534440503", new Object[]{this, num, iSendMessageHook});
        } else {
            RippleMessageSendHookManager.getInstance().registerSendMessageHook(num, new MessageHookAdapter(iSendMessageHook));
        }
    }
}
