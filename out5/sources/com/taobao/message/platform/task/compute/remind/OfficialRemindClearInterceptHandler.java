package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.LoginProvider;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialRemindClearInterceptHandler implements TaskHandler<ContentNode, ContentNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: Access modifiers changed from: private */
    public void syncByClient() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846939892")) {
            iSurgeon.surgeon$dispatch("-846939892", new Object[]{this});
            return;
        }
        LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
        if (loginAdapter == null) {
            return;
        }
        FetchOfficialSessionsUtils.fetchOfficialSessions(loginAdapter.getIdentifier(), null);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<ContentNode> task, final TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180069980")) {
            iSurgeon.surgeon$dispatch("180069980", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<ContentNode>() { // from class: com.taobao.message.platform.task.compute.remind.OfficialRemindClearInterceptHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                int nonReadNumber = 0;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2087027874")) {
                        iSurgeon2.surgeon$dispatch("2087027874", new Object[]{this});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "139133429")) {
                        iSurgeon2.surgeon$dispatch("139133429", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ContentNode contentNode, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1766537864")) {
                        iSurgeon2.surgeon$dispatch("-1766537864", new Object[]{this, contentNode, dataInfo});
                        return;
                    }
                    if (contentNode != null) {
                        this.nonReadNumber = ValueUtil.getInteger(contentNode.getPropertyMap(), "nonReadNumber");
                        MessageLog.d("OfficialRemindClearInterceptHandler", "nonReadNumber = " + this.nonReadNumber);
                        if (this.nonReadNumber > 0) {
                            TaskObserver taskObserver2 = taskObserver;
                            if (taskObserver2 != null) {
                                taskObserver2.onData(contentNode, dataInfo);
                            }
                            OfficialRemindClearInterceptHandler.this.syncByClient();
                        }
                    }
                }
            });
        }
    }
}
