package com.taobao.message.msgboxtree.repository;

import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MessageRepository {
    boolean deleteMessages(List<Code> list);

    MessageQueryResult getMessageList(Code code, long j12, FetchType fetchType, int i12);

    List<Message> getMessageList(List<Code> list);

    List<Message> save(List<Message> list, int i12);

    void sendMessage(List<Message> list, int i12, GetResultListener<List<Message>, Object> getResultListener);
}
