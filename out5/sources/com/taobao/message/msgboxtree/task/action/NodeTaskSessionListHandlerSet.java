package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.Login;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.engine.dispatch.ChildDispatcher;
import com.taobao.message.msgboxtree.remote.SyncItem;
import com.taobao.message.msgboxtree.repository.InitSessionResult;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.InitNodePageHelper;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.db.dao.SessionDaoWrapper;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeTaskSessionListHandlerSet {
    private static final String TAG = "NodeTaskSessionListHandlerSet";

    public static class InitSessionListTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String identifier;
        private int limit;
        ChildDispatcher mChildDispatcher = new ChildDispatcher() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskSessionListHandlerSet.InitSessionListTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
            public BaseDispatcher.Merger getMerger(Task task) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1861524996") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("-1861524996", new Object[]{this, task}) : new BaseDispatcher.AutoListMerger();
            }
        };
        public NodeRepository mNodeRepository;

        public InitSessionListTaskHandler(String str, NodeRepository nodeRepository, int i) {
            this.identifier = str;
            this.mNodeRepository = nodeRepository;
            this.limit = i;
        }

        private boolean isSupportInitNode(Task task) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1375801013")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1375801013", new Object[]{this, task})).booleanValue();
            }
            if (NodeConstant.IM_NODE_CODE.equals(task.getTarget())) {
                return Login.isLogin(this.identifier) || task.getTree().getNode(task.getTarget()).isNeedInit();
            }
            return task.getTree().getNode(task.getTarget()).isNeedInit();
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(final Task task, final TaskObserver taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1443694180")) {
                iSurgeon.surgeon$dispatch("-1443694180", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            if (isSupportInitNode(task)) {
                InitSessionResult initSessionResultInitSessionList = this.mNodeRepository.initSessionList(-1L, Env.pageSize(), ConfigManager.getInstance().getLoginAdapter().getAccountType(this.identifier), SessionDaoWrapper.SESSION_TAG_STICKY);
                if (initSessionResultInitSessionList == null) {
                    ConfigManager.getInstance().getLogAdapter().log(4, NodeTaskSessionListHandlerSet.TAG, "Execute isNeedInit failed:result is null");
                    if (taskObserver != null) {
                        taskObserver.onError(ErrorCode.INIT_NODE_ERROR, "init result is null", callContext);
                        return;
                    }
                    return;
                }
                InitNodePageHelper.putInitNodeCursor(this.identifier, task.getTarget(), initSessionResultInitSessionList.getNextStartTime());
                InitNodePageHelper.putInitNodeNextFromSessionList(this.identifier, task.getTarget(), initSessionResultInitSessionList.getNextFromSessionList());
                ConfigManager.getInstance().getLogAdapter().log(1, NodeTaskSessionListHandlerSet.TAG, "Execute isNeedInit success");
                if (taskObserver != null) {
                    taskObserver.onData(initSessionResultInitSessionList.getSyncData(), new DataInfo(1));
                }
            }
            this.mChildDispatcher.execute(task, new TaskObserver<List<SyncItem>>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskSessionListHandlerSet.InitSessionListTaskHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-669256221")) {
                        iSurgeon2.surgeon$dispatch("-669256221", new Object[]{this});
                    } else {
                        executeContext.invoke(Task.obtain(7, task.getTree(), task.getTarget()), new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskSessionListHandlerSet.InitSessionListTaskHandler.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onCompleted() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "2096863792")) {
                                    iSurgeon3.surgeon$dispatch("2096863792", new Object[]{this});
                                    return;
                                }
                                TaskObserver taskObserver2 = taskObserver;
                                if (taskObserver2 != null) {
                                    taskObserver2.onCompleted();
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onData(Object obj, DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-922294493")) {
                                    iSurgeon3.surgeon$dispatch("-922294493", new Object[]{this, obj, dataInfo});
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1476155395")) {
                                    iSurgeon3.surgeon$dispatch("1476155395", new Object[]{this, str, str2, obj});
                                    return;
                                }
                                TaskObserver taskObserver2 = taskObserver;
                                if (taskObserver2 != null) {
                                    taskObserver2.onCompleted();
                                }
                            }
                        }, callContext);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1492500726")) {
                        iSurgeon2.surgeon$dispatch("1492500726", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<SyncItem> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1004690721")) {
                        iSurgeon2.surgeon$dispatch("1004690721", new Object[]{this, list, dataInfo});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(list, dataInfo);
                    }
                }
            }, executeContext, callContext);
        }
    }

    public static class InitSessionPageTaskHandler implements TaskHandler<ListData, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String identifier;
        private NodeRepository mNodeRepository;

        public InitSessionPageTaskHandler(String str, NodeRepository nodeRepository) {
            this.identifier = str;
            this.mNodeRepository = nodeRepository;
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<ListData> task, final TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1215663541")) {
                iSurgeon.surgeon$dispatch("-1215663541", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            long initNodeCursor = InitNodePageHelper.getInitNodeCursor(this.identifier, task.getTarget());
            String initNodeNextFromSessionList = InitNodePageHelper.getInitNodeNextFromSessionList(this.identifier, task.getTarget());
            int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(this.identifier);
            if (initNodeCursor <= 0) {
                initNodeCursor = task.getData().getCursor();
            }
            long j = initNodeCursor;
            if (TextUtils.isEmpty(initNodeNextFromSessionList)) {
                initNodeNextFromSessionList = "default";
            }
            String str = initNodeNextFromSessionList;
            if (j <= 0) {
                taskObserver.onCompleted();
                return;
            }
            InitSessionResult initSessionResultInitSessionList = this.mNodeRepository.initSessionList(j, Env.pageSize(), accountType, str);
            if (initSessionResultInitSessionList == null) {
                taskObserver.onError("-1", "initNode fail", null);
                ConfigManager.getInstance().getLogAdapter().log(4, NodeTaskSessionListHandlerSet.TAG, "init Page success failed:result is null");
            } else {
                InitNodePageHelper.putInitNodeCursor(this.identifier, task.getTarget(), initSessionResultInitSessionList.getNextStartTime());
                InitNodePageHelper.putInitNodeNextFromSessionList(this.identifier, task.getTarget(), initSessionResultInitSessionList.getNextFromSessionList());
                ConfigManager.getInstance().getLogAdapter().log(1, NodeTaskSessionListHandlerSet.TAG, "init Page success");
                executeContext.invoke(Task.obtain(7, task.getTree(), task.getTarget()), new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.NodeTaskSessionListHandlerSet.InitSessionPageTaskHandler.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "944215953")) {
                            iSurgeon2.surgeon$dispatch("944215953", new Object[]{this});
                        } else {
                            taskObserver.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1612737412")) {
                            iSurgeon2.surgeon$dispatch("1612737412", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str2, String str3, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "514153252")) {
                            iSurgeon2.surgeon$dispatch("514153252", new Object[]{this, str2, str3, obj});
                        } else {
                            taskObserver.onError(str2, str3, obj);
                        }
                    }
                }, callContext);
            }
        }
    }

    private NodeTaskSessionListHandlerSet() {
    }
}
