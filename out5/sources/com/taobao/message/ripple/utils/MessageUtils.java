package com.taobao.message.ripple.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.kit.util.CollectionUtil;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.RippleManager;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.udm.MessageTypeEnum;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private static String ensureDoToModelStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598439383")) {
            return (String) iSurgeon.surgeon$dispatch("-1598439383", new Object[]{str});
        }
        return str == null ? "" : str;
    }

    private static String ensureModelToDoStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889436381")) {
            return (String) iSurgeon.surgeon$dispatch("889436381", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static List<MessageModel> listParseMessageDoToMessageModel(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387683145")) {
            return (List) iSurgeon.surgeon$dispatch("-1387683145", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            MessageModel messageDoToMessageModel = parseMessageDoToMessageModel(list.get(size));
            if (messageDoToMessageModel != null) {
                arrayList.add(messageDoToMessageModel);
            }
        }
        return arrayList;
    }

    public static List<Message> listParseMessageModelToMessageDo(List<MessageModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110540771")) {
            return (List) iSurgeon.surgeon$dispatch("-1110540771", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Message messageModelToMessageDo = parseMessageModelToMessageDo(list.get(size));
            if (messageModelToMessageDo != null) {
                arrayList.add(messageModelToMessageDo);
            }
        }
        return arrayList;
    }

    public static MessageModel messageMerge(@NonNull MessageModel messageModel, @NonNull MessageModel messageModel2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8536421")) {
            return (MessageModel) iSurgeon.surgeon$dispatch("-8536421", new Object[]{messageModel, messageModel2});
        }
        messageModel2.setId(messageModel.getId());
        messageModel2.setCreateTime(messageModel.getCreateTime());
        messageModel2.setGenerateFromLocal(messageModel.getGenerateFromLocal());
        messageModel2.setLocalData(CollectionUtil.mapMerge(messageModel.getLocalData(), messageModel2.getLocalData()));
        return messageModel2;
    }

    public static MessageModel parseMessageDoToMessageModel(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883524660")) {
            return (MessageModel) iSurgeon.surgeon$dispatch("-883524660", new Object[]{message});
        }
        if (message == null) {
            return null;
        }
        String messageId = MessageCodeConverter.getMessageId(message.getMessageCode());
        String clientId = MessageCodeConverter.getClientId(message.getMessageCode());
        String sessionId = SessionCodeConverter.getSessionId(message.getSessionCode());
        MessageModel messageModel = new MessageModel();
        messageModel.setMessageId(ensureDoToModelStr(messageId));
        messageModel.setSessionId(ensureDoToModelStr(sessionId));
        messageModel.setSenderAccountType(message.getSenderAccountType());
        messageModel.setSenderId(message.getSenderId());
        messageModel.setReceiverAccountType(message.getReceiverAccountType());
        messageModel.setReceiverId(message.getReceiverId());
        messageModel.setSendTime(message.getSendTime());
        messageModel.setClientCode(ensureDoToModelStr(clientId));
        messageModel.setStatus(message.getStatus());
        messageModel.setSummary(message.getSummary());
        messageModel.setType(message.getType());
        messageModel.setExt(message.getExt());
        messageModel.setCreateTime(TimeStamp.getCurrentTimeStamp());
        messageModel.setModifyTime(TimeStamp.getCurrentTimeStamp());
        messageModel.setServerTime(message.getServerTime());
        messageModel.setDesc(message.getDesc());
        Map<String, String> localData = message.getLocalData();
        if (localData != null && !localData.isEmpty()) {
            messageModel.setLocalData(localData);
        }
        messageModel.setGenerateFromLocal(message.getGenerateFromLocal());
        messageModel.setBurnable(message.getBurnable());
        if (MessageTypeEnum.IM.getValue() == message.getType() && (message.getBody() instanceof ChatMessageBody)) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) message.getBody();
            messageModel.setBody(chatMessageBody);
            messageModel.setTemplateType(chatMessageBody.getTemplateType());
            if (RippleManager.getRippleDatabaseModelConverter() != null) {
                RippleManager.getRippleDatabaseModelConverter().messageModelConvert(message, messageModel);
            }
        }
        return messageModel;
    }

    public static Message parseMessageModelToMessageDo(MessageModel messageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790544628")) {
            return (Message) iSurgeon.surgeon$dispatch("790544628", new Object[]{messageModel});
        }
        if (messageModel == null) {
            return null;
        }
        Message message = new Message();
        message.setMessageCode(new Code(ensureModelToDoStr(messageModel.getMessageId()), ensureModelToDoStr(messageModel.getClientCode())));
        message.setSessionCode(new Code(ensureModelToDoStr(messageModel.getSessionId())));
        message.setSenderAccountType(messageModel.getSenderAccountType());
        message.setSenderId(messageModel.getSenderId());
        message.setReceiverAccountType(messageModel.getReceiverAccountType());
        message.setReceiverId(messageModel.getReceiverId());
        message.setSendTime(messageModel.getSendTime());
        message.setStatus(messageModel.getStatus());
        message.setSummary(messageModel.getSummary());
        message.setType(messageModel.getType());
        message.setBody(messageModel.getBody());
        message.setExt(messageModel.getExt());
        message.setCreateTime(messageModel.getCreateTime());
        message.setModifyTime(messageModel.getModifyTime());
        message.setServerTime(messageModel.getServerTime());
        message.setDesc(messageModel.getDesc());
        Map<String, String> localData = messageModel.getLocalData();
        if (localData != null) {
            message.setLocalData(new ConcurrentHashMap(localData));
        } else {
            message.setLocalData(new ConcurrentHashMap());
        }
        message.setGenerateFromLocal(messageModel.getGenerateFromLocal());
        message.setBurnable(messageModel.getBurnable());
        return message;
    }
}
