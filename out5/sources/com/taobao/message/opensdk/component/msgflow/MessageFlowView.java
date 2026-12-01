package com.taobao.message.opensdk.component.msgflow;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.opensdk.widget.listener.IEventHandler;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MessageFlowView extends IEventHandler {
    boolean canRecyclerViewScrollVertically(int i);

    void clearFocus();

    void completeLoadMore(boolean z, int i, @Nullable QueryMsgExtraResp queryMsgExtraResp);

    void dismissLoadingDialog();

    MessageFlowConverter getMessageConvertor();

    int getUpScrollItemCount();

    void notifyAllRangeChanged();

    void notifyDataSetChanged(boolean z);

    void notifyLoadHistory(int i, boolean z);

    void onEndLoadFirstBatch(boolean z, boolean z2, long j);

    void onStartLoadFirstBatch();

    void registerMsgViewDelegate(String str, MsgViewDelegate msgViewDelegate);

    void scrollToBottom(boolean z);

    void scrollToPositionWithOffset(int i, int i2);

    void setConversation(ConversationDO conversationDO);

    void setData(k<MessageVO> kVar);

    void setEmojiRainView(View view);

    @Deprecated
    void setLoadMoreView(View view);

    void setMessaegListPosition(int i);

    void setShowLoadingView(boolean z);

    void showEmojiRainView(List<MessageDO> list, boolean z);

    void showLoadingDialog();

    void smoothScrollToPosition(int i);
}
