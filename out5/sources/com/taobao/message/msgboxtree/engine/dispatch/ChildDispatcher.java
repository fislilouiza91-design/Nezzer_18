package com.taobao.message.msgboxtree.engine.dispatch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.Node;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChildDispatcher<TD, CD> extends BaseDispatcher<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
    public Task getTask(Task<TD> task, Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "640688324") ? (Task) iSurgeon.surgeon$dispatch("640688324", new Object[]{this, task, node}) : Task.obtain(task.getType(), task.getTree(), node.getNodeCode(), task.getData());
    }
}
