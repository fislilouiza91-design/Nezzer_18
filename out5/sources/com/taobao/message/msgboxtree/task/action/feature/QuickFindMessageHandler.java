package com.taobao.message.msgboxtree.task.action.feature;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.helper.NodeHelper;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.manager.MixInboxManager;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QuickFindMessageHandler implements TaskHandler<ListData, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String NODE_TAG_INBOX_DATA_FINISH = "inbox_data_finish";
    private MixInboxHelper mMixInboxHelper;
    private NodeHelper mNodeHelper = new NodeHelper();

    public QuickFindMessageHandler(MessageRepository messageRepository, MixInboxManager mixInboxManager) {
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<ListData> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607110505")) {
            iSurgeon.surgeon$dispatch("-607110505", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(taskObserver);
        }
    }
}
