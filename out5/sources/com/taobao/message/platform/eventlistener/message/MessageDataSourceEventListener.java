package com.taobao.message.platform.eventlistener.message;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.platform.eventlistener.BaseDataSourceEventListener;
import com.taobao.message.platform.eventlistener.BaseSyncHandlerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDataSourceEventListener extends BaseDataSourceEventListener<MessageSyncHandlerTask> implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;
    private MessageBoxTree mMessageBoxTree;

    public MessageDataSourceEventListener(String str, MessageBoxTree messageBoxTree) {
        this.mIdentifier = str;
        this.mMessageBoxTree = messageBoxTree;
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public /* bridge */ /* synthetic */ BaseSyncHandlerTask createTask(Event event) {
        return createTask((Event<?>) event);
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public boolean filterEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153466280")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("153466280", new Object[]{this, event})).booleanValue();
        }
        return TextUtils.equals(event.type, EventType.MessageChangedTypeNew.name()) && TextUtils.equals(event.name, "newMessageFromSync");
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694422813")) {
            iSurgeon.surgeon$dispatch("1694422813", new Object[]{this, event});
            return;
        }
        super.onEvent(event);
        if (EventType.MessageChangedTypeNew.name().equals(event.type) && TextUtils.equals(event.name, "newMessageFromAgoo")) {
            new NewMessageArriveFromAgooHandler(this.mIdentifier, this.mMessageBoxTree).handle(event);
        }
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public MessageSyncHandlerTask createTask(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1828969749") ? (MessageSyncHandlerTask) iSurgeon.surgeon$dispatch("1828969749", new Object[]{this, event}) : new MessageSyncHandlerTask(event, this.mIdentifier);
    }
}
