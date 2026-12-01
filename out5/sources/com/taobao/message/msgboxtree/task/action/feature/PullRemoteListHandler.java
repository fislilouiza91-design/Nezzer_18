package com.taobao.message.msgboxtree.task.action.feature;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.Tree;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PullRemoteListHandler extends BaseRemoteListHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PullRemoteListHandler(NodeRepository nodeRepository, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        super(nodeRepository, messageRepository, sessionRepository, folderRepository);
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int applySyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678027195")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1678027195", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int getRemoteNodeSaveMode(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273115869")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-273115869", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).intValue();
        }
        return j == -1 ? 1 : 3;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public boolean isNeedRemoteData(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93974084")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93974084", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).booleanValue();
        }
        return true;
    }
}
