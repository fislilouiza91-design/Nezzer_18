package com.taobao.message.platform.task.mapping;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.PropertyKey;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ComputerRemindListHandler implements TaskHandler<Object, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private PropertyKey mKey;

    public ComputerRemindListHandler(PropertyKey propertyKey) {
        this.mKey = propertyKey;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, final TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472393605")) {
            iSurgeon.surgeon$dispatch("472393605", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.task.mapping.ComputerRemindListHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "556242635")) {
                        iSurgeon2.surgeon$dispatch("556242635", new Object[]{this});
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
                    if (InstrumentAPI.support(iSurgeon2, "-773040162")) {
                        iSurgeon2.surgeon$dispatch("-773040162", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1471123447")) {
                        iSurgeon2.surgeon$dispatch("-1471123447", new Object[]{this, list, dataInfo});
                        return;
                    }
                    if (list == null) {
                        return;
                    }
                    for (ContentNode contentNode : list) {
                        if (ContentNodeValueUtil.containsPriority(contentNode, ComputerRemindListHandler.this.mKey)) {
                            int integer = ContentNodeValueUtil.getInteger(contentNode, ComputerRemindListHandler.this.mKey);
                            Map<String, String> propertyMap = contentNode.getPropertyMap();
                            if (propertyMap != null) {
                                propertyMap.put("nonReadNumber", String.valueOf(integer));
                            }
                        }
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(list, dataInfo);
                    }
                }
            });
        }
    }
}
