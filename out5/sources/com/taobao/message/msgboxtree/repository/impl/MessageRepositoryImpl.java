package com.taobao.message.msgboxtree.repository.impl;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import com.taobao.message.ripple.udm.DirectionEnum;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageRepositoryImpl implements MessageRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public MessageRepositoryImpl(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.repository.MessageRepository
    public boolean deleteMessages(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1764207577") ? ((Boolean) iSurgeon.surgeon$dispatch("-1764207577", new Object[]{this, list})).booleanValue() : ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).deleteMessagesByCodeList(list, CallContext.obtain(this.mIdentifier));
    }

    @Override // com.taobao.message.msgboxtree.repository.MessageRepository
    public MessageQueryResult getMessageList(Code code, long j, FetchType fetchType, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958925473")) {
            return (MessageQueryResult) iSurgeon.surgeon$dispatch("1958925473", new Object[]{this, code, Long.valueOf(j), fetchType, Integer.valueOf(i)});
        }
        Message message = new Message();
        message.setSendTime(j);
        return ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).getMessages(code, message, FetchType.FetchTypeNew.equals(fetchType) ? DirectionEnum.NEW : DirectionEnum.OLD, i, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.MessageRepository
    public List<Message> save(List<Message> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926700257")) {
            return (List) iSurgeon.surgeon$dispatch("1926700257", new Object[]{this, list, Integer.valueOf(i)});
        }
        if (list == null) {
            return null;
        }
        return ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).addMessages(list, i, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.MessageRepository
    public void sendMessage(List<Message> list, int i, GetResultListener<List<Message>, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842060931")) {
            iSurgeon.surgeon$dispatch("-842060931", new Object[]{this, list, Integer.valueOf(i), getResultListener});
        } else {
            ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).sendRippleMessage(list, i, getResultListener, CallContext.obtain(this.mIdentifier));
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.MessageRepository
    public List<Message> getMessageList(@NonNull List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424534084") ? (List) iSurgeon.surgeon$dispatch("-1424534084", new Object[]{this, list}) : ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).getMessagesWithCodeList(list, null);
    }
}
