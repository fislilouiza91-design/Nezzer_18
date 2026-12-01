package com.taobao.message.ripple.sync.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.sync.common.TaskContext;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NewArriveMsgTask extends BaseMessageSyncTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private Message convertMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596536111")) {
            return (Message) iSurgeon.surgeon$dispatch("-596536111", new Object[]{this});
        }
        Object obj = this.data.bodyEntity;
        if (obj instanceof Message) {
            return (Message) obj;
        }
        return null;
    }

    @Override // com.taobao.message.sync.executor.inter.BaseTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591176470")) {
            iSurgeon.surgeon$dispatch("-591176470", new Object[]{this, taskContext});
            return;
        }
        Message messageConvertMessage = convertMessage();
        if (messageConvertMessage == null) {
            taskContext.onError();
            return;
        }
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        CallContext callContextObtain = CallContext.obtain(identifier);
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageConvertMessage);
        if (!((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, identifier)).addMessages(arrayList, true, 2, callContextObtain)) {
            taskContext.onError();
            return;
        }
        MessageDatasource messageDatasource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, identifier);
        if (messageDatasource != null) {
            Event event = new Event();
            event.type = EventType.MessageChangedTypeNew.name();
            event.name = "newMessageFromSync";
            event.content = messageConvertMessage;
            messageDatasource.postEvent(event);
        }
        taskContext.onComplete();
    }
}
