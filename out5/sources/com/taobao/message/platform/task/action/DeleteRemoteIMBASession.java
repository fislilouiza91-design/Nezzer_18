package com.taobao.message.platform.task.action;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.platform.mtop.deletesession.MtopDeleteRemoteIMBASessionRequest;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DeleteRemoteIMBASession implements TaskHandler<Object, ContentNode>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(@Nullable TaskObserver taskObserver, @Nullable String str, @Nullable String str2, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909261251")) {
            iSurgeon.surgeon$dispatch("-909261251", new Object[]{this, taskObserver, str, str2, obj});
        } else if (taskObserver != null) {
            taskObserver.onError(str, str2, obj);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851905230")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1851905230", new Object[]{this, node})).booleanValue();
        }
        return node != null && node.isSessionNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, final TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644064813")) {
            iSurgeon.surgeon$dispatch("-644064813", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<ContentNode>() { // from class: com.taobao.message.platform.task.action.DeleteRemoteIMBASession.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private ContentNode mContentNode;
                private DataInfo mDesc;
                private boolean mIsIMBASession;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1356970215")) {
                        iSurgeon2.surgeon$dispatch("-1356970215", new Object[]{this});
                        return;
                    }
                    if (!this.mIsIMBASession) {
                        TaskObserver taskObserver2 = taskObserver;
                        if (taskObserver2 != null) {
                            taskObserver2.onCompleted();
                            return;
                        }
                        return;
                    }
                    ContentNode contentNode = this.mContentNode;
                    if (contentNode == null || !contentNode.isSessionNode()) {
                        DeleteRemoteIMBASession.this.handleError(taskObserver, "invalid-call", null, null);
                        return;
                    }
                    MtopDeleteRemoteIMBASessionRequest mtopDeleteRemoteIMBASessionRequest = new MtopDeleteRemoteIMBASessionRequest();
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(SessionCodeConverter.getSessionId(this.mContentNode.getDataCode()));
                    mtopDeleteRemoteIMBASessionRequest.setSessionIdList(arrayList);
                    ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mtopDeleteRemoteIMBASessionRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.platform.task.action.DeleteRemoteIMBASession.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void onResult(int i, Map<String, Object> map) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1706268990")) {
                                iSurgeon3.surgeon$dispatch("1706268990", new Object[]{this, Integer.valueOf(i), map});
                                return;
                            }
                            if (200 == i) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                TaskObserver taskObserver3 = taskObserver;
                                if (taskObserver3 != null) {
                                    taskObserver3.onData(anonymousClass1.mContentNode, AnonymousClass1.this.mDesc);
                                    taskObserver.onCompleted();
                                    return;
                                }
                                return;
                            }
                            if (map == null || map.isEmpty()) {
                                AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                                DeleteRemoteIMBASession.this.handleError(taskObserver, "UN-KNOW", null, null);
                            } else {
                                String strValueOf = String.valueOf(map.get("responseCode"));
                                AnonymousClass1 anonymousClass3 = AnonymousClass1.this;
                                DeleteRemoteIMBASession.this.handleError(taskObserver, strValueOf, null, null);
                            }
                        }
                    });
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-281405268")) {
                        iSurgeon2.surgeon$dispatch("-281405268", new Object[]{this, str, str2, obj});
                    } else {
                        DeleteRemoteIMBASession.this.handleError(taskObserver, str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ContentNode contentNode, DataInfo dataInfo) {
                    TaskObserver taskObserver2;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "878296751")) {
                        iSurgeon2.surgeon$dispatch("878296751", new Object[]{this, contentNode, dataInfo});
                        return;
                    }
                    this.mContentNode = contentNode;
                    this.mDesc = dataInfo;
                    if (contentNode != null && contentNode.isSessionNode() && (this.mContentNode.getEntityData() instanceof Session)) {
                        this.mIsIMBASession = ((Session) contentNode.getEntityData()).getType() == 1000;
                    }
                    if (this.mIsIMBASession || (taskObserver2 = taskObserver) == null) {
                        return;
                    }
                    taskObserver2.onData(contentNode, dataInfo);
                }
            });
        }
    }
}
