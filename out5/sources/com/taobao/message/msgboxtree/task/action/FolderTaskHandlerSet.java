package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderTaskHandlerSet {

    public static class BaseTaskHandler implements NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private BaseTaskHandler() {
        }

        @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1416097654") ? ((Boolean) iSurgeon.surgeon$dispatch("-1416097654", new Object[]{this, node})).booleanValue() : node.isFolderNode();
        }
    }

    public static class FetchTaskHandler extends BaseTaskHandler implements TaskHandler<Object, ContentNode>, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private FolderRepository mFolderRepository;

        public FetchTaskHandler(FolderRepository folderRepository) {
            super();
            this.mFolderRepository = folderRepository;
        }

        @Override // com.taobao.message.msgboxtree.task.action.FolderTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public /* bridge */ /* synthetic */ boolean check(Node node) {
            return super.check(node);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<Object> task, TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1582406218")) {
                iSurgeon.surgeon$dispatch("1582406218", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            Node node = task.getTree().getNode(task.getTarget());
            if (node == null) {
                if (taskObserver != null) {
                    taskObserver.onError(ErrorCode.NOT_FIND_NODE, "node not find. task: visit, nodeId: " + task.getTarget(), null);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(node.getDataCode());
            List<Folder> folderList = this.mFolderRepository.getFolderList(arrayList);
            if (folderList == null || folderList.size() != 1) {
                if (taskObserver != null) {
                    taskObserver.onCompleted();
                }
            } else {
                ContentNode contentNodeAssembleContent = ContentNodeBuilder.assembleContent(node, folderList.get(0));
                if (taskObserver != null) {
                    taskObserver.onData(contentNodeAssembleContent, new DataInfo());
                    taskObserver.onCompleted();
                }
            }
        }
    }

    private FolderTaskHandlerSet() {
    }
}
