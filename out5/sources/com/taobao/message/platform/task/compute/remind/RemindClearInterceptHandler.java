package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearInterceptHandler implements TaskHandler<ContentNode, ContentNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<ContentNode> task, final TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638632583")) {
            iSurgeon.surgeon$dispatch("638632583", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<ContentNode>() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearInterceptHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                int nonReadNumber = 0;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-967867443")) {
                        iSurgeon2.surgeon$dispatch("-967867443", new Object[]{this});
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
                    if (InstrumentAPI.support(iSurgeon2, "284508256")) {
                        iSurgeon2.surgeon$dispatch("284508256", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ContentNode contentNode, DataInfo dataInfo) {
                    TaskObserver taskObserver2;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1125895069")) {
                        iSurgeon2.surgeon$dispatch("-1125895069", new Object[]{this, contentNode, dataInfo});
                        return;
                    }
                    if (contentNode != null) {
                        this.nonReadNumber = ValueUtil.getInteger(contentNode.getLocalPropertyMap(), "nonReadNumber");
                        MessageLog.d("RemindClearInterceptHandler", "nonReadNumber = " + this.nonReadNumber);
                        if (this.nonReadNumber <= 0 || (taskObserver2 = taskObserver) == null) {
                            return;
                        }
                        taskObserver2.onData(contentNode, dataInfo);
                    }
                }
            });
        }
    }
}
