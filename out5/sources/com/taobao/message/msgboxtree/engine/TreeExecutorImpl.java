package com.taobao.message.msgboxtree.engine;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.trace.impl.Tracer;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.TreeExecutorUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeExecutorImpl implements TreeExecutor, ChainConfigSupport {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TreeExecutor.Trace";
    public static boolean TRACE_LOG_SWITCH = false;
    private boolean mAsyncFlag;
    private ChainBuilder mChainBuilder = new ChainBuilder();
    private String mIdentifier;

    public class ExecuteContextImpl implements ExecuteContext {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private boolean callBackFlag;
        private CallContext callContext;
        private ExecuteStore executeStore;
        private FullExecuteInfo fullExecuteInfo;
        private int index;
        private String logTag;
        private Task task;
        private List<TaskHandler> taskList;

        public class NextObserver<T> extends LogObserver<T> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private final TaskObserver<T> observer;
            private FullExecuteInfo.TraceItem traceItem;

            public NextObserver(String str, TaskObserver<T> taskObserver, FullExecuteInfo.TraceItem traceItem) {
                super(str, ExecuteContextImpl.this.fullExecuteInfo.hashCode(), ExecuteContextImpl.this.hashCode(), ExecuteContextImpl.this.task, taskObserver);
                this.observer = taskObserver;
                this.traceItem = traceItem;
            }

            @Override // com.taobao.message.msgboxtree.engine.LogObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-441603462")) {
                    iSurgeon.surgeon$dispatch("-441603462", new Object[]{this});
                    return;
                }
                FullExecuteInfo.OperationRecorder operationRecorder = new FullExecuteInfo.OperationRecorder();
                operationRecorder.op = FullExecuteInfo.OperationRecorder.OP_COMPLETED;
                operationRecorder.traceItem = this.traceItem;
                operationRecorder.timeConsumes = operationRecorder.timestamp - this.startTime;
                ExecuteContextImpl.this.fullExecuteInfo.getOperationRecorderList().add(operationRecorder);
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    MessageLog.d(getLogTag(), "taskHandler[completed]" + JSON.toJSONString(operationRecorder, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
                }
                ExecuteContextImpl.access$706(ExecuteContextImpl.this);
                ExecuteContextImpl.this.callBackFlag = true;
                if (TreeExecutorImpl.this.mAsyncFlag) {
                    try {
                        ExecuteContextImpl.this.fullExecuteInfo.getRunnableQueue().put(new Runnable() { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.ExecuteContextImpl.NextObserver.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // java.lang.Runnable
                            public void run() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-831722680")) {
                                    iSurgeon2.surgeon$dispatch("-831722680", new Object[]{this});
                                } else {
                                    NextObserver.super.onCompleted();
                                }
                            }
                        });
                    } catch (InterruptedException e) {
                        TaskObserver<T> taskObserver = this.observer;
                        if (taskObserver != null) {
                            taskObserver.onError(ErrorCode.UNKNOW, e.getMessage(), e);
                            return;
                        }
                        return;
                    }
                } else {
                    super.onCompleted();
                }
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    ExecuteContextImpl.this.fullExecuteInfo.getTraceStack().pop();
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.LogObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(T t, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "395951469")) {
                    iSurgeon.surgeon$dispatch("395951469", new Object[]{this, t, dataInfo});
                    return;
                }
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    FullExecuteInfo.OperationRecorder operationRecorder = new FullExecuteInfo.OperationRecorder();
                    operationRecorder.op = "data";
                    operationRecorder.traceItem = this.traceItem;
                    operationRecorder.data = t;
                    ExecuteContextImpl.this.fullExecuteInfo.getOperationRecorderList().add(operationRecorder);
                }
                super.onData(t, dataInfo);
            }

            @Override // com.taobao.message.msgboxtree.engine.LogObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(final String str, final String str2, final Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1472134707")) {
                    iSurgeon.surgeon$dispatch("-1472134707", new Object[]{this, str, str2, obj});
                    return;
                }
                FullExecuteInfo.OperationRecorder operationRecorder = new FullExecuteInfo.OperationRecorder();
                operationRecorder.op = "error";
                operationRecorder.traceItem = this.traceItem;
                operationRecorder.data = a.a(str, "|", str2);
                operationRecorder.timeConsumes = operationRecorder.timestamp - this.startTime;
                ExecuteContextImpl.this.fullExecuteInfo.getOperationRecorderList().add(operationRecorder);
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    MessageLog.d(getLogTag(), "taskHandler[onError]" + JSON.toJSONString(operationRecorder, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
                }
                ExecuteContextImpl.access$706(ExecuteContextImpl.this);
                ExecuteContextImpl.this.callBackFlag = true;
                if (TreeExecutorImpl.this.mAsyncFlag) {
                    try {
                        ExecuteContextImpl.this.fullExecuteInfo.getRunnableQueue().put(new Runnable() { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.ExecuteContextImpl.NextObserver.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // java.lang.Runnable
                            public void run() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1655790153")) {
                                    iSurgeon2.surgeon$dispatch("1655790153", new Object[]{this});
                                } else {
                                    NextObserver.super.onError(str, str2, obj);
                                }
                            }
                        });
                    } catch (InterruptedException e) {
                        TaskObserver<T> taskObserver = this.observer;
                        if (taskObserver != null) {
                            taskObserver.onError(ErrorCode.UNKNOW, e.getMessage(), e);
                            return;
                        }
                        return;
                    }
                } else {
                    super.onError(str, str2, obj);
                }
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    ExecuteContextImpl.this.fullExecuteInfo.getTraceStack().pop();
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserverV2
            public void onStart() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1470519037")) {
                    iSurgeon.surgeon$dispatch("-1470519037", new Object[]{this});
                    return;
                }
                FullExecuteInfo.OperationRecorder operationRecorder = new FullExecuteInfo.OperationRecorder();
                operationRecorder.op = FullExecuteInfo.OperationRecorder.OP_ON_START;
                operationRecorder.traceItem = this.traceItem;
                ExecuteContextImpl.this.fullExecuteInfo.getOperationRecorderList().add(operationRecorder);
                if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    MessageLog.d(getLogTag(), "taskHandler[OnStart]" + JSON.toJSONString(operationRecorder, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
                }
                super.onStart();
            }
        }

        public static /* synthetic */ int access$706(ExecuteContextImpl executeContextImpl) {
            int i = executeContextImpl.index - 1;
            executeContextImpl.index = i;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> void nextImpl(TaskObserver<T> taskObserver) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1247697823")) {
                iSurgeon.surgeon$dispatch("-1247697823", new Object[]{this, taskObserver});
                return;
            }
            if (this.fullExecuteInfo.isFirstFlag()) {
                this.fullExecuteInfo = new FullExecuteInfo(this.fullExecuteInfo.getTraceId(), false, this.fullExecuteInfo.getFirstObserver(), this.fullExecuteInfo.getRunnableQueue(), this.fullExecuteInfo.getOperationRecorderList(), this.fullExecuteInfo.getImSpan());
            }
            if (Thread.currentThread().isInterrupted() && this.fullExecuteInfo.getFirstObserver() != null) {
                this.fullExecuteInfo.getFirstObserver().onError(ErrorCode.EXECUTE_TIMEOUT, "current thread is interrupted.", null);
            }
            if (this.index >= this.taskList.size()) {
                if (taskObserver != null) {
                    taskObserver.onCompleted();
                    return;
                }
                return;
            }
            while (this.index < this.taskList.size()) {
                int i = this.index;
                TaskHandler taskHandler = i + (-1) >= 0 ? this.taskList.get(i - 1) : null;
                TaskHandler taskHandler2 = this.taskList.get(this.index);
                if (TreeExecutorImpl.TRACE_LOG_SWITCH && taskHandler2 != null) {
                    MessageLog.d(this.logTag, "ExecuteContextImpl|whileLoop:" + taskHandler2.getClass().getName() + "|task: " + this.task.toString());
                }
                this.index++;
                Node node = this.task.getTree().getNode(this.task.getTarget());
                if (!(taskHandler2 instanceof TaskCheckable) || ((TaskCheckable) taskHandler2).check(this.task)) {
                    if (!(taskHandler2 instanceof NodeCheckable) || node == null || ((NodeCheckable) taskHandler2).check(node)) {
                        if (this.callBackFlag && taskHandler != null && !(taskHandler instanceof LoopExecute)) {
                            String strConcat = "A loop occurs, but the handler does not implement the LoopSupport interface. Handler Name: ".concat(taskHandler.getClass().getName());
                            if (Env.isDebug()) {
                                throw new IllegalStateException(strConcat);
                            }
                            if (taskObserver != null) {
                                taskObserver.onError(ErrorCode.EXECUTE_LOOP, strConcat, this.task);
                            }
                        }
                        FullExecuteInfo.TraceItem traceItem = new FullExecuteInfo.TraceItem(taskHandler2.getClass().getName(), this.task.getType(), this.task.getTaskName(), this.task.getTarget(), this.task.hashCode(), this.task.getTaskId());
                        FullExecuteInfo.OperationRecorder operationRecorder = new FullExecuteInfo.OperationRecorder();
                        operationRecorder.op = FullExecuteInfo.OperationRecorder.OP_EXECUTE;
                        operationRecorder.traceItem = traceItem;
                        this.fullExecuteInfo.getOperationRecorderList().add(operationRecorder);
                        if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                            this.fullExecuteInfo.getTraceStack().push(traceItem);
                        }
                        NextObserver nextObserver = new NextObserver(TreeExecutorUtils.buildLogTag(this.task), taskObserver, traceItem);
                        nextObserver.onStart();
                        taskHandler2.execute(this.task, nextObserver, this, this.callContext);
                        return;
                    }
                    if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                        MessageLog.d(this.logTag, "ExecuteContextImpl|NodeCheck:false. ignore execute. nextHandler: task: " + taskHandler2.getClass().getName() + this.task.toString());
                    }
                } else if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                    MessageLog.d(this.logTag, "ExecuteContextImpl|TaskCheck:false. ignore execute.nextHandler:" + taskHandler2.getClass().getName() + "|task: " + this.task.toString());
                }
            }
            if (this.index < this.taskList.size() || taskObserver == null) {
                return;
            }
            taskObserver.onCompleted();
        }

        @Override // com.taobao.message.msgboxtree.engine.ExecuteContext
        @NonNull
        public IMSpan getSpan() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "250378770") ? (IMSpan) iSurgeon.surgeon$dispatch("250378770", new Object[]{this}) : this.fullExecuteInfo.getImSpan();
        }

        @Override // com.taobao.message.msgboxtree.engine.ExecuteContext
        public ExecuteStore getStore() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-468815088") ? (ExecuteStore) iSurgeon.surgeon$dispatch("-468815088", new Object[]{this}) : this.executeStore;
        }

        @Override // com.taobao.message.msgboxtree.engine.ExecuteContext
        public <T> void invoke(Task task, TaskObserver<T> taskObserver, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1784629021")) {
                iSurgeon.surgeon$dispatch("-1784629021", new Object[]{this, task, taskObserver, callContext});
                return;
            }
            if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                MessageLog.d(this.logTag, "ExecuteContextImpl|[invoke]context: " + hashCode() + "|task: " + task.toString());
            }
            TreeExecutorImpl.this.executeImpl(task, taskObserver, this.fullExecuteInfo, getStore(), callContext);
        }

        @Override // com.taobao.message.msgboxtree.engine.ExecuteContext
        public <T> void next(final TaskObserver<T> taskObserver) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "189759137")) {
                iSurgeon.surgeon$dispatch("189759137", new Object[]{this, taskObserver});
                return;
            }
            if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                MessageLog.d(this.logTag, "ExecuteContextImpl[next]context: " + hashCode() + "|" + this.task.toString());
            }
            if (!TreeExecutorImpl.this.mAsyncFlag) {
                nextImpl(new LogObserver(this.logTag, this.fullExecuteInfo.getTraceId(), hashCode(), this.task, taskObserver));
                return;
            }
            try {
                this.fullExecuteInfo.getRunnableQueue().put(new Runnable() { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.ExecuteContextImpl.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // java.lang.Runnable
                    public void run() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "758656469")) {
                            iSurgeon2.surgeon$dispatch("758656469", new Object[]{this});
                        } else {
                            ExecuteContextImpl executeContextImpl = ExecuteContextImpl.this;
                            executeContextImpl.nextImpl(new LogObserver(executeContextImpl.logTag, ExecuteContextImpl.this.fullExecuteInfo.getTraceId(), hashCode(), ExecuteContextImpl.this.task, taskObserver));
                        }
                    }
                });
            } catch (InterruptedException e) {
                if (taskObserver != null) {
                    taskObserver.onError(ErrorCode.UNKNOW, e.getMessage(), e);
                }
            }
        }

        private ExecuteContextImpl(Task task, FullExecuteInfo fullExecuteInfo, ExecuteStore executeStore, List<TaskHandler> list, CallContext callContext) {
            this.index = 0;
            this.callBackFlag = false;
            this.logTag = "";
            this.task = task;
            String strBuildLogTag = TreeExecutorUtils.buildLogTag(task);
            this.logTag = strBuildLogTag;
            this.fullExecuteInfo = fullExecuteInfo;
            this.executeStore = executeStore;
            this.taskList = list;
            this.callContext = callContext;
            if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
                MessageLog.d(strBuildLogTag, "[new]context: " + hashCode() + "|" + task.toString());
            }
        }
    }

    public TreeExecutorImpl(String str, boolean z) {
        this.mIdentifier = str;
        this.mAsyncFlag = z;
    }

    private boolean checkTask(@NonNull Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418221205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1418221205", new Object[]{this, task})).booleanValue();
        }
        if (task.getTree() == null) {
            if (!Env.isDebug()) {
                return false;
            }
            throw new IllegalArgumentException("tree is null, task = " + task.toString());
        }
        if (task.getTarget() != null) {
            return true;
        }
        if (!Env.isDebug()) {
            return false;
        }
        throw new IllegalArgumentException("tree is null, task = " + task.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void executeImpl(Task task, TaskObserver<T> taskObserver, FullExecuteInfo fullExecuteInfo, ExecuteStore executeStore, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984243904")) {
            iSurgeon.surgeon$dispatch("-1984243904", new Object[]{this, task, taskObserver, fullExecuteInfo, executeStore, callContext});
            return;
        }
        String strBuildLogTag = TreeExecutorUtils.buildLogTag(task);
        List<TaskHandler> listBuilder = this.mChainBuilder.builder(task.getType(), fullExecuteInfo);
        if (listBuilder == null) {
            if (taskObserver != null) {
                taskObserver.onError(ErrorCode.NOT_FIND_HANDLE, "not find handle. type: " + task.getType(), null);
                return;
            }
            return;
        }
        if (!checkTask(task)) {
            if (taskObserver != null) {
                taskObserver.onError(ErrorCode.ILLEGAL_TASK, "checkTask false. task: " + task.toString(), task);
                return;
            }
            return;
        }
        ExecuteContextImpl executeContextImpl = new ExecuteContextImpl(task, fullExecuteInfo, executeStore, listBuilder, callContext);
        if (TRACE_LOG_SWITCH) {
            MessageLog.d(strBuildLogTag, fullExecuteInfo.getTraceId() + "|" + executeContextImpl.hashCode() + "|new|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
        }
        executeContextImpl.next(new LogObserver(strBuildLogTag, fullExecuteInfo.getTraceId(), executeContextImpl.hashCode(), task, taskObserver));
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeExecutor
    public <T> void execute(@NonNull Task task, TaskObserver<T> taskObserver, @NonNull CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876670112")) {
            iSurgeon.surgeon$dispatch("-1876670112", new Object[]{this, task, taskObserver, callContext});
        } else {
            execute(task, taskObserver, 30000L, callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public void setHandlerList(int i, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724153216")) {
            iSurgeon.surgeon$dispatch("1724153216", new Object[]{this, Integer.valueOf(i), map, list});
        } else {
            this.mChainBuilder.setHandlerList(i, map, list);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeExecutor
    public <T> void execute(@NonNull final Task task, TaskObserver<T> taskObserver, long j, @NonNull final CallContext callContext) {
        IMSpan iMSpan;
        boolean z;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422225228")) {
            iSurgeon.surgeon$dispatch("-422225228", new Object[]{this, task, taskObserver, Long.valueOf(j), callContext});
            return;
        }
        final String strBuildLogTag = TreeExecutorUtils.buildLogTag(task);
        MessageLog.d(strBuildLogTag, Thread.currentThread().getName() + "|execute:start|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
        IMSpan span = IMMonitorCacheManager.getInstance().getSpan(callContext.getTraceId());
        if (span == null) {
            IMSpan iMSpanBuildSpan = Tracer.getInstance().buildSpan(task.getTaskName(), task.getTaskName());
            IMMonitorCacheManager.getInstance().putSpan(callContext.getTraceId(), iMSpanBuildSpan);
            iMSpan = iMSpanBuildSpan;
            z = false;
        } else {
            iMSpan = span;
            z = true;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final FullExecuteInfo fullExecuteInfo = new FullExecuteInfo(true, taskObserver, new LinkedBlockingQueue(), d.b(), iMSpan);
        final boolean z2 = z;
        final IMSpan iMSpan2 = iMSpan;
        SafeTaskObserver<T> safeTaskObserver = new SafeTaskObserver<T>(taskObserver) { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            private void killExecute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1657061651")) {
                    iSurgeon2.surgeon$dispatch("-1657061651", new Object[]{this});
                    return;
                }
                atomicBoolean.set(true);
                try {
                    fullExecuteInfo.getRunnableQueue().put(new Runnable() { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.1.2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // java.lang.Runnable
                        public void run() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1037592615")) {
                                iSurgeon3.surgeon$dispatch("1037592615", new Object[]{this});
                            }
                        }
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            private void outputTimeConsumes(boolean z3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2048040723")) {
                    iSurgeon2.surgeon$dispatch("2048040723", new Object[]{this, Boolean.valueOf(z3)});
                    return;
                }
                MessageLog.d(strBuildLogTag, Thread.currentThread().getName() + "|execute:outputTimeConsumes|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString() + "|totalTimeConsumes:" + getTimeConsumes());
                if (TreeExecutorImpl.TRACE_LOG_SWITCH || !z3 || getTimeConsumes() >= 1000) {
                    try {
                        List<FullExecuteInfo.OperationRecorder> filteredOperationRecordList = fullExecuteInfo.getFilteredOperationRecordList(new FullExecuteInfo.OperationFilter() { // from class: com.taobao.message.msgboxtree.engine.TreeExecutorImpl.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.FullExecuteInfo.OperationFilter
                            public boolean accept(FullExecuteInfo.OperationRecorder operationRecorder) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-27674704")) {
                                    return ((Boolean) iSurgeon3.surgeon$dispatch("-27674704", new Object[]{this, operationRecorder})).booleanValue();
                                }
                                if (operationRecorder != null) {
                                    return FullExecuteInfo.OperationRecorder.OP_COMPLETED.equals(operationRecorder.op) || "error".equals(operationRecorder.op) || FullExecuteInfo.OperationRecorder.OP_ON_START.equals(operationRecorder.op);
                                }
                                return false;
                            }
                        });
                        if (filteredOperationRecordList == null || filteredOperationRecordList.isEmpty()) {
                            return;
                        }
                        MessageLog.d(strBuildLogTag, task.getTarget().toDisplayName() + " start print record");
                        for (int i2 = 0; i2 < filteredOperationRecordList.size(); i2++) {
                            FullExecuteInfo.OperationRecorder operationRecorder = filteredOperationRecordList.get(i2);
                            MessageLog.d(strBuildLogTag, "index:" + i2 + ",result:" + JSON.toJSONString(operationRecorder, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
                        }
                        MessageLog.d(strBuildLogTag, task.getTarget().toDisplayName() + " end print record");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            private void printSpanInfo(IMSpan iMSpan3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-991864050")) {
                    iSurgeon2.surgeon$dispatch("-991864050", new Object[]{this, iMSpan3});
                } else if (Env.isDebug()) {
                    MessageLog.d(TreeExecutorImpl.TAG, "printSpanInfo: " + iMSpan3);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "406739416")) {
                    iSurgeon2.surgeon$dispatch("406739416", new Object[]{this});
                    return;
                }
                MessageLog.d(strBuildLogTag, Thread.currentThread().getName() + "|execute:completed|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
                if (!z2) {
                    iMSpan2.finish();
                    IMMonitorCacheManager.getInstance().remove(callContext.getTraceId());
                    printSpanInfo(iMSpan2);
                }
                killExecute();
                super.onCompleted();
                outputTimeConsumes(true);
            }

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-46342741")) {
                    iSurgeon2.surgeon$dispatch("-46342741", new Object[]{this, str, str2, obj});
                    return;
                }
                MessageLog.d(strBuildLogTag, Thread.currentThread().getName() + "|execute:error|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
                killExecute();
                super.onError(str, str2, obj);
                outputTimeConsumes(false);
                if (z2) {
                    return;
                }
                iMSpan2.finish(Tracer.nowMicros(), "FAIL");
                IMMonitorCacheManager.getInstance().remove(callContext.getTraceId());
                printSpanInfo(iMSpan2);
            }
        };
        safeTaskObserver.onStart();
        if (!this.mAsyncFlag) {
            executeImpl(task, safeTaskObserver, fullExecuteInfo, new ExecutorStoreImpl(), callContext);
            return;
        }
        if (TRACE_LOG_SWITCH) {
            MessageLog.d(strBuildLogTag, "|execute:coordinator|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
        }
        executeImpl(task, safeTaskObserver, fullExecuteInfo, new ExecutorStoreImpl(), callContext);
        while (true) {
            if (atomicBoolean.get() && fullExecuteInfo.getRunnableQueue().isEmpty()) {
                MessageLog.d(strBuildLogTag, task.getTarget().toDisplayName() + "|" + task.getType() + "|" + i);
                return;
            }
            try {
                Runnable runnablePoll = fullExecuteInfo.getRunnableQueue().poll(j, TimeUnit.MILLISECONDS);
                if (runnablePoll != null) {
                    i++;
                    runnablePoll.run();
                } else {
                    if (TRACE_LOG_SWITCH) {
                        MessageLog.d(strBuildLogTag, "|execute:timeout|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString());
                    }
                    if (!Env.isDebug()) {
                        safeTaskObserver.onError(ErrorCode.EXECUTE_TIMEOUT, "timeout|" + task.getTarget().toDisplayName() + "|" + task.getType() + "|" + task.toString(), task);
                    }
                }
            } catch (InterruptedException e) {
                safeTaskObserver.onError(ErrorCode.UNKNOW, e.getMessage(), e);
                return;
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public void setHandlerList(int i, String str, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520268790")) {
            iSurgeon.surgeon$dispatch("520268790", new Object[]{this, Integer.valueOf(i), str, map, list});
        } else {
            this.mChainBuilder.setHandlerList(i, str, map, list);
        }
    }
}
