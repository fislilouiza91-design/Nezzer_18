package com.taobao.message.opensdk.component.list;

import com.taobao.message.common.inter.service.model.MessageWrapper;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ConversationListRepository {
    void destroy();

    void enter();

    List<MessageWrapper> getMergeAccountConversation();

    List<MessageWrapper> getRecentConversation();
}
