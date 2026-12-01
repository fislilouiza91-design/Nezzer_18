package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchLocalOfficialSessionTaskHandler implements TaskHandler<Object, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "FetchLocalOfficialSessionTaskHandler";
    private final SessionListHelper mSessionListHelper;

    public FetchLocalOfficialSessionTaskHandler(SessionRepository sessionRepository) {
        this.mSessionListHelper = new SessionListHelper(sessionRepository, TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadSessionsFromDb(Task<Object> task, TaskObserver<List<ContentNode>> taskObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808825379")) {
            iSurgeon.surgeon$dispatch("-1808825379", new Object[]{this, task, taskObserver});
        } else {
            taskObserver.onData(this.mSessionListHelper.findChildNodeWithOfficial(task.getTree(), task.getTree().getNode(task.getTarget())), new DataInfo(0));
            taskObserver.onCompleted();
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<Object> task, final TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181972921")) {
            iSurgeon.surgeon$dispatch("-181972921", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.msgboxtree.task.action.FetchLocalOfficialSessionTaskHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "412733837")) {
                        iSurgeon2.surgeon$dispatch("412733837", new Object[]{this});
                    } else {
                        FetchLocalOfficialSessionTaskHandler.this.loadSessionsFromDb(task, taskObserver);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1073545547")) {
                        iSurgeon2.surgeon$dispatch("1073545547", new Object[]{this, list, dataInfo});
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-49766880")) {
                        iSurgeon2.surgeon$dispatch("-49766880", new Object[]{this, str, str2, obj});
                    } else {
                        FetchLocalOfficialSessionTaskHandler.this.loadSessionsFromDb(task, taskObserver);
                    }
                }
            });
        }
    }
}
