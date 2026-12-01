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
public class PushRemoteListHandler extends BaseRemoteListHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PushRemoteListHandler(NodeRepository nodeRepository, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        super(nodeRepository, messageRepository, sessionRepository, folderRepository);
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int applySyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480153798")) {
            return ((Integer) iSurgeon.surgeon$dispatch("480153798", new Object[]{this})).intValue();
        }
        return 2;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public int getRemoteNodeSaveMode(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86227886")) {
            return ((Integer) iSurgeon.surgeon$dispatch("86227886", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).intValue();
        }
        return 3;
    }

    @Override // com.taobao.message.msgboxtree.task.action.feature.BaseRemoteListHandler
    public boolean isNeedRemoteData(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502452953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1502452953", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).booleanValue();
        }
        return false;
    }
}
