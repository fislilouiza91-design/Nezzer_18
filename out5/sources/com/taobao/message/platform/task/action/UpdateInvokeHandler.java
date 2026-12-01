package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.helper.ProcessObserver;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateInvokeHandler implements TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class UpdateInvokeObserver extends ProcessObserver<ContentNode> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private List<Folder> folderList;
        private List<Session> sessionList;

        public UpdateInvokeObserver(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            super(task, taskObserver, executeContext, callContext);
            this.sessionList = new ArrayList();
            this.folderList = new ArrayList();
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-67494468")) {
                iSurgeon.surgeon$dispatch("-67494468", new Object[]{this});
                return;
            }
            if (!this.sessionList.isEmpty()) {
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setContentList(this.sessionList);
                eventNodeData.setType(1);
                getExecuteContext().invoke(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, getTask().getTree(), getTask().getTarget(), eventNodeData), new SafeTaskObserver(getObserver()) { // from class: com.taobao.message.platform.task.action.UpdateInvokeHandler.UpdateInvokeObserver.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "569323465")) {
                            iSurgeon2.surgeon$dispatch("569323465", new Object[]{this});
                        } else {
                            super.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1769305156")) {
                            iSurgeon2.surgeon$dispatch("-1769305156", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1868204708")) {
                            iSurgeon2.surgeon$dispatch("-1868204708", new Object[]{this, str, str2, obj});
                        } else {
                            super.onError(str, str2, obj);
                        }
                    }
                }, getCallContext());
                return;
            }
            if (this.folderList.isEmpty()) {
                super.onCompleted();
                return;
            }
            EventNodeData eventNodeData2 = new EventNodeData();
            eventNodeData2.setContentList(this.folderList);
            eventNodeData2.setType(0);
            getExecuteContext().invoke(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, getTask().getTree(), getTask().getTree().getRootNode().getNodeCode(), eventNodeData2), new SafeTaskObserver(getObserver()) { // from class: com.taobao.message.platform.task.action.UpdateInvokeHandler.UpdateInvokeObserver.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1922633162")) {
                        iSurgeon2.surgeon$dispatch("1922633162", new Object[]{this});
                    } else {
                        super.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2140295357")) {
                        iSurgeon2.surgeon$dispatch("2140295357", new Object[]{this, obj, dataInfo});
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1818685725")) {
                        iSurgeon2.surgeon$dispatch("1818685725", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }
            }, getCallContext());
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-70754161")) {
                iSurgeon.surgeon$dispatch("-70754161", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(ContentNode contentNode, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "942533394")) {
                iSurgeon.surgeon$dispatch("942533394", new Object[]{this, contentNode, dataInfo});
                return;
            }
            super.onData(contentNode, dataInfo);
            if (contentNode != null && contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                this.sessionList.add((Session) contentNode.getEntityData());
            }
            if (contentNode != null && contentNode.isFolderNode() && (contentNode.getEntityData() instanceof Folder)) {
                this.folderList.add((Folder) contentNode.getEntityData());
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079099846")) {
            iSurgeon.surgeon$dispatch("-1079099846", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new UpdateInvokeObserver(task, taskObserver, executeContext, callContext));
        }
    }
}
