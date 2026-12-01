package com.taobao.message.platform.dataprovider;

import android.taobao.windvane.jsbridge.c;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.k;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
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
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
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
@Deprecated
public class OfficialAccountMessageDataProvider implements EventListener, IDataProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int PAGE_SIZE = 15;
    private static final String TAG = "OfficalAccountMessageDataProvider";
    private EventListener mEventListener;
    private String mIdentifier;
    private k<MessageDO> mMessageWrapperList;
    private Map<Code, Code> mNodeCode2WrapperCodeMap;
    private NodeDataProvider mNodeDataProvider;
    private k<MessageWrapper> mNodeList;
    private Scheduler mScheduler;
    private ObserverListBinder<MessageWrapper, MessageDO> observerListBinder;

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider$10, reason: invalid class name */
    public class AnonymousClass10 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ List val$updateMessage;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider$10$1, reason: invalid class name */
        public class AnonymousClass1 implements TaskObserver<List<ContentNode>> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public AnonymousClass1() {
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "325777048")) {
                    iSurgeon.surgeon$dispatch("325777048", new Object[]{this});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1008678293")) {
                    iSurgeon.surgeon$dispatch("-1008678293", new Object[]{this, str, str2, obj});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "634853910")) {
                    iSurgeon.surgeon$dispatch("634853910", new Object[]{this, list, dataInfo});
                } else {
                    OfficialAccountMessageDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.10.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-722404676")) {
                                iSurgeon2.surgeon$dispatch("-722404676", new Object[]{this});
                                return;
                            }
                            List list2 = list;
                            if (list2 == null || list2.isEmpty()) {
                                return;
                            }
                            OfficialAccountMessageDataProvider.this.mNodeDataProvider.updateData(list);
                            OfficialAccountMessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.10.1.1.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-571337753")) {
                                        iSurgeon3.surgeon$dispatch("-571337753", new Object[]{this});
                                    } else {
                                        OfficialAccountMessageDataProvider.this.postUpdateMessageEvent(true);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }

        public AnonymousClass10(List list, CallContext callContext) {
            this.val$updateMessage = list;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1219761111")) {
                iSurgeon.surgeon$dispatch("-1219761111", new Object[]{this, str, str2, r7});
            } else if (Env.isDebug()) {
                throw new IllegalStateException(a.a(str, ": ", str2));
            }
        }

        public void onSuccess(Code code, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-404863057")) {
                iSurgeon.surgeon$dispatch("-404863057", new Object[]{this, code, r7});
                return;
            }
            EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(2);
            eventNodeData.setContentList(this.val$updateMessage);
            Task taskObtain = Task.obtain(13, code, eventNodeData);
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier);
            if (treeEngine == null) {
                return;
            }
            treeEngine.execute(taskObtain, new AnonymousClass1(), this.val$callContext);
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider$4, reason: invalid class name */
    public class AnonymousClass4 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ String val$chainId;
        final /* synthetic */ List val$messageDOs;
        final /* synthetic */ int val$type;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider$4$1, reason: invalid class name */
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
                if (InstrumentAPI.support(iSurgeon, "549861705")) {
                    iSurgeon.surgeon$dispatch("549861705", new Object[]{this});
                    return;
                }
                MessageLog.i(OfficialAccountMessageDataProvider.TAG, "sendOnComplete");
                Task task = this.val$task;
                if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                    return;
                }
                ImMonitorTrackUtil.trackChainCostTime("constant_send_message", this.val$task.getTaskId());
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1252581668")) {
                    iSurgeon.surgeon$dispatch("-1252581668", new Object[]{this, str, str2, obj});
                } else {
                    MessageLog.e(OfficialAccountMessageDataProvider.TAG, new Object[]{str, str2});
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_send_message", false, str, str2, this.val$task.getTaskId());
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2141205497")) {
                    iSurgeon.surgeon$dispatch("-2141205497", new Object[]{this, list, dataInfo});
                } else {
                    OfficialAccountMessageDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.4.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: Code duplicated, block: B:19:0x0050  */
                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-386976339")) {
                                iSurgeon2.surgeon$dispatch("-386976339", new Object[]{this});
                                return;
                            }
                            if (list != null) {
                                if (AnonymousClass1.this.sendNode == null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (AnonymousClass4.this.val$type == 0) {
                                        anonymousClass1.sendNode = list;
                                        if (!OfficialAccountMessageDataProvider.this.mNodeDataProvider.addData(list, FetchType.FetchTypeNew) && Env.isDebug()) {
                                            throw new IllegalStateException("NodeDataProvider.addData failed");
                                        }
                                    } else {
                                        OfficialAccountMessageDataProvider.this.mNodeDataProvider.updateData(list);
                                    }
                                } else {
                                    OfficialAccountMessageDataProvider.this.mNodeDataProvider.updateData(list);
                                }
                                OfficialAccountMessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.4.1.1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                    public void notifyDataSetChanged() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "-188057386")) {
                                            iSurgeon3.surgeon$dispatch("-188057386", new Object[]{this});
                                            return;
                                        }
                                        if (OfficialAccountMessageDataProvider.this.mEventListener != null) {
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
                                            OfficialAccountMessageDataProvider.this.mEventListener.onEvent(event);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }

        public AnonymousClass4(List list, int i, String str) {
            this.val$messageDOs = list;
            this.val$type = i;
            this.val$chainId = str;
        }

        public void onError(String str, String str2, Void r9) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1421353242")) {
                iSurgeon.surgeon$dispatch("1421353242", new Object[]{this, str, str2, r9});
            } else {
                MessageLog.e(OfficialAccountMessageDataProvider.TAG, new Object[]{str, str2});
                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_send_message", false, str, str2, this.val$chainId);
            }
        }

        public void onSuccess(Code code, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1526931742")) {
                iSurgeon.surgeon$dispatch("1526931742", new Object[]{this, code, r7});
                return;
            }
            CallContext callContextObtain = CallContext.obtain(OfficialAccountMessageDataProvider.this.mIdentifier);
            for (MessageDO messageDO : this.val$messageDOs) {
                if (messageDO.conversationCode == null) {
                    messageDO.conversationCode = code;
                }
            }
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier);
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

    public OfficialAccountMessageDataProvider(String str, IChatInfo iChatInfo, int i) {
        this(str, iChatInfo, i, new DefalutScheduler());
    }

    private void clearRemind() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708883686")) {
            iSurgeon.surgeon$dispatch("1708883686", new Object[]{this});
            return;
        }
        final String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "116959513")) {
                    iSurgeon2.surgeon$dispatch("116959513", new Object[]{this, str, str2, r7});
                } else {
                    if (TextUtils.isEmpty(chainId)) {
                        return;
                    }
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_reminder", false, str, android.taobao.windvane.embed.a.c("Get Node Fail:", str2), chainId);
                }
            }

            public void onSuccess(Code code, Void r8) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1097521985")) {
                    iSurgeon2.surgeon$dispatch("-1097521985", new Object[]{this, code, r8});
                    return;
                }
                RemindClearData remindClearData = new RemindClearData();
                HashMap map = new HashMap(1);
                remindClearData.setCursorMap(map);
                map.put(2, -1L);
                final Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_CLEAR_OFFICIAL_REMIND, code, remindClearData);
                taskObtain.setTaskId(chainId);
                TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier);
                if (treeEngine == null) {
                    return;
                }
                treeEngine.execute(taskObtain, new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.3.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1394333576")) {
                            iSurgeon3.surgeon$dispatch("1394333576", new Object[]{this});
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
                        if (InstrumentAPI.support(iSurgeon3, "-1052144517")) {
                            iSurgeon3.surgeon$dispatch("-1052144517", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1006268581")) {
                            iSurgeon3.surgeon$dispatch("-1006268581", new Object[]{this, str, str2, obj});
                            return;
                        }
                        Task task = taskObtain;
                        if (task == null || TextUtils.isEmpty(task.getTaskId())) {
                            return;
                        }
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_reminder", false, str, str2, taskObtain.getTaskId());
                    }
                }, CallContext.obtain(OfficialAccountMessageDataProvider.this.mIdentifier));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postDeleteMessageEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828133440")) {
            iSurgeon.surgeon$dispatch("-1828133440", new Object[]{this, Boolean.valueOf(z)});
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
    public void postRecallMessageEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558901978")) {
            iSurgeon.surgeon$dispatch("-1558901978", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Event event = new Event();
        event.type = EventType.MessageChangedTypeRecall.name();
        event.name = PlatformEventConstants.MESSAGE_RECALL_EVENT_NAME;
        event.content = Boolean.valueOf(z);
        EventListener eventListener = this.mEventListener;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postUpdateMessageEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1731945250")) {
            iSurgeon.surgeon$dispatch("-1731945250", new Object[]{this, Boolean.valueOf(z)});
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

    private void recallRemoteMsg(List<Code> list, IResultListener iResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699958551")) {
            iSurgeon.surgeon$dispatch("-699958551", new Object[]{this, list, iResultListener});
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
        if (InstrumentAPI.support(iSurgeon, "-1537922409")) {
            return (List) iSurgeon.surgeon$dispatch("-1537922409", new Object[]{this, list});
        }
        MsgKitMonitor.putMonitorInCache(MsgKitMonitor.getChainId());
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Code code = null;
        for (Code code2 : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageDO messageDO = (MessageDO) this.mMessageWrapperList.get(i);
                if (code2.equals(messageDO.messageCode)) {
                    arrayList.add(Integer.valueOf(i));
                    arrayList2.add(MessageConverter.convertMessageDOToMessage(messageDO, callContextObtain));
                    code = messageDO.conversationCode;
                    break;
                }
            }
        }
        removeNodeChain(arrayList2, code);
        this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-944914985")) {
                    iSurgeon2.surgeon$dispatch("-944914985", new Object[]{this});
                } else {
                    OfficialAccountMessageDataProvider.this.mNodeDataProvider.removeDataByIndex(arrayList);
                    OfficialAccountMessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.8.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-2112268436")) {
                                iSurgeon3.surgeon$dispatch("-2112268436", new Object[]{this});
                            } else {
                                OfficialAccountMessageDataProvider.this.postRecallMessageEvent(true);
                            }
                        }
                    });
                }
            }
        });
        return arrayList2;
    }

    private void removeNodeChain(final List<Message> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142600563")) {
            iSurgeon.surgeon$dispatch("-2142600563", new Object[]{this, list, code});
            return;
        }
        final String chainId = MsgKitMonitor.getChainId();
        final CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        if (code == null) {
            int i = NodeConstant.TYPE_FOLDER;
        }
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-646612705")) {
                    iSurgeon2.surgeon$dispatch("-646612705", new Object[]{this, str, str2, r7});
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
                if (InstrumentAPI.support(iSurgeon2, "1764298489")) {
                    iSurgeon2.surgeon$dispatch("1764298489", new Object[]{this, code2, r7});
                    return;
                }
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setType(2);
                eventNodeData.setContentList(list);
                final Task taskObtain = Task.obtain(5, NodeConstant.ROOT_NODE_CODE, eventNodeData);
                taskObtain.setTaskId(chainId);
                if (Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier) == null) {
                    return;
                }
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier)).execute(taskObtain, new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.9.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    List<ContentNode> delNode = new ArrayList();

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "622469646")) {
                            iSurgeon3.surgeon$dispatch("622469646", new Object[]{this});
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
                        if (InstrumentAPI.support(iSurgeon3, "1810820193")) {
                            iSurgeon3.surgeon$dispatch("1810820193", new Object[]{this, str, str2, obj});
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
                        if (InstrumentAPI.support(iSurgeon3, "226927884")) {
                            iSurgeon3.surgeon$dispatch("226927884", new Object[]{this, list2, dataInfo});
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
        if (InstrumentAPI.support(iSurgeon, "-326219404")) {
            iSurgeon.surgeon$dispatch("-326219404", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.addDataProviderHook(iDataProviderHook);
        }
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386113596")) {
            iSurgeon.surgeon$dispatch("-1386113596", new Object[]{this});
        } else {
            this.mNodeDataProvider.destory();
            clearRemind();
        }
    }

    public void enter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142329280")) {
            iSurgeon.surgeon$dispatch("-142329280", new Object[]{this});
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public List<ContentNode> getDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1157729997") ? (List) iSurgeon.surgeon$dispatch("1157729997", new Object[]{this}) : this.mNodeDataProvider.getDataList();
    }

    public k<MessageDO> getObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1260072105") ? (k) iSurgeon.surgeon$dispatch("-1260072105", new Object[]{this}) : this.mMessageWrapperList;
    }

    public void leave() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753798655")) {
            iSurgeon.surgeon$dispatch("-753798655", new Object[]{this});
        }
    }

    @Deprecated
    public void loadMore(GetResultListener<List<Code>, Void> getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202230286")) {
            iSurgeon.surgeon$dispatch("202230286", new Object[]{this, getResultListener, str});
        } else {
            loadMore(getResultListener, str, null);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public void notifyDataSetChanged(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739063714")) {
            iSurgeon.surgeon$dispatch("-1739063714", new Object[]{this, list});
        } else {
            this.mNodeDataProvider.notifyDataSetChanged(list);
        }
    }

    public void onEvent(Event<?> event) {
        EventListener eventListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578097739")) {
            iSurgeon.surgeon$dispatch("-1578097739", new Object[]{this, event});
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

    public void recall(final List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701139314")) {
            iSurgeon.surgeon$dispatch("701139314", new Object[]{this, list});
        } else {
            recallRemoteMsg(list, new IResultListener() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onResult(int i, Map<String, Object> map) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "883418757")) {
                        iSurgeon2.surgeon$dispatch("883418757", new Object[]{this, Integer.valueOf(i), map});
                    } else if (i == 200) {
                        OfficialAccountMessageDataProvider.this.removeMessageFromScreen(list);
                    }
                }
            });
        }
    }

    public void remove(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818790625")) {
            iSurgeon.surgeon$dispatch("-1818790625", new Object[]{this, list});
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
        this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-64705964")) {
                    iSurgeon2.surgeon$dispatch("-64705964", new Object[]{this});
                } else {
                    OfficialAccountMessageDataProvider.this.mNodeDataProvider.removeDataByIndex(arrayList);
                    OfficialAccountMessageDataProvider.this.mNodeDataProvider.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.5.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1348058801")) {
                                iSurgeon3.surgeon$dispatch("-1348058801", new Object[]{this});
                            } else {
                                OfficialAccountMessageDataProvider.this.postDeleteMessageEvent(true);
                            }
                        }
                    });
                }
            }
        });
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-264826596")) {
                    iSurgeon2.surgeon$dispatch("-264826596", new Object[]{this, str, str2, r7});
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
                if (InstrumentAPI.support(iSurgeon2, "-1814095396")) {
                    iSurgeon2.surgeon$dispatch("-1814095396", new Object[]{this, code2, r7});
                    return;
                }
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setType(2);
                eventNodeData.setContentList(arrayList2);
                final Task taskObtain = Task.obtain(5, NodeConstant.ROOT_NODE_CODE, eventNodeData);
                taskObtain.setTaskId(chainId);
                if (Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier) == null) {
                    return;
                }
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, OfficialAccountMessageDataProvider.this.mIdentifier)).execute(taskObtain, new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.6.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    List<ContentNode> delNode = new ArrayList();

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1139082037")) {
                            iSurgeon3.surgeon$dispatch("-1139082037", new Object[]{this});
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
                        if (InstrumentAPI.support(iSurgeon3, "-1745207842")) {
                            iSurgeon3.surgeon$dispatch("-1745207842", new Object[]{this, str, str2, obj});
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
                        if (InstrumentAPI.support(iSurgeon3, "1383028233")) {
                            iSurgeon3.surgeon$dispatch("1383028233", new Object[]{this, list2, dataInfo});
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
        if (InstrumentAPI.support(iSurgeon, "-1576724853")) {
            iSurgeon.surgeon$dispatch("-1576724853", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.removeDataProviderHook(iDataProviderHook);
        }
    }

    public void send(@NonNull List<MessageDO> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255716232")) {
            iSurgeon.surgeon$dispatch("255716232", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        this.mNodeDataProvider.getNodeCode(new AnonymousClass4(list, i, chainId));
    }

    public void setAppendNewMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824549768")) {
            iSurgeon.surgeon$dispatch("-1824549768", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mNodeDataProvider.setAppendNewMode(i);
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95496136")) {
            iSurgeon.surgeon$dispatch("-95496136", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014622090")) {
            iSurgeon.surgeon$dispatch("-1014622090", new Object[]{this});
        } else {
            this.mNodeDataProvider.start();
            clearRemind();
        }
    }

    public void update(List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470221638")) {
            iSurgeon.surgeon$dispatch("-470221638", new Object[]{this, list});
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
        this.mNodeDataProvider.getNodeCode(new AnonymousClass10(arrayList2, callContextObtain));
    }

    public OfficialAccountMessageDataProvider(String str, IChatInfo iChatInfo, int i, Scheduler scheduler) {
        this.mMessageWrapperList = new ObservableArrayListEx();
        this.mNodeCode2WrapperCodeMap = new HashMap();
        this.mIdentifier = str;
        this.mScheduler = scheduler;
        NodeDataProvider nodeDataProvider = new NodeDataProvider(str, iChatInfo, i, scheduler);
        this.mNodeDataProvider = nodeDataProvider;
        nodeDataProvider.setNodeFilter(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.NodeChecker
            public boolean check(ContentNode contentNode) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1065703686")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1065703686", new Object[]{this, contentNode})).booleanValue();
                }
                return contentNode.isMessageNode() && contentNode.getParentCode().equals(OfficialAccountMessageDataProvider.this.mNodeDataProvider.getNodeCode());
            }
        });
        start();
        this.mNodeDataProvider.setEventListener(this);
        this.mNodeDataProvider.replaceFlag(2);
        k<MessageWrapper> observableList = this.mNodeDataProvider.getObservableList();
        this.mNodeList = observableList;
        ObserverListBinder<MessageWrapper, MessageDO> observerListBinder = new ObserverListBinder<MessageWrapper, MessageDO>(observableList, this.mMessageWrapperList) { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
            public MessageDO convert(MessageWrapper messageWrapper) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1289920169")) {
                    return (MessageDO) iSurgeon.surgeon$dispatch("1289920169", new Object[]{this, messageWrapper});
                }
                if (messageWrapper == null || !MessageType.Message.equals(messageWrapper.getMessageType())) {
                    return null;
                }
                MessageDO messageDO = (MessageDO) messageWrapper.getData();
                if (messageDO != null) {
                    OfficialAccountMessageDataProvider.this.mNodeCode2WrapperCodeMap.put(messageWrapper.getNodeCode(), messageDO.messageCode);
                }
                return messageDO;
            }
        };
        this.observerListBinder = observerListBinder;
        this.mNodeList.addOnListChangedCallback(observerListBinder);
    }

    @Deprecated
    public void loadMore(final GetResultListener<List<Code>, Void> getResultListener, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964613204")) {
            iSurgeon.surgeon$dispatch("1964613204", new Object[]{this, getResultListener, str, imOperationContext});
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.mNodeDataProvider.loadMore(new GetResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.OfficialAccountMessageDataProvider.11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                private List<Code> convertCode(List<Code> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "524117886")) {
                        return (List) iSurgeon2.surgeon$dispatch("524117886", new Object[]{this, list});
                    }
                    if (list == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<Code> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(OfficialAccountMessageDataProvider.this.mNodeCode2WrapperCodeMap.get(it.next()));
                    }
                    return arrayList;
                }

                public void onCache(List<Code> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-863121459")) {
                        iSurgeon2.surgeon$dispatch("-863121459", new Object[]{this, list, r6});
                        return;
                    }
                    GetResultCacheListener getResultCacheListener = getResultListener;
                    if (getResultCacheListener instanceof GetResultCacheListener) {
                        getResultCacheListener.onCache(convertCode(list), (Object) null);
                    }
                }

                public void onError(String str2, String str3, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "84632618")) {
                        iSurgeon2.surgeon$dispatch("84632618", new Object[]{this, str2, str3, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str2, str3, r7);
                    }
                }

                public void onSuccess(List<Code> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1761947436")) {
                        iSurgeon2.surgeon$dispatch("1761947436", new Object[]{this, list, r6});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onSuccess(convertCode(list), (Object) null);
                    }
                    ImMonitorTrackUtil.trackIMSdkMessagePull("im_monitor_dimen_message_pull_all", System.currentTimeMillis() - jCurrentTimeMillis);
                }
            }, true, str, imOperationContext);
        }
    }
}
