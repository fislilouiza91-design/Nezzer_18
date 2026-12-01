package com.taobao.message.msgboxtree.engine.dispatch;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.result.Result;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseDispatcher<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class AutoListMerger<T> extends ListMerger<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.ListMerger
        public void merge(Object obj, DataInfo dataInfo, @NonNull List<Object> list, @NonNull DataInfo[] dataInfoArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700577563")) {
                iSurgeon.surgeon$dispatch("1700577563", new Object[]{this, obj, dataInfo, list, dataInfoArr});
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    list.add(it.next());
                }
            } else {
                if (obj != null) {
                    list.add(obj);
                }
                dataInfoArr[0] = dataInfo;
            }
        }
    }

    public static abstract class BaseMerger<R> implements Merger<R> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private volatile AtomicInteger distSize;
        private Map<Task, Result> errorDetailMap;
        private TaskObserver<R> resultListener = null;
        private volatile boolean errorFlag = false;

        private void checkState(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "505670955")) {
                iSurgeon.surgeon$dispatch("505670955", new Object[]{this, Integer.valueOf(i)});
            } else {
                if (i > 0 || this.resultListener == null) {
                    return;
                }
                onCompleted();
            }
        }

        public TaskObserver<R> getResultObserver() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2114739221") ? (TaskObserver) iSurgeon.surgeon$dispatch("2114739221", new Object[]{this}) : this.resultListener;
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onChildCompleted(Node node, @Nullable Task task) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1095278868")) {
                iSurgeon.surgeon$dispatch("1095278868", new Object[]{this, node, task});
            } else {
                checkState(this.distSize.decrementAndGet());
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onChildError(Node node, @Nullable Task task, String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1359662567")) {
                iSurgeon.surgeon$dispatch("1359662567", new Object[]{this, node, task, str, str2, obj});
                return;
            }
            checkState(this.distSize.decrementAndGet());
            if (this.errorDetailMap == null) {
                this.errorDetailMap = new ConcurrentHashMap(4);
            }
            this.errorDetailMap.put(task, Result.obtain(str, str2, obj));
            this.errorFlag = true;
        }

        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1984317475")) {
                iSurgeon.surgeon$dispatch("-1984317475", new Object[]{this});
                return;
            }
            if (!this.errorFlag) {
                TaskObserver<R> taskObserver = this.resultListener;
                if (taskObserver != null) {
                    taskObserver.onCompleted();
                    return;
                }
                return;
            }
            TaskObserver<R> taskObserver2 = this.resultListener;
            if (taskObserver2 != null) {
                taskObserver2.onError(ErrorCode.DISPATCH_TASK_EXIST_ERROR, "report error. " + this.errorDetailMap.toString(), this.errorDetailMap);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onCreate(int i, TaskObserver<R> taskObserver) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1305004136")) {
                iSurgeon.surgeon$dispatch("1305004136", new Object[]{this, Integer.valueOf(i), taskObserver});
            } else {
                this.distSize = new AtomicInteger(i);
                this.resultListener = taskObserver;
            }
        }
    }

    public static class ListMerger<R> extends BaseMerger<R> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private List result = d.b();
        private DataInfo[] resultDataInfo = {new DataInfo()};

        public void merge(Object obj, DataInfo dataInfo, @NonNull List<Object> list, @NonNull DataInfo[] dataInfoArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-774770038")) {
                iSurgeon.surgeon$dispatch("-774770038", new Object[]{this, obj, dataInfo, list, dataInfoArr});
            } else {
                list.add(obj);
                dataInfoArr[0] = dataInfo;
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onChildData(Node node, @Nullable Task task, Object obj, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-852431048")) {
                iSurgeon.surgeon$dispatch("-852431048", new Object[]{this, node, task, obj, dataInfo});
            } else {
                merge(obj, dataInfo, this.result, this.resultDataInfo);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.BaseMerger
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "379673066")) {
                iSurgeon.surgeon$dispatch("379673066", new Object[]{this});
                return;
            }
            if (getResultObserver() != null) {
                getResultObserver().onData(this.result, this.resultDataInfo[0]);
            }
            super.onCompleted();
        }
    }

    public interface Merger<CD> {
        void onChildCompleted(Node node, @Nullable Task task);

        void onChildData(Node node, @Nullable Task task, Object obj, DataInfo dataInfo);

        void onChildError(Node node, @Nullable Task task, String str, String str2, Object obj);

        void onCreate(int i, TaskObserver<CD> taskObserver);
    }

    public static class NonMerger<CD> extends BaseMerger<CD> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onChildData(Node node, @Nullable Task task, Object obj, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "895126681")) {
                iSurgeon.surgeon$dispatch("895126681", new Object[]{this, node, task, obj, dataInfo});
            } else if (getResultObserver() != null) {
                getResultObserver().onData(obj, dataInfo);
            }
        }
    }

    public final void execute(Task<TD> task, TaskObserver<CD> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130458355")) {
            iSurgeon.surgeon$dispatch("-2130458355", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        List<Node> nodeList = getNodeList(task);
        if (nodeList == null || nodeList.isEmpty()) {
            onEmptyTask();
            if (taskObserver != null) {
                taskObserver.onCompleted();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        for (Node node : nodeList) {
            Task task2 = getTask(task, node);
            if (task2 != null) {
                if (task != null) {
                    task2.setTaskId(task.getTaskId());
                }
                map.put(node, task2);
            }
        }
        if (map.isEmpty()) {
            onEmptyTask();
            if (taskObserver != null) {
                taskObserver.onCompleted();
                return;
            }
            return;
        }
        final Merger<CD> merger = getMerger(task);
        merger.onCreate(map.size(), taskObserver);
        for (final Node node2 : nodeList) {
            final Task task3 = (Task) map.get(node2);
            executeContext.invoke(task3, new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1704067155")) {
                        iSurgeon2.surgeon$dispatch("1704067155", new Object[]{this});
                        return;
                    }
                    synchronized (merger) {
                        merger.onChildCompleted(node2, task3);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "4710982")) {
                        iSurgeon2.surgeon$dispatch("4710982", new Object[]{this, obj, dataInfo});
                        return;
                    }
                    synchronized (merger) {
                        merger.onChildData(node2, task3, obj, dataInfo);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1492275046")) {
                        iSurgeon2.surgeon$dispatch("1492275046", new Object[]{this, str, str2, obj});
                        return;
                    }
                    synchronized (merger) {
                        merger.onChildError(node2, task3, str, str2, obj);
                    }
                }
            }, callContext);
        }
    }

    public Merger<CD> getMerger(Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-437832808") ? (Merger) iSurgeon.surgeon$dispatch("-437832808", new Object[]{this, task}) : new ListMerger();
    }

    @Nullable
    public List<Node> getNodeList(Task<TD> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1073283240") ? (List) iSurgeon.surgeon$dispatch("1073283240", new Object[]{this, task}) : task.getTree().listChildNode(task.getTarget());
    }

    public abstract Task getTask(Task<TD> task, Node node);

    public void onEmptyTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163213119")) {
            iSurgeon.surgeon$dispatch("1163213119", new Object[]{this});
        }
    }

    public static abstract class SingleMerger<R> extends BaseMerger<R> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private DataInfo dataInfo;
        private R result;

        public SingleMerger() {
            this.result = null;
            this.dataInfo = new DataInfo();
        }

        public abstract Pair<R, DataInfo> merge(Object obj, DataInfo dataInfo, R r, DataInfo dataInfo2);

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.Merger
        public void onChildData(Node node, @Nullable Task task, Object obj, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1297723982")) {
                iSurgeon.surgeon$dispatch("1297723982", new Object[]{this, node, task, obj, dataInfo});
                return;
            }
            Pair<R, DataInfo> pairMerge = merge(obj, dataInfo, this.result, this.dataInfo);
            if (pairMerge == null) {
                this.result = null;
                this.dataInfo = new DataInfo();
            } else {
                this.result = pairMerge.first;
                this.dataInfo = pairMerge.second;
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.BaseMerger
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1350083604")) {
                iSurgeon.surgeon$dispatch("1350083604", new Object[]{this});
                return;
            }
            if (getResultObserver() != null) {
                getResultObserver().onData(this.result, this.dataInfo);
            }
            super.onCompleted();
        }

        public SingleMerger(R r, DataInfo dataInfo) {
            this.result = null;
            new DataInfo();
            this.result = r;
            this.dataInfo = dataInfo;
        }
    }
}
