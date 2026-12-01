package com.taobao.message.platform.service.impl;

import ag0.i;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.MessageBoxService;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageActionState;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.NonReadNumber;
import com.taobao.message.common.inter.service.model.SendMessage;
import com.taobao.message.common.inter.service.model.SessionActionState;
import com.taobao.message.common.inter.service.model.SessionPushState;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.model.pdo.MessageSettingDO;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.DefalutScheduler;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.action.data.AddMessageData;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListSessionData;
import com.taobao.message.msgboxtree.task.action.data.ReadSessionData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.ExternalContantListener;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.orm_common.constant.SessionModelKey;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.platform.PlatformExternalProvider;
import com.taobao.message.platform.PlatformTaskType;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.platform.convert.MessageWrapperConverter;
import com.taobao.message.platform.convert.SessionConverter;
import com.taobao.message.platform.dataprovider.DataManager;
import com.taobao.message.platform.dataprovider.ImOperationContext;
import com.taobao.message.platform.dataprovider.ImOperationSceneList;
import com.taobao.message.platform.dataprovider.dataprocessor.LocalMsgPriorityDataProcessor;
import com.taobao.message.platform.eventlistener.message.MessageDataSourceEventListener;
import com.taobao.message.platform.eventlistener.session.SessionDataSourceEventListener;
import com.taobao.message.platform.service.impl.action.ClearNodeNonReadNumAction;
import com.taobao.message.platform.service.impl.action.MergeLocalNonReadNumAction;
import com.taobao.message.platform.service.impl.action.clearmessagesunread.ClearMessageUnReadAction;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import com.taobao.message.platform.service.impl.action.updatemessage.DeleteMessageAction;
import com.taobao.message.platform.service.impl.action.updatemessage.ReadMessageAction;
import com.taobao.message.platform.util.MessageSendBuilder;
import com.taobao.message.platform.util.MsgKitMonitorUtils;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageBoxServiceImpl implements MessageBoxService, IEventPoster {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int DEFALUT_MESSAGE_PAGESIZE = 15;
    private static final String TAG = "IM_MessageBoxServiceImpl";
    private FolderRepository mFolderRepository;
    private String mIdentifier;
    private MessageBoxTree mMessageBoxTree;
    private MessageDatasource mMessageDataSource;
    private PlatformExternalProvider mPlatformExternalProvider;
    private SessionDatasource mSessionDataSource;
    private TreeEngine mTreeEngine;
    private NodeRepository nodeRepository;
    private Handler mUiHandler = new Handler(Looper.getMainLooper());
    private List<Code> mCurrentConversationCodeList = new ArrayList(4);
    private MessageSettingAction mMessageSettingAction = new MessageSettingAction();

    public class ListContentListener implements ExternalContantListener, GetResultCacheListener<List<ContentNode>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        CallContext callContext;
        GetResultListener<List<MessageWrapper>, Object> listener;

        private List<MessageWrapper> mergeLocalNonReadNum(List<MessageWrapper> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-285195568")) {
                return (List) iSurgeon.surgeon$dispatch("-285195568", new Object[]{this, list});
            }
            if (list != null && !list.isEmpty()) {
                new MergeLocalNonReadNumAction(MessageBoxServiceImpl.this.mPlatformExternalProvider).execute(list, this.callContext.getIdentifier());
            }
            return list;
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1127590741")) {
                iSurgeon.surgeon$dispatch("1127590741", new Object[]{this, str, str2, obj});
                return;
            }
            GetResultListener<List<MessageWrapper>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.tree.ExternalContantListener
        public void onExternalCache(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "189710151")) {
                iSurgeon.surgeon$dispatch("189710151", new Object[]{this, list});
                return;
            }
            PlatformExternalContantListener platformExternalContantListener = this.listener;
            if (platformExternalContantListener == null || !(platformExternalContantListener instanceof PlatformExternalContantListener)) {
                return;
            }
            platformExternalContantListener.onExternalCache(mergeLocalNonReadNum(MessageWrapperConverter.convert(list, this.callContext)), null);
        }

        @Override // com.taobao.message.msgboxtree.tree.ExternalContantListener
        public void onExternalResult(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1464811494")) {
                iSurgeon.surgeon$dispatch("1464811494", new Object[]{this, list});
                return;
            }
            PlatformExternalContantListener platformExternalContantListener = this.listener;
            if (platformExternalContantListener == null || !(platformExternalContantListener instanceof PlatformExternalContantListener)) {
                return;
            }
            platformExternalContantListener.onExternalResult(mergeLocalNonReadNum(MessageWrapperConverter.convert(list, this.callContext)), null);
        }

        private ListContentListener(GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
            this.listener = getResultListener;
            this.callContext = callContext;
        }

        public void onCache(List<ContentNode> list, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "207515960")) {
                iSurgeon.surgeon$dispatch("207515960", new Object[]{this, list, obj});
                return;
            }
            GetResultCacheListener getResultCacheListener = this.listener;
            if (getResultCacheListener == null || !(getResultCacheListener instanceof GetResultCacheListener)) {
                return;
            }
            getResultCacheListener.onCache(mergeLocalNonReadNum(MessageWrapperConverter.convert(list, this.callContext)), (Object) null);
        }

        public void onSuccess(List<ContentNode> list, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "479330135")) {
                iSurgeon.surgeon$dispatch("479330135", new Object[]{this, list, obj});
                return;
            }
            GetResultListener<List<MessageWrapper>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onSuccess(mergeLocalNonReadNum(MessageWrapperConverter.convert(list, this.callContext)), (Object) null);
            }
        }
    }

    public static class MessageResultListener implements GetResultListener<List<Message>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private GetResultListener<List<MessageWrapper>, Object> listener;

        public MessageResultListener(GetResultListener<List<MessageWrapper>, Object> getResultListener) {
            this.listener = getResultListener;
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "615483102")) {
                iSurgeon.surgeon$dispatch("615483102", new Object[]{this, str, str2, obj});
                return;
            }
            GetResultListener<List<MessageWrapper>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, obj);
            }
        }

        public void onSuccess(List<Message> list, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-261760224")) {
                iSurgeon.surgeon$dispatch("-261760224", new Object[]{this, list, obj});
                return;
            }
            GetResultListener<List<MessageWrapper>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onSuccess(MessageWrapperConverter.convertMessage(list, (CallContext) obj), obj);
            }
        }
    }

    public static class SessionResultListener implements GetResultListener<List<Session>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private GetResultListener<List<ConversationDO>, Object> listener;
        private MessageBoxTree messageBoxTree;
        private SessionDatasource sessionDataSource;

        public SessionResultListener(SessionDatasource sessionDatasource, MessageBoxTree messageBoxTree, GetResultListener<List<ConversationDO>, Object> getResultListener) {
            this.sessionDataSource = sessionDatasource;
            this.messageBoxTree = messageBoxTree;
            this.listener = getResultListener;
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1367872365")) {
                iSurgeon.surgeon$dispatch("1367872365", new Object[]{this, str, str2, obj});
                return;
            }
            GetResultListener<List<ConversationDO>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, obj);
            }
        }

        public void onSuccess(List<Session> list, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1990279825")) {
                iSurgeon.surgeon$dispatch("-1990279825", new Object[]{this, list, obj});
                return;
            }
            GetResultListener<List<ConversationDO>, Object> getResultListener = this.listener;
            if (getResultListener != null) {
                getResultListener.onSuccess(SessionConverter.convert(list, (CallContext) obj), obj);
            }
        }
    }

    public MessageBoxServiceImpl(String str, MessageBoxTree messageBoxTree, FolderRepository folderRepository, NodeRepository nodeRepository, PlatformExternalProvider platformExternalProvider) {
        this.mIdentifier = str;
        this.mSessionDataSource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier);
        this.mMessageDataSource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier);
        this.mMessageBoxTree = messageBoxTree;
        this.mFolderRepository = folderRepository;
        this.mPlatformExternalProvider = platformExternalProvider;
        this.mTreeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
        this.nodeRepository = nodeRepository;
        init();
    }

    private void clearRemoteOfficialSessionUnread(@NonNull final CallContext callContext, @NonNull final Code code, @Nullable final GetResultListener<Void, Void> getResultListener, @NonNull TreeEngine treeEngine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380812636")) {
            iSurgeon.surgeon$dispatch("-380812636", new Object[]{this, callContext, code, getResultListener, treeEngine});
            return;
        }
        ReadSessionData readSessionData = new ReadSessionData();
        readSessionData.setCursorTime(TimeStamp.getCurrentTimeStamp());
        readSessionData.setSessionCode(code);
        treeEngine.execute(Task.obtain(NodeTaskType.EVENT_READ_OFFICIAL_SESSION_ITEM, code, readSessionData), new TaskObserver<Boolean>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.21
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-181118912")) {
                    iSurgeon2.surgeon$dispatch("-181118912", new Object[]{this});
                    return;
                }
                MessageLog.d(MessageBoxServiceImpl.TAG, "clearOfficialSessionUnread, identifier: " + callContext.getIdentifier() + ",sessionViewId:" + code.getId() + ",result: onComplete");
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onSuccess((Object) null, (Object) null);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Boolean bool, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1667490324")) {
                    iSurgeon2.surgeon$dispatch("-1667490324", new Object[]{this, bool, dataInfo});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-889490925")) {
                    iSurgeon2.surgeon$dispatch("-889490925", new Object[]{this, str, str2, obj});
                    return;
                }
                MessageLog.d(MessageBoxServiceImpl.TAG, "clearOfficialSessionUnread, identifier: " + callContext.getIdentifier() + ",sessionViewId:" + code.getId() + ",on error: code:" + str + ",errMsg:" + str2);
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onError(str, str2, (Object) null);
                }
            }
        }, callContext);
    }

    private Result<Long> findSortKey(Code code, MessageWrapper messageWrapper) {
        long j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156912547")) {
            return (Result) iSurgeon.surgeon$dispatch("156912547", new Object[]{this, code, messageWrapper});
        }
        if (messageWrapper == null) {
            j = -1;
        } else {
            if (!MessageType.Message.equals(messageWrapper.getMessageType())) {
                throw new RuntimeException("Stub!");
            }
            j = ((MessageDO) messageWrapper.getData()).sendTime;
        }
        return Result.obtain(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMessageHistoryListByConversationCodeImpl(@Nullable Code code, long j, int i, @Nullable final GetResultListener<List<MessageWrapper>, Object> getResultListener, @Nullable final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101087488")) {
            iSurgeon.surgeon$dispatch("-2101087488", new Object[]{this, code, Long.valueOf(j), Integer.valueOf(i), getResultListener, callContext});
            return;
        }
        if (getResultListener == null) {
            return;
        }
        if (code == null) {
            getResultListener.onError("-1", "invalid conversation code", (Object) null);
            return;
        }
        if (!Login.isLogin(this.mIdentifier)) {
            getResultListener.onError("-1", "user unlogin", (Object) null);
            return;
        }
        if (callContext == null) {
            callContext = CallContext.obtain(this.mIdentifier);
        }
        final DataManager dataManager = new DataManager(ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        DefalutScheduler defalutScheduler = new DefalutScheduler();
        if (j <= 0) {
            j = -1;
        }
        String strBuildAndCacheChainId = MsgKitMonitorUtils.buildAndCacheChainId(new ImOperationContext.Builder().setScene(j >= 0 ? ImOperationSceneList.Chat.LOAD_MORE : ImOperationSceneList.Chat.FIRST_SCREEN).build());
        ListData listData = new ListData();
        listData.setCursor(j);
        listData.setFetchType(j > 0 ? FetchType.FetchTypeOld : FetchType.FetchTypeNew);
        if (i <= 0 || i >= 15) {
            i = 15;
        }
        listData.setPageSize(i);
        listData.setPagingMode(0);
        MessageLog.d(TAG, "getMessageHistoryListByConversationCodeImpl code:" + code + ",cursorTime:" + j + ",pageSize:" + i);
        LocalMsgPriorityDataProcessor localMsgPriorityDataProcessor = new LocalMsgPriorityDataProcessor(dataManager, defalutScheduler, new GetFinalResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onCache(List<Code> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "608960933")) {
                    iSurgeon2.surgeon$dispatch("608960933", new Object[]{this, list, r6});
                }
            }

            public void onSuccess(List<Code> list, Void r6) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-906081532")) {
                    iSurgeon2.surgeon$dispatch("-906081532", new Object[]{this, list, r6});
                }
            }

            public void onError(String str, String str2, Void r7) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-103400958")) {
                    iSurgeon2.surgeon$dispatch("-103400958", new Object[]{this, str, str2, r7});
                } else {
                    getResultListener.onError(str, str2, r7);
                }
            }

            public void onFinalSuccess(List<Code> list, Void r6) {
                List<MessageWrapper> listConvert;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1358416550")) {
                    iSurgeon2.surgeon$dispatch("1358416550", new Object[]{this, list, r6});
                    return;
                }
                k<ContentNode> nodeList = dataManager.getNodeList();
                if (nodeList == null || nodeList.isEmpty() || (listConvert = MessageWrapperConverter.convert((List<ContentNode>) nodeList, callContext)) == null) {
                    getResultListener.onSuccess((Object) null, callContext);
                } else {
                    getResultListener.onSuccess(listConvert, callContext);
                }
            }
        });
        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
        Task taskObtain = Task.obtain(11, code, listData);
        taskObtain.setTaskId(strBuildAndCacheChainId);
        treeEngine.execute(taskObtain, localMsgPriorityDataProcessor, CallContext.obtain(this.mIdentifier));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMessageListBySessionIdImpl(Code code, @Nullable MessageWrapper messageWrapper, FetchType fetchType, GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052511237")) {
            iSurgeon.surgeon$dispatch("-1052511237", new Object[]{this, code, messageWrapper, fetchType, getResultListener, callContext});
            return;
        }
        if (messageWrapper != null && !messageWrapper.isIndex()) {
            throw new IllegalArgumentException("this cursor can not be used as an index object. wrapperId: " + messageWrapper.getWrapperCode() + " entityId: " + messageWrapper.getEntityCode());
        }
        Result<Long> resultFindSortKey = findSortKey(code, messageWrapper);
        if (!resultFindSortKey.isSuccess() && getResultListener != null) {
            getResultListener.onError(resultFindSortKey.getErrorCode(), resultFindSortKey.getErrorMsg(), (Object) null);
        }
        this.mMessageBoxTree.listContent(code, ((Long) resultFindSortKey.getData()).longValue(), fetchType, 15, new ListContentListener(getResultListener, callContext), callContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SessionPushState getSessionPushState(List<SessionPushState> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767351754")) {
            return (SessionPushState) iSurgeon.surgeon$dispatch("767351754", new Object[]{this, list, code});
        }
        for (SessionPushState sessionPushState : list) {
            Code code2 = sessionPushState.sessionCode;
            if (code2 != null && code != null && code2.equals(code)) {
                return sessionPushState;
            }
        }
        return null;
    }

    private void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093446007")) {
            iSurgeon.surgeon$dispatch("1093446007", new Object[]{this});
            return;
        }
        MessageLog.d(TAG, "init()");
        CallContext.obtain(this.mIdentifier);
        ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, this.mIdentifier)).addEventListener(new MessageDataSourceEventListener(this.mIdentifier, this.mMessageBoxTree));
        ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).addEventListener(new SessionDataSourceEventListener(this.mIdentifier));
        this.mMessageBoxTree.setEventListener(new EventListener() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onEvent(Event<?> event) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-718779619")) {
                    iSurgeon2.surgeon$dispatch("-718779619", new Object[]{this, event});
                } else {
                    MessageBoxServiceImpl.this.postEventImpl(event);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void postEventImpl(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988126359")) {
            iSurgeon.surgeon$dispatch("-988126359", new Object[]{this, event});
        } else {
            CallContext.obtain(this.mIdentifier);
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readInternalMessages(List<Code> list, final GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext, final List<MessageActionState> list2, final Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134479608")) {
            iSurgeon.surgeon$dispatch("-134479608", new Object[]{this, list, getResultListener, callContext, list2, set});
        } else {
            this.mMessageDataSource.getMessagesWithCodeList(list, new GetResultListener<List<Message>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.15
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                private void handlePostMessageUpdateEvent(List<MessageActionState> list3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1066699128")) {
                        iSurgeon2.surgeon$dispatch("1066699128", new Object[]{this, list3});
                    } else if (list3 == null || list3.isEmpty()) {
                        MessageBoxServiceImpl.this.postMessageUpdateEvent(PlatformEventConstants.MESSAGE_READ_EVENT_NAME, false, null);
                    } else {
                        MessageBoxServiceImpl.this.postMessageUpdateEvent(PlatformEventConstants.MESSAGE_READ_EVENT_NAME, true, list3);
                    }
                }

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1651284808")) {
                        iSurgeon2.surgeon$dispatch("-1651284808", new Object[]{this, str, str2, obj});
                    } else {
                        handlePostMessageUpdateEvent(list2);
                    }
                }

                public void onSuccess(List<Message> list3, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "667114362")) {
                        iSurgeon2.surgeon$dispatch("667114362", new Object[]{this, list3, obj});
                    } else if (list3 == null || list3.isEmpty()) {
                        handlePostMessageUpdateEvent(list2);
                    } else {
                        new ReadMessageAction(MessageBoxServiceImpl.this.mIdentifier, MessageBoxServiceImpl.this.mMessageDataSource, MessageBoxServiceImpl.this.mMessageBoxTree, MessageBoxServiceImpl.this.mSessionDataSource, MessageBoxServiceImpl.this.mFolderRepository, MessageBoxServiceImpl.this.nodeRepository, this).execute(list3, getResultListener, list2, set, callContext);
                    }
                }
            }, callContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeInternalMessages(List<Code> list, final GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext, final List<MessageActionState> list2, final Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366520666")) {
            iSurgeon.surgeon$dispatch("1366520666", new Object[]{this, list, getResultListener, callContext, list2, set});
        } else {
            this.mMessageDataSource.getMessagesWithCodeList(list, new GetResultListener<List<Message>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.17
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                private void handlePostMessageUpdateEvent(List<MessageActionState> list3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "585618870")) {
                        iSurgeon2.surgeon$dispatch("585618870", new Object[]{this, list3});
                    } else if (list3 == null || list3.isEmpty()) {
                        MessageBoxServiceImpl.this.postMessageUpdateEvent(PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME, false, null);
                    } else {
                        MessageBoxServiceImpl.this.postMessageUpdateEvent(PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME, true, list3);
                    }
                }

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1427528762")) {
                        iSurgeon2.surgeon$dispatch("1427528762", new Object[]{this, str, str2, obj});
                    } else {
                        handlePostMessageUpdateEvent(list2);
                    }
                }

                public void onSuccess(List<Message> list3, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "651595644")) {
                        iSurgeon2.surgeon$dispatch("651595644", new Object[]{this, list3, obj});
                    } else if (list3 == null || list3.isEmpty()) {
                        handlePostMessageUpdateEvent(list2);
                    } else {
                        new DeleteMessageAction(MessageBoxServiceImpl.this.mIdentifier, MessageBoxServiceImpl.this.mMessageDataSource, MessageBoxServiceImpl.this.mMessageBoxTree, MessageBoxServiceImpl.this.mSessionDataSource, MessageBoxServiceImpl.this.mFolderRepository, MessageBoxServiceImpl.this.nodeRepository, this).execute(list3, getResultListener, list2, set, callContext);
                    }
                }
            }, callContext);
        }
    }

    public void addCurrentConversationWithCode(Code code, GetResultListener<Boolean, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455257603")) {
            iSurgeon.surgeon$dispatch("-455257603", new Object[]{this, code, getResultListener, callContext});
            return;
        }
        this.mCurrentConversationCodeList.add(code);
        if (getResultListener != null) {
            getResultListener.onSuccess(Boolean.TRUE, (Object) null);
        }
    }

    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "2092777444")) {
            throw new IllegalStateException("not impl, please use PlatformEventListenerManager");
        }
        iSurgeon.surgeon$dispatch("2092777444", new Object[]{this, eventListener});
    }

    public void clearAllOfficialSessionsUnread(final CallContext callContext, final GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508137853")) {
            iSurgeon.surgeon$dispatch("1508137853", new Object[]{this, callContext, getResultListener});
            return;
        }
        MessageLog.d(TAG, "begin clearAllOfficialSessionsUnread");
        final String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.20
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1330024534")) {
                    iSurgeon2.surgeon$dispatch("1330024534", new Object[]{this});
                    return;
                }
                ListSessionData listSessionData = new ListSessionData();
                listSessionData.setCursor(-1L);
                listSessionData.setPageSize(-2);
                listSessionData.setFilterType(true);
                listSessionData.setTargetType(1000);
                TaskObserver<List<ContentNode>> taskObserver = new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.20.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-405112948")) {
                            iSurgeon3.surgeon$dispatch("-405112948", new Object[]{this});
                            return;
                        }
                        MessageLog.d(MessageBoxServiceImpl.TAG, "clearAllOfficialSessionsUnread end suc");
                        ImMonitorTrackUtil.trackChainCostTime("constant_clear_official_conversation", chainId);
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess((Object) null, (Object) null);
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(List<ContentNode> list, DataInfo dataInfo) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "307065866")) {
                            iSurgeon3.surgeon$dispatch("307065866", new Object[]{this, list, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1846060639")) {
                            iSurgeon3.surgeon$dispatch("1846060639", new Object[]{this, str, str2, obj});
                            return;
                        }
                        MessageLog.d(MessageBoxServiceImpl.TAG, "clearAllOfficialSessionsUnread end onError, code:" + str + ",errMsg:" + str2);
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_official_conversation", false, str, TextUtils.isEmpty(str2) ? "getNodeFail" : str2, chainId);
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError(str, str2, (Object) null);
                        }
                    }
                };
                TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, MessageBoxServiceImpl.this.mIdentifier);
                Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_CLEAR_ALL_OFFICIAL_REMIND, NodeConstant.IM_NODE_CODE, listSessionData);
                taskObtain.setTaskId(chainId);
                treeEngine.execute(taskObtain, taskObserver, callContext);
            }
        });
    }

    public void clearNonReadByConversationCodeList(List<Code> list, GetResultListener<List<SessionActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726848738")) {
            iSurgeon.surgeon$dispatch("1726848738", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void clearOfficialSessionUnread(@NonNull CallContext callContext, @NonNull Code code, GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966079638")) {
            iSurgeon.surgeon$dispatch("966079638", new Object[]{this, callContext, code, getResultListener});
            return;
        }
        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
        if (treeEngine == null) {
            return;
        }
        MessageLog.d(TAG, "clearOfficialSessionUnread, identifier: " + callContext.getIdentifier() + ",sessionViewId:" + code.getId());
        clearRemoteOfficialSessionUnread(callContext, code, getResultListener, treeEngine);
    }

    public void getCurrentSessions(GetResultListener<List<ConversationDO>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231721384")) {
            iSurgeon.surgeon$dispatch("-1231721384", new Object[]{this, getResultListener, callContext});
        } else {
            SessionDatasource sessionDatasource = this.mSessionDataSource;
            sessionDatasource.getSessionsWithCodeList(this.mCurrentConversationCodeList, new SessionResultListener(sessionDatasource, this.mMessageBoxTree, getResultListener), callContext);
        }
    }

    public Map<String, List<MessageSettingDO>> getMemCacheObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-503798890") ? (Map) iSurgeon.surgeon$dispatch("-503798890", new Object[]{this}) : this.mMessageSettingAction.getMemCacheObject();
    }

    public void getMessageHistoryListByConversationCode(@Nullable final Code code, final long j, final int i, @Nullable final GetResultListener<List<MessageWrapper>, Object> getResultListener, @Nullable final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170406976")) {
            iSurgeon.surgeon$dispatch("170406976", new Object[]{this, code, Long.valueOf(j), Integer.valueOf(i), getResultListener, callContext});
        } else {
            Coordinator.doBackGroundSerialTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.13
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "955374138")) {
                        iSurgeon2.surgeon$dispatch("955374138", new Object[]{this});
                    } else {
                        MessageBoxServiceImpl.this.getMessageHistoryListByConversationCodeImpl(code, j, i, getResultListener, callContext);
                    }
                }
            });
        }
    }

    public void getMessageListByConversationCode(final Code code, @Nullable final MessageWrapper messageWrapper, final FetchType fetchType, final GetResultListener<List<MessageWrapper>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617613132")) {
            iSurgeon.surgeon$dispatch("-617613132", new Object[]{this, code, messageWrapper, fetchType, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1248777145")) {
                        iSurgeon2.surgeon$dispatch("1248777145", new Object[]{this});
                    } else {
                        MessageBoxServiceImpl.this.getMessageListBySessionIdImpl(code, messageWrapper, fetchType, getResultListener, callContext);
                    }
                }
            });
        }
    }

    public void getMessageListByMessageCodeList(List<Code> list, GetResultListener<List<MessageWrapper>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539005609")) {
            iSurgeon.surgeon$dispatch("-1539005609", new Object[]{this, list, getResultListener, callContext});
        } else {
            this.mMessageDataSource.getMessagesWithCodeList(list, new MessageResultListener(getResultListener), callContext);
        }
    }

    public void getMessageSettingPushSwitchData(GetResultCacheListener<List<MessageSettingDO>, Object> getResultCacheListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072557279")) {
            iSurgeon.surgeon$dispatch("1072557279", new Object[]{this, getResultCacheListener, callContext});
        } else {
            this.mMessageSettingAction.getPushSwitchData(getResultCacheListener, callContext);
        }
    }

    public void getNonReadNumberByCode(Code code, final GetResultListener<NonReadNumber, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752624049")) {
            iSurgeon.surgeon$dispatch("1752624049", new Object[]{this, code, getResultListener, callContext});
            return;
        }
        MessageLog.i(TAG, "getNonReadNumbehrByCode(" + code + ")");
        ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier)).execute(Task.obtain(2, code), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            Map<Code, ContentNode> nodeCodeMap = new HashMap();

            private int getType(ContentNode contentNode) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2049160624")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("-2049160624", new Object[]{this, contentNode})).intValue();
                }
                if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                    Session session = (Session) contentNode.getEntityData();
                    if (session.getType() == 1000) {
                        return session.getMergedAccount() == 1 ? 2 : 1;
                    }
                }
                return 0;
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1814743752")) {
                    iSurgeon2.surgeon$dispatch("1814743752", new Object[]{this});
                    return;
                }
                MessageLog.i(MessageBoxServiceImpl.TAG, "getNonReadNumberByCode->onComplete()");
                if (this.nodeCodeMap.size() != 1) {
                    if (Env.isDebug()) {
                        throw new IllegalStateException("nodeCodeMap = " + this.nodeCodeMap.toString());
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError("-1", "nodeCodeMap = " + this.nodeCodeMap.toString(), (Object) null);
                        return;
                    }
                    return;
                }
                ContentNode next = this.nodeCodeMap.values().iterator().next();
                PropertyKey propertyKey = new PropertyKey(0, "nonReadNumber");
                PropertyKey propertyKey2 = new PropertyKey(0, SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY);
                int integer = ContentNodeValueUtil.getInteger(next, propertyKey);
                int integer2 = ContentNodeValueUtil.getInteger(next, propertyKey2);
                NonReadNumber nonReadNumber = new NonReadNumber(integer2, getType(next), integer);
                if (getResultListener != null) {
                    if (Env.isDebug()) {
                        MessageLog.i(MessageBoxServiceImpl.TAG, "getNonReadNumberByCode->nonReadNum: " + integer + " showType: " + integer2);
                        StringBuilder sb = new StringBuilder("getNonReadNumberByCode->nonReadNumber: ");
                        sb.append(nonReadNumber.toString());
                        MessageLog.i(MessageBoxServiceImpl.TAG, sb.toString());
                    }
                    getResultListener.onSuccess(nonReadNumber, callContext);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "765014683")) {
                    iSurgeon2.surgeon$dispatch("765014683", new Object[]{this, str, str2, obj});
                    return;
                }
                StringBuilder sbC = i.c("getNonReadNumberByCode->onError(", str, ", ", str2, ", ");
                sbC.append(obj);
                MessageLog.e(MessageBoxServiceImpl.TAG, sbC.toString());
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onError(str, str2, (Object) null);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(List<ContentNode> list, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "66685510")) {
                    iSurgeon2.surgeon$dispatch("66685510", new Object[]{this, list, dataInfo});
                    return;
                }
                MessageLog.i(MessageBoxServiceImpl.TAG, "getNonReadNumberByCode->onData(" + list + ")");
                if (list != null) {
                    for (ContentNode contentNode : list) {
                        if (contentNode.getEntityData() != null) {
                            MessageLog.i(MessageBoxServiceImpl.TAG, "getNonReadNumberByCode->node.EntityData = " + contentNode.getEntityData());
                        }
                        this.nodeCodeMap.put(contentNode.getNodeCode(), contentNode);
                    }
                }
            }
        }, callContext);
    }

    public void getPushStatusByConversationCodeList(List<Code> list, final GetResultListener<List<SessionPushState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568213774")) {
            iSurgeon.surgeon$dispatch("-1568213774", new Object[]{this, list, getResultListener, callContext});
        } else {
            SessionDatasource sessionDatasource = this.mSessionDataSource;
            sessionDatasource.getSessionsWithCodeList(list, new SessionResultListener(sessionDatasource, this.mMessageBoxTree, new GetResultListener<List<ConversationDO>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1389099507")) {
                        iSurgeon2.surgeon$dispatch("1389099507", new Object[]{this, str, str2, obj});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, obj);
                    }
                }

                public void onSuccess(List<ConversationDO> list2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "705911157")) {
                        iSurgeon2.surgeon$dispatch("705911157", new Object[]{this, list2, obj});
                        return;
                    }
                    if (list2 == null || list2.isEmpty()) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError((String) null, (String) null, (Object) null);
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (ConversationDO conversationDO : list2) {
                        SessionPushState sessionPushState = new SessionPushState();
                        sessionPushState.sessionCode = conversationDO.sessionCode;
                        sessionPushState.isPush = conversationDO.isPush;
                        arrayList.add(sessionPushState);
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onSuccess(arrayList, (Object) null);
                    }
                }
            }), callContext);
        }
    }

    public boolean getPushStatusBySwitchType(String str, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578640094") ? ((Boolean) iSurgeon.surgeon$dispatch("-1578640094", new Object[]{this, str, Boolean.valueOf(z), callContext})).booleanValue() : this.mMessageSettingAction.getPushStatusBySwitchType(str, z, callContext);
    }

    public void getSessionsWithParentCode(final Code code, final GetResultListener<List<ConversationDO>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390429065")) {
            iSurgeon.surgeon$dispatch("-1390429065", new Object[]{this, code, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1542180152")) {
                        iSurgeon2.surgeon$dispatch("1542180152", new Object[]{this});
                        return;
                    }
                    Code code2 = code;
                    if (code2 == null || code2.isNull()) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError("800", "param error", (Object) null);
                            return;
                        }
                        return;
                    }
                    List<Node> listListChildNode = MessageBoxServiceImpl.this.mMessageBoxTree.listChildNode(code);
                    if (listListChildNode == null || listListChildNode.isEmpty()) {
                        GetResultListener getResultListener3 = getResultListener;
                        if (getResultListener3 != null) {
                            getResultListener3.onSuccess(new ArrayList(), (Object) null);
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Node node : listListChildNode) {
                        if (node.isSessionNode()) {
                            arrayList.add(node.getDataCode());
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        MessageBoxServiceImpl.this.listSession(arrayList, getResultListener, callContext);
                        return;
                    }
                    GetResultListener getResultListener4 = getResultListener;
                    if (getResultListener4 != null) {
                        getResultListener4.onSuccess(new ArrayList(), (Object) null);
                    }
                }
            });
        }
    }

    public void listSession(GetResultListener<List<ConversationDO>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083334356")) {
            iSurgeon.surgeon$dispatch("1083334356", new Object[]{this, getResultListener, callContext});
        } else {
            SessionDatasource sessionDatasource = this.mSessionDataSource;
            sessionDatasource.getSessions(new SessionResultListener(sessionDatasource, this.mMessageBoxTree, getResultListener), callContext);
        }
    }

    public void listUnreadSession(final GetResultListener<List<ConversationDO>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701632283")) {
            iSurgeon.surgeon$dispatch("-701632283", new Object[]{this, getResultListener, callContext});
        } else {
            this.mTreeEngine.execute(Task.obtain(3, new Code("1"), new ListData()), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                List<ConversationDO> conversationDOS = new ArrayList();
                Set<Code> conversationCodes = new HashSet();

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-891875642")) {
                        iSurgeon2.surgeon$dispatch("-891875642", new Object[]{this});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onSuccess(this.conversationDOS, callContext);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1981168409")) {
                        iSurgeon2.surgeon$dispatch("1981168409", new Object[]{this, str, str2, obj});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "652961732")) {
                        iSurgeon2.surgeon$dispatch("652961732", new Object[]{this, list, dataInfo});
                        return;
                    }
                    if (list != null) {
                        for (ContentNode contentNode : list) {
                            if (contentNode.isSessionNode() && contentNode.getEntityData() != null) {
                                Session session = (Session) contentNode.getEntityData();
                                if (ValueUtil.getInteger(session.getSessionData(), "nonReadNumber") > 0 && !this.conversationCodes.contains(session.getSessionCode())) {
                                    this.conversationDOS.add(SessionConverter.convert(session, callContext));
                                    this.conversationCodes.add(session.getSessionCode());
                                }
                            }
                        }
                    }
                }
            }, callContext);
        }
    }

    @Deprecated
    public void makeAllUnReadMessageToReadBySessionCode(Code code, final GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781701871")) {
            iSurgeon.surgeon$dispatch("-1781701871", new Object[]{this, code, getResultListener, callContext});
        } else {
            this.mMessageDataSource.getUnReadMessageByCode(code, new GetResultListener<List<Message>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1059215906")) {
                        iSurgeon2.surgeon$dispatch("-1059215906", new Object[]{this, str, str2, obj});
                    }
                }

                public void onSuccess(List<Message> list, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "623753760")) {
                        iSurgeon2.surgeon$dispatch("623753760", new Object[]{this, list, obj});
                    } else {
                        new ClearMessageUnReadAction(MessageBoxServiceImpl.this.mIdentifier, MessageBoxServiceImpl.this.mMessageDataSource, MessageBoxServiceImpl.this.mMessageBoxTree, MessageBoxServiceImpl.this.mSessionDataSource, MessageBoxServiceImpl.this.mFolderRepository, MessageBoxServiceImpl.this.nodeRepository, this).execute(list, getResultListener, null, null, callContext);
                    }
                }
            }, callContext);
        }
    }

    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-993893591")) {
            throw new IllegalStateException("not impl, please use PlatformEventListenerManager");
        }
        iSurgeon.surgeon$dispatch("-993893591", new Object[]{this, event});
    }

    @Override // com.taobao.message.platform.service.impl.IEventPoster
    public <T> void postMessageUpdateEvent(String str, boolean z, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033624183")) {
            iSurgeon.surgeon$dispatch("-2033624183", new Object[]{this, str, Boolean.valueOf(z), t});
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
        if (InstrumentAPI.support(iSurgeon, "1769819211")) {
            iSurgeon.surgeon$dispatch("1769819211", new Object[]{this, str, t});
            return;
        }
        Event event = new Event();
        event.name = str;
        if (t != null) {
            event.content = t;
        }
        postEventImpl(event);
    }

    public void readExternalMessageListByMessageList(List<MessageWrapper> list, GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617535983")) {
            iSurgeon.surgeon$dispatch("-617535983", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (MessageWrapper messageWrapper : list) {
            if (messageWrapper.getMessageType() == MessageType.Message && messageWrapper.getData() != null && (messageWrapper.getData() instanceof MessageDO)) {
                arrayList.add(((MessageDO) messageWrapper.getData()).messageCode);
                arrayList2.add((MessageDO) messageWrapper.getData());
            }
        }
        this.mPlatformExternalProvider.readExternalMessageListByMessageCodeList(arrayList, new GetResultListener<List<MessageActionState>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "156937820")) {
                    iSurgeon2.surgeon$dispatch("156937820", new Object[]{this, str, str2, obj});
                }
            }

            public void onSuccess(List<MessageActionState> list2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "639272478")) {
                    iSurgeon2.surgeon$dispatch("639272478", new Object[]{this, list2, obj});
                    return;
                }
                List<Message> listListConvertMessageDOToMessage = MessageConverter.listConvertMessageDOToMessage(arrayList2, callContext);
                for (Message message : listListConvertMessageDOToMessage) {
                    if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody)) {
                        ((ChatMessageBody) message.getBody()).setReadStatus(1);
                    }
                }
                MessageBoxServiceImpl.this.postEventImpl(Event.obtain(EventType.ExternalMessageChangedTypeUpdate.name(), (String) null, ContentNodeBuilder.assembleMessageList(listListConvertMessageDOToMessage)));
            }
        }, callContext);
    }

    public void readMessageListByMessageCodeList(List<Code> list, final GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234312525")) {
            iSurgeon.surgeon$dispatch("-1234312525", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (Code code : list) {
            if (this.mPlatformExternalProvider.isExternalMessage(code)) {
                arrayList.add(code);
            } else {
                arrayList2.add(code);
            }
        }
        if (arrayList.isEmpty()) {
            readInternalMessages(arrayList2, getResultListener, callContext, null, null);
            return;
        }
        final HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String externalNodeId = this.mPlatformExternalProvider.getExternalNodeId((Code) it.next());
            if (!TextUtils.isEmpty(externalNodeId)) {
                hashSet.add(externalNodeId);
            }
        }
        this.mPlatformExternalProvider.readExternalMessageListByMessageCodeList(arrayList, new GetResultListener<List<MessageActionState>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.16
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2035605625")) {
                    iSurgeon2.surgeon$dispatch("2035605625", new Object[]{this, str, str2, obj});
                } else {
                    MessageBoxServiceImpl.this.readInternalMessages(arrayList2, getResultListener, callContext, null, hashSet);
                }
            }

            public void onSuccess(List<MessageActionState> list2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "659355003")) {
                    iSurgeon2.surgeon$dispatch("659355003", new Object[]{this, list2, obj});
                } else {
                    MessageBoxServiceImpl.this.readInternalMessages(arrayList2, getResultListener, callContext, list2, hashSet);
                }
            }
        }, callContext);
    }

    public void refreshSessions(final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479433985")) {
            iSurgeon.surgeon$dispatch("479433985", new Object[]{this, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1177257694")) {
                        iSurgeon2.surgeon$dispatch("1177257694", new Object[]{this});
                    } else {
                        MessageBoxServiceImpl.this.mMessageBoxTree.refreshTree(callContext);
                    }
                }
            });
        }
    }

    public void removeCurrentConversationWithCode(Code code, GetResultListener<Boolean, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432203964")) {
            iSurgeon.surgeon$dispatch("432203964", new Object[]{this, code, getResultListener, callContext});
            return;
        }
        this.mCurrentConversationCodeList.remove(code);
        if (getResultListener != null) {
            getResultListener.onSuccess(Boolean.TRUE, (Object) null);
        }
    }

    public void removeEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-586720315")) {
            throw new IllegalStateException("not impl, please use PlatformEventListenerManager");
        }
        iSurgeon.surgeon$dispatch("-586720315", new Object[]{this, eventListener});
    }

    public void removeExternalMessageListByMessageList(List<MessageWrapper> list, GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67213823")) {
            iSurgeon.surgeon$dispatch("67213823", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (MessageWrapper messageWrapper : list) {
            if (messageWrapper.getMessageType() == MessageType.Message && messageWrapper.getData() != null && (messageWrapper.getData() instanceof MessageDO)) {
                arrayList.add(((MessageDO) messageWrapper.getData()).messageCode);
                arrayList2.add((MessageDO) messageWrapper.getData());
            }
        }
        this.mPlatformExternalProvider.removeExternalMessageListByMessageCodeList(arrayList, new GetResultListener<List<MessageActionState>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-451139043")) {
                    iSurgeon2.surgeon$dispatch("-451139043", new Object[]{this, str, str2, obj});
                }
            }

            public void onSuccess(List<MessageActionState> list2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "631513119")) {
                    iSurgeon2.surgeon$dispatch("631513119", new Object[]{this, list2, obj});
                } else {
                    MessageBoxServiceImpl.this.postEventImpl(Event.obtain(EventType.MessageChangedTypeUpdate.name(), PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME, ContentNodeBuilder.assembleMessageList(MessageConverter.listConvertMessageDOToMessage(arrayList2, callContext))));
                }
            }
        }, callContext);
    }

    public void removeMessageListByMessageCodeList(List<Code> list, final GetResultListener<List<MessageActionState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427916705")) {
            iSurgeon.surgeon$dispatch("427916705", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (Code code : list) {
            if (this.mPlatformExternalProvider.isExternalMessage(code)) {
                arrayList.add(code);
            } else {
                arrayList2.add(code);
            }
        }
        if (arrayList.isEmpty()) {
            removeInternalMessages(arrayList2, getResultListener, callContext, null, null);
            return;
        }
        final HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String externalNodeId = this.mPlatformExternalProvider.getExternalNodeId((Code) it.next());
            if (!TextUtils.isEmpty(externalNodeId)) {
                hashSet.add(externalNodeId);
            }
        }
        this.mPlatformExternalProvider.removeExternalMessageListByMessageCodeList(arrayList, new GetResultListener<List<MessageActionState>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.18
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "819451899")) {
                    iSurgeon2.surgeon$dispatch("819451899", new Object[]{this, str, str2, obj});
                } else {
                    MessageBoxServiceImpl.this.removeInternalMessages(arrayList2, getResultListener, callContext, null, hashSet);
                }
            }

            public void onSuccess(List<MessageActionState> list2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "643836285")) {
                    iSurgeon2.surgeon$dispatch("643836285", new Object[]{this, list2, obj});
                } else {
                    MessageBoxServiceImpl.this.removeInternalMessages(arrayList2, getResultListener, callContext, list2, hashSet);
                }
            }
        }, callContext);
    }

    public void replaceMessageList(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717812216")) {
            iSurgeon.surgeon$dispatch("1717812216", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void sendMessage(Code code, List<SendMessage> list, final int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803946769")) {
            iSurgeon.surgeon$dispatch("1803946769", new Object[]{this, code, list, Integer.valueOf(i), callContext});
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SendMessage sendMessage : list) {
            arrayList.add(new MessageSendBuilder().conversationCode(code).sender(sendMessage.getSenderAccountType(), sendMessage.getSenderId()).receiver(sendMessage.getReceiverAccountType(), sendMessage.getReceiverId()).data(sendMessage.getDataType(), sendMessage.getMessageData()).layoutCardType(sendMessage.getLayoutCardType()).ext(sendMessage.getExt()).build());
        }
        Node node = this.mTreeEngine.getTree().getNode(((MessageDO) arrayList.get(0)).conversationCode);
        if (node != null && node.getDataCode() != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MessageDO) it.next()).conversationCode = node.getDataCode();
            }
        }
        AddMessageData addMessageData = new AddMessageData();
        addMessageData.setMessages(MessageConverter.listConvertMessageDOToMessage(arrayList, callContext));
        addMessageData.setType(i);
        this.mTreeEngine.execute(Task.obtain(8, code, addMessageData), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.19
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private volatile List<ContentNode> sendNode = null;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1242470871")) {
                    iSurgeon2.surgeon$dispatch("-1242470871", new Object[]{this});
                } else {
                    MessageLog.e(MessageBoxServiceImpl.TAG, "sendOnComplete");
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "211375036")) {
                    iSurgeon2.surgeon$dispatch("211375036", new Object[]{this, str, str2, obj});
                } else {
                    MessageLog.e(MessageBoxServiceImpl.TAG, new Object[]{str, str2});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(List<ContentNode> list2, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1168715545")) {
                    iSurgeon2.surgeon$dispatch("-1168715545", new Object[]{this, list2, dataInfo});
                    return;
                }
                if (list2 != null) {
                    if (this.sendNode != null || i != 0) {
                        ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, MessageBoxServiceImpl.this.mIdentifier)).postEvent(Event.obtain(EventType.MessageChangedTypeUpdate.name(), PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME, list2));
                    } else {
                        this.sendNode = list2;
                        ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, MessageBoxServiceImpl.this.mIdentifier)).postEvent(Event.obtain(EventType.MessageChangedTypeUpdate.name(), PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME, list2));
                    }
                }
            }
        }, callContext);
    }

    public void setMemCacheDatas(String str, List<MessageSettingDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106600104")) {
            iSurgeon.surgeon$dispatch("1106600104", new Object[]{this, str, list});
        } else {
            this.mMessageSettingAction.setMemCacheDatas(str, list);
        }
    }

    public void setPushStatusByConversationCodeList(final List<SessionPushState> list, final GetResultListener<List<SessionPushState>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387614462")) {
            iSurgeon.surgeon$dispatch("387614462", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<SessionPushState> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().sessionCode);
        }
        SessionDatasource sessionDatasource = this.mSessionDataSource;
        sessionDatasource.getSessionsWithCodeList(arrayList, new SessionResultListener(sessionDatasource, this.mMessageBoxTree, new GetResultListener<List<ConversationDO>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1667292769")) {
                    iSurgeon2.surgeon$dispatch("-1667292769", new Object[]{this, str, str2, obj});
                    return;
                }
                GetResultListener getResultListener2 = getResultListener;
                if (getResultListener2 != null) {
                    getResultListener2.onError(str, str2, obj);
                }
            }

            public void onSuccess(List<ConversationDO> list2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "615994401")) {
                    iSurgeon2.surgeon$dispatch("615994401", new Object[]{this, list2, obj});
                    return;
                }
                if (list2 == null || list2.isEmpty()) {
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError((String) null, (String) null, (Object) null);
                        return;
                    }
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (ConversationDO conversationDO : list2) {
                    SessionPushState sessionPushState = MessageBoxServiceImpl.this.getSessionPushState(list, conversationDO.sessionCode);
                    if (sessionPushState != null) {
                        ChangedRecoder changedRecoder = new ChangedRecoder();
                        changedRecoder.setEntryCode(conversationDO.sessionCode);
                        changedRecoder.setChangedTime(System.currentTimeMillis());
                        Map map = conversationDO.sessionData;
                        map.put("pushStatus", Boolean.valueOf(sessionPushState.isPush));
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                        HashMap map2 = new HashMap();
                        map2.put(SessionModelKey.SESSION_DATA, jSONObject.toJSONString());
                        changedRecoder.setChangedMap(map2);
                        arrayList2.add(changedRecoder);
                    }
                }
                MessageBoxServiceImpl.this.mSessionDataSource.updateSessions(arrayList2, new GetResultListener() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.9.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void onError(String str, String str2, Object obj2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1456484972")) {
                            iSurgeon3.surgeon$dispatch("1456484972", new Object[]{this, str, str2, obj2});
                            return;
                        }
                        GetResultListener getResultListener3 = getResultListener;
                        if (getResultListener3 != null) {
                            getResultListener3.onError(str, str2, obj2);
                        }
                    }

                    public void onSuccess(Object obj2, Object obj3) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-915396583")) {
                            iSurgeon3.surgeon$dispatch("-915396583", new Object[]{this, obj2, obj3});
                            return;
                        }
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        GetResultListener getResultListener3 = getResultListener;
                        if (getResultListener3 != null) {
                            getResultListener3.onSuccess(list, (Object) null);
                        }
                    }
                }, callContext);
            }
        }), callContext);
    }

    public void switchMessageSettingData(String str, boolean z, long j, GetResultListener<List<MessageSettingDO>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493798395")) {
            iSurgeon.surgeon$dispatch("-1493798395", new Object[]{this, str, Boolean.valueOf(z), Long.valueOf(j), getResultListener, callContext});
        } else {
            this.mMessageSettingAction.switchSettingBtn(str, z, j, getResultListener, callContext);
        }
    }

    public void totalNonReadNumber(final GetResultListener<Integer, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489700256")) {
            iSurgeon.surgeon$dispatch("1489700256", new Object[]{this, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1764063708")) {
                        iSurgeon2.surgeon$dispatch("1764063708", new Object[]{this});
                    } else {
                        MessageBoxServiceImpl.this.getMessageListByConversationCode(NodeConstant.ROOT_NODE_CODE, null, FetchType.FetchTypeOld, new GetResultCacheListener<List<MessageWrapper>, Object>() { // from class: com.taobao.message.platform.service.impl.MessageBoxServiceImpl.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private List<MessageWrapper> cacheDatas = null;

                            private void handleCallback(List<MessageWrapper> list) {
                                int i;
                                int i2 = 0;
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-724140976")) {
                                    iSurgeon3.surgeon$dispatch("-724140976", new Object[]{this, list});
                                    return;
                                }
                                if (list == null || list.isEmpty()) {
                                    GetResultListener getResultListener2 = getResultListener;
                                    if (getResultListener2 != null) {
                                        getResultListener2.onError((String) null, (String) null, (Object) null);
                                        return;
                                    }
                                    return;
                                }
                                for (MessageWrapper messageWrapper : list) {
                                    if (messageWrapper.getMessageType() == MessageType.Session || messageWrapper.getMessageType() == MessageType.CustomView) {
                                        if (messageWrapper.getData() != null && (messageWrapper.getData() instanceof ConversationDO) && (i = ((ConversationDO) messageWrapper.getData()).nonReadNumber) > 0) {
                                            i2 += i;
                                        }
                                    }
                                }
                                GetResultListener getResultListener3 = getResultListener;
                                if (getResultListener3 != null) {
                                    getResultListener3.onSuccess(Integer.valueOf(i2), callContext);
                                }
                            }

                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1114290715")) {
                                    iSurgeon3.surgeon$dispatch("-1114290715", new Object[]{this, str, str2, obj});
                                } else {
                                    handleCallback(this.cacheDatas);
                                }
                            }

                            public void onCache(List<MessageWrapper> list, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1123486776")) {
                                    iSurgeon3.surgeon$dispatch("-1123486776", new Object[]{this, list, obj});
                                } else {
                                    this.cacheDatas = list;
                                }
                            }

                            public void onSuccess(List<MessageWrapper> list, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1285955047")) {
                                    iSurgeon3.surgeon$dispatch("1285955047", new Object[]{this, list, obj});
                                } else if (list == null || list.isEmpty()) {
                                    handleCallback(this.cacheDatas);
                                } else {
                                    handleCallback(list);
                                }
                            }
                        }, callContext);
                    }
                }
            });
        }
    }

    public void totalSessionListNonReadNumber(boolean z, GetResultListener<Integer, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279683186")) {
            iSurgeon.surgeon$dispatch("279683186", new Object[]{this, Boolean.valueOf(z), getResultListener, callContext});
            return;
        }
        SessionDatasource sessionDatasource = this.mSessionDataSource;
        if (sessionDatasource != null) {
            sessionDatasource.getSessionsUnreadCount(z, getResultListener, callContext);
        }
    }

    public void updateMessageList(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "276829159")) {
            throw new IllegalStateException("not impl");
        }
        iSurgeon.surgeon$dispatch("276829159", new Object[]{this, list, getResultListener, callContext});
    }

    public void updateMessageListNew(List<MessageDO> list, GetResultListener<List<MessageActionState>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065846005")) {
            iSurgeon.surgeon$dispatch("-1065846005", new Object[]{this, list, getResultListener, callContext});
        }
    }

    public void clearNonReadByConversationCodeList(List<Code> list, List<String> list2, List<String> list3, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228413805")) {
            iSurgeon.surgeon$dispatch("1228413805", new Object[]{this, list, list2, list3, callContext});
        } else {
            new ClearNodeNonReadNumAction(this).execute(list, list2, list3, callContext);
        }
    }

    public void listSession(List<Code> list, GetResultListener<List<ConversationDO>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717056963")) {
            iSurgeon.surgeon$dispatch("1717056963", new Object[]{this, list, getResultListener, callContext});
        } else {
            SessionDatasource sessionDatasource = this.mSessionDataSource;
            sessionDatasource.getSessionsWithCodeList(list, new SessionResultListener(sessionDatasource, this.mMessageBoxTree, getResultListener), callContext);
        }
    }
}
