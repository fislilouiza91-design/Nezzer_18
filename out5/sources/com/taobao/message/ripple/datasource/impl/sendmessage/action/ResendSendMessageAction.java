package com.taobao.message.ripple.datasource.impl.sendmessage.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.orm_common.model.MessageModelDao;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.udm.condition.OperatorCondition;
import com.taobao.message.ripple.udm.condition.OperatorEnum;
import com.taobao.message.ripple.udm.condition.OrCondition;
import com.taobao.message.ripple.utils.MessageUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResendSendMessageAction extends AbsSendMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<MessageModel> localMessageModels;
    private MessageDatasource messageDatasource;
    private Map<String, MessageModel> messageModelIndex;

    public ResendSendMessageAction(MessageDaoWrapper messageDaoWrapper, MessageDatasource messageDatasource) {
        super(messageDaoWrapper);
        this.messageModelIndex = new HashMap();
        this.messageDatasource = messageDatasource;
    }

    private List<MessageModel> queryMessage(List<Code> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991607177")) {
            return (List) iSurgeon.surgeon$dispatch("-1991607177", new Object[]{this, list, callContext});
        }
        OrCondition orCondition = new OrCondition();
        Iterator<Code> it = list.iterator();
        while (it.hasNext()) {
            String clientId = MessageCodeConverter.getClientId(it.next());
            if (TextUtils.isEmpty(clientId)) {
                return null;
            }
            orCondition.addCondition(new OperatorCondition(MessageModelDao.Properties.ClientCode, OperatorEnum.EQUAL, clientId));
        }
        List<MessageModel> listQueryByCondition = this.messageDao.queryByCondition(orCondition, -1, callContext);
        if (listQueryByCondition != null && !listQueryByCondition.isEmpty() && listQueryByCondition.size() == list.size()) {
            return listQueryByCondition;
        }
        throw new IllegalStateException("messageModels = " + listQueryByCondition + "; code = " + list);
    }

    @Override // com.taobao.message.ripple.datasource.impl.sendmessage.action.AbsSendMessageAction
    public List<Message> prepareMessage(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917925309")) {
            return (List) iSurgeon.surgeon$dispatch("-917925309", new Object[]{this, list, getResultListener, callContext});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getMessageCode());
        }
        List<MessageModel> listQueryMessage = queryMessage(arrayList, callContext);
        this.localMessageModels = listQueryMessage;
        if (listQueryMessage == null) {
            if (getResultListener == null) {
                return null;
            }
            getResultListener.onError("-1", "message reSend Error", callContext);
            return null;
        }
        for (MessageModel messageModel : listQueryMessage) {
            messageModel.setStatus(11);
            this.messageModelIndex.put(messageModel.getClientCode(), messageModel);
        }
        return MessageUtils.listParseMessageModelToMessageDo(this.localMessageModels);
    }

    @Override // com.taobao.message.ripple.datasource.impl.sendmessage.action.AbsSendMessageAction
    public List<MessageModel> saveLocalData(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210939009")) {
            return (List) iSurgeon.surgeon$dispatch("1210939009", new Object[]{this, list, getResultListener, callContext});
        }
        List<MessageModel> listListParseMessageDoToMessageModel = MessageUtils.listParseMessageDoToMessageModel(list);
        for (MessageModel messageModel : listListParseMessageDoToMessageModel) {
            MessageModel messageModel2 = this.messageModelIndex.get(messageModel.getClientCode());
            if (messageModel2 != null) {
                messageModel.setId(messageModel2.getId());
                messageModel.setCreateTime(messageModel2.getCreateTime());
                messageModel.setStatus(messageModel2.getStatus());
            } else if (Env.isDebug()) {
                throw new IllegalStateException("messageModelIndex not exist = " + messageModel.getClientCode());
            }
        }
        if (this.messageDao.replaceBatch(listListParseMessageDoToMessageModel, callContext)) {
            return listListParseMessageDoToMessageModel;
        }
        return null;
    }
}
