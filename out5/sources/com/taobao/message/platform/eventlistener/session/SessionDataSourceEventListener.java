package com.taobao.message.platform.eventlistener.session;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.platform.eventlistener.BaseDataSourceEventListener;
import com.taobao.message.platform.eventlistener.BaseSyncHandlerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionDataSourceEventListener extends BaseDataSourceEventListener<SessionSyncHandlerTask> implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public SessionDataSourceEventListener(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public /* bridge */ /* synthetic */ BaseSyncHandlerTask createTask(Event event) {
        return createTask((Event<?>) event);
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public boolean filterEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790405946")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1790405946", new Object[]{this, event})).booleanValue();
        }
        return TextUtils.equals(event.type, EventType.SessionChangedTypeUpdate.name()) && TextUtils.equals(event.name, "updateSessionFromSync");
    }

    @Override // com.taobao.message.platform.eventlistener.BaseDataSourceEventListener
    public SessionSyncHandlerTask createTask(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1651889745") ? (SessionSyncHandlerTask) iSurgeon.surgeon$dispatch("1651889745", new Object[]{this, event}) : new SessionSyncHandlerTask(event, this.mIdentifier);
    }
}
