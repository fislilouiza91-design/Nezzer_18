package com.taobao.message.platform;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.ChainConfigSupport;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.task.action.NodeTaskSessionListHandlerSet;
import com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.platform.task.action.CheckNodeInitHandler;
import com.taobao.message.platform.task.mapping.ComputerRemindListHandler;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SellerDefaultConfigHelper extends DefaultConfigHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SellerDefaultConfigHelper(MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository, NodeRepository nodeRepository, OfficialMessageRepository officialMessageRepository, OfficialTabRepository officialTabRepository, TreeExternalProvider treeExternalProvider, String str) {
        super(messageRepository, sessionRepository, folderRepository, nodeRepository, officialMessageRepository, officialTabRepository, treeExternalProvider, str);
    }

    @Override // com.taobao.message.platform.DefaultConfigHelper
    public void configComputeChain(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333613139")) {
            iSurgeon.surgeon$dispatch("-1333613139", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_COMPUTE_REMIND, null, new ArrayList());
        }
    }

    @Override // com.taobao.message.platform.DefaultConfigHelper
    public void configInitTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441277672")) {
            iSurgeon.surgeon$dispatch("-441277672", new Object[]{this, chainConfigSupport});
            return;
        }
        chainConfigSupport.setHandlerList(1, null, Collections.singletonList(new NodeTaskSessionListHandlerSet.InitSessionListTaskHandler(this.mIdentifier, this.mNodeRepository, 2)));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new CheckNodeInitHandler(this.mIdentifier, this.mSessionRepository));
        arrayList.add(new NodeTaskSessionListHandlerSet.InitSessionPageTaskHandler(this.mIdentifier, this.mNodeRepository));
        chainConfigSupport.setHandlerList(12, null, arrayList);
    }

    @Override // com.taobao.message.platform.DefaultConfigHelper
    public SessionTaskHandlerSet.LoadSessionMsgListTaskHandler createLoadSessionMsgListTaskHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-826507100") ? (SessionTaskHandlerSet.LoadSessionMsgListTaskHandler) iSurgeon.surgeon$dispatch("-826507100", new Object[]{this}) : new SessionTaskHandlerSet.LoadSessionMsgListTaskHandler(this.mMessageRepository, this.mSessionRepository);
    }

    @Override // com.taobao.message.platform.DefaultConfigHelper
    public TaskHandler createRemindListMappingHandle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1020706655") ? (TaskHandler) iSurgeon.surgeon$dispatch("-1020706655", new Object[]{this}) : new ComputerRemindListHandler(new PropertyKey(1, "nonReadNumber"));
    }

    public SellerDefaultConfigHelper(MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository, NodeRepository nodeRepository, OfficialMessageRepository officialMessageRepository, OfficialTabRepository officialTabRepository, String str) {
        this(messageRepository, sessionRepository, folderRepository, nodeRepository, officialMessageRepository, officialTabRepository, null, str);
    }
}
