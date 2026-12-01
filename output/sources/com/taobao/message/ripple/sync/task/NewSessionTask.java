package com.taobao.message.ripple.sync.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.common.TaskContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NewSessionTask extends BaseMessageSyncTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object] */
    @Override // com.taobao.message.sync.executor.inter.BaseTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635243734")) {
            iSurgeon.surgeon$dispatch("1635243734", new Object[]{this, taskContext});
            return;
        }
        Object obj = this.data.bodyEntity;
        Session session = obj instanceof Session ? (Session) obj : null;
        if (session == null) {
            taskContext.onError();
            return;
        }
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        ArrayList arrayList = new ArrayList();
        arrayList.add(session);
        CallContext callContextObtain = CallContext.obtain(identifier);
        DBDataResult<List<Session>> dBDataResultAddSessions = ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier)).addSessions(arrayList, false, callContextObtain);
        if (dBDataResultAddSessions == null || !dBDataResultAddSessions.success) {
            taskContext.onError();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Session) it.next()).getSessionCode());
        }
        List<Session> sessionsWithCodeList = ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier)).getSessionsWithCodeList(arrayList2, callContextObtain);
        if (sessionsWithCodeList == null || sessionsWithCodeList.size() != 1) {
            if (Env.isDebug()) {
                StringBuilder sb2 = new StringBuilder("query session = ");
                sb2.append(sessionsWithCodeList == null ? "null" : sessionsWithCodeList.toString());
                throw new IllegalStateException(sb2.toString());
            }
            return;
        }
        Event event = new Event();
        event.type = EventType.SessionChangedTypeUpdate.name();
        event.name = EventConstants.EVENT_NAME_UPDATE_SESSION_FRON_SYNC;
        event.content = sessionsWithCodeList.get(0);
        ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier)).postEvent(event);
        taskContext.onComplete();
    }
}
