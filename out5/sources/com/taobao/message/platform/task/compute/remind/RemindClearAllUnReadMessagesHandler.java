package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.platform.service.impl.IEventPoster;
import com.taobao.message.platform.service.impl.action.clearmessagesunread.ClearMessageUnReadAction;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearAllUnReadMessagesHandler implements NodeCheckable, IEventPoster, TaskHandler<ListData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String TAG = "RemindClearAllUnRead";
    FolderRepository folderRepository;
    private String mComputeProperty;
    private String mIdentifier;
    private MessageDatasource mMessageDataSource;
    private SessionDatasource mSessionDataSource;
    MessageBoxTree messageBoxTree;
    NodeRepository nodeRepository;

    public RemindClearAllUnReadMessagesHandler(String str, String str2) {
    }

    private synchronized void postEventImpl(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059410426")) {
            iSurgeon.surgeon$dispatch("2059410426", new Object[]{this, event});
        } else {
            CallContext.obtain(this.mIdentifier);
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(event);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939663468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1939663468", new Object[]{this, node})).booleanValue();
        }
        return true;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<ListData> task, final TaskObserver<Object> taskObserver, ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444529741")) {
            iSurgeon.surgeon$dispatch("1444529741", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<Object>() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearAllUnReadMessagesHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "733429139")) {
                        iSurgeon2.surgeon$dispatch("733429139", new Object[]{this});
                        return;
                    }
                    Code dataCode = task.getTree().getNode(task.getTarget()).getDataCode();
                    final RemindClearAllUnReadMessagesHandler remindClearAllUnReadMessagesHandler = RemindClearAllUnReadMessagesHandler.this;
                    Objects.toString(dataCode);
                    CallContext callContext2 = callContext;
                    if (callContext2 == null) {
                        Env.isDebug();
                        TaskObserver taskObserver2 = taskObserver;
                        if (taskObserver2 != null) {
                            taskObserver2.onError("error-1", "callContext==null", null);
                            return;
                        }
                        return;
                    }
                    RemindClearAllUnReadMessagesHandler.this.mIdentifier = callContext2.getIdentifier();
                    RemindClearAllUnReadMessagesHandler.this.mSessionDataSource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, RemindClearAllUnReadMessagesHandler.this.mIdentifier);
                    RemindClearAllUnReadMessagesHandler.this.mMessageDataSource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, RemindClearAllUnReadMessagesHandler.this.mIdentifier);
                    RemindClearAllUnReadMessagesHandler.this.messageBoxTree = (MessageBoxTree) Module.getInstance().get(MessageBoxTree.class, RemindClearAllUnReadMessagesHandler.this.mIdentifier);
                    RemindClearAllUnReadMessagesHandler.this.folderRepository = (FolderRepository) Module.getInstance().get(FolderRepository.class, RemindClearAllUnReadMessagesHandler.this.mIdentifier);
                    RemindClearAllUnReadMessagesHandler.this.nodeRepository = (NodeRepository) Module.getInstance().get(NodeRepository.class, RemindClearAllUnReadMessagesHandler.this.mIdentifier);
                    if (RemindClearAllUnReadMessagesHandler.this.mMessageDataSource != null) {
                        RemindClearAllUnReadMessagesHandler.this.mMessageDataSource.getUnReadMessageByCode(dataCode, new GetResultListener<List<Message>, Object>() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearAllUnReadMessagesHandler.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "61614003")) {
                                    iSurgeon3.surgeon$dispatch("61614003", new Object[]{this, str, str2, obj});
                                    return;
                                }
                                Env.isDebug();
                                TaskObserver taskObserver3 = taskObserver;
                                if (taskObserver3 != null) {
                                    taskObserver3.onError(str, str2, obj);
                                }
                            }

                            public void onSuccess(List<Message> list, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "118978357")) {
                                    iSurgeon3.surgeon$dispatch("118978357", new Object[]{this, list, obj});
                                    return;
                                }
                                if (list == null) {
                                    Env.isDebug();
                                }
                                list.size();
                                String str = RemindClearAllUnReadMessagesHandler.this.mIdentifier;
                                MessageDatasource messageDatasource = RemindClearAllUnReadMessagesHandler.this.mMessageDataSource;
                                RemindClearAllUnReadMessagesHandler remindClearAllUnReadMessagesHandler2 = RemindClearAllUnReadMessagesHandler.this;
                                MessageBoxTree messageBoxTree = remindClearAllUnReadMessagesHandler2.messageBoxTree;
                                SessionDatasource sessionDatasource = remindClearAllUnReadMessagesHandler2.mSessionDataSource;
                                RemindClearAllUnReadMessagesHandler remindClearAllUnReadMessagesHandler3 = RemindClearAllUnReadMessagesHandler.this;
                                new ClearMessageUnReadAction(str, messageDatasource, messageBoxTree, sessionDatasource, remindClearAllUnReadMessagesHandler3.folderRepository, remindClearAllUnReadMessagesHandler3.nodeRepository, remindClearAllUnReadMessagesHandler).execute(list, null, null, null, callContext);
                                TaskObserver taskObserver3 = taskObserver;
                                if (taskObserver3 != null) {
                                    taskObserver3.onCompleted();
                                }
                            }
                        }, callContext);
                        return;
                    }
                    TaskObserver taskObserver3 = taskObserver;
                    if (taskObserver3 != null) {
                        taskObserver3.onError("error-1", "mMessageDataSource==null", null);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1032724602")) {
                        iSurgeon2.surgeon$dispatch("-1032724602", new Object[]{this, obj, dataInfo});
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-189416282")) {
                        iSurgeon2.surgeon$dispatch("-189416282", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.platform.service.impl.IEventPoster
    public <T> void postMessageUpdateEvent(String str, boolean z, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282978840")) {
            iSurgeon.surgeon$dispatch("1282978840", new Object[]{this, str, Boolean.valueOf(z), t});
            return;
        }
        Event event = new Event();
        event.arg1 = Boolean.valueOf(z);
        event.type = EventType.MessageChangedTypeUpdate.name();
        event.name = str;
        if (t != null) {
            event.content = t;
        }
        postEventImpl(event);
    }

    @Override // com.taobao.message.platform.service.impl.IEventPoster
    public <T> void postNodeUpdateNonReadEvent(String str, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967832924")) {
            iSurgeon.surgeon$dispatch("967832924", new Object[]{this, str, t});
        }
    }
}
