package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import com.taobao.message.ripple.utils.MessageUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MessageDaoWrapper messageDao;
    private MixInboxHelper mixInboxHelper;

    public UpdateMessageAction(MessageDaoWrapper messageDaoWrapper, MixInboxHelper mixInboxHelper) {
        this.messageDao = messageDaoWrapper;
        this.mixInboxHelper = mixInboxHelper;
    }

    private List<MessageModel> getExistMessageModels(List<MessageModel> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825800258")) {
            return (List) iSurgeon.surgeon$dispatch("-825800258", new Object[]{this, list, code});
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
        boolean zUpdate = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14173183")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-14173183", new Object[]{this, list, Integer.valueOf(i), callContext})).booleanValue();
        }
        if (list != null && !list.isEmpty()) {
            List<MessageModel> listQueryByCondition = this.messageDao.queryByCondition(MessageCodeConditionBuilder.buildByMessageList(list), -1, callContext);
            ArrayList arrayList = new ArrayList();
            for (Message message : list) {
                List<MessageModel> existMessageModels = getExistMessageModels(listQueryByCondition, message.getMessageCode());
                if (existMessageModels.size() == 1 && !existMessageModels.get(0).isRemoved()) {
                    MessageModel messageModelMessageMerge = MessageUtils.messageMerge(existMessageModels.get(0), MessageUtils.parseMessageDoToMessageModel(message));
                    HashMap map = new HashMap();
                    map.put("body", message.getBody());
                    map.put("ext", message.getExt());
                    map.put("localData", message.getLocalData());
                    messageModelMessageMerge.setStoreSenseableMap(map);
                    arrayList.add(messageModelMessageMerge);
                }
            }
            zUpdate = arrayList.isEmpty() ? false : this.messageDao.update(arrayList, callContext);
            if (zUpdate && 3 != i) {
                return this.mixInboxHelper.saveMessageSegment(list, i, callContext);
            }
        }
        return zUpdate;
    }
}
