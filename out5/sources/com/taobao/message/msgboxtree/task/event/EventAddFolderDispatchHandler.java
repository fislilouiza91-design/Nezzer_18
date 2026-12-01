package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventAddFolderDispatchHandler extends SplitDispatchHandler<EventNodeData<Folder>, List<ContentNode>, Folder> implements TaskCheckable<EventNodeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038098057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1038098057", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 0;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public List<Folder> getContentList(Task<EventNodeData<Folder>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2045099323") ? (List) iSurgeon.surgeon$dispatch("-2045099323", new Object[]{this, task}) : task.getData().getContentList();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getContentType(Task<EventNodeData<Folder>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "246616273") ? ((Integer) iSurgeon.surgeon$dispatch("246616273", new Object[]{this, task})).intValue() : task.getData().getType();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public int getNodeDataType(Task<EventNodeData<Folder>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-544614470") ? ((Integer) iSurgeon.surgeon$dispatch("-544614470", new Object[]{this, task})).intValue() : task.getData().getType();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler
    public Code getNodeDataCode(Folder folder) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2091895163") ? (Code) iSurgeon.surgeon$dispatch("2091895163", new Object[]{this, folder}) : new Code(folder.getFolderId());
    }
}
