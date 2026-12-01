package com.taobao.message.msgboxtree.repository;

import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OfficialMessageRepository {
    void delete(List<Message> list);

    void deleteAll();

    List<Message> getMessageList(String str, long j12, int i12);

    List<Message> getOldMessageList(String str, long j12, int i12);

    boolean save(List<Message> list);

    List<Message> update(List<Message> list, boolean z12);
}
