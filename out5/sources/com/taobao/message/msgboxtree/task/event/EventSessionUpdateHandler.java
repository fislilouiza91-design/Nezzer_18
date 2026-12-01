package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventSessionUpdateHandler implements TaskHandler<EventNodeData<Object>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<EventNodeData<Object>> task, final TaskObserver<List<ContentNode>> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578195595")) {
            iSurgeon.surgeon$dispatch("-578195595", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new SafeTaskObserver<List<ContentNode>>(taskObserver) { // from class: com.taobao.message.msgboxtree.task.event.EventSessionUpdateHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1672367803")) {
                        iSurgeon2.surgeon$dispatch("1672367803", new Object[]{this});
                    } else {
                        executeContext.invoke(Task.obtain(NodeTaskType.EVENT_UPDATE_NODE_DATA_ITEM, task.getTree(), task.getTarget(), task.getData()), new SafeTaskObserver(taskObserver) { // from class: com.taobao.message.msgboxtree.task.event.EventSessionUpdateHandler.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onCompleted() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1834687752")) {
                                    iSurgeon3.surgeon$dispatch("1834687752", new Object[]{this});
                                } else {
                                    super.onCompleted();
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onData(Object obj, DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1874809339")) {
                                    iSurgeon3.surgeon$dispatch("1874809339", new Object[]{this, obj, dataInfo});
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-182946597")) {
                                    iSurgeon3.surgeon$dispatch("-182946597", new Object[]{this, str, str2, obj});
                                } else {
                                    super.onError(str, str2, obj);
                                }
                            }
                        }, callContext);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-341625906")) {
                        iSurgeon2.surgeon$dispatch("-341625906", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }
            });
        }
    }
}
