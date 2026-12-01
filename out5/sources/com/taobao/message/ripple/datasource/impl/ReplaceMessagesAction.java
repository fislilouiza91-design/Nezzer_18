package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import com.taobao.message.ripple.utils.MessageUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReplaceMessagesAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MessageDaoWrapper messageDao;
    private MixInboxHelper mixInboxHelper;
    private final String TAG = "ReplaceMessagesAction";
    private List<Message> resultMessages = new ArrayList();

    public ReplaceMessagesAction(MessageDaoWrapper messageDaoWrapper, MixInboxHelper mixInboxHelper) {
        this.messageDao = messageDaoWrapper;
        this.mixInboxHelper = mixInboxHelper;
    }

    private List<MessageModel> getExistMessageModels(List<MessageModel> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79882208")) {
            return (List) iSurgeon.surgeon$dispatch("-79882208", new Object[]{this, list, code});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && code != null) {
            String messageId = MessageCodeConverter.getMessageId(code);
            String clientId = MessageCodeConverter.getClientId(code);
            if (!TextUtils.isEmpty(messageId) || !TextUtils.isEmpty(clientId)) {
                for (MessageModel messageModel : list) {
                    if (TextUtils.equals(messageId, messageModel.getMessageId()) || (TextUtils.equals(clientId, messageModel.getClientCode()) && messageModel.getStatus() != 0)) {
                        arrayList.add(messageModel);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean action(List<Message> list, int i, CallContext callContext) {
        boolean zAddBatch = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117340127")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("117340127", new Object[]{this, list, Integer.valueOf(i), callContext})).booleanValue();
        }
        if (list != null && !list.isEmpty()) {
            List<MessageModel> listQueryByCondition = this.messageDao.queryByCondition(MessageCodeConditionBuilder.buildByMessageList(list), -1, callContext);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Message message : list) {
                List<MessageModel> existMessageModels = getExistMessageModels(listQueryByCondition, message.getMessageCode());
                if (existMessageModels.isEmpty()) {
                    MessageModel messageDoToMessageModel = MessageUtils.parseMessageDoToMessageModel(message);
                    arrayList.add(messageDoToMessageModel);
                    if (!messageDoToMessageModel.isRemoved()) {
                        this.resultMessages.add(MessageUtils.parseMessageModelToMessageDo(messageDoToMessageModel));
                    }
                } else if (existMessageModels.size() != 1) {
                    this.resultMessages.add(message);
                    MessageLog.e("ReplaceMessagesAction", "ReplaceMessagesAction.action results => " + existMessageModels.toString());
                } else if (!existMessageModels.get(0).isRemoved()) {
                    MessageModel messageModelMessageMerge = MessageUtils.messageMerge(existMessageModels.get(0), MessageUtils.parseMessageDoToMessageModel(message));
                    arrayList2.add(messageModelMessageMerge);
                    this.resultMessages.add(MessageUtils.parseMessageModelToMessageDo(messageModelMessageMerge));
                }
            }
            zAddBatch = arrayList.isEmpty() ? true : this.messageDao.addBatch(arrayList, callContext);
            if (!arrayList2.isEmpty() && zAddBatch) {
                zAddBatch = this.messageDao.replaceBatch(arrayList2, callContext);
            }
            if (zAddBatch && 3 != i) {
                return this.mixInboxHelper.saveMessageSegment(list, i, callContext);
            }
        }
        return zAddBatch;
    }

    public List<Message> getResultMessages() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670288723") ? (List) iSurgeon.surgeon$dispatch("670288723", new Object[]{this}) : this.resultMessages;
    }
}
