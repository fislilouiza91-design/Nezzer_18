package com.taobao.message.platform.convert;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.model.pdo.layout.ChatMessageLayout;
import com.taobao.message.common.inter.service.model.pdo.layout.ChatMessageNativeLayout;
import com.taobao.message.common.inter.service.model.pdo.layout.ChatMessageWeexLayout;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.NotifyMessageBody;
import com.taobao.message.ripple.protocol.body.ProtocolMessageBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageConverter";

    public static Message convertMessageDOToMessage(MessageDO messageDO, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669434971")) {
            return (Message) iSurgeon.surgeon$dispatch("-1669434971", new Object[]{messageDO, callContext});
        }
        if (messageDO == null) {
            return null;
        }
        Message message = new Message();
        message.setType(messageDO.messageType);
        message.setMessageCode(messageDO.messageCode);
        message.setSessionCode(messageDO.conversationCode);
        message.setSenderAccountType(messageDO.senderAccountType);
        message.setSenderId(messageDO.senderId);
        message.setReceiverAccountType(messageDO.receiverAccountType);
        message.setReceiverId(messageDO.receiverId);
        message.setSendTime(messageDO.sendTime);
        message.setStatus(messageDO.messageStatus);
        message.setExt(messageDO.extendData);
        message.setServerTime(messageDO.serverTime);
        message.setSummary(messageDO.summary);
        message.setDesc(messageDO.desc);
        message.setLocalData(messageDO.localData);
        message.setGenerateFromLocal(messageDO.generateFromLocal);
        message.setBurnable(messageDO.burnable);
        message.setCreateFromSession(messageDO.createFromSession);
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setReadStatus(messageDO.readStatus);
        chatMessageBody.setTemplateType(messageDO.messageDataType);
        chatMessageBody.setLayoutType(messageDO.messageLayoutType);
        chatMessageBody.setTemplateData(messageDO.templateData);
        chatMessageBody.setTemplateInfo(messageDO.templateInfo);
        chatMessageBody.setRemindType(messageDO.remindType);
        chatMessageBody.setLayoutData(messageDO.layoutData);
        chatMessageBody.setExt(messageDO.bodyExt);
        message.setBody(chatMessageBody);
        return message;
    }

    public static MessageDO convertMessageToMessageDO(Message message, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159321703")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("-1159321703", new Object[]{message, callContext});
        }
        if (message == null) {
            return null;
        }
        MessageDO messageDO = new MessageDO();
        messageDO.messageType = message.getType();
        messageDO.messageCode = message.getMessageCode();
        messageDO.conversationCode = message.getSessionCode();
        messageDO.senderAccountType = message.getSenderAccountType();
        messageDO.senderId = message.getSenderId();
        messageDO.receiverAccountType = message.getReceiverAccountType();
        messageDO.receiverId = message.getReceiverId();
        messageDO.sendTime = message.getSendTime();
        messageDO.messageStatus = message.getStatus();
        messageDO.extendData = message.getExt();
        messageDO.serverTime = message.getServerTime();
        messageDO.summary = message.getSummary();
        messageDO.desc = message.getDesc();
        messageDO.localData = message.getLocalData();
        messageDO.generateFromLocal = message.getGenerateFromLocal();
        messageDO.burnable = message.getBurnable();
        messageDO.createFromSession = message.isCreateFromSession();
        messageDO.formatTime = DateFormatHelper.getInstance().getConvertor().convert(message.getSendTime());
        messageDO.officialMessageFormatTime = DateFormatHelper.getInstance().getOfficialMessageConvertor().convert(message.getSendTime());
        if (callContext != null) {
            String identifier = callContext.getIdentifier();
            if (!TextUtils.isEmpty(identifier)) {
                int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(identifier);
                String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(identifier);
                String masterUserId = ConfigManager.getInstance().getLoginAdapter().getMasterUserId(identifier);
                if ((TextUtils.equals(userId, messageDO.senderId) || TextUtils.equals(masterUserId, messageDO.senderId)) && accountType == messageDO.senderAccountType) {
                    messageDO.direction = true;
                }
            } else if (Env.isDebug()) {
                throw new IllegalArgumentException("CallContext.getIdentifier() is null");
            }
        } else if (Env.isDebug()) {
            throw new IllegalArgumentException("CallContext is null");
        }
        if (message.getBody() != null) {
            if (message.getBody() instanceof ChatMessageBody) {
                ChatMessageBody chatMessageBody = (ChatMessageBody) message.getBody();
                messageDO.readStatus = chatMessageBody.getReadStatus();
                messageDO.messageDataType = chatMessageBody.getTemplateType();
                messageDO.messageLayoutType = chatMessageBody.getLayoutType();
                messageDO.templateData = chatMessageBody.getTemplateData();
                messageDO.templateInfo = chatMessageBody.getTemplateInfo();
                messageDO.remindType = chatMessageBody.getRemindType();
                messageDO.layoutData = chatMessageBody.getLayoutData();
                messageDO.bodyExt = chatMessageBody.getExt();
                String strEvaluate = TemplateConverter.evaluate(chatMessageBody.getTemplateInfo(), chatMessageBody.getTemplateData());
                if (strEvaluate != null) {
                    try {
                        messageDO.messageData = JSON.parseObject(strEvaluate);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                int i = messageDO.messageLayoutType;
                if (i == 0) {
                    ChatMessageNativeLayout chatMessageNativeLayout = new ChatMessageNativeLayout();
                    if (chatMessageBody.getLayoutData() != null) {
                        ((ChatMessageLayout) chatMessageNativeLayout).messageLayoutCardType = ValueUtil.getInteger(chatMessageBody.getLayoutData(), "cardType");
                        ChatMessageNativeLayout.ChatMessageDowngrade chatMessageDowngrade = new ChatMessageNativeLayout.ChatMessageDowngrade();
                        chatMessageNativeLayout.downgrade = chatMessageDowngrade;
                        chatMessageDowngrade.chatMessageDowngradeType = ValueUtil.getInteger(chatMessageBody.getLayoutData(), "downgradeType");
                        chatMessageNativeLayout.downgrade.chatMessageLayoutCardType = ValueUtil.getInteger(chatMessageBody.getLayoutData(), "downgradeCardType");
                        String str = (String) chatMessageBody.getLayoutData().get("downgradeDataMap");
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                chatMessageNativeLayout.downgrade.datas = JSON.parseObject(str);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    messageDO.chatMessageLayout = chatMessageNativeLayout;
                } else if (i == 1) {
                    ChatMessageWeexLayout chatMessageWeexLayout = new ChatMessageWeexLayout();
                    if (chatMessageBody.getLayoutData() != null) {
                        ((ChatMessageLayout) chatMessageWeexLayout).messageLayoutCardType = ((Integer) chatMessageBody.getLayoutData().get("cardType")).intValue();
                    }
                    messageDO.chatMessageLayout = chatMessageWeexLayout;
                }
            } else if (message.getBody() instanceof NotifyMessageBody) {
            }
        }
        if (message.getExt() != null) {
            messageDO.toMessageReadStatus = ValueUtil.getInteger(message.getExt(), "toMessageReadStatus");
        }
        return messageDO;
    }

    @Nullable
    public static ProtocolMessageBody convertMessageWrapper(@Nullable MessageWrapper messageWrapper, @Nullable CallContext callContext) {
        MessageDO messageDO;
        Message messageConvertMessageDOToMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115290301")) {
            return (ProtocolMessageBody) iSurgeon.surgeon$dispatch("-115290301", new Object[]{messageWrapper, callContext});
        }
        if (messageWrapper != null && messageWrapper.getMessageType() == MessageType.Message && (messageDO = (MessageDO) messageWrapper.getData()) != null && (messageConvertMessageDOToMessage = convertMessageDOToMessage(messageDO, callContext)) != null && (messageConvertMessageDOToMessage.getBody() instanceof ChatMessageBody)) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) messageConvertMessageDOToMessage.getBody();
            try {
                ProtocolMessageBody protocolMessageBody = new ProtocolMessageBody();
                protocolMessageBody.layoutData = chatMessageBody.getLayoutData();
                protocolMessageBody.templateInfo = chatMessageBody.getTemplateInfo();
                protocolMessageBody.templateData = chatMessageBody.getTemplateData();
                ProtocolMessageBody.TypeData typeData = new ProtocolMessageBody.TypeData();
                protocolMessageBody.typeData = typeData;
                typeData.messageId = messageConvertMessageDOToMessage.getMessageCode().getId();
                typeData.sessionId = messageConvertMessageDOToMessage.getSessionCode().getId();
                typeData.senderAccountType = messageConvertMessageDOToMessage.getSenderAccountType();
                typeData.senderId = messageConvertMessageDOToMessage.getSenderId();
                typeData.receiverAccountType = messageConvertMessageDOToMessage.getReceiverAccountType();
                typeData.receiverId = messageConvertMessageDOToMessage.getReceiverId();
                typeData.sendTime = messageConvertMessageDOToMessage.getSendTime();
                typeData.status = messageConvertMessageDOToMessage.getStatus();
                typeData.readStatus = chatMessageBody.getReadStatus();
                typeData.clientCode = messageConvertMessageDOToMessage.getMessageCode().getClientId();
                typeData.summary = messageConvertMessageDOToMessage.getSummary();
                typeData.ext = chatMessageBody.getExt();
                typeData.layoutType = chatMessageBody.getLayoutType();
                typeData.templateType = chatMessageBody.getTemplateType();
                typeData.desc = messageConvertMessageDOToMessage.getDesc();
                return protocolMessageBody;
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(TAG, "convertMessageWrapper exception, msgCode: " + messageConvertMessageDOToMessage.getMessageCode() + ",exception:" + e);
            }
        }
        return null;
    }

    @Nullable
    public static List<ProtocolMessageBody> convertMessageWrapperList(@Nullable List<MessageWrapper> list, @Nullable CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716965302")) {
            return (List) iSurgeon.surgeon$dispatch("-716965302", new Object[]{list, callContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<MessageWrapper> it = list.iterator();
        while (it.hasNext()) {
            ProtocolMessageBody protocolMessageBodyConvertMessageWrapper = convertMessageWrapper(it.next(), callContext);
            if (protocolMessageBodyConvertMessageWrapper != null) {
                arrayList.add(protocolMessageBodyConvertMessageWrapper);
            }
        }
        return arrayList;
    }

    public static List<Message> listConvertMessageDOToMessage(List<MessageDO> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709948536")) {
            return (List) iSurgeon.surgeon$dispatch("1709948536", new Object[]{list, callContext});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MessageDO> it = list.iterator();
        while (it.hasNext()) {
            Message messageConvertMessageDOToMessage = convertMessageDOToMessage(it.next(), callContext);
            if (messageConvertMessageDOToMessage != null) {
                arrayList.add(messageConvertMessageDOToMessage);
            }
        }
        return arrayList;
    }

    public static List<MessageDO> listConvertMessageToMessageDO(List<Message> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866397826")) {
            return (List) iSurgeon.surgeon$dispatch("1866397826", new Object[]{list, callContext});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            MessageDO messageDOConvertMessageToMessageDO = convertMessageToMessageDO(it.next(), callContext);
            if (messageDOConvertMessageToMessageDO != null) {
                arrayList.add(messageDOConvertMessageToMessageDO);
            }
        }
        return arrayList;
    }
}
