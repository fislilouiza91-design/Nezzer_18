package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CheckOfficialSessionInitTaskHandler implements TaskHandler<Object, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;
    private final SessionRepository mSessionRepository;

    public CheckOfficialSessionInitTaskHandler(SessionRepository sessionRepository, String str) {
        this.mIdentifier = str;
        this.mSessionRepository = sessionRepository;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, final TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633477368")) {
            iSurgeon.surgeon$dispatch("633477368", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        final String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        Node node = task.getTree().getNode(task.getTarget());
        if (!FetchOfficialSessionsUtils.getPreUseNewIMBAFlags(this.mIdentifier, strValueOf)) {
            SessionModel sessionModel = new SessionModel();
            if (node != null) {
                sessionModel.setMergeTag(node.getMergeTag());
            }
            sessionModel.setType(1000);
            this.mSessionRepository.deleteTargetSessions(sessionModel);
            FetchOfficialSessionsUtils.putPreUseNewIMBAFlags(this.mIdentifier, strValueOf, true);
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(Event.obtain(EventType.SessionBatchUpdate.name(), (String) null, (Object) null));
        } else if (FetchOfficialSessionsUtils.getInitTime(this.mIdentifier, strValueOf) > 0) {
            taskObserver.onCompleted();
            return;
        }
        executeContext.next(new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.CheckOfficialSessionInitTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-55643330")) {
                    iSurgeon2.surgeon$dispatch("-55643330", new Object[]{this});
                } else {
                    FetchOfficialSessionsUtils.saveInitTime(CheckOfficialSessionInitTaskHandler.this.mIdentifier, strValueOf, System.currentTimeMillis());
                    taskObserver.onCompleted();
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-743448015")) {
                    iSurgeon2.surgeon$dispatch("-743448015", new Object[]{this, obj, dataInfo});
                } else {
                    taskObserver.onData(obj, dataInfo);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-203222639")) {
                    iSurgeon2.surgeon$dispatch("-203222639", new Object[]{this, str, str2, obj});
                } else {
                    taskObserver.onError(str, str2, obj);
                }
            }
        });
    }
}
