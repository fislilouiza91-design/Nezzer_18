package com.taobao.message.platform.task.action;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateFolderHandler implements TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    BaseDispatcher mDispatcher = new BaseDispatcher<EventNodeData, ContentNode>() { // from class: com.taobao.message.platform.task.action.UpdateFolderHandler.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        public BaseDispatcher.Merger<ContentNode> getMerger(Task task) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "751341460") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("751341460", new Object[]{this, task}) : new BaseDispatcher.NonMerger<ContentNode>() { // from class: com.taobao.message.platform.task.action.UpdateFolderHandler.1.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.NonMerger, com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
                public void onChildData(Node node, @Nullable Task task2, Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1346039573")) {
                        iSurgeon2.surgeon$dispatch("-1346039573", new Object[]{this, node, task2, obj, dataInfo});
                    }
                }
            };
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        @Nullable
        public List<Node> getNodeList(Task<EventNodeData> task) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744758828")) {
                return (List) iSurgeon.surgeon$dispatch("744758828", new Object[]{this, task});
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            Code nodeCode = task.getTree().getNode(task.getTarget()).getNodeCode();
            List<Node> listListRootPathNode = task.getTree().listRootPathNode(nodeCode);
            if (listListRootPathNode != null) {
                for (Node node : listListRootPathNode) {
                    if (!hashSet.contains(node.getNodeCode()) && !nodeCode.equals(node.getNodeCode())) {
                        arrayList.add(node);
                        hashSet.add(node.getNodeCode());
                    }
                }
            }
            return arrayList;
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        public Task getTask(Task<EventNodeData> task, Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2137630107")) {
                return (Task) iSurgeon.surgeon$dispatch("-2137630107", new Object[]{this, task, node});
            }
            EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(0);
            return Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, task.getTree(), node.getNodeCode(), eventNodeData);
        }
    };

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task task, final TaskObserver taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311689988")) {
            iSurgeon.surgeon$dispatch("1311689988", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<ContentNode>() { // from class: com.taobao.message.platform.task.action.UpdateFolderHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private ContentNode node;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-920424117")) {
                        iSurgeon2.surgeon$dispatch("-920424117", new Object[]{this});
                    } else if (this.node != null) {
                        UpdateFolderHandler.this.mDispatcher.execute(task, taskObserver, executeContext, callContext);
                    } else {
                        taskObserver.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "571249246")) {
                        iSurgeon2.surgeon$dispatch("571249246", new Object[]{this, str, str2, obj});
                    } else {
                        taskObserver.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ContentNode contentNode, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-220126367")) {
                        iSurgeon2.surgeon$dispatch("-220126367", new Object[]{this, contentNode, dataInfo});
                    } else {
                        this.node = contentNode;
                        taskObserver.onData(contentNode, dataInfo);
                    }
                }
            });
        }
    }
}
