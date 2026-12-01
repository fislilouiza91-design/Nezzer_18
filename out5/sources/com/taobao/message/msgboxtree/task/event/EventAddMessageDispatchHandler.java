package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventAddMessageDispatchHandler extends SplitDispatchHandler<EventNodeData<Message>, List<ContentNode>, Message> implements TaskCheckable<EventNodeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220092576")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1220092576", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 2;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public List<Message> getContentList(Task<EventNodeData<Message>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2130913042") ? (List) iSurgeon.surgeon$dispatch("-2130913042", new Object[]{this, task}) : task.getData().getContentList();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getContentType(Task<EventNodeData<Message>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1447686712") ? ((Integer) iSurgeon.surgeon$dispatch("-1447686712", new Object[]{this, task})).intValue() : task.getData().getType();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getNodeDataType(Task<EventNodeData<Message>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528399453")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1528399453", new Object[]{this, task})).intValue();
        }
        return 1;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public Code getNodeDataCode(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1734650035") ? (Code) iSurgeon.surgeon$dispatch("-1734650035", new Object[]{this, message}) : message.getSessionCode();
    }
}
