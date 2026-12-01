package com.taobao.message.ripple.sync.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.procotol.ProtocolInfo;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.protocol.body.UpdateReceiveMessageReadStatusBody;
import com.taobao.message.sync.common.TaskContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateReceiveMessageReadStatusTask extends BaseMessageSyncTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.sync.executor.inter.BaseTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116508075")) {
            iSurgeon.surgeon$dispatch("-2116508075", new Object[]{this, taskContext});
            return;
        }
        ProtocolInfo protocolInfo = this.data;
        if (protocolInfo == null || !(protocolInfo.bodyEntity instanceof UpdateReceiveMessageReadStatusBody)) {
            taskContext.onError();
            return;
        }
        SessionDatasource sessionDatasource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Code(((UpdateReceiveMessageReadStatusBody) this.data.bodyEntity).sid));
        List<Session> sessionsWithCodeList = sessionDatasource.getSessionsWithCodeList(arrayList, null);
        if (sessionsWithCodeList == null || sessionsWithCodeList.isEmpty()) {
            taskContext.onError();
            return;
        }
        Map<String, String> ext = sessionsWithCodeList.get(0).getExt();
        if (ext == null) {
            ext = new HashMap<>();
        }
        ext.put(getOffsetKey(), String.valueOf(((UpdateReceiveMessageReadStatusBody) this.data.bodyEntity).offset));
        DBDataResult<List<Session>> dBDataResultAddSessions = sessionDatasource.addSessions(sessionsWithCodeList, true, null);
        if (dBDataResultAddSessions == null || !dBDataResultAddSessions.success) {
            taskContext.onError();
        } else {
            taskContext.onComplete();
        }
    }

    public String getOffsetKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-971609914") ? (String) iSurgeon.surgeon$dispatch("-971609914", new Object[]{this}) : "receiveOffset";
    }
}
