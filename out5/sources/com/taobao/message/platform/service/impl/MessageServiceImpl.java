package com.taobao.message.platform.service.impl;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.BaseMessageService;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageActionState;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.SendMessage;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageServiceImpl implements BaseMessageService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;
    private MessageDatasource mMessageDataSource;

    public MessageServiceImpl(String str) {
        this.mIdentifier = str;
        this.mMessageDataSource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier);
    }

    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932565975")) {
            iSurgeon.surgeon$dispatch("-1932565975", new Object[]{this, eventListener});
        }
    }

    public void getMessageHistoryListByConversationCode(Code code, long j, int i, GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198455163")) {
            iSurgeon.surgeon$dispatch("-1198455163", new Object[]{this, code, Long.valueOf(j), Integer.valueOf(i), getResultListener, callContext});
        }
    }

    public void getMessageListByConversationCode(Code code, MessageWrapper messageWrapper, FetchType fetchType, GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246495887")) {
            iSurgeon.surgeon$dispatch("246495887", new Object[]{this, code, messageWrapper, fetchType, getResultListener, callContext});
        }
    }

    public void getMessageListByMessageCodeList(List<Code> list, GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431077966")) {
            iSurgeon.surgeon$dispatch("-431077966", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896884860")) {
            iSurgeon.surgeon$dispatch("-896884860", new Object[]{this, event});
        }
    }

    public void readMessageListByMessageCodeList(List<Code> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1248293960")) {
            iSurgeon.surgeon$dispatch("-1248293960", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void removeEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189355872")) {
            iSurgeon.surgeon$dispatch("189355872", new Object[]{this, eventListener});
        }
    }

    public void removeMessageListByMessageCodeList(List<Code> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123340442")) {
            iSurgeon.surgeon$dispatch("-123340442", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void replaceMessageList(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582640061")) {
            iSurgeon.surgeon$dispatch("582640061", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        List<Message> listListConvertMessageDOToMessage = MessageConverter.listConvertMessageDOToMessage(list, callContext);
        if (listListConvertMessageDOToMessage == null) {
            if (getResultListener != null) {
                getResultListener.onError("-1", "messageList is empty", callContext);
                return;
            }
            return;
        }
        boolean zReplaceMessages = this.mMessageDataSource.replaceMessages(listListConvertMessageDOToMessage, callContext);
        if (getResultListener != null) {
            ArrayList arrayList = new ArrayList();
            for (Message message : listListConvertMessageDOToMessage) {
                MessageActionState messageActionState = new MessageActionState();
                messageActionState.messageCode = message.getMessageCode();
                messageActionState.success = zReplaceMessages;
                arrayList.add(messageActionState);
            }
            getResultListener.onSuccess(arrayList, callContext);
        }
    }

    public void sendMessage(Code code, List<SendMessage> list, int i, @Nullable CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978405932")) {
            iSurgeon.surgeon$dispatch("978405932", new Object[]{this, code, list, Integer.valueOf(i), callContext});
        }
    }

    public void updateMessageList(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175431294")) {
            iSurgeon.surgeon$dispatch("-175431294", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        List<Message> listListConvertMessageDOToMessage = MessageConverter.listConvertMessageDOToMessage(list, callContext);
        if (listListConvertMessageDOToMessage == null) {
            if (getResultListener != null) {
                getResultListener.onError("-1", "messageList is empty", callContext);
                return;
            }
            return;
        }
        boolean zReplaceMessages = this.mMessageDataSource.replaceMessages(listListConvertMessageDOToMessage, callContext);
        if (getResultListener != null) {
            ArrayList arrayList = new ArrayList();
            for (Message message : listListConvertMessageDOToMessage) {
                MessageActionState messageActionState = new MessageActionState();
                messageActionState.messageCode = message.getMessageCode();
                messageActionState.success = zReplaceMessages;
                arrayList.add(messageActionState);
            }
            getResultListener.onSuccess(arrayList, callContext);
        }
    }

    @Deprecated
    public void updateMessageListNew(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044593776")) {
            iSurgeon.surgeon$dispatch("-1044593776", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        List<Message> listListConvertMessageDOToMessage = MessageConverter.listConvertMessageDOToMessage(list, callContext);
        if (listListConvertMessageDOToMessage == null) {
            if (getResultListener != null) {
                getResultListener.onError("-1", "messageList is empty", callContext);
                return;
            }
            return;
        }
        boolean zUpdateMessageItems = this.mMessageDataSource.updateMessageItems(listListConvertMessageDOToMessage, callContext);
        if (getResultListener != null) {
            ArrayList arrayList = new ArrayList();
            for (Message message : listListConvertMessageDOToMessage) {
                MessageActionState messageActionState = new MessageActionState();
                messageActionState.messageCode = message.getMessageCode();
                messageActionState.success = zUpdateMessageItems;
                arrayList.add(messageActionState);
            }
            getResultListener.onSuccess(arrayList, callContext);
        }
    }
}
