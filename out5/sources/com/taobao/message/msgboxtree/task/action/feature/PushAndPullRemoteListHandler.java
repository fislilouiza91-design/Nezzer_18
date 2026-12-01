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
public class PushAndPullRemoteListHandler extends BaseRemoteListHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PushAndPullRemoteListHandler(NodeRepository nodeRepository, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        super(nodeRepository, messageRepository, sessionRepository, folderRepository);
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int applySyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275487268")) {
            return ((Integer) iSurgeon.surgeon$dispatch("275487268", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public long getRemoteCursor(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163109351")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1163109351", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).longValue();
        }
        return (listResult.getCursorMap() == null || !listResult.getCursorMap().containsKey(1)) ? super.getRemoteCursor(tree, code, j, fetchType, i, listResult, z) : ((Long) listResult.getCursorMap().get(1)).longValue();
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int getRemoteNodeSaveMode(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669919220")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-669919220", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).intValue();
        }
        return 0;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public boolean isNeedRemoteData(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333444027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1333444027", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).booleanValue();
        }
        if (z || tree.getNode(code) == null) {
            return true;
        }
        return listResult.getCursorMap() != null && listResult.getCursorMap().containsKey(1);
    }
}
