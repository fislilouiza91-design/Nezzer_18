package com.lazada.msg.ui.fragment;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements GetResultListener<ConversationDO, Void> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageListFragment a;

    public n(MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // com.taobao.message.common.inter.service.listener.GetResultListener
    public final void onError(String str, String str2, Void r7) {
        Void r8 = r7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232349385")) {
            iSurgeon.surgeon$dispatch("1232349385", new Object[]{this, str, str2, r8});
        }
    }

    @Override // com.taobao.message.common.inter.service.listener.GetResultListener
    public final void onSuccess(ConversationDO conversationDO, Void r6) {
        ConversationDO conversationDO2 = conversationDO;
        Void r7 = r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075543083")) {
            iSurgeon.surgeon$dispatch("1075543083", new Object[]{this, conversationDO2, r7});
            return;
        }
        MessageListFragment messageListFragment = this.a;
        if (!messageListFragment.isAdded() || messageListFragment.isDetached()) {
            return;
        }
        EventListener eventListener = messageListFragment.l;
        if (eventListener != null) {
            eventListener.onEvent(new Event("on_get_conversation", conversationDO2));
        }
        String string = ValueUtil.getString(conversationDO2.localData, "localDraft");
        if (!TextUtils.isEmpty(messageListFragment.K)) {
            string = messageListFragment.K;
            messageListFragment.K = null;
        }
        if (!TextUtils.isEmpty(string)) {
            messageListFragment.r.post(new l(this, string));
        }
        MessageFlowWidget messageFlowWidget = messageListFragment.c;
        if (messageFlowWidget != null) {
            messageFlowWidget.setConversation(conversationDO2);
        }
        messageListFragment.r.post(new m(this, conversationDO2));
    }
}
