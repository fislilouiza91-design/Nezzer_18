package com.taobao.message.platform.dataprovider;

import android.taobao.windvane.jsbridge.c;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener2;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.DefalutScheduler;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.monitor.trace.impl.Tracer;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.action.data.AddMessageData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.platform.PlatformTaskType;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.platform.task.compute.remind.data.RemindClearData;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDataProvider implements EventListener, IDataProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int PAGE_SIZE = 15;
    private static final String TAG = "MessageDataProvider";
    private EventListener mEventListener;
    private String mIdentifier;
    private k<MessageDO> mMessageWrapperList;
    private Map<Code, Code> mNodeCode2WrapperCodeMap;
    private NodeDataProvider mNodeDataProvider;
    private k<MessageWrapper> mNodeList;
    private Scheduler mScheduler;
    private ObserverListBinder<MessageWrapper, MessageDO> observerListBinder;

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$11, reason: invalid class name */
    public class AnonymousClass11 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ List val$updateMessage;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$11$1, reason: invalid class name */
        public class AnonymousClass1 implements TaskObserver<List<ContentNode>> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public AnonymousClass1() {
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "320087835")) {
                    iSurgeon.surgeon$dispatch("320087835", new Object[]{this});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1292776494")) {
                    iSurgeon.surgeon$dispatch("1292776494", new Object[]{this, str, str2, obj});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1413938087")) {
                    iSurgeon.surgeon$dispatch("-1413938087", new Object[]{this, list, dataInfo});
                } else {
                    MessageDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.11.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1692241921")) {
                                iSurgeon2.surgeon$dispatch("-1692241921", new Object[]{this});
                                return;
                            }
                            List list2 = list;
                            if (list2 == null || list2.isEmpty()) {
                                return;
                            }
                            MessageDataProvider.this.mNodeDataProvider.updateData(list);
                            MessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.11.1.1.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-2093674428")) {
                                        iSurgeon3.surgeon$dispatch("-2093674428", new Object[]{this});
                                    } else {
                                        MessageDataProvider.this.postUpdateMessageEvent(true);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }

        public AnonymousClass11(List list, CallContext callContext) {
            this.val$updateMessage = list;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1142771860")) {
                iSurgeon.surgeon$dispatch("-1142771860", new Object[]{this, str, str2, r7});
            } else if (Env.isDebug()) {
                throw new IllegalStateException(a.a(str, ": ", str2));
            }
        }

        public void onSuccess(Code code, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-330622580")) {
                iSurgeon.surgeon$dispatch("-330622580", new Object[]{this, code, r7});
                return;
            }
            EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(2);
            eventNodeData.setContentList(this.val$updateMessage);
            Task taskObtain = Task.obtain(13, code, eventNodeData);
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier);
            if (treeEngine == null) {
                return;
            }
            treeEngine.execute(taskObtain, new AnonymousClass1(), this.val$callContext);
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$12, reason: invalid class name */
    public class AnonymousClass12 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ boolean val$notify;
        final /* synthetic */ List val$updateMessage;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$12$1, reason: invalid class name */
        public class AnonymousClass1 implements TaskObserver<List<ContentNode>> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public AnonymousClass1() {
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-524384036")) {
                    iSurgeon.surgeon$dispatch("-524384036", new Object[]{this});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1046463407")) {
                    iSurgeon.surgeon$dispatch("1046463407", new Object[]{this, str, str2, obj});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1799304870")) {
                    iSurgeon.surgeon$dispatch("-1799304870", new Object[]{this, list, dataInfo});
                    return;
                }
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                if (anonymousClass12.val$notify) {
                    MessageDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.12.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-338932224")) {
                                iSurgeon2.surgeon$dispatch("-338932224", new Object[]{this});
                                return;
                            }
                            List list2 = list;
                            if (list2 == null || list2.isEmpty()) {
                                return;
                            }
                            MessageDataProvider.this.mNodeDataProvider.updateData(list);
                            MessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.12.1.1.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "191189027")) {
                                        iSurgeon3.surgeon$dispatch("191189027", new Object[]{this});
                                    } else {
                                        MessageDataProvider.this.postUpdateMessageEvent(true);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }

        public AnonymousClass12(List list, boolean z, CallContext callContext) {
            this.val$updateMessage = list;
            this.val$notify = z;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "161621869")) {
                iSurgeon.surgeon$dispatch("161621869", new Object[]{this, str, str2, r7});
            } else if (Env.isDebug()) {
                throw new IllegalStateException(a.a(str, ": ", str2));
            }
        }

        public void onSuccess(Code code, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2001136149")) {
                iSurgeon.surgeon$dispatch("-2001136149", new Object[]{this, code, r7});
                return;
            }
            EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(2);
            eventNodeData.setContentList(this.val$updateMessage);
            Task taskObtain = Task.obtain(17, code, eventNodeData);
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier);
            if (treeEngine == null) {
                return;
            }
            treeEngine.execute(taskObtain, new AnonymousClass1(), this.val$callContext);
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$5, reason: invalid class name */
    public class AnonymousClass5 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ String val$chainId;
        final /* synthetic */ List val$messageDOs;
        final /* synthetic */ int val$type;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.MessageDataProvider$5$1, reason: invalid class name */
        public class AnonymousClass1 implements TaskObserver<List<ContentNode>> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private volatile List<ContentNode> sendNode = null;
            final /* synthetic */ CallContext val$callContext;
            final /* synthetic */ Task val$task;

            public AnonymousClass1(CallContext callContext, Task task) {
                this.val$callContext = callContext;
                this.val$task = task;
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "702278664")) {
                    iSurgeon.surgeon$dispatch("702278664", new Object[]{this});
                    return;
                }
                MessageLog.i(MessageDataProvider.TAG, "sendOnComplete");
                Task task = this.val$task;
                if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                    return;
                }
                ImMonitorTrackUtil.trackChainCostTime("constant_send_message", this.val$task.getTaskId());
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "245859291")) {
                    iSurgeon.surgeon$dispatch("245859291", new Object[]{this, str, str2, obj});
                } else {
                    MessageLog.e(MessageDataProvider.TAG, new Object[]{str, str2});
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_send_message", false, str, str2, this.val$task.getTaskId());
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1576188806")) {
                    iSurgeon.surgeon$dispatch("1576188806", new Object[]{this, list, dataInfo});
                } else {
                    MessageDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.5.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: Code duplicated, block: B:19:0x0050  */
                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1325364180")) {
                                iSurgeon2.surgeon$dispatch("-1325364180", new Object[]{this});
                                return;
                            }
                            if (list != null) {
                                if (AnonymousClass1.this.sendNode == null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (AnonymousClass5.this.val$type == 0) {
                                        anonymousClass1.sendNode = list;
                                        if (!MessageDataProvider.this.mNodeDataProvider.addData(list, FetchType.FetchTypeNew) && Env.isDebug()) {
                                            throw new IllegalStateException("NodeDataProvider.addData failed");
                                        }
                                    } else {
                                        MessageDataProvider.this.mNodeDataProvider.updateData(list);
                                    }
                                } else {
                                    MessageDataProvider.this.mNodeDataProvider.updateData(list);
                                }
                                MessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.5.1.1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                    public void notifyDataSetChanged() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "-796953481")) {
                                            iSurgeon3.surgeon$dispatch("-796953481", new Object[]{this});
                                            return;
                                        }
                                        if (MessageDataProvider.this.mEventListener != null) {
                                            Event event = new Event();
                                            ArrayList arrayList = new ArrayList();
                                            for (ContentNode contentNode : list) {
                                                if (contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                                                    arrayList.add(MessageConverter.convertMessageToMessageDO((Message) contentNode.getEntityData(), AnonymousClass1.this.val$callContext));
                                                }
                                            }
                                            event.content = arrayList;
                                            event.type = EventType.MessageChangedTypeUpdate.name();
                                            event.name = PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME;
                                            MessageDataProvider.this.mEventListener.onEvent(event);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }

        public AnonymousClass5(List list, int i, String str) {
            this.val$messageDOs = list;
            this.val$type = i;
            this.val$chainId = str;
        }

        public void onError(String str, String str2, Void r9) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439227289")) {
                iSurgeon.surgeon$dispatch("1439227289", new Object[]{this, str, str2, r9});
            } else {
                MessageLog.e(MessageDataProvider.TAG, new Object[]{str, str2});
                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_send_message", false, str, str2, this.val$chainId);
            }
        }

        public void onSuccess(Code code, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1436721215")) {
                iSurgeon.surgeon$dispatch("1436721215", new Object[]{this, code, r7});
                return;
            }
            CallContext callContextObtain = CallContext.obtain(MessageDataProvider.this.mIdentifier);
            for (MessageDO messageDO : this.val$messageDOs) {
                if (messageDO.conversationCode == null) {
                    messageDO.conversationCode = code;
                }
            }
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier);
            if (treeEngine == null) {
                return;
            }
            Node node = treeEngine.getTree().getNode(((MessageDO) this.val$messageDOs.get(0)).conversationCode);
            if (node != null && node.getDataCode() != null) {
                Iterator it = this.val$messageDOs.iterator();
                while (it.hasNext()) {
                    ((MessageDO) it.next()).conversationCode = node.getDataCode();
                }
            }
            AddMessageData addMessageData = new AddMessageData();
            addMessageData.setMessages(MessageConverter.listConvertMessageDOToMessage(this.val$messageDOs, callContextObtain));
            addMessageData.setType(this.val$type);
            Task taskObtain = Task.obtain(8, code, addMessageData);
            taskObtain.setTaskId(this.val$chainId);
            treeEngine.execute(taskObtain, new AnonymousClass1(callContextObtain, taskObtain), callContextObtain);
        }
    }

    public MessageDataProvider(String str, IChatInfo iChatInfo, int i) {
        this(str, iChatInfo, i, new DefalutScheduler());
    }

    private void clearRemind() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859977500")) {
            iSurgeon.surgeon$dispatch("-1859977500", new Object[]{this});
            return;
        }
        final String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "134833560")) {
                    iSurgeon2.surgeon$dispatch("134833560", new Object[]{this, str, str2, r7});
                } else {
                    if (TextUtils.isEmpty(chainId)) {
                        return;
                    }
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_reminder", false, str, android.taobao.windvane.embed.a.c("Get Node Fail:", str2), chainId);
                }
            }

            public void onSuccess(Code code, Void r8) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1187732512")) {
                    iSurgeon2.surgeon$dispatch("-1187732512", new Object[]{this, code, r8});
                    return;
                }
                RemindClearData remindClearData = new RemindClearData();
                HashMap map = new HashMap(1);
                remindClearData.setCursorMap(map);
                map.put(2, -1L);
                final Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_CLEAR_REMIND, code, remindClearData);
                taskObtain.setTaskId(chainId);
                TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier);
                if (treeEngine == null) {
                    return;
                }
                treeEngine.execute(taskObtain, new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.4.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1546750535")) {
                            iSurgeon3.surgeon$dispatch("1546750535", new Object[]{this});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainCostTime("constant_clear_reminder", taskObtain.getTaskId());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2049009606")) {
                            iSurgeon3.surgeon$dispatch("-2049009606", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "492172378")) {
                            iSurgeon3.surgeon$dispatch("492172378", new Object[]{this, str, str2, obj});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_reminder", false, str, str2, taskObtain.getTaskId());
                    }
                }, CallContext.obtain(MessageDataProvider.this.mIdentifier));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postDeleteMessageEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307944770")) {
            iSurgeon.surgeon$dispatch("-1307944770", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Event event = new Event();
        event.type = EventType.MessageChangedTypeDelete.name();
        event.name = PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME;
        event.content = Boolean.valueOf(z);
        EventListener eventListener = this.mEventListener;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postUpdateMessageEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211756580")) {
            iSurgeon.surgeon$dispatch("-1211756580", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Event event = new Event();
        event.type = EventType.MessageChangedTypeUpdate.name();
        event.name = PlatformEventConstants.MESSAGE_UPDATE_EVENT_NAME;
        event.content = Boolean.valueOf(z);
        EventListener eventListener = this.mEventListener;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printSpanInfo(IMSpan iMSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590065440")) {
            iSurgeon.surgeon$dispatch("-1590065440", new Object[]{this, iMSpan});
        } else if (Env.isDebug()) {
            MessageLog.d(TAG, "printSpanInfo: " + iMSpan);
        }
    }

    private void recallRemoteMsg(List<Code> list, IResultListener iResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858512359")) {
            iSurgeon.surgeon$dispatch("858512359", new Object[]{this, list, iResultListener});
            return;
        }
        if (list == null || list.size() == 0) {
            return;
        }
        MsgKitMonitor.putMonitorInCache(MsgKitMonitor.getChainId());
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Code code : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO = (MessageDO) this.mMessageWrapperList.get(i);
                if (code.equals(messageDO.messageCode)) {
                    arrayList.add(Integer.valueOf(i));
                    arrayList2.add(MessageConverter.convertMessageDOToMessage(messageDO, callContextObtain));
                    break;
                }
            }
        }
        if (arrayList2.size() == 0) {
            return;
        }
        HashMap mapA = c.a("apiVersion", "1.0", MonitorContants.MonitorConstantsCallName, (String) androidx.appcompat.graphics.drawable.a.b("im_chat_recall_message"));
        Boolean bool = Boolean.TRUE;
        mapA.put("needEcode", bool);
        mapA.put("needSession", bool);
        mapA.put("requestMode", MtopConnection.REQ_MODE_POST);
        JSONObject jSONObject = new JSONObject();
        ((Message) arrayList2.get(0)).getSessionCode().getId();
        jSONObject.put(ChannelConstants.SESSION_VIEW_ID_INTENT_KEY, ((Message) arrayList2.get(0)).getSessionCode().getId());
        jSONObject.put("messageId", ((Message) arrayList2.get(0)).getMessageCode().getId());
        jSONObject.put("accessToken", Env.getMtopAccessToken());
        jSONObject.put("accessKey", Env.getMtopAccessKey());
        mapA.put("requestData", jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mapA, iResultListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Message> removeMessageFromScreen(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122000423")) {
            return (List) iSurgeon.surgeon$dispatch("-2122000423", new Object[]{this, list});
        }
        MsgKitMonitor.putMonitorInCache(MsgKitMonitor.getChainId());
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        final ArrayList arrayList = new ArrayList();
        Code code = null;
        for (Code code2 : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO = (MessageDO) this.mMessageWrapperList.get(i);
                if (code2.equals(messageDO.messageCode)) {
                    arrayList.add(MessageConverter.convertMessageDOToMessage(messageDO, callContextObtain));
                    code = messageDO.conversationCode;
                    break;
                }
            }
        }
        if (arrayList.size() > 0) {
            this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1957964758")) {
                        iSurgeon2.surgeon$dispatch("1957964758", new Object[]{this});
                    } else {
                        MessageDataProvider.this.mNodeDataProvider.removeData(ContentNodeBuilder.assembleMessageList(arrayList));
                        MessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.9.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "873941901")) {
                                    iSurgeon3.surgeon$dispatch("873941901", new Object[]{this});
                                } else {
                                    MessageDataProvider.this.postDeleteMessageEvent(true);
                                }
                            }
                        });
                    }
                }
            });
        }
        removeNodeChain(arrayList, code);
        return arrayList;
    }

    private void removeNodeChain(final List<Message> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869032369")) {
            iSurgeon.surgeon$dispatch("-1869032369", new Object[]{this, list, code});
            return;
        }
        final String chainId = MsgKitMonitor.getChainId();
        final CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        if (code == null) {
            int i = NodeConstant.TYPE_FOLDER;
        }
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1847801707")) {
                    iSurgeon2.surgeon$dispatch("1847801707", new Object[]{this, str, str2, r7});
                } else {
                    if (Env.isDebug()) {
                        throw new IllegalStateException(a.a(str, ": ", str2));
                    }
                    if (TextUtils.isEmpty(chainId)) {
                        return;
                    }
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_delete_message", false, str, str2, chainId);
                }
            }

            public void onSuccess(Code code2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1339890989")) {
                    iSurgeon2.surgeon$dispatch("1339890989", new Object[]{this, code2, r7});
                    return;
                }
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setType(2);
                eventNodeData.setContentList(list);
                final Task taskObtain = Task.obtain(5, NodeConstant.ROOT_NODE_CODE, eventNodeData);
                taskObtain.setTaskId(chainId);
                if (Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier) == null) {
                    return;
                }
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier)).execute(taskObtain, new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.10.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    List<ContentNode> delNode = new ArrayList();

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1164559706")) {
                            iSurgeon3.surgeon$dispatch("1164559706", new Object[]{this});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainCostTime("constant_delete_message", taskObtain.getTaskId());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1539089581")) {
                            iSurgeon3.surgeon$dispatch("1539089581", new Object[]{this, str, str2, obj});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_delete_message", false, str, str2, taskObtain.getTaskId());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(List<ContentNode> list2, DataInfo dataInfo) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1028571304")) {
                            iSurgeon3.surgeon$dispatch("-1028571304", new Object[]{this, list2, dataInfo});
                        } else if (list2 != null) {
                            this.delNode.clear();
                            this.delNode.addAll(list2);
                        }
                    }
                }, callContextObtain);
            }
        });
    }

    public void addDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232251506")) {
            iSurgeon.surgeon$dispatch("1232251506", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.addDataProviderHook(iDataProviderHook);
        }
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007369022")) {
            iSurgeon.surgeon$dispatch("-1007369022", new Object[]{this});
        } else {
            this.mNodeDataProvider.destory();
            clearRemind();
        }
    }

    public void enter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242421950")) {
            iSurgeon.surgeon$dispatch("242421950", new Object[]{this});
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public List<ContentNode> getDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1856393999") ? (List) iSurgeon.surgeon$dispatch("1856393999", new Object[]{this}) : this.mNodeDataProvider.getDataList();
    }

    public k<MessageDO> getObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001818667") ? (k) iSurgeon.surgeon$dispatch("-1001818667", new Object[]{this}) : this.mMessageWrapperList;
    }

    public void leave() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369047425")) {
            iSurgeon.surgeon$dispatch("-369047425", new Object[]{this});
        }
    }

    public void loadMoreV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340327456")) {
            iSurgeon.surgeon$dispatch("340327456", new Object[]{this, getFinalResultCacheListener, str, imOperationContext});
        } else {
            loadMoreV2(getFinalResultCacheListener, false, str, imOperationContext);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public void notifyDataSetChanged(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133993440")) {
            iSurgeon.surgeon$dispatch("-2133993440", new Object[]{this, list});
        } else {
            this.mNodeDataProvider.notifyDataSetChanged(list);
        }
    }

    public void onEvent(Event<?> event) {
        EventListener eventListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649767049")) {
            iSurgeon.surgeon$dispatch("-649767049", new Object[]{this, event});
            return;
        }
        if (TextUtils.equals(event.type, EventType.MessageChangedTypeNew.name()) && TextUtils.equals(event.name, "newMessageFromSync")) {
            List<ContentNode> list = (List) event.content;
            if (list == null || list.isEmpty()) {
                return;
            }
            CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
            ArrayList arrayList = new ArrayList();
            for (ContentNode contentNode : list) {
                if (contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                    arrayList.add(MessageConverter.convertMessageToMessageDO((Message) contentNode.getEntityData(), callContextObtain));
                }
            }
            Event eventObtain = Event.obtain(event.type, event.name, arrayList);
            EventListener eventListener2 = this.mEventListener;
            if (eventListener2 != null) {
                eventListener2.onEvent(eventObtain);
                return;
            }
            return;
        }
        if (TextUtils.equals(event.type, EventType.MessageChangedTypeUpdate.name()) && TextUtils.equals(event.name, PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME)) {
            EventListener eventListener3 = this.mEventListener;
            if (eventListener3 != null) {
                eventListener3.onEvent(event);
                return;
            }
            return;
        }
        if (TextUtils.equals(PlatformEventConstants.MESSAGE_LOCATE_MESSAGE_EVENT_NAME, event.name)) {
            EventListener eventListener4 = this.mEventListener;
            if (eventListener4 != null) {
                eventListener4.onEvent(event);
                return;
            }
            return;
        }
        if (!TextUtils.equals(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, event.name) || (eventListener = this.mEventListener) == null) {
            return;
        }
        eventListener.onEvent(event);
    }

    public void recall(@NonNull final List<Code> list, @Nullable final IRecallCallback iRecallCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484077897")) {
            iSurgeon.surgeon$dispatch("-1484077897", new Object[]{this, list, iRecallCallback});
        } else {
            recallRemoteMsg(list, new IResultListener() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onResult(int i, Map<String, Object> map) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1593398886")) {
                        iSurgeon2.surgeon$dispatch("1593398886", new Object[]{this, Integer.valueOf(i), map});
                        return;
                    }
                    if (i != 200) {
                        IRecallCallback iRecallCallback2 = iRecallCallback;
                        if (iRecallCallback2 != null) {
                            iRecallCallback2.onFailed();
                            return;
                        }
                        return;
                    }
                    MessageDataProvider.this.removeMessageFromScreen(list);
                    IRecallCallback iRecallCallback3 = iRecallCallback;
                    if (iRecallCallback3 != null) {
                        iRecallCallback3.onSuccess();
                    }
                }
            });
        }
    }

    public void remove(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691841633")) {
            iSurgeon.surgeon$dispatch("691841633", new Object[]{this, list});
            return;
        }
        final String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        final CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (Code code : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO = (MessageDO) this.mMessageWrapperList.get(i);
                if (code.equals(messageDO.messageCode)) {
                    arrayList.add(Integer.valueOf(i));
                    arrayList2.add(MessageConverter.convertMessageDOToMessage(messageDO, callContextObtain));
                    break;
                }
            }
        }
        this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1456793517")) {
                    iSurgeon2.surgeon$dispatch("-1456793517", new Object[]{this});
                } else {
                    MessageDataProvider.this.mNodeDataProvider.removeDataByIndex(arrayList);
                    MessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.6.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1638151536")) {
                                iSurgeon3.surgeon$dispatch("1638151536", new Object[]{this});
                            } else {
                                MessageDataProvider.this.postDeleteMessageEvent(true);
                            }
                        }
                    });
                }
            }
        });
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-246952549")) {
                    iSurgeon2.surgeon$dispatch("-246952549", new Object[]{this, str, str2, r7});
                } else {
                    if (Env.isDebug()) {
                        throw new IllegalStateException(a.a(str, ": ", str2));
                    }
                    if (TextUtils.isEmpty(chainId)) {
                        return;
                    }
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_delete_message", false, str, str2, chainId);
                }
            }

            public void onSuccess(Code code2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1904305923")) {
                    iSurgeon2.surgeon$dispatch("-1904305923", new Object[]{this, code2, r7});
                    return;
                }
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setType(2);
                eventNodeData.setContentList(arrayList2);
                final Task taskObtain = Task.obtain(5, NodeConstant.ROOT_NODE_CODE, eventNodeData);
                taskObtain.setTaskId(chainId);
                if (Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier) == null) {
                    return;
                }
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, MessageDataProvider.this.mIdentifier)).execute(taskObtain, new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.7.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    List<ContentNode> delNode = new ArrayList();

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-986665078")) {
                            iSurgeon3.surgeon$dispatch("-986665078", new Object[]{this});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainCostTime("constant_delete_message", taskObtain.getTaskId());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-246766883")) {
                            iSurgeon3.surgeon$dispatch("-246766883", new Object[]{this, str, str2, obj});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_delete_message", false, str, str2, taskObtain.getTaskId());
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(List<ContentNode> list2, DataInfo dataInfo) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "805455240")) {
                            iSurgeon3.surgeon$dispatch("805455240", new Object[]{this, list2, dataInfo});
                        } else if (list2 != null) {
                            this.delNode.clear();
                            this.delNode.addAll(list2);
                        }
                    }
                }, callContextObtain);
            }
        });
    }

    public void removeDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766314803")) {
            iSurgeon.surgeon$dispatch("-1766314803", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.removeDataProviderHook(iDataProviderHook);
        }
    }

    public void send(@NonNull List<MessageDO> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029441030")) {
            iSurgeon.surgeon$dispatch("1029441030", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        this.mNodeDataProvider.getNodeCode(new AnonymousClass5(list, i, chainId));
    }

    public void setAppendNewMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592091146")) {
            iSurgeon.surgeon$dispatch("-1592091146", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mNodeDataProvider.setAppendNewMode(i);
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103929162")) {
            iSurgeon.surgeon$dispatch("-1103929162", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629870860")) {
            iSurgeon.surgeon$dispatch("-629870860", new Object[]{this});
        } else {
            this.mNodeDataProvider.start();
            clearRemind();
        }
    }

    public void update(List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040410620")) {
            iSurgeon.surgeon$dispatch("2040410620", new Object[]{this, list});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MessageDO messageDO : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO2 = (MessageDO) this.mMessageWrapperList.get(i);
                if (messageDO.messageCode.equals(messageDO2.messageCode)) {
                    arrayList.add(Integer.valueOf(i));
                    arrayList2.add(MessageConverter.convertMessageDOToMessage(messageDO2, callContextObtain));
                    break;
                }
            }
        }
        this.mNodeDataProvider.getNodeCode(new AnonymousClass11(arrayList2, callContextObtain));
    }

    public void updateLocalData(List<MessageDO> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76576167")) {
            iSurgeon.surgeon$dispatch("-76576167", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        ArrayList arrayList = new ArrayList();
        for (MessageDO messageDO : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO2 = (MessageDO) this.mMessageWrapperList.get(i);
                if (messageDO.messageCode.equals(messageDO2.messageCode)) {
                    arrayList.add(MessageConverter.convertMessageDOToMessage(messageDO2, callContextObtain));
                    break;
                }
            }
        }
        this.mNodeDataProvider.getNodeCode(new AnonymousClass12(arrayList, z, callContextObtain));
    }

    public MessageDataProvider(String str, IChatInfo iChatInfo, int i, Scheduler scheduler) {
        this.mMessageWrapperList = new ObservableArrayListEx();
        this.mNodeCode2WrapperCodeMap = new HashMap();
        this.mIdentifier = str;
        this.mScheduler = scheduler;
        NodeDataProvider nodeDataProvider = new NodeDataProvider(str, iChatInfo, i, scheduler);
        this.mNodeDataProvider = nodeDataProvider;
        nodeDataProvider.setNodeFilter(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.NodeChecker
            public boolean check(ContentNode contentNode) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1992252936")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1992252936", new Object[]{this, contentNode})).booleanValue();
                }
                return contentNode.isMessageNode() && contentNode.getParentCode().equals(MessageDataProvider.this.mNodeDataProvider.getNodeCode());
            }
        });
        this.mNodeDataProvider.setIndexChecker(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.NodeChecker
            public boolean check(ContentNode contentNode) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1711903047")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1711903047", new Object[]{this, contentNode})).booleanValue();
                }
                if (contentNode != null && contentNode.isMessageNode()) {
                    Object entityData = contentNode.getEntityData();
                    if (entityData instanceof Message) {
                        return !((Message) entityData).isCreateFromSession();
                    }
                }
                return false;
            }
        });
        this.mNodeDataProvider.setEventListener(this);
        this.mNodeDataProvider.replaceFlag(2);
        k<MessageWrapper> observableList = this.mNodeDataProvider.getObservableList();
        this.mNodeList = observableList;
        ObserverListBinder<MessageWrapper, MessageDO> observerListBinder = new ObserverListBinder<MessageWrapper, MessageDO>(observableList, this.mMessageWrapperList) { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
            public MessageDO convert(MessageWrapper messageWrapper) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1941682200")) {
                    return (MessageDO) iSurgeon.surgeon$dispatch("-1941682200", new Object[]{this, messageWrapper});
                }
                if (messageWrapper == null || !MessageType.Message.equals(messageWrapper.getMessageType())) {
                    return null;
                }
                MessageDO messageDO = (MessageDO) messageWrapper.getData();
                if (messageDO != null) {
                    MessageDataProvider.this.mNodeCode2WrapperCodeMap.put(messageWrapper.getNodeCode(), messageDO.messageCode);
                }
                return messageDO;
            }
        };
        this.observerListBinder = observerListBinder;
        this.mNodeList.addOnListChangedCallback(observerListBinder);
    }

    public void loadMoreV2(final GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, boolean z, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144659900")) {
            iSurgeon.surgeon$dispatch("1144659900", new Object[]{this, getFinalResultCacheListener, Boolean.valueOf(z), str, imOperationContext});
            return;
        }
        ImOperationContext imOperationContextGenerateDefaultBuilder = imOperationContext == null ? ImOperationContext.generateDefaultBuilder() : imOperationContext;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final IMSpan iMSpanBuildSpan = Tracer.getInstance().buildSpan(imOperationContextGenerateDefaultBuilder.getScene().getName(), imOperationContextGenerateDefaultBuilder.getScene().getName());
        IMMonitorCacheManager.getInstance().putSpan(imOperationContextGenerateDefaultBuilder.getTraceID(), iMSpanBuildSpan);
        this.mNodeDataProvider.loadMoreV2(new GetFinalResultCacheListener2<List<MessageWrapper>, Void>() { // from class: com.taobao.message.platform.dataprovider.MessageDataProvider.13
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onCache(List<MessageWrapper> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1027036433")) {
                    iSurgeon2.surgeon$dispatch("1027036433", new Object[]{this, list, r6});
                    return;
                }
                GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                if (getFinalResultCacheListener2 != null) {
                    getFinalResultCacheListener2.onCache(list, (Object) null);
                }
            }

            public void onError(String str2, String str3, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1466015598")) {
                    iSurgeon2.surgeon$dispatch("1466015598", new Object[]{this, str2, str3, r7});
                    return;
                }
                iMSpanBuildSpan.finish(Tracer.nowMicros(), "FAIL");
                MessageDataProvider.this.printSpanInfo(iMSpanBuildSpan);
                GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                if (getFinalResultCacheListener2 != null) {
                    getFinalResultCacheListener2.onError(str2, str3, r7);
                }
            }

            public void onFinalSuccess(List<MessageWrapper> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1043858874")) {
                    iSurgeon2.surgeon$dispatch("1043858874", new Object[]{this, list, r6});
                } else {
                    onFinalSuccess(list, r6, (DataInfo) null);
                }
            }

            public void onSuccess(List<MessageWrapper> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1432515440")) {
                    iSurgeon2.surgeon$dispatch("1432515440", new Object[]{this, list, r6});
                } else {
                    onSuccess(list, r6, (DataInfo) null);
                }
            }

            public void onFinalSuccess(List<MessageWrapper> list, Void r6, @Nullable DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1251952970")) {
                    iSurgeon2.surgeon$dispatch("1251952970", new Object[]{this, list, r6, dataInfo});
                    return;
                }
                iMSpanBuildSpan.finish(Tracer.nowMicros());
                MessageDataProvider.this.printSpanInfo(iMSpanBuildSpan);
                GetFinalResultCacheListener2 getFinalResultCacheListener2 = getFinalResultCacheListener;
                if (getFinalResultCacheListener2 instanceof GetFinalResultCacheListener2) {
                    getFinalResultCacheListener2.onFinalSuccess(list, r6, dataInfo);
                } else if (getFinalResultCacheListener2 != null) {
                    getFinalResultCacheListener2.onFinalSuccess(list, r6);
                }
            }

            public void onSuccess(List<MessageWrapper> list, Void r6, @Nullable DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "360665556")) {
                    iSurgeon2.surgeon$dispatch("360665556", new Object[]{this, list, r6, dataInfo});
                    return;
                }
                GetFinalResultCacheListener2 getFinalResultCacheListener2 = getFinalResultCacheListener;
                if (getFinalResultCacheListener2 instanceof GetFinalResultCacheListener2) {
                    getFinalResultCacheListener2.onSuccess(list, r6, dataInfo);
                } else if (getFinalResultCacheListener2 != null) {
                    getFinalResultCacheListener2.onSuccess(list, (Object) null);
                }
                ImMonitorTrackUtil.trackIMSdkMessagePull("im_monitor_dimen_message_pull_all", System.currentTimeMillis() - jCurrentTimeMillis);
            }
        }, z, true, str, imOperationContextGenerateDefaultBuilder);
    }
}
