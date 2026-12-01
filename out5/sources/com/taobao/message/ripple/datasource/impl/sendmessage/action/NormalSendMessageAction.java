package com.taobao.message.ripple.datasource.impl.sendmessage.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.ClientCodeUtil;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.utils.MessageUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NormalSendMessageAction extends AbsSendMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public NormalSendMessageAction(MessageDaoWrapper messageDaoWrapper) {
        super(messageDaoWrapper);
    }

    @Override // com.taobao.message.ripple.datasource.impl.sendmessage.action.AbsSendMessageAction
    public List<Message> prepareMessage(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014369809")) {
            return (List) iSurgeon.surgeon$dispatch("-2014369809", new Object[]{this, list, getResultListener, callContext});
        }
        for (Message message : list) {
            message.setSendTime(TimeStamp.getCurrentTimeStamp());
            message.setMessageCode(new Code((String) null, ClientCodeUtil.createClientCode(SessionCodeConverter.getSessionId(message.getSessionCode()), message.getSendTime())));
            message.setStatus(11);
            message.setGenerateFromLocal(true);
            if (message.getBody() == null) {
                message.setBody(new ChatMessageBody());
            }
            if (message.getBody() instanceof ChatMessageBody) {
                ((ChatMessageBody) message.getBody()).setReadStatus(1);
            }
        }
        return list;
    }

    @Override // com.taobao.message.ripple.datasource.impl.sendmessage.action.AbsSendMessageAction
    public List<MessageModel> saveLocalData(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595376811")) {
            return (List) iSurgeon.surgeon$dispatch("-1595376811", new Object[]{this, list, getResultListener, callContext});
        }
        List<MessageModel> listListParseMessageDoToMessageModel = MessageUtils.listParseMessageDoToMessageModel(list);
        this.messageDao.addBatch(listListParseMessageDoToMessageModel, callContext);
        return listListParseMessageDoToMessageModel;
    }
}
