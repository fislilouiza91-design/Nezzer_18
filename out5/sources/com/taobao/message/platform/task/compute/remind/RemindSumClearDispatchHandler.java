package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.platform.task.compute.ComputeConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindSumClearDispatchHandler implements TaskHandler<Object, Object>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mComputeProperty;
    private BaseDispatcher<Object, Object> mDispatcher = new BaseDispatcher<Object, Object>() { // from class: com.taobao.message.platform.task.compute.remind.RemindSumClearDispatchHandler.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        public Task getTask(Task<Object> task, Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "635551009")) {
                return (Task) iSurgeon.surgeon$dispatch("635551009", new Object[]{this, task, node});
            }
            Computed computed = node.getComputedMap().get(RemindSumClearDispatchHandler.this.mComputeProperty);
            if (computed != null ? "data".equals(computed.getStrategy()) : true) {
                return Task.obtain(task.getType(), task.getTree(), node.getNodeCode(), task.getData());
            }
            return null;
        }
    };

    public RemindSumClearDispatchHandler(String str) {
        this.mComputeProperty = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891032705")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("891032705", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        return (computed != null && ComputeConstant.COMPUTE_STRATEGY_SUM.equals(computed.getStrategy())) && node.getNodeCode().equals(new Code("1"));
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692194496")) {
            iSurgeon.surgeon$dispatch("1692194496", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            this.mDispatcher.execute(task, taskObserver, executeContext, callContext);
        }
    }
}
