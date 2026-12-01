package com.taobao.message.platform.dataprovider;

import android.text.TextUtils;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.core.DefalutScheduler;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.platform.convert.MessageWrapperConverter;
import com.taobao.message.platform.task.compute.remind.data.RemindClearData;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WrapperDataProvider implements EventListener, IDataProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int PAGE_SIZE = 15;
    private static String TAG = "WrapperDataProvider";
    private EventListener mEventListener;
    private String mIdentifier;
    private final k<MessageWrapper> mMergeAccountMessageWrapperList;
    private final k<MessageWrapper> mMergeAccountNodeList;
    private final ObserverListBinder<MessageWrapper, MessageWrapper> mMergeAccountObserverListBinder;
    private k<MessageWrapper> mMessageWrapperList;
    private NodeDataProvider mNodeDataProvider;
    private k<MessageWrapper> mNodeList;
    private SessionDatasource mSessionDataSource;
    private TreeEngine mTreeEngine;
    private ObserverListBinder<MessageWrapper, MessageWrapper> observerListBinder;

    public WrapperDataProvider(String str, IChatInfo iChatInfo, int i, boolean z) {
        this(str, iChatInfo, i, z, new DefalutScheduler());
    }

    private Code getCurrentNodeId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-980345314") ? (Code) iSurgeon.surgeon$dispatch("-980345314", new Object[]{this, code}) : code;
    }

    private List<Integer> getDeleteConversations(List<ConversationDO> list) {
        k<MessageWrapper> kVar;
        MessageDO messageDO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1279047363")) {
            return (List) iSurgeon.surgeon$dispatch("-1279047363", new Object[]{this, list});
        }
        ArrayList arrayList = null;
        if (list != null && !list.isEmpty() && (kVar = this.mMessageWrapperList) != null && !kVar.isEmpty()) {
            arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                ConversationDO conversationDO = list.get(i);
                for (int i2 = 0; i2 < this.mMessageWrapperList.size(); i2++) {
                    MessageWrapper messageWrapper = (MessageWrapper) this.mMessageWrapperList.get(i2);
                    if (messageWrapper != null) {
                        if (messageWrapper.getData() instanceof ConversationDO) {
                            ConversationDO conversationDO2 = (ConversationDO) messageWrapper.getData();
                            if (conversationDO2 != null && !TextUtils.isEmpty(conversationDO2.entityId) && conversationDO2.entityId.equals(conversationDO.entityId)) {
                                arrayList.add(Integer.valueOf(i2));
                            }
                        } else if ((messageWrapper.getData() instanceof MessageDO) && (messageDO = (MessageDO) messageWrapper.getData()) != null && conversationDO.code.equals(messageDO.conversationCode)) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private void handleNodeChangedUpdate(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364016413")) {
            iSurgeon.surgeon$dispatch("-364016413", new Object[]{this, event});
            return;
        }
        List list = (List) event.content;
        if (list == null || list.isEmpty()) {
            return;
        }
        Event eventObtain = Event.obtain(event.type, event.name, MessageWrapperConverter.convert((List<ContentNode>) list, CallContext.obtain(this.mIdentifier)));
        EventListener eventListener = this.mEventListener;
        if (eventListener != null) {
            eventListener.onEvent(eventObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postDeleteMessageEvent(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671259067")) {
            iSurgeon.surgeon$dispatch("1671259067", new Object[]{this, list});
            return;
        }
        Event event = new Event();
        event.type = EventType.MessageChangedTypeUpdate.name();
        event.name = PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME;
        event.content = ContentNodeBuilder.assembleMessageList(list);
        ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(event);
    }

    public void addDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453432574")) {
            iSurgeon.surgeon$dispatch("1453432574", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.addDataProviderHook(iDataProviderHook);
        }
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230595250")) {
            iSurgeon.surgeon$dispatch("-230595250", new Object[]{this});
        } else {
            this.mNodeDataProvider.destory();
        }
    }

    public void enter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682334794")) {
            iSurgeon.surgeon$dispatch("1682334794", new Object[]{this});
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public List<ContentNode> getDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-145297661") ? (List) iSurgeon.surgeon$dispatch("-145297661", new Object[]{this}) : this.mNodeDataProvider.getDataList();
    }

    public k<MessageWrapper> getMergeAccountObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "112222988") ? (k) iSurgeon.surgeon$dispatch("112222988", new Object[]{this}) : this.mMergeAccountMessageWrapperList;
    }

    public k<MessageWrapper> getObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1682637153") ? (k) iSurgeon.surgeon$dispatch("1682637153", new Object[]{this}) : this.mMessageWrapperList;
    }

    public void leave() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070865419")) {
            iSurgeon.surgeon$dispatch("1070865419", new Object[]{this});
        }
    }

    public void loadMore(GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438603770")) {
            iSurgeon.surgeon$dispatch("438603770", new Object[]{this, getResultListener});
        } else {
            loadMore(getResultListener, null);
        }
    }

    public void loadMoreSession(GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270196692")) {
            iSurgeon.surgeon$dispatch("270196692", new Object[]{this, getResultListener});
        } else {
            this.mNodeDataProvider.setNodeFilter(null);
            this.mNodeDataProvider.loadMoreSession(getResultListener, false, false, null);
        }
    }

    public void loadMoreStaredSession(GetResultListener<Void, Void> getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951829201")) {
            iSurgeon.surgeon$dispatch("-951829201", new Object[]{this, getResultListener, str});
        } else {
            this.mNodeDataProvider.setNodeFilter(null);
            this.mNodeDataProvider.loadMoreSession(getResultListener, false, true, str);
        }
    }

    public void loadMoreUnreadSession(GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470674077")) {
            iSurgeon.surgeon$dispatch("-1470674077", new Object[]{this, getResultListener});
        } else {
            this.mNodeDataProvider.setNodeFilter(null);
            this.mNodeDataProvider.loadMoreSession(getResultListener, true, false, null);
        }
    }

    public void loadMoreV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135468342")) {
            iSurgeon.surgeon$dispatch("1135468342", new Object[]{this, getFinalResultCacheListener, imOperationContext});
        } else {
            loadMoreV2(getFinalResultCacheListener, false, imOperationContext);
        }
    }

    public void makeAllUnreadSessonsToReadStatus(GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444260622")) {
            iSurgeon.surgeon$dispatch("-1444260622", new Object[]{this, getResultListener});
        } else {
            makeAllUnreadSessonsToReadStatus(null, getResultListener);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public void notifyDataSetChanged(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337135892")) {
            iSurgeon.surgeon$dispatch("1337135892", new Object[]{this, list});
        } else {
            this.mNodeDataProvider.notifyDataSetChanged(list);
        }
    }

    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024142443")) {
            iSurgeon.surgeon$dispatch("2024142443", new Object[]{this, event});
        } else if (TextUtils.equals(event.type, EventType.NodeChangedTypeUpdate.name()) || TextUtils.equals(event.type, EventType.SessionPreLoadType.name())) {
            handleNodeChangedUpdate(event);
        }
    }

    @Deprecated
    public void refresh(GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836334412")) {
            iSurgeon.surgeon$dispatch("-1836334412", new Object[]{this, getResultListener});
        } else {
            refresh(getResultListener, null);
        }
    }

    public void refreshStaredSessions(GetResultListener<Void, Void> getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429778288")) {
            iSurgeon.surgeon$dispatch("429778288", new Object[]{this, getResultListener, str});
        } else {
            this.mNodeDataProvider.refreshStaredSession(getResultListener, str);
        }
    }

    public void refreshUnreadSessions(GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012686296")) {
            iSurgeon.surgeon$dispatch("-2012686296", new Object[]{this, getResultListener});
        } else {
            this.mNodeDataProvider.refreshUnreadSession(getResultListener);
        }
    }

    public void refreshV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306783164")) {
            iSurgeon.surgeon$dispatch("1306783164", new Object[]{this, getFinalResultCacheListener, imOperationContext});
        } else {
            this.mNodeDataProvider.setNodeFilter(null);
            this.mNodeDataProvider.refreshV2(getFinalResultCacheListener, imOperationContext);
        }
    }

    public void remove(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612619691")) {
            iSurgeon.surgeon$dispatch("-1612619691", new Object[]{this, list});
            return;
        }
        final CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        final ArrayList arrayList = new ArrayList();
        for (Code code : list) {
            for (int i = 0; i < this.mMessageWrapperList.size(); i++) {
                MessageWrapper messageWrapper = (MessageWrapper) this.mMessageWrapperList.get(i);
                if (messageWrapper != null && messageWrapper.getMessageType() == MessageType.Message && (messageWrapper.getData() instanceof MessageDO)) {
                    MessageDO messageDO = (MessageDO) messageWrapper.getData();
                    if (code.equals(messageWrapper.getWrapperCode())) {
                        arrayList.add(MessageConverter.convertMessageDOToMessage(messageDO, callContextObtain));
                        break;
                    }
                }
            }
        }
        this.mNodeDataProvider.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-264530650")) {
                    iSurgeon2.surgeon$dispatch("-264530650", new Object[]{this, str, str2, r7});
                } else if (Env.isDebug()) {
                    throw new IllegalStateException(a.a(str, ": ", str2));
                }
            }

            public void onSuccess(Code code2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1587502702")) {
                    iSurgeon2.surgeon$dispatch("-1587502702", new Object[]{this, code2, r7});
                    return;
                }
                EventNodeData eventNodeData = new EventNodeData();
                eventNodeData.setType(2);
                eventNodeData.setContentList(arrayList);
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, WrapperDataProvider.this.mIdentifier)).execute(Task.obtain(5, NodeConstant.ROOT_NODE_CODE, eventNodeData), new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.6.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-190864811")) {
                            iSurgeon3.surgeon$dispatch("-190864811", new Object[]{this});
                        } else {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            WrapperDataProvider.this.postDeleteMessageEvent(arrayList);
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1620791880")) {
                            iSurgeon3.surgeon$dispatch("1620791880", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "984198376")) {
                            iSurgeon3.surgeon$dispatch("984198376", new Object[]{this, str, str2, obj});
                        } else {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            WrapperDataProvider.this.postDeleteMessageEvent(arrayList);
                        }
                    }
                }, callContextObtain);
            }
        });
    }

    public void removeConversions(List<ConversationDO> list, final GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656562439")) {
            iSurgeon.surgeon$dispatch("1656562439", new Object[]{this, list, getResultListener});
            return;
        }
        for (ConversationDO conversationDO : list) {
            RemindClearData remindClearData = new RemindClearData();
            HashMap map = new HashMap(1);
            remindClearData.setCursorMap(map);
            map.put(2, -1L);
            map.put(3, list);
            this.mTreeEngine.execute(Task.obtain(NodeTaskType.EVENT_DELETE_CONVERSATION, conversationDO.code, remindClearData), new TaskObserver<ContentNode>() { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                int count = 0;
                List<ContentNode> contentNodes = new ArrayList();

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1336679097")) {
                        iSurgeon2.surgeon$dispatch("-1336679097", new Object[]{this});
                        return;
                    }
                    Event event = new Event();
                    event.type = EventType.SessionChangedTypeUpdate.name();
                    event.name = "session_delete";
                    event.content = this.contentNodes;
                    event.arg1 = PlatformEventConstants.CONVERSATION_DELETE_ITEM;
                    ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, WrapperDataProvider.this.mIdentifier)).postEvent(event);
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-661942438")) {
                        iSurgeon2.surgeon$dispatch("-661942438", new Object[]{this, str, str2, obj});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, 0);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(ContentNode contentNode, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-757015971")) {
                        iSurgeon2.surgeon$dispatch("-757015971", new Object[]{this, contentNode, dataInfo});
                    } else if (contentNode != null) {
                        new ArrayList().add(contentNode);
                        this.contentNodes.add(contentNode);
                    }
                }
            }, CallContext.obtain(this.mIdentifier));
        }
    }

    public void removeDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040950079")) {
            iSurgeon.surgeon$dispatch("-1040950079", new Object[]{this, iDataProviderHook});
        } else {
            this.mNodeDataProvider.removeDataProviderHook(iDataProviderHook);
        }
    }

    public void replaceFlag(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551159585")) {
            iSurgeon.surgeon$dispatch("551159585", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mNodeDataProvider.replaceFlag(i);
        }
    }

    public void reverse(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068032492")) {
            iSurgeon.surgeon$dispatch("-1068032492", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mNodeDataProvider.reverse(z);
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795740226")) {
            iSurgeon.surgeon$dispatch("795740226", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void setPagingMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5123826")) {
            iSurgeon.surgeon$dispatch("5123826", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mNodeDataProvider.setPagingMode(i);
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810041984")) {
            iSurgeon.surgeon$dispatch("810041984", new Object[]{this});
        } else {
            this.mNodeDataProvider.start();
        }
    }

    public WrapperDataProvider(String str, IChatInfo iChatInfo, int i, boolean z, Scheduler scheduler) {
        this.mMessageWrapperList = new ObservableArrayListEx();
        MessageLog.e(TAG, "NodeDataProvider()");
        this.mIdentifier = str;
        this.mTreeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
        this.mSessionDataSource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier);
        NodeDataProvider nodeDataProvider = new NodeDataProvider(str, iChatInfo, i, z, scheduler);
        this.mNodeDataProvider = nodeDataProvider;
        nodeDataProvider.setEventListener(this);
        this.mNodeDataProvider.replaceFlag(0);
        k<MessageWrapper> observableList = this.mNodeDataProvider.getObservableList();
        this.mNodeList = observableList;
        ObserverListBinder<MessageWrapper, MessageWrapper> observerListBinder = new ObserverListBinder<MessageWrapper, MessageWrapper>(observableList, this.mMessageWrapperList) { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
            public MessageWrapper convert(MessageWrapper messageWrapper) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "479160090")) {
                    return (MessageWrapper) iSurgeon.surgeon$dispatch("479160090", new Object[]{this, messageWrapper});
                }
                if (messageWrapper != null || !Env.isDebug()) {
                    return messageWrapper;
                }
                throw new IllegalStateException("MessageWrapper = " + messageWrapper + " transfer return null");
            }
        };
        this.observerListBinder = observerListBinder;
        this.mNodeList.addOnListChangedCallback(observerListBinder);
        k<MessageWrapper> mergeAccountObservableList = this.mNodeDataProvider.getMergeAccountObservableList();
        this.mMergeAccountNodeList = mergeAccountObservableList;
        if (mergeAccountObservableList == null) {
            this.mMergeAccountMessageWrapperList = null;
            this.mMergeAccountObserverListBinder = null;
            return;
        }
        ObservableArrayList observableArrayListEx = new ObservableArrayListEx();
        this.mMergeAccountMessageWrapperList = observableArrayListEx;
        ObserverListBinder<MessageWrapper, MessageWrapper> observerListBinder2 = new ObserverListBinder<MessageWrapper, MessageWrapper>(mergeAccountObservableList, observableArrayListEx) { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
            public MessageWrapper convert(MessageWrapper messageWrapper) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1459379207")) {
                    return (MessageWrapper) iSurgeon.surgeon$dispatch("-1459379207", new Object[]{this, messageWrapper});
                }
                if (messageWrapper != null || !Env.isDebug()) {
                    return messageWrapper;
                }
                throw new IllegalStateException("MessageWrapper = " + messageWrapper + " transfer return null");
            }
        };
        this.mMergeAccountObserverListBinder = observerListBinder2;
        mergeAccountObservableList.addOnListChangedCallback(observerListBinder2);
    }

    public void loadMore(final GetResultListener<List<Code>, Void> getResultListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949818856")) {
            iSurgeon.surgeon$dispatch("1949818856", new Object[]{this, getResultListener, imOperationContext});
        } else {
            this.mNodeDataProvider.loadMore(new GetResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                private List<Code> convertCode(List<Code> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1451439771")) {
                        return (List) iSurgeon2.surgeon$dispatch("-1451439771", new Object[]{this, list});
                    }
                    if (list == null) {
                        return null;
                    }
                    return list;
                }

                public void onCache(List<Code> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-515305658")) {
                        iSurgeon2.surgeon$dispatch("-515305658", new Object[]{this, list, r6});
                        return;
                    }
                    GetResultCacheListener getResultCacheListener = getResultListener;
                    if (getResultCacheListener instanceof GetResultCacheListener) {
                        getResultCacheListener.onCache(convertCode(list), (Object) null);
                    }
                }

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "117255459")) {
                        iSurgeon2.surgeon$dispatch("117255459", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, r7);
                    }
                }

                public void onSuccess(List<Code> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1005483109")) {
                        iSurgeon2.surgeon$dispatch("1005483109", new Object[]{this, list, r6});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onSuccess(convertCode(list), (Object) null);
                    }
                }
            }, false, null, imOperationContext);
        }
    }

    public void loadMoreV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, boolean z, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068802618")) {
            iSurgeon.surgeon$dispatch("2068802618", new Object[]{this, getFinalResultCacheListener, Boolean.valueOf(z), imOperationContext});
        } else {
            this.mNodeDataProvider.loadMoreV2(getFinalResultCacheListener, z, false, null, imOperationContext);
        }
    }

    public void makeAllUnreadSessonsToReadStatus(Code code, final GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477343677")) {
            iSurgeon.surgeon$dispatch("-1477343677", new Object[]{this, code, getResultListener});
            return;
        }
        NodeDataProvider nodeDataProvider = this.mNodeDataProvider;
        if (nodeDataProvider == null) {
            return;
        }
        nodeDataProvider.makeAllUnreadSessonsToReadStatus(code, new GetResultListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.WrapperDataProvider.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1421649188")) {
                    iSurgeon2.surgeon$dispatch("1421649188", new Object[]{this, str, str2, r7});
                    return;
                }
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onError(str, str2, r7);
                }
            }

            public void onSuccess(List<Code> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1318544730")) {
                    iSurgeon2.surgeon$dispatch("-1318544730", new Object[]{this, list, r6});
                    return;
                }
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onSuccess(list, r6);
                }
            }
        });
    }

    @Deprecated
    public void refresh(GetResultListener<Void, Void> getResultListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866449554")) {
            iSurgeon.surgeon$dispatch("-866449554", new Object[]{this, getResultListener, imOperationContext});
        } else {
            this.mNodeDataProvider.setNodeFilter(null);
            this.mNodeDataProvider.refresh(getResultListener, imOperationContext);
        }
    }
}
