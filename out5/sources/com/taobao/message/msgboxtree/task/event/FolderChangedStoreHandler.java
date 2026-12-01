package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderChangedStoreHandler extends BaseChangedListStoreHandler<EventNodeData<Message>, NodeChangedData, ChangedRecoder> implements TaskHandler<EventNodeData<Message>, NodeChangedData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private FolderRepository mFolderRepository;

    public FolderChangedStoreHandler(FolderRepository folderRepository) {
        this.mFolderRepository = folderRepository;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler
    public void store(List<ChangedRecoder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706057012")) {
            iSurgeon.surgeon$dispatch("1706057012", new Object[]{this, list});
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.mFolderRepository.update(list);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler
    public List<ChangedRecoder> transform(NodeChangedData nodeChangedData, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552304137")) {
            return (List) iSurgeon.surgeon$dispatch("552304137", new Object[]{this, nodeChangedData, dataInfo});
        }
        if (nodeChangedData == null || nodeChangedData.getContentNode() == null || !nodeChangedData.getContentNode().isFolderNode()) {
            return null;
        }
        return Collections.singletonList(nodeChangedData.getChangedRecoder());
    }
}
