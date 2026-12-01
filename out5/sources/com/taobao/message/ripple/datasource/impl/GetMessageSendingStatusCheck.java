package com.taobao.message.ripple.datasource.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetMessageSendingStatusCheck implements IGetMessageCheck {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int TIME_INTERVAL = 300000;
    private MessageDaoWrapper mWrapper;

    public GetMessageSendingStatusCheck(MessageDaoWrapper messageDaoWrapper) {
        this.mWrapper = messageDaoWrapper;
    }

    @Override // com.taobao.message.ripple.datasource.impl.IGetMessageCheck
    public List<MessageModel> check(List<MessageModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437358080")) {
            return (List) iSurgeon.surgeon$dispatch("-1437358080", new Object[]{this, list, callContext});
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (MessageModel messageModel : list) {
                if (messageModel.getStatus() == 12 || messageModel.getStatus() == 11) {
                    if (TimeStamp.getCurrentTimeStamp() - messageModel.getSendTime() > 300000) {
                        messageModel.setStatus(13);
                        arrayList.add(messageModel);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.mWrapper.replaceBatch(arrayList, callContext);
            }
        }
        return list;
    }
}
