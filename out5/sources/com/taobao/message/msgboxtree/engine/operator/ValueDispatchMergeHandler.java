package com.taobao.message.msgboxtree.engine.operator;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ValueDispatchMergeHandler<TD, CD, V> implements TaskHandler<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler$1, reason: invalid class name */
    public class AnonymousClass1 extends SafeTaskObserver<V> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ ExecuteContext val$executeContext;
        final /* synthetic */ TaskObserver val$observer;
        final /* synthetic */ Task val$task;
        private V value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TaskObserver taskObserver, Task task, TaskObserver taskObserver2, ExecuteContext executeContext, CallContext callContext) {
            super(taskObserver);
            this.val$task = task;
            this.val$observer = taskObserver2;
            this.val$executeContext = executeContext;
            this.val$callContext = callContext;
            this.value = null;
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-201073510")) {
                iSurgeon.surgeon$dispatch("-201073510", new Object[]{this});
            } else {
                new BaseDispatcher<TD, CD>() { // from class: com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler.1.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    public BaseDispatcher.Merger<CD> getMerger(Task task) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "-1386678666") ? (BaseDispatcher.Merger) iSurgeon2.surgeon$dispatch("-1386678666", new Object[]{this, task}) : new BaseDispatcher.SingleMerger<CD>() { // from class: com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler.1.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.SingleMerger
                            public Pair<CD, DataInfo> merge(Object obj, DataInfo dataInfo, CD cd, DataInfo dataInfo2) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1926449313")) {
                                    return (Pair) iSurgeon3.surgeon$dispatch("-1926449313", new Object[]{this, obj, dataInfo, cd, dataInfo2});
                                }
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                return ValueDispatchMergeHandler.this.merge(anonymousClass1.value, obj, dataInfo, cd, dataInfo2);
                            }
                        };
                    }

                    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
                    public Task getTask(Task<TD> task, Node node) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "774353603") ? (Task) iSurgeon2.surgeon$dispatch("774353603", new Object[]{this, task, node}) : ValueDispatchMergeHandler.this.dispatch(task, node);
                    }
                }.execute(this.val$task, new SafeTaskObserver<CD>(this.val$observer) { // from class: com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler.1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1048882983")) {
                            iSurgeon2.surgeon$dispatch("1048882983", new Object[]{this});
                        } else {
                            super.onCompleted();
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(CD cd, DataInfo dataInfo) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "605543706")) {
                            iSurgeon2.surgeon$dispatch("605543706", new Object[]{this, cd, dataInfo});
                            return;
                        }
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        Pair pairMergeFinishAction = ValueDispatchMergeHandler.this.mergeFinishAction(anonymousClass1.val$task, anonymousClass1.value, cd, dataInfo);
                        super.onData(pairMergeFinishAction.first, (DataInfo) pairMergeFinishAction.second);
                    }

                    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-825089734")) {
                            iSurgeon2.surgeon$dispatch("-825089734", new Object[]{this, str, str2, obj});
                        } else {
                            super.onError(str, str2, obj);
                        }
                    }
                }, this.val$executeContext, this.val$callContext);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(V v, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-192229491")) {
                iSurgeon.surgeon$dispatch("-192229491", new Object[]{this, v, dataInfo});
            } else {
                this.value = v;
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-766874643")) {
                iSurgeon.surgeon$dispatch("-766874643", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }
    }

    public abstract Task dispatch(Task<TD> task, Node node);

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<TD> task, TaskObserver<CD> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131103828")) {
            iSurgeon.surgeon$dispatch("1131103828", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new AnonymousClass1(taskObserver, task, taskObserver, executeContext, callContext));
        }
    }

    public abstract Pair<CD, DataInfo> merge(V v, @Nullable Object obj, DataInfo dataInfo, CD cd, DataInfo dataInfo2);

    public Pair<CD, DataInfo> mergeFinishAction(Task<TD> task, V v, CD cd, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "480400703") ? (Pair) iSurgeon.surgeon$dispatch("480400703", new Object[]{this, task, v, cd, dataInfo}) : new Pair<>(cd, dataInfo);
    }
}
