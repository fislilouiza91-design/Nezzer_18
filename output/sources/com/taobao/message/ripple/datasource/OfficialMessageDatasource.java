package com.taobao.message.ripple.datasource;

import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OfficialMessageDatasource {
    void delete(List<Message> list);

    void deleteAll();

    List<Message> getMessageList(String str, long j12, int i12, boolean z12, CallContext callContext);

    List<Message> getMessageList(List<String> list, CallContext callContext);

    boolean save(List<Message> list, CallContext callContext);

    List<Message> update(List<Message> list, boolean z12, CallContext callContext);

    List<Message> updateMessages(List<ChangedRecoder> list, CallContext callContext);
}
