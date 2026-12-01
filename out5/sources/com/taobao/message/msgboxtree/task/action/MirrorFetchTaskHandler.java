package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.tree.Node;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MirrorFetchTaskHandler implements NodeCheckable, TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710711803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1710711803", new Object[]{this, node})).booleanValue();
        }
        return node.isMirrorNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113316358")) {
            iSurgeon.surgeon$dispatch("113316358", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        Node node = task.getTree().getNode(task.getTarget());
        if (node == null) {
            executeContext.next(taskObserver);
            return;
        }
        Task taskObtain = Task.obtain(2, node.getDataCode());
        if (taskObserver != null) {
            executeContext.invoke(taskObtain, taskObserver, callContext);
        }
    }
}
