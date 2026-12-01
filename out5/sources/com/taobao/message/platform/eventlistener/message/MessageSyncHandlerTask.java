package com.taobao.message.platform.eventlistener.message;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.platform.eventlistener.BaseSyncHandlerTask;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.sync.common.TaskContext;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncHandlerTask extends BaseSyncHandlerTask<Message> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Event event;
    private String identifier;

    public MessageSyncHandlerTask(Event<?> event, String str) {
        super(event);
        this.event = event;
        this.identifier = str;
    }

    @Override // com.taobao.message.platform.eventlistener.BaseSyncHandlerTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772254838")) {
            iSurgeon.surgeon$dispatch("772254838", new Object[]{this, taskContext});
            return;
        }
        if (!this.mergedData.isEmpty()) {
            MessageLog.d("BaseSyncHandlerTask", "message sync, param size = " + this.mergedData.size());
            new NewMessageArriveFromSyncHandler(this.identifier, this.event).handle(this.mergedData);
        }
        taskContext.onComplete();
    }

    @Override // com.taobao.message.platform.eventlistener.BaseSyncHandlerTask
    public List<Message> getData(Event<?> event) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808219120")) {
            return (List) iSurgeon.surgeon$dispatch("-808219120", new Object[]{this, event});
        }
        if (TextUtils.equals(event.type, EventType.MessageChangedTypeNew.name()) && TextUtils.equals(event.name, "newMessageFromSync") && (obj = event.content) != null && (obj instanceof List)) {
            return (List) obj;
        }
        return null;
    }
}
