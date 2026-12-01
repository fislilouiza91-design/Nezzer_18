package com.taobao.message.platform.task.compute;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.task.compute.data.ComputeData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ComputeChildTreeHandler implements TaskHandler<Void, ComputeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class TaskProcessObserver extends CountDownProcessObserver<ComputeData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public TaskProcessObserver(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            super(task, taskObserver, executeContext, callContext);
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "771442622")) {
                iSurgeon.surgeon$dispatch("771442622", new Object[]{this});
            } else {
                super.onCompleted();
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "629229073")) {
                iSurgeon.surgeon$dispatch("629229073", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final ComputeData computeData, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-954413641")) {
                iSurgeon.surgeon$dispatch("-954413641", new Object[]{this, computeData, dataInfo});
            } else {
                if (computeData == null) {
                    return;
                }
                increment();
                new BaseDispatcher<Void, ComputeData>() { // from class: com.taobao.message.platform.task.compute.ComputeChildTreeHandler.TaskProcessObserver.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    public BaseDispatcher.Merger<ComputeData> getMerger(Task task) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "-910684462") ? (BaseDispatcher.Merger) iSurgeon2.surgeon$dispatch("-910684462", new Object[]{this, task}) : new BaseDispatcher.SingleMerger<ComputeData>() { // from class: com.taobao.message.platform.task.compute.ComputeChildTreeHandler.TaskProcessObserver.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.SingleMerger
                            public Pair<ComputeData, DataInfo> merge(Object obj, DataInfo dataInfo2, ComputeData computeData2, DataInfo dataInfo3) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "645835089")) {
                                    return (Pair) iSurgeon3.surgeon$dispatch("645835089", new Object[]{this, obj, dataInfo2, computeData2, dataInfo3});
                                }
                                if (obj instanceof ComputeData) {
                                    computeData.getDataMap().putAll(((ComputeData) obj).getDataMap());
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                return new Pair<>(computeData, dataInfo);
                            }
                        };
                    }

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    @Nullable
                    public List<Node> getNodeList(Task<Void> task) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "67036078")) {
                            return (List) iSurgeon2.surgeon$dispatch("67036078", new Object[]{this, task});
                        }
                        List<Node> listListChildNode = task.getTree().listChildNode(task.getTarget());
                        ArrayList arrayList = new ArrayList();
                        if (listListChildNode != null) {
                            for (Node node : listListChildNode) {
                                if (!computeData.getDataMap().containsKey(node.getNodeCode())) {
                                    arrayList.add(node);
                                }
                            }
                        }
                        return arrayList;
                    }

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    public Task getTask(Task<Void> task, Node node) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "1522798567") ? (Task) iSurgeon2.surgeon$dispatch("1522798567", new Object[]{this, task, node}) : Task.obtain(task.getType(), task.getTree(), node.getNodeCode(), task.getData());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    public void onEmptyTask() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-536776763")) {
                            iSurgeon2.surgeon$dispatch("-536776763", new Object[]{this});
                        } else if (TaskProcessObserver.this.getObserver() != null) {
                            TaskProcessObserver.this.getObserver().onData(computeData, dataInfo);
                        }
                    }
                }.execute(getTask(), new TaskObserver<ComputeData>() { // from class: com.taobao.message.platform.task.compute.ComputeChildTreeHandler.TaskProcessObserver.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-665984693")) {
                            iSurgeon2.surgeon$dispatch("-665984693", new Object[]{this});
                        } else {
                            TaskProcessObserver.this.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "800784990")) {
                            iSurgeon2.surgeon$dispatch("800784990", new Object[]{this, str, str2, obj});
                        } else {
                            TaskProcessObserver.this.onError(str, str2, obj);
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(ComputeData computeData2, DataInfo dataInfo2) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1681278006")) {
                            iSurgeon2.surgeon$dispatch("-1681278006", new Object[]{this, computeData2, dataInfo2});
                        } else {
                            TaskProcessObserver.this.onData(computeData2, dataInfo2);
                        }
                    }
                }, getExecuteContext(), getCallContext());
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Void> task, TaskObserver<ComputeData> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009769385")) {
            iSurgeon.surgeon$dispatch("2009769385", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskProcessObserver(task, taskObserver, executeContext, callContext));
        }
    }
}
