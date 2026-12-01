package com.taobao.message.ripple.protocol.handler;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.procotol.ProtocolBodyHandler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.protocol.body.ProtocolMessageBody;
import com.taobao.message.ripple.utils.ExceptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageBodyHandler implements ProtocolBodyHandler<Message> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: process, reason: merged with bridge method [inline-methods] */
    public Message m12process(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671869634")) {
            return (Message) iSurgeon.surgeon$dispatch("671869634", new Object[]{this, str});
        }
        try {
            return process((ProtocolMessageBody) JSON.parseObject(str, ProtocolMessageBody.class));
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw ExceptionHelper.wrapOrThrow(e);
            }
            return null;
        }
    }

    public Message process(ProtocolMessageBody protocolMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322329414")) {
            return (Message) iSurgeon.surgeon$dispatch("322329414", new Object[]{this, protocolMessageBody});
        }
        try {
            if (protocolMessageBody.typeData == null) {
                return null;
            }
            Message message = new Message();
            ProtocolMessageBody.TypeData typeData = protocolMessageBody.typeData;
            message.setMessageCode(new Code(typeData.messageId, typeData.clientCode));
            message.setSessionCode(new Code(protocolMessageBody.typeData.sessionId));
            message.setSenderAccountType(protocolMessageBody.typeData.senderAccountType);
            message.setSenderId(protocolMessageBody.typeData.senderId);
            message.setReceiverAccountType(protocolMessageBody.typeData.receiverAccountType);
            message.setReceiverId(protocolMessageBody.typeData.receiverId);
            message.setSendTime(protocolMessageBody.typeData.sendTime);
            message.setStatus(protocolMessageBody.typeData.status);
            message.setSummary(protocolMessageBody.typeData.summary);
            message.setDesc(protocolMessageBody.typeData.desc);
            message.setBurnable(protocolMessageBody.typeData.burnable);
            ChatMessageBody chatMessageBody = new ChatMessageBody();
            chatMessageBody.setLayoutType(protocolMessageBody.typeData.layoutType);
            chatMessageBody.setLayoutData(protocolMessageBody.layoutData);
            chatMessageBody.setTemplateType(protocolMessageBody.typeData.templateType);
            chatMessageBody.setTemplateData(protocolMessageBody.templateData);
            chatMessageBody.setTemplateInfo(protocolMessageBody.templateInfo);
            chatMessageBody.setReadStatus(protocolMessageBody.typeData.readStatus);
            chatMessageBody.setExt(protocolMessageBody.typeData.ext);
            message.setBody(chatMessageBody);
            return message;
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw ExceptionHelper.wrapOrThrow(e);
            }
            return null;
        }
    }
}
