package com.taobao.message.opensdk.component.msgflow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import bn1.h;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.IEventHandler;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.platform.dataprovider.IRecallCallback;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MessageFlowRepository extends EventListener, IEventHandler {
    void destory();

    void enter();

    k<MessageDO> getMessageList();

    void queryMessageV2(boolean z, boolean z2, int i, boolean z3, boolean z4, GetFinalResultCacheListener<List<MessageWrapper>, QueryMsgExtraResp> getFinalResultCacheListener, String str);

    void recallMessages(List<Code> list, @Nullable IRecallCallback iRecallCallback);

    void registerCMDCallback(@NonNull h.c cVar);

    void removeMessages(List<Code> list);

    void sendMessage(List<MessageDO> list, int i);

    void setCMDStartTime(long j);

    void udpateMessage(List<MessageDO> list);

    void unregisterCMDCallback(@NonNull h.c cVar);

    void updateLocalData(List<MessageDO> list, boolean z);
}
