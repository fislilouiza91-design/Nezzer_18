package com.taobao.message.msgboxtree.engine.dispatch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.Node;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class VirtualDispatcher<TD, CD> extends BaseDispatcher<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract Task getRealTask(Task<TD> task, Node node);

    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
    public final Task getTask(Task<TD> task, Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096056883")) {
            return (Task) iSurgeon.surgeon$dispatch("2096056883", new Object[]{this, task, node});
        }
        return node.isVirtual() ? getVirtualTask(task, node) : getRealTask(task, node);
    }

    public abstract Task getVirtualTask(Task<TD> task, Node node);
}
