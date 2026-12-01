package com.taobao.message.platform.convert;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.WrapperCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageWrapperConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageWrapperConverter";

    public static List<MessageWrapper> convert(List<ContentNode> list, CallContext callContext) {
        MessageWrapper messageWrapperConvertMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169712233")) {
            return (List) iSurgeon.surgeon$dispatch("-1169712233", new Object[]{list, callContext});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ContentNode contentNode : list) {
                if (contentNode.getEntityData() == null) {
                    MessageLog.e(TAG, "node = " + contentNode + " entityData = null");
                } else {
                    if (contentNode.isFolderNode()) {
                        messageWrapperConvertMessage = CustomViewConverter.convert(contentNode, callContext);
                    } else if (contentNode.isSessionNode()) {
                        messageWrapperConvertMessage = convertSession(contentNode, callContext);
                    } else if (contentNode.isMessageNode()) {
                        messageWrapperConvertMessage = convertMessage((Message) contentNode.getEntityData(), callContext);
                    } else {
                        if (Env.isDebug()) {
                            throw new IllegalStateException("node.type = " + contentNode.getType() + ", node = " + contentNode);
                        }
                        messageWrapperConvertMessage = null;
                    }
                    if (messageWrapperConvertMessage != null) {
                        messageWrapperConvertMessage.setNodeCode(contentNode.getNodeCode());
                        arrayList.add(messageWrapperConvertMessage);
                    }
                }
            }
        } else if (Env.isDebug()) {
            throw new IllegalStateException("nodeList is null");
        }
        return arrayList;
    }

    public static List<MessageWrapper> convertMessage(List<Message> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251819428")) {
            return (List) iSurgeon.surgeon$dispatch("251819428", new Object[]{list, callContext});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(convertMessage(it.next(), callContext));
        }
        return arrayList;
    }

    public static MessageWrapper convertSession(ContentNode contentNode, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008390317")) {
            return (MessageWrapper) iSurgeon.surgeon$dispatch("-1008390317", new Object[]{contentNode, callContext});
        }
        ConversationDO conversationDOConvert = SessionConverter.convert((Session) contentNode.getEntityData(), callContext);
        conversationDOConvert.code = contentNode.getNodeCode();
        MessageWrapper messageWrapper = new MessageWrapper();
        messageWrapper.setWrapperCode(contentNode.getNodeCode());
        messageWrapper.setMessageType(MessageType.Session);
        messageWrapper.setEntityCode(conversationDOConvert.sessionCode);
        messageWrapper.setData(conversationDOConvert);
        return messageWrapper;
    }

    public static MessageWrapper convertMessage(Message message, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613581299")) {
            return (MessageWrapper) iSurgeon.surgeon$dispatch("1613581299", new Object[]{message, callContext});
        }
        if (message.isRemoved() && Env.isDebug()) {
            throw new IllegalStateException("message is removed, but it is want to show");
        }
        MessageWrapper messageWrapper = new MessageWrapper();
        messageWrapper.setIndex(true);
        messageWrapper.setSortKey(message.getSendTime());
        MessageDO messageDOConvertMessageToMessageDO = MessageConverter.convertMessageToMessageDO(message, callContext);
        messageWrapper.setData(messageDOConvertMessageToMessageDO);
        messageWrapper.setWrapperCode(WrapperCodeConverter.fromMessage(messageDOConvertMessageToMessageDO.messageCode));
        messageWrapper.setMessageType(MessageType.Message);
        messageWrapper.setEntityCode(messageDOConvertMessageToMessageDO.messageCode);
        return messageWrapper;
    }

    public static MessageWrapper convert(@NonNull ContentNode contentNode, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170766859")) {
            return (MessageWrapper) iSurgeon.surgeon$dispatch("-170766859", new Object[]{contentNode, callContext});
        }
        List<MessageWrapper> listConvert = convert((List<ContentNode>) Collections.singletonList(contentNode), callContext);
        if (listConvert == null || listConvert.isEmpty()) {
            return null;
        }
        return listConvert.get(0);
    }
}
