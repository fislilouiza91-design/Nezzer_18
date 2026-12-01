package com.taobao.message.msgboxtree.engine;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.QueryStructResult;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.tree.EventTypeEnum;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import com.taobao.message.msgboxtree.tree.impl.TreeImpl;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeEngineImpl implements TreeEngine {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int STATUS_INIT_ING = 1;
    private static final int STATUS_NEED_INIT = 0;
    private static final int STATUS_WORK = 2;
    private static final String TAG = "IM_TreeEngineImpl";
    private volatile int initStatus;
    private boolean mAsyncFlag;
    private Scheduler mDefaultScheduler;
    private EventListener mEventListener;
    private TreeExternalProvider mExternalProvider;
    protected String mIdentifier;
    public NodeRepository mNodeRepository;
    private ReadWriteLock mReadWriteLock;
    private TreeImpl mTree;
    private TreeExecutorImpl mTreeExecutor;

    public TreeEngineImpl(String str, NodeRepository nodeRepository) {
        this(str, true, nodeRepository);
    }

    private Task adjustTask(@NonNull Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67145078")) {
            return (Task) iSurgeon.surgeon$dispatch("67145078", new Object[]{this, task});
        }
        MessageLog.d(TAG, "begin adjustTask, task = " + task);
        Task taskObtain = task.getTree() == null ? Task.obtain(task.getType(), this.mTree, task.getTarget(), task.getData()) : task;
        if (taskObtain.getTarget() == null) {
            Node rootNode = taskObtain.getTree() == null ? null : taskObtain.getTree().getRootNode();
            taskObtain = Task.obtain(taskObtain.getType(), taskObtain.getTree(), rootNode != null ? rootNode.getNodeCode() : null, taskObtain.getData());
        }
        if (taskObtain != null) {
            taskObtain.setTaskId(task.getTaskId());
        }
        return taskObtain;
    }

    @VisibleForTesting
    private void build(List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415206953")) {
            iSurgeon.surgeon$dispatch("415206953", new Object[]{this, list});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void executeImpl(Task task, TaskObserver<T> taskObserver, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038778991")) {
            iSurgeon.surgeon$dispatch("-1038778991", new Object[]{this, task, taskObserver, callContext});
        } else if (this.mTree.getRootNode() != null) {
            this.mTreeExecutor.execute(adjustTask(task), taskObserver, callContext);
        } else if (taskObserver != null) {
            taskObserver.onError(ErrorCode.TREE_ROOTNODE_NULL, "tree rootNode is null", null);
        }
    }

    private void postEvent(final Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764058426")) {
            iSurgeon.surgeon$dispatch("-1764058426", new Object[]{this, event});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.msgboxtree.engine.TreeEngineImpl.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "827190432")) {
                        iSurgeon2.surgeon$dispatch("827190432", new Object[]{this});
                    } else if (TreeEngineImpl.this.mEventListener != null) {
                        TreeEngineImpl.this.mEventListener.onEvent(event);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeEngine
    public <T> void execute(Task task, TaskObserver<T> taskObserver, Scheduler scheduler, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7791109")) {
            iSurgeon.surgeon$dispatch("7791109", new Object[]{this, task, taskObserver, scheduler, callContext});
        } else {
            execute(task, taskObserver, scheduler, 30000L, callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeEngine
    public Tree getTree() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-992097824") ? (Tree) iSurgeon.surgeon$dispatch("-992097824", new Object[]{this}) : this.mTree;
    }

    @Deprecated
    public void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649115619")) {
            iSurgeon.surgeon$dispatch("1649115619", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().lock();
        }
    }

    @Deprecated
    public void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394635790")) {
            iSurgeon.surgeon$dispatch("-1394635790", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().lock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca A[DONT_GENERATE] */
    @Deprecated
    public void refreshImpl(CallContext callContext) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292596127")) {
            iSurgeon.surgeon$dispatch("-1292596127", new Object[]{this, callContext});
            return;
        }
        MessageLog.d(TAG, new Object[]{"refreshTree. thread:", Thread.currentThread().getName()});
        lockWrite();
        try {
            QueryStructResult queryStructResultRefreshTreeData = refreshTreeData(callContext);
            if (queryStructResultRefreshTreeData == null) {
                return;
            }
            String treeVersion = queryStructResultRefreshTreeData.getTreeVersion();
            if (treeVersion.equals(this.mTree.getTreeVersion())) {
                ConfigManager.getInstance().getLogAdapter().log(1, TAG, "TreeInfo Refresh success treeVersion == remote treeVersion");
            } else {
                ArrayList arrayList = new ArrayList();
                if (queryStructResultRefreshTreeData.getNodeList() != null) {
                    arrayList.addAll(queryStructResultRefreshTreeData.getNodeList());
                }
                if (!arrayList.isEmpty()) {
                    this.mTree.build(queryStructResultRefreshTreeData.getTreeVersion(), arrayList);
                    executeImpl(Task.obtain(7), null, callContext);
                }
                Event event = new Event();
                event.type = EventTypeEnum.TREE_VERSION_UPDATE.name();
                event.content = treeVersion;
                postEvent(event);
            }
        } finally {
            if (this.initStatus == 1) {
                this.initStatus = (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged() && this.mTree.getTreeVersion() == null) ? 0 : 2;
            }
            unlockWrite();
        }
    }

    public QueryStructResult refreshTreeData(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576787195")) {
            return (QueryStructResult) iSurgeon.surgeon$dispatch("1576787195", new Object[]{this, callContext});
        }
        String strRefresh = this.mNodeRepository.refresh(callContext, true ^ Env.isSeller());
        if (strRefresh == null) {
            ConfigManager.getInstance().getLogAdapter().log(4, TAG, "TreeInfo Refresh failed: treeVersion == null");
            return null;
        }
        QueryStructResult queryStructResultListNode = this.mNodeRepository.listNode(strRefresh, callContext);
        if (queryStructResultListNode != null) {
            return queryStructResultListNode;
        }
        ConfigManager.getInstance().getLogAdapter().log(4, TAG, "TreeInfo Refresh failed: listNode == null");
        return null;
    }

    public void restart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446408631")) {
            iSurgeon.surgeon$dispatch("1446408631", new Object[]{this});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.msgboxtree.engine.TreeEngineImpl.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1120593439")) {
                        iSurgeon2.surgeon$dispatch("1120593439", new Object[]{this});
                    } else {
                        TreeEngineImpl treeEngineImpl = TreeEngineImpl.this;
                        treeEngineImpl.refreshImpl(CallContext.obtain(treeEngineImpl.mIdentifier));
                    }
                }
            });
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387997830")) {
            iSurgeon.surgeon$dispatch("387997830", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void setExternalProvider(TreeExternalProvider treeExternalProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924246406")) {
            iSurgeon.surgeon$dispatch("924246406", new Object[]{this, treeExternalProvider});
        } else {
            this.mExternalProvider = treeExternalProvider;
            this.mTree.setExternalProvider(treeExternalProvider);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public void setHandlerList(int i, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183554639")) {
            iSurgeon.surgeon$dispatch("-1183554639", new Object[]{this, Integer.valueOf(i), map, list});
        } else {
            this.mTreeExecutor.setHandlerList(i, map, list);
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91045572")) {
            iSurgeon.surgeon$dispatch("91045572", new Object[]{this});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.msgboxtree.engine.TreeEngineImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1413996446")) {
                        iSurgeon2.surgeon$dispatch("1413996446", new Object[]{this});
                    } else {
                        TreeEngineImpl.this.tryInit();
                    }
                }
            });
        }
    }

    @Deprecated
    public boolean tryInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754152159")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1754152159", new Object[]{this})).booleanValue();
        }
        if (this.initStatus != 2) {
            synchronized (this) {
                try {
                    if (this.initStatus == 0) {
                        this.initStatus = 1;
                        refreshImpl(CallContext.obtain(this.mIdentifier));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.mTree.getTreeVersion() != null;
    }

    @Deprecated
    public void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730975254")) {
            iSurgeon.surgeon$dispatch("-1730975254", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Deprecated
    public void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196729547")) {
            iSurgeon.surgeon$dispatch("1196729547", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    public TreeEngineImpl(String str, boolean z, NodeRepository nodeRepository) {
        this.initStatus = 0;
        this.mDefaultScheduler = new DefaultScheduler();
        this.mIdentifier = str;
        this.mAsyncFlag = z;
        this.mNodeRepository = nodeRepository;
        this.mTree = new TreeImpl(this.mExternalProvider);
        this.mTreeExecutor = new TreeExecutorImpl(this.mIdentifier, z);
        this.mReadWriteLock = new ReentrantReadWriteLock();
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeExecutor
    public <T> void execute(Task task, TaskObserver<T> taskObserver, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813128017")) {
            iSurgeon.surgeon$dispatch("813128017", new Object[]{this, task, taskObserver, callContext});
        } else {
            execute(task, taskObserver, null, 30000L, callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public void setHandlerList(int i, String str, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895600615")) {
            iSurgeon.surgeon$dispatch("895600615", new Object[]{this, Integer.valueOf(i), str, map, list});
        } else {
            this.mTreeExecutor.setHandlerList(i, str, map, list);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeExecutor
    public <T> void execute(Task task, TaskObserver<T> taskObserver, long j, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357138147")) {
            iSurgeon.surgeon$dispatch("1357138147", new Object[]{this, task, taskObserver, Long.valueOf(j), callContext});
        } else {
            execute(task, taskObserver, null, j, callContext);
        }
    }

    public <T> void execute(final Task task, final TaskObserver<T> taskObserver, Scheduler scheduler, long j, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133469521")) {
            iSurgeon.surgeon$dispatch("-2133469521", new Object[]{this, task, taskObserver, scheduler, Long.valueOf(j), callContext});
            return;
        }
        if (this.mAsyncFlag) {
            if (scheduler == null) {
                scheduler = this.mDefaultScheduler;
            }
            scheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.msgboxtree.engine.TreeEngineImpl.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "533787425")) {
                        iSurgeon2.surgeon$dispatch("533787425", new Object[]{this});
                        return;
                    }
                    TreeEngineImpl.this.tryInit();
                    TreeEngineImpl.this.lockRead();
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        TreeEngineImpl.this.executeImpl(task, taskObserver, callContext);
                        MessageLog.d(TreeEngineImpl.TAG, "task execute time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", task = " + task);
                    } finally {
                        TreeEngineImpl.this.unlockRead();
                    }
                }
            });
        } else {
            tryInit();
            lockRead();
            try {
                executeImpl(task, taskObserver, callContext);
            } finally {
                unlockRead();
            }
        }
    }
}
