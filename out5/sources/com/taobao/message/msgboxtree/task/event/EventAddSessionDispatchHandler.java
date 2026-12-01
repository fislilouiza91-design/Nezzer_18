package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventAddSessionDispatchHandler extends SplitDispatchHandler<EventNodeData<Session>, List<ContentNode>, Session> implements TaskCheckable<EventNodeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619917905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-619917905", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 1;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public List<Session> getContentList(Task<EventNodeData<Session>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "211027709") ? (List) iSurgeon.surgeon$dispatch("211027709", new Object[]{this, task}) : task.getData().getContentList();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getContentType(Task<EventNodeData<Session>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1671455641") ? ((Integer) iSurgeon.surgeon$dispatch("1671455641", new Object[]{this, task})).intValue() : task.getData().getType();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getNodeDataType(Task<EventNodeData<Session>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "675732978") ? ((Integer) iSurgeon.surgeon$dispatch("675732978", new Object[]{this, task})).intValue() : task.getData().getType();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public Code getNodeDataCode(Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1131498387") ? (Code) iSurgeon.surgeon$dispatch("-1131498387", new Object[]{this, session}) : session.getSessionCode();
    }
}
