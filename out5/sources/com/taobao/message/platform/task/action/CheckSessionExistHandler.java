package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CheckSessionExistHandler implements TaskHandler<EventNodeData<Message>, List<ContentNode>>, TaskCheckable<EventNodeData<Message>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;
    private NodeRepository mNodeRepository;

    public CheckSessionExistHandler(String str, NodeRepository nodeRepository) {
        this.mIdentifier = str;
        this.mNodeRepository = nodeRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeNext(Task<EventNodeData<Message>> task, final TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468528289")) {
            iSurgeon.surgeon$dispatch("-468528289", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.task.action.CheckSessionExistHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "113459929")) {
                        iSurgeon2.surgeon$dispatch("113459929", new Object[]{this});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1537170324")) {
                        iSurgeon2.surgeon$dispatch("-1537170324", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "511633815")) {
                        iSurgeon2.surgeon$dispatch("511633815", new Object[]{this, list, dataInfo});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(list, dataInfo);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData<Message>> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405554096")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1405554096", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 2;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<EventNodeData<Message>> task, final TaskObserver<List<ContentNode>> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        List<Node> listListLinkNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229397870")) {
            iSurgeon.surgeon$dispatch("-1229397870", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        if (task.getData() == null || task.getData().getContentList() == null) {
            return;
        }
        List<Message> contentList = task.getData().getContentList();
        HashSet hashSet = new HashSet();
        for (Message message : contentList) {
            if (message.getSessionCode() != null && ((listListLinkNode = task.getTree().listLinkNode(1, message.getSessionCode())) == null || listListLinkNode.isEmpty())) {
                hashSet.add(message.getSessionCode());
            }
        }
        if (hashSet.isEmpty()) {
            executeNext(task, taskObserver, executeContext, callContext);
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.mNodeRepository.listLinkPathNode(null, 1, (Code) it.next(), callContext);
        }
        executeContext.invoke(Task.obtain(7, task.getTree(), NodeConstant.IM_NODE_CODE), new TaskObserver<Object>() { // from class: com.taobao.message.platform.task.action.CheckSessionExistHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1239849768")) {
                    iSurgeon2.surgeon$dispatch("-1239849768", new Object[]{this});
                } else {
                    CheckSessionExistHandler.this.executeNext(task, taskObserver, executeContext, callContext);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "825903563")) {
                    iSurgeon2.surgeon$dispatch("825903563", new Object[]{this, obj, dataInfo});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-929093461")) {
                    iSurgeon2.surgeon$dispatch("-929093461", new Object[]{this, str, str2, obj});
                } else {
                    CheckSessionExistHandler.this.executeNext(task, taskObserver, executeContext, callContext);
                }
            }
        }, callContext);
    }
}
