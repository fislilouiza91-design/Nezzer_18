package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.engine.dispatch.ChildDispatcher;
import com.taobao.message.msgboxtree.engine.dispatch.VirtualDispatcher;
import com.taobao.message.msgboxtree.engine.helper.NodeHelper;
import com.taobao.message.msgboxtree.remote.SyncItem;
import com.taobao.message.msgboxtree.repository.InitResult;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.InitNodePageHelper;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeTaskHandlerSet {
    private static final String TAG = "NodeTaskHandlerSet";

    public static class AddTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1227739503")) {
                iSurgeon.surgeon$dispatch("1227739503", new Object[]{this, task, taskObserver, executeContext, callContext});
            } else if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }
    }

    public static class DataChangedTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2078286342")) {
                iSurgeon.surgeon$dispatch("2078286342", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            Node node = task.getTree().getNode(task.getTarget());
            if (node != null) {
                executeContext.invoke(Task.obtain(task.getType(), node.getParentCode(), task), taskObserver, callContext);
            } else if (taskObserver != null) {
                taskObserver.onError(ErrorCode.NOT_FIND_NODE, "node not find. task: visit, nodeId: " + task.getTarget(), null);
            }
        }
    }

    public static class FetchTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2130813834")) {
                iSurgeon.surgeon$dispatch("-2130813834", new Object[]{this, task, taskObserver, executeContext, callContext});
            } else if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }
    }

    public static class InitPageTaskHandler implements TaskHandler<ListData, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String identifier;
        private NodeRepository mNodeRepository;

        public InitPageTaskHandler(String str, NodeRepository nodeRepository) {
            this.identifier = str;
            this.mNodeRepository = nodeRepository;
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<ListData> task, final TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-745848899")) {
                iSurgeon.surgeon$dispatch("-745848899", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            long initNodeCursor = InitNodePageHelper.getInitNodeCursor(this.identifier, task.getTarget());
            if (initNodeCursor <= 0) {
                initNodeCursor = task.getData().getCursor();
            }
            long j = initNodeCursor;
            if (j <= 0) {
                taskObserver.onCompleted();
                return;
            }
            InitResult initResultInitNode = this.mNodeRepository.initNode(task.getTree().getTreeVersion(), task.getTarget(), task.getData().getPageNum(), j, callContext, task.getTaskId());
            if (initResultInitNode == null) {
                taskObserver.onError("-1", "initNode fail", null);
                ConfigManager.getInstance().getLogAdapter().log(4, NodeTaskHandlerSet.TAG, "init Page success failed:result is null");
            } else {
                InitNodePageHelper.putInitNodeCursor(this.identifier, task.getTarget(), initResultInitNode.getEndCursorTime());
                ConfigManager.getInstance().getLogAdapter().log(1, NodeTaskHandlerSet.TAG, "init Page success");
                executeContext.invoke(Task.obtain(7, task.getTree(), task.getTarget()), new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.InitPageTaskHandler.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "859547395")) {
                            iSurgeon2.surgeon$dispatch("859547395", new Object[]{this});
                        } else {
                            taskObserver.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-588621578")) {
                            iSurgeon2.surgeon$dispatch("-588621578", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "793438742")) {
                            iSurgeon2.surgeon$dispatch("793438742", new Object[]{this, str, str2, obj});
                        } else {
                            taskObserver.onError(str, str2, obj);
                        }
                    }
                }, callContext);
            }
        }
    }

    public static class InitTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String identifier;
        private int limit;
        ChildDispatcher mChildDispatcher = new ChildDispatcher() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.InitTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
            public BaseDispatcher.Merger getMerger(Task task) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-918707828") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("-918707828", new Object[]{this, task}) : new BaseDispatcher.AutoListMerger();
            }
        };
        public NodeRepository mNodeRepository;

        public InitTaskHandler(String str, NodeRepository nodeRepository, int i) {
            this.identifier = str;
            this.mNodeRepository = nodeRepository;
            this.limit = i;
        }

        private boolean isSupportInitNode(Task task) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "21375557")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("21375557", new Object[]{this, task})).booleanValue();
            }
            if (!NodeConstant.IM_NODE_CODE.equals(task.getTarget())) {
                return task.getTree().getNode(task.getTarget()).isNeedInit();
            }
            ConfigManager.getInstance().getLogAdapter().log(1, NodeTaskHandlerSet.TAG, "IM Node Execute isNeedInit: " + task.getTarget().getId());
            return Login.isLogin(this.identifier) || task.getTree().getNode(task.getTarget()).isNeedInit();
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(final Task task, final TaskObserver taskObserver, final ExecuteContext executeContext, CallContext callContext) {
            final CallContext callContext2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1970929676")) {
                iSurgeon.surgeon$dispatch("1970929676", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            final String chainId = MsgKitMonitor.getChainId();
            MsgKitMonitor.putMonitorInCache(chainId);
            task.setTaskId(chainId);
            MessageLog.d(NodeTaskHandlerSet.TAG, "InitTaskHandler: " + task.getTarget().getId());
            if (isSupportInitNode(task)) {
                MessageLog.d(NodeTaskHandlerSet.TAG, "InitTaskHandler: 当前的nodeID 需要初始化：" + task.getTarget().getId());
                InitResult initResultInitNode = this.mNodeRepository.initNode(task.getTree().getTreeVersion(), task.getTarget(), this.limit, -1L, callContext, task.getTaskId());
                callContext2 = callContext;
                if (initResultInitNode == null) {
                    ConfigManager.getInstance().getLogAdapter().log(4, NodeTaskHandlerSet.TAG, "Execute isNeedInit failed:result is null");
                    if (taskObserver != null) {
                        taskObserver.onError(ErrorCode.INIT_NODE_ERROR, "init result is null", callContext2);
                        return;
                    }
                    return;
                }
                InitNodePageHelper.putInitNodeCursor(this.identifier, task.getTarget(), initResultInitNode.getEndCursorTime());
                ConfigManager.getInstance().getLogAdapter().log(1, NodeTaskHandlerSet.TAG, "Execute isNeedInit success");
                if (taskObserver != null) {
                    taskObserver.onData(initResultInitNode.getSyncData(), new DataInfo(1));
                }
            } else {
                callContext2 = callContext;
            }
            this.mChildDispatcher.execute(task, new TaskObserver<List<SyncItem>>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.InitTaskHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1598745683")) {
                        iSurgeon2.surgeon$dispatch("1598745683", new Object[]{this});
                    } else {
                        executeContext.invoke(Task.obtain(7, task.getTree(), task.getTarget()), new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.InitTaskHandler.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onCompleted() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-196692832")) {
                                    iSurgeon3.surgeon$dispatch("-196692832", new Object[]{this});
                                    return;
                                }
                                TaskObserver taskObserver2 = taskObserver;
                                if (taskObserver2 != null) {
                                    taskObserver2.onCompleted();
                                }
                                ImMonitorTrackUtil.trackChainCostTime("constant_initNode", chainId);
                            }

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onData(Object obj, DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "939331987")) {
                                    iSurgeon3.surgeon$dispatch("939331987", new Object[]{this, obj, dataInfo});
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1953101427")) {
                                    iSurgeon3.surgeon$dispatch("1953101427", new Object[]{this, str, str2, obj});
                                    return;
                                }
                                TaskObserver taskObserver2 = taskObserver;
                                if (taskObserver2 != null) {
                                    taskObserver2.onCompleted();
                                }
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_initNode", false, str, str2, chainId);
                            }
                        }, callContext2);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1273480346")) {
                        iSurgeon2.surgeon$dispatch("-1273480346", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_initNode", false, str, str2, chainId);
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<SyncItem> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "435109777")) {
                        iSurgeon2.surgeon$dispatch("435109777", new Object[]{this, list, dataInfo});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(list, dataInfo);
                    }
                }
            }, executeContext, callContext2);
        }
    }

    public static class ListNodeIdTaskHandler implements TaskHandler<ListData, ListResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private VirtualDispatcher<ListData, ListResult> mListTaskDispatch = new VirtualDispatcher<ListData, ListResult>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.ListNodeIdTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
            public BaseDispatcher.Merger<ListResult> getMerger(Task task) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1268740151") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("1268740151", new Object[]{this, task}) : new ListResultSingleMerger();
            }

            @Override // com.taobao.message.msgboxtree.engine.dispatch.VirtualDispatcher
            public Task getRealTask(Task<ListData> task, Node node) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1958371420") ? (Task) iSurgeon.surgeon$dispatch("-1958371420", new Object[]{this, task, node}) : Task.obtain(2, task.getTree(), node.getNodeCode(), null);
            }

            @Override // com.taobao.message.msgboxtree.engine.dispatch.VirtualDispatcher
            public Task getVirtualTask(Task<ListData> task, Node node) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1617875513") ? (Task) iSurgeon.surgeon$dispatch("-1617875513", new Object[]{this, task, node}) : Task.obtain(15, task.getTree(), node.getNodeCode(), task.getData().m1clone());
            }
        };
        private NodeHelper mNodeHelper = new NodeHelper();

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(final Task<ListData> task, final TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2090415745")) {
                iSurgeon.surgeon$dispatch("2090415745", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            final Code target = task.getTarget();
            final ListData data = task.getData();
            final long cursor = data.getCursor();
            final FetchType fetchType = data.getFetchType();
            final int pageSize = data.getPageSize();
            this.mListTaskDispatch.execute(task, new TaskObserver<ListResult>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.ListNodeIdTaskHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-959389752")) {
                        iSurgeon2.surgeon$dispatch("-959389752", new Object[]{this});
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
                    if (InstrumentAPI.support(iSurgeon2, "-1137703013")) {
                        iSurgeon2.surgeon$dispatch("-1137703013", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ListResult listResult, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "156575637")) {
                        iSurgeon2.surgeon$dispatch("156575637", new Object[]{this, listResult, dataInfo});
                    } else {
                        if (taskObserver == null || listResult == null) {
                            return;
                        }
                        listResult.setContentNode(ListNodeIdTaskHandler.this.mNodeHelper.filter(listResult.getContentNode(), data.getPagingNodeType(), ListNodeIdTaskHandler.this.mNodeHelper.isObtainEndSegment(cursor, fetchType), pageSize));
                        ListNodeIdTaskHandler.this.mNodeHelper.sort(task.getTree().getNode(target), listResult.getContentNode());
                        taskObserver.onData(listResult, dataInfo);
                    }
                }
            }, executeContext, callContext);
        }
    }

    public static class ListTaskHandler implements TaskHandler<ListData, ListResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private VirtualDispatcher<ListData, ListResult> mListTaskDispatch = new VirtualDispatcher<ListData, ListResult>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.ListTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
            public BaseDispatcher.Merger<ListResult> getMerger(Task task) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1433832550") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("-1433832550", new Object[]{this, task}) : new ListResultSingleMerger();
            }

            @Override // com.taobao.message.msgboxtree.engine.dispatch.VirtualDispatcher
            public Task getRealTask(Task<ListData> task, Node node) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1470918305") ? (Task) iSurgeon.surgeon$dispatch("1470918305", new Object[]{this, task, node}) : Task.obtain(2, task.getTree(), node.getNodeCode(), null);
            }

            @Override // com.taobao.message.msgboxtree.engine.dispatch.VirtualDispatcher
            public Task getVirtualTask(Task<ListData> task, Node node) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "260219306") ? (Task) iSurgeon.surgeon$dispatch("260219306", new Object[]{this, task, node}) : Task.obtain(3, task.getTree(), node.getNodeCode(), task.getData().m1clone());
            }
        };
        private NodeHelper mNodeHelper = new NodeHelper();

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(final Task<ListData> task, final TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1962490562")) {
                iSurgeon.surgeon$dispatch("-1962490562", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            final Code target = task.getTarget();
            final ListData data = task.getData();
            final long cursor = data.getCursor();
            final FetchType fetchType = data.getFetchType();
            final int pageSize = data.getPageSize();
            this.mListTaskDispatch.execute(task, new TaskObserver<ListResult>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.ListTaskHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "16298885")) {
                        iSurgeon2.surgeon$dispatch("16298885", new Object[]{this});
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
                    if (InstrumentAPI.support(iSurgeon2, "-2049830376")) {
                        iSurgeon2.surgeon$dispatch("-2049830376", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ListResult listResult, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "318292344")) {
                        iSurgeon2.surgeon$dispatch("318292344", new Object[]{this, listResult, dataInfo});
                    } else if (taskObserver != null) {
                        listResult.setContentNode(ListTaskHandler.this.mNodeHelper.filter(listResult.getContentNode(), data.getPagingNodeType(), ListTaskHandler.this.mNodeHelper.isObtainEndSegment(cursor, fetchType), pageSize));
                        ListTaskHandler.this.mNodeHelper.sort(task.getTree().getNode(target), listResult.getContentNode());
                        taskObserver.onData(listResult, dataInfo);
                    }
                }
            }, executeContext, callContext);
        }
    }

    public static class MountTaskHandler implements TaskHandler<EventNodeData<Session>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private BaseDispatcher baseDispatcher = new BaseDispatcher() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet.MountTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
            public Task getTask(Task task, Node node) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1786992360") ? (Task) iSurgeon.surgeon$dispatch("-1786992360", new Object[]{this, task, node}) : Task.obtain(7, task.getTree(), node.getNodeCode());
            }
        };

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<EventNodeData<Session>> task, TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "521850487")) {
                iSurgeon.surgeon$dispatch("521850487", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            List<Session> contentList = task.getData() == null ? null : task.getData().getContentList();
            if (contentList != null && !contentList.isEmpty()) {
                Iterator<Session> it = contentList.iterator();
                while (it.hasNext()) {
                    List<Node> listListLinkNode = task.getTree().listLinkNode(1, it.next().getSessionCode());
                    if (listListLinkNode != null && !listListLinkNode.isEmpty()) {
                        taskObserver.onData(listListLinkNode.get(0).getNodeCode(), null);
                        taskObserver.onCompleted();
                        return;
                    }
                }
            }
            this.baseDispatcher.execute(task, taskObserver, executeContext, callContext);
        }
    }

    public static class RemoveTaskHandler implements TaskHandler, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1372991145")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1372991145", new Object[]{this, node})).booleanValue();
            }
            return false;
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365139560")) {
                iSurgeon.surgeon$dispatch("-1365139560", new Object[]{this, task, taskObserver, executeContext, callContext});
            }
        }
    }

    public static class UpdateDataTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95380073")) {
                iSurgeon.surgeon$dispatch("95380073", new Object[]{this, task, taskObserver, executeContext, callContext});
            } else if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }
    }

    private NodeTaskHandlerSet() {
    }
}
