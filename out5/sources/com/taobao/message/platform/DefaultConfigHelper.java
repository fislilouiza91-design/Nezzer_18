package com.taobao.message.platform;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.ChainConfigSupport;
import com.taobao.message.msgboxtree.engine.Config;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.operator.BatchNodeChangedReverseConvertHandler;
import com.taobao.message.msgboxtree.engine.operator.ContentListConvertHandler;
import com.taobao.message.msgboxtree.engine.operator.NodeChangedConvertHandler;
import com.taobao.message.msgboxtree.engine.operator.NodeChangedReverseConvertHandler;
import com.taobao.message.msgboxtree.engine.operator.SynchronizedHandler;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.action.CheckOfficialSessionInitTaskHandler;
import com.taobao.message.msgboxtree.task.action.FetchLocalOfficialSessionTaskHandler;
import com.taobao.message.msgboxtree.task.action.FetchLocalOfficialTabTaskHandler;
import com.taobao.message.msgboxtree.task.action.FetchOfficialSessionTaskHandler;
import com.taobao.message.msgboxtree.task.action.FetchOfficialTabTaskHandler;
import com.taobao.message.msgboxtree.task.action.FolderTaskHandlerSet;
import com.taobao.message.msgboxtree.task.action.ListResult2ContentListConvertHandler;
import com.taobao.message.msgboxtree.task.action.Message2ContentListConvertHandler;
import com.taobao.message.msgboxtree.task.action.MirrorTaskHandler;
import com.taobao.message.msgboxtree.task.action.MixTimePullPagingOnlySplitHandler;
import com.taobao.message.msgboxtree.task.action.NodeTaskHandlerSet;
import com.taobao.message.msgboxtree.task.action.OfficialMessageListTaskHandler;
import com.taobao.message.msgboxtree.task.action.OfficialMessageLocalListTaskHandler;
import com.taobao.message.msgboxtree.task.action.OfficialTabAssembleTaskHandler;
import com.taobao.message.msgboxtree.task.action.RunOnceTaskHandler;
import com.taobao.message.msgboxtree.task.action.SessionListTaskHandlerSet;
import com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet;
import com.taobao.message.msgboxtree.task.action.SingleTimePagingHandler;
import com.taobao.message.msgboxtree.task.action.feature.PullRemoteListHandler;
import com.taobao.message.msgboxtree.task.action.feature.PushAndPullRemoteListHandler;
import com.taobao.message.msgboxtree.task.action.feature.PushRemoteListHandler;
import com.taobao.message.msgboxtree.task.event.AddMessageUpdateHandler;
import com.taobao.message.msgboxtree.task.event.BatchSessionChangedStoreHandler;
import com.taobao.message.msgboxtree.task.event.EventAddFolderDispatchHandler;
import com.taobao.message.msgboxtree.task.event.EventAddMessageDispatchHandler;
import com.taobao.message.msgboxtree.task.event.EventAddMessageSessionHandler;
import com.taobao.message.msgboxtree.task.event.EventAddMessageUpdateHandler;
import com.taobao.message.msgboxtree.task.event.EventAddSessionDispatchHandler;
import com.taobao.message.msgboxtree.task.event.EventAddSessionNodeHandler;
import com.taobao.message.msgboxtree.task.event.EventSessionUpdateHandler;
import com.taobao.message.msgboxtree.task.event.EventUpdateMessageHandler;
import com.taobao.message.msgboxtree.task.event.EventUpdateMessageLocalDataHandler;
import com.taobao.message.msgboxtree.task.event.FolderChangedStoreHandler;
import com.taobao.message.msgboxtree.task.event.SessionChangedStoreHandler;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.platform.task.action.BatchUpdateInvokeHandler;
import com.taobao.message.platform.task.action.CheckSessionExistHandler;
import com.taobao.message.platform.task.action.DeleteRemoteIMBASession;
import com.taobao.message.platform.task.action.EventRemoveItemTaskHandler;
import com.taobao.message.platform.task.action.EventSessionPreloadHandler;
import com.taobao.message.platform.task.action.FolderNonReadNumberChangeHandler;
import com.taobao.message.platform.task.action.GetAccountTaskHandler;
import com.taobao.message.platform.task.action.GetDraftTaskHandler;
import com.taobao.message.platform.task.action.GetLocalOfficialMessageTaskHandler;
import com.taobao.message.platform.task.action.I18NMessageHandler;
import com.taobao.message.platform.task.action.LocalConversationTaskHandler;
import com.taobao.message.platform.task.action.LocalMessageLocalDataUpdateTaskHandler;
import com.taobao.message.platform.task.action.LocalMessageRemoveTaskHandler;
import com.taobao.message.platform.task.action.LocalMessageUpdateTaskHandler;
import com.taobao.message.platform.task.action.LocalOfficialMessageUpdateTaskHandler;
import com.taobao.message.platform.task.action.MessageDescMappingTaskHandler;
import com.taobao.message.platform.task.action.MessageUpdateReportHandler;
import com.taobao.message.platform.task.action.NodeEmptyDescTaskHandler;
import com.taobao.message.platform.task.action.NodeUpdateReportHandler;
import com.taobao.message.platform.task.action.OfficialSessionReadSyncHandler;
import com.taobao.message.platform.task.action.RemoteMessageRemoveTaskHandler;
import com.taobao.message.platform.task.action.RemoteOfficialMessageReadTaskHandler;
import com.taobao.message.platform.task.action.RemoteOfficialSessionReadTaskHandler;
import com.taobao.message.platform.task.action.RemoveMessageLastMessageUpdateHandler;
import com.taobao.message.platform.task.action.SaveDraftTaskHandler;
import com.taobao.message.platform.task.action.SyncRefreshActionHandler;
import com.taobao.message.platform.task.action.UpdateFolderHandler;
import com.taobao.message.platform.task.action.UpdateInvokeHandler;
import com.taobao.message.platform.task.compute.ComputeConvertHandler;
import com.taobao.message.platform.task.compute.content.LastMessageSessionUpdateHandler;
import com.taobao.message.platform.task.compute.remind.BatchClearUnreadSessionsFilterHandler;
import com.taobao.message.platform.task.compute.remind.OfficialRemindClearInterceptHandler;
import com.taobao.message.platform.task.compute.remind.OfficialRemindValueClearHandler;
import com.taobao.message.platform.task.compute.remind.RemindClearAllDispatchHandler;
import com.taobao.message.platform.task.compute.remind.RemindClearAllRemoteHandler;
import com.taobao.message.platform.task.compute.remind.RemindClearAllUnReadMessagesHandler;
import com.taobao.message.platform.task.compute.remind.RemindClearInterceptHandler;
import com.taobao.message.platform.task.compute.remind.RemindClearRemoteHandler;
import com.taobao.message.platform.task.compute.remind.RemindGetAndSetHandler;
import com.taobao.message.platform.task.compute.remind.RemindLongCompareAndSetHandler;
import com.taobao.message.platform.task.compute.remind.RemindSelfValueHandler;
import com.taobao.message.platform.task.compute.remind.RemindSumChangedCheckHandler;
import com.taobao.message.platform.task.compute.remind.RemindSumClearDispatchHandler;
import com.taobao.message.platform.task.compute.remind.RemindSumHandler;
import com.taobao.message.platform.task.compute.remind.RemindValueClearAndDeleteConversationHandler;
import com.taobao.message.platform.task.compute.remind.RemindValueClearHandler;
import com.taobao.message.platform.task.mapping.AccountAttrMappingHandler;
import com.taobao.message.platform.task.mapping.CompareLongMappingHandler;
import com.taobao.message.platform.task.mapping.PriorityMappingHandler;
import com.taobao.message.platform.task.mapping.RemindListMappingHandler;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultConfigHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    protected static final String DEFAULT_TYPE_KEY = "remindType";
    protected static final String DEFAULT_VALUE_KEY = "nonReadNumber";
    protected static final String REMIND_PROPERTY = "nonReadNumber";
    protected FolderRepository mFolderRepository;
    protected String mIdentifier;
    protected MessageRepository mMessageRepository;
    protected NodeRepository mNodeRepository;
    protected OfficialMessageRepository mOfficialMessageRepository;
    protected OfficialTabRepository mOfficialTabRepository;
    protected SessionRepository mSessionRepository;
    protected TreeExternalProvider mTreeExternalProvider;
    protected SynchronizedHandler synchronizedHandler;
    protected SynchronizedHandler synchronizedOfficialHandler;

    public DefaultConfigHelper(MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository, NodeRepository nodeRepository, OfficialMessageRepository officialMessageRepository, OfficialTabRepository officialTabRepository, TreeExternalProvider treeExternalProvider, String str) {
        this.synchronizedHandler = new SynchronizedHandler();
        this.synchronizedOfficialHandler = new SynchronizedHandler();
        this.mMessageRepository = messageRepository;
        this.mSessionRepository = sessionRepository;
        this.mFolderRepository = folderRepository;
        this.mNodeRepository = nodeRepository;
        this.mTreeExternalProvider = treeExternalProvider;
        this.mIdentifier = str;
        this.mOfficialMessageRepository = officialMessageRepository;
        this.mOfficialTabRepository = officialTabRepository;
    }

    private void configClearAllOfficialsRemindTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218279366")) {
            iSurgeon.surgeon$dispatch("-1218279366", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, true));
        arrayList.add(new BatchNodeChangedReverseConvertHandler());
        arrayList.add(new BatchSessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new BatchClearUnreadSessionsFilterHandler());
        arrayList.add(new ListResult2ContentListConvertHandler());
        arrayList.add(new SessionListTaskHandlerSet.TargetSessionTypeListTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_CLEAR_ALL_OFFICIAL_REMIND, "EXTENT_CLEAR_ALL_OFFICIAL_REMIND", null, arrayList);
    }

    private void configViewChain(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36788456")) {
            iSurgeon.surgeon$dispatch("-36788456", new Object[]{this, chainConfigSupport});
            return;
        }
        List<TaskHandler> listViewMappingSubBatchChain = viewMappingSubBatchChain();
        ArrayList arrayList = new ArrayList(listViewMappingSubBatchChain);
        arrayList.add(createRemindListMappingHandle());
        configFetchTask(chainConfigSupport, arrayList);
        configListTask(chainConfigSupport, arrayList);
        configListMessageTask(chainConfigSupport, listViewMappingSubBatchChain);
        configAddMessageTask(chainConfigSupport);
        configUpdateMessageTask(chainConfigSupport, arrayList);
        configUpdateMessageLocalDataTask(chainConfigSupport);
        configAddMessageItemTask(chainConfigSupport, arrayList);
        configUpdateNodeTask(chainConfigSupport, arrayList);
        configUpdateNodeItemTask(chainConfigSupport, arrayList);
        configSendMessageTask(chainConfigSupport);
        configClearRemindTask(chainConfigSupport);
        configSaveDraftTask(chainConfigSupport);
        configGlobalRefreshTask(chainConfigSupport);
        congigRemoveTask(chainConfigSupport);
        configRemoveItemTask(chainConfigSupport, listViewMappingSubBatchChain);
        configSessionPreLoadTask(chainConfigSupport, arrayList);
        configRecallItemTask(chainConfigSupport, listViewMappingSubBatchChain);
        configInitOfficialSessionsTask(chainConfigSupport);
        configUpdateOfficialSessionsTask(chainConfigSupport, arrayList);
        configListOfficialSessionsTask(chainConfigSupport);
        configListOfficialTabTask(chainConfigSupport);
        configOfficialListMessageTask(chainConfigSupport, listViewMappingSubBatchChain);
        configReadOfficialMessageTask(chainConfigSupport);
        configReadOfficialSessionTask(chainConfigSupport);
        configClearAllRemindTask(chainConfigSupport);
        configClearOfficialRemindTask(chainConfigSupport);
        configClearAllOfficialsRemindTask(chainConfigSupport);
        configClearMergeOfficialWithChildRemindTask(chainConfigSupport);
    }

    private void inject(List<TaskHandler> list, Map<TaskHandler, Config> map, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861125327")) {
            iSurgeon.surgeon$dispatch("-1861125327", new Object[]{this, list, map, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.mTreeExternalProvider != null) {
            HashMap map2 = new HashMap(1);
            List<TaskHandler> externalHandler = this.mTreeExternalProvider.getExternalHandler(i, i2, map);
            if (!map2.isEmpty()) {
                map.putAll(map2);
            }
            if (externalHandler != null) {
                list.addAll(externalHandler);
            }
        }
    }

    private List<TaskHandler> viewMappingSubBatchChain() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240817137")) {
            return (List) iSurgeon.surgeon$dispatch("1240817137", new Object[]{this});
        }
        NodeEmptyDescTaskHandler nodeEmptyDescTaskHandler = new NodeEmptyDescTaskHandler();
        AccountAttrMappingHandler accountAttrMappingHandler = new AccountAttrMappingHandler();
        GetAccountTaskHandler getAccountTaskHandler = new GetAccountTaskHandler(this.mIdentifier);
        GetDraftTaskHandler getDraftTaskHandler = new GetDraftTaskHandler();
        MessageDescMappingTaskHandler messageDescMappingTaskHandler = new MessageDescMappingTaskHandler();
        PriorityMappingHandler priorityMappingHandler = new PriorityMappingHandler(new PropertyKey("content"), LastMessageSessionUpdateHandler.LOCAL_KEY_LAST_MSG_SUMMRY);
        ArrayList arrayList = new ArrayList();
        arrayList.add(LastMessageSessionUpdateHandler.LOCAL_KEY_LAST_MSG_TIME);
        arrayList.add(new PropertyKey(SessionViewMappingKey.VIEW_ATTR_VIEW_MODIFY_TIME));
        CompareLongMappingHandler compareLongMappingHandler = new CompareLongMappingHandler(new PropertyKey(SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_KEY), arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new I18NMessageHandler());
        arrayList2.add(nodeEmptyDescTaskHandler);
        arrayList2.add(accountAttrMappingHandler);
        arrayList2.add(getAccountTaskHandler);
        arrayList2.add(messageDescMappingTaskHandler);
        arrayList2.add(getDraftTaskHandler);
        arrayList2.add(priorityMappingHandler);
        arrayList2.add(compareLongMappingHandler);
        return arrayList2;
    }

    public void cleanAllMessageUnReadStatus(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259284526")) {
            iSurgeon.surgeon$dispatch("259284526", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RemindClearAllUnReadMessagesHandler("nonReadNumber", "nonReadNumber"));
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new NodeTaskHandlerSet.ListNodeIdTaskHandler());
        chainConfigSupport.setHandlerList(15, "CLEAR_ALL_MESSAGE_UNREAD_STATUS", null, arrayList);
    }

    public void config(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834263938")) {
            iSurgeon.surgeon$dispatch("834263938", new Object[]{this, chainConfigSupport});
            return;
        }
        configInitTask(chainConfigSupport);
        configMountTask(chainConfigSupport);
        configViewChain(chainConfigSupport);
        configComputeChain(chainConfigSupport);
        cleanAllMessageUnReadStatus(chainConfigSupport);
    }

    public void configAddMessageItemTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54516305")) {
            iSurgeon.surgeon$dispatch("54516305", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, true));
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new FolderChangedStoreHandler(this.mFolderRepository));
        arrayList.add(new LastMessageSessionUpdateHandler());
        arrayList.add(new RemindSumChangedCheckHandler("nonReadNumber"));
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        arrayList.add(new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_ADD_MESSAGE_ITEM, "NodeTaskType.EVENT_ADD_MESSAGE_ITEM", null, arrayList);
    }

    public void configAddMessageTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801968813")) {
            iSurgeon.surgeon$dispatch("801968813", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(10001, "EVENT_ADD_MESSAGE", null, Arrays.asList(new I18NMessageHandler(), new AccountAttrMappingHandler(), new GetAccountTaskHandler(this.mIdentifier), new MessageDescMappingTaskHandler(), new EventAddMessageUpdateHandler(), new CheckSessionExistHandler(this.mIdentifier, this.mNodeRepository), new EventAddMessageSessionHandler(), new EventAddMessageDispatchHandler()));
        }
    }

    public void configClearAllRemindTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980435776")) {
            iSurgeon.surgeon$dispatch("980435776", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RemindClearAllDispatchHandler());
        arrayList.add(new RemindClearAllRemoteHandler());
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_CLEAR_ALL_REMIND, "EXTENT_CLEAR_ALL_REMIND", null, arrayList);
    }

    public void configClearMergeOfficialWithChildRemindTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903717990")) {
            iSurgeon.surgeon$dispatch("903717990", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BatchUpdateInvokeHandler());
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new BatchNodeChangedReverseConvertHandler());
        arrayList.add(new BatchSessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new OfficialRemindValueClearHandler("nonReadNumber", "nonReadNumber"));
        arrayList.add(new BatchClearUnreadSessionsFilterHandler());
        arrayList.add(new ListResult2ContentListConvertHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_CLEAR_MERGE_OFFICIAL_REMIND, "EXTENT_CLEAR_MERGE_OFFICIAL_REMIND", null, arrayList);
    }

    @Deprecated
    public void configClearOfficialRemindTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705216802")) {
            iSurgeon.surgeon$dispatch("-705216802", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UpdateInvokeHandler());
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new OfficialRemindValueClearHandler("nonReadNumber", "nonReadNumber"));
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new OfficialRemindClearInterceptHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_CLEAR_OFFICIAL_REMIND, "EXTENT_CLEAR_OFFICIAL_REMIND", null, arrayList);
    }

    public void configClearRemindTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903302163")) {
            iSurgeon.surgeon$dispatch("1903302163", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RemindSumClearDispatchHandler("nonReadNumber"));
        arrayList.add(new UpdateFolderHandler());
        arrayList.add(new UpdateInvokeHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new FolderChangedStoreHandler(this.mFolderRepository));
        arrayList.add(new RemindClearRemoteHandler(this.mIdentifier, "nonReadNumber"));
        arrayList.add(new RemindValueClearHandler("nonReadNumber", "nonReadNumber"));
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new RemindClearInterceptHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        arrayList.add(new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository));
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_CLEAR_REMIND, "EXTENT_CLEAR_REMIND", null, arrayList);
    }

    public void configComputeChain(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610133268")) {
            iSurgeon.surgeon$dispatch("-1610133268", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_COMPUTE_REMIND, "PlatformTaskType.EXTENT_COMPUTE_REMIND", null, Arrays.asList(this.synchronizedHandler, new MirrorTaskHandler(), new RemindLongCompareAndSetHandler("nonReadNumber", new PropertyKey(SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_KEY), new PropertyKey("nonReadNumber"), new PropertyKey(1, "readPos"), new PropertyKey(1, "nonReadNumber")), new RemindGetAndSetHandler("nonReadNumber", new PropertyKey(1, "nonReadNumber")), new RemindSumHandler("nonReadNumber", "remindType"), new RemindSelfValueHandler("nonReadNumber", "remindType", "nonReadNumber"), new ComputeConvertHandler(), new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository), new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository)));
        }
    }

    public void configFetchTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245992908")) {
            iSurgeon.surgeon$dispatch("1245992908", new Object[]{this, chainConfigSupport, list});
            return;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i), new Config(true));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository));
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        arrayList.add(new NodeTaskHandlerSet.FetchTaskHandler());
        chainConfigSupport.setHandlerList(2, "FETCH", map, arrayList);
    }

    public void configGlobalRefreshTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19065127")) {
            iSurgeon.surgeon$dispatch("-19065127", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(10, "GLOBAL_REFRESH", null, Collections.singletonList(new SyncRefreshActionHandler(this.mIdentifier)));
        }
    }

    public void configInitOfficialSessionsTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "581038239")) {
            iSurgeon.surgeon$dispatch("581038239", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new CheckOfficialSessionInitTaskHandler(this.mSessionRepository, this.mIdentifier));
        arrayList.add(new FetchOfficialSessionTaskHandler(this.mSessionRepository, this.mIdentifier));
        chainConfigSupport.setHandlerList(NodeTaskType.INIT_OFFICIAL_SESSION, "INIT_OFFICIAL_SESSION", null, arrayList);
    }

    public void configInitTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532018135")) {
            iSurgeon.surgeon$dispatch("1532018135", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(1, "INIT", null, Collections.singletonList(new NodeTaskHandlerSet.InitTaskHandler(this.mIdentifier, this.mNodeRepository, 30)));
        }
    }

    public void configListMessageTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923343579")) {
            iSurgeon.surgeon$dispatch("923343579", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ListResult2ContentListConvertHandler listResult2ContentListConvertHandler = new ListResult2ContentListConvertHandler();
        SingleTimePagingHandler singleTimePagingHandler = new SingleTimePagingHandler();
        MixTimePullPagingOnlySplitHandler mixTimePullPagingOnlySplitHandler = new MixTimePullPagingOnlySplitHandler();
        PullRemoteListHandler pullRemoteListHandler = new PullRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        PushAndPullRemoteListHandler pushAndPullRemoteListHandler = new PushAndPullRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        PushRemoteListHandler pushRemoteListHandler = new PushRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        HashMap map = new HashMap();
        map.put(listResult2ContentListConvertHandler, new Config(true));
        map.put(mixTimePullPagingOnlySplitHandler, new Config(true));
        map.put(singleTimePagingHandler, new Config(true));
        map.put(pushAndPullRemoteListHandler, new Config(true));
        map.put(pullRemoteListHandler, new Config(true));
        map.put(pushRemoteListHandler, new Config(true));
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i), new Config(true));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        inject(arrayList, map, 3, 1);
        inject(arrayList, map, 3, 2);
        arrayList.add(singleTimePagingHandler);
        arrayList.add(listResult2ContentListConvertHandler);
        arrayList.add(mixTimePullPagingOnlySplitHandler);
        inject(arrayList, map, 3, 0);
        arrayList.add(pushAndPullRemoteListHandler);
        arrayList.add(pullRemoteListHandler);
        arrayList.add(pushRemoteListHandler);
        arrayList.add(new MirrorTaskHandler());
        arrayList.add(new SessionListTaskHandlerSet.ListTaskHandler(this.mSessionRepository));
        arrayList.add(createLoadSessionMsgListTaskHandler());
        arrayList.add(new NodeTaskHandlerSet.ListTaskHandler());
        chainConfigSupport.setHandlerList(11, "LIST_MESSAGE", map, arrayList);
    }

    public void configListOfficialSessionsTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010976211")) {
            iSurgeon.surgeon$dispatch("-2010976211", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new FetchLocalOfficialSessionTaskHandler(this.mSessionRepository));
        arrayList.add(new FetchOfficialSessionTaskHandler(this.mSessionRepository, this.mIdentifier));
        chainConfigSupport.setHandlerList(NodeTaskType.LIST_OFFICIAL_SESSION, "LIST_OFFICIAL_SESSION", null, arrayList);
    }

    public void configListOfficialTabTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925586163")) {
            iSurgeon.surgeon$dispatch("-1925586163", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new OfficialTabAssembleTaskHandler());
        arrayList.add(new FetchLocalOfficialTabTaskHandler(this.mOfficialTabRepository));
        arrayList.add(new FetchOfficialTabTaskHandler(this.mIdentifier, this.mOfficialTabRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.LIST_OFFICIAL_TAB, "LIST_OFFICIAL_TAB", null, arrayList);
    }

    public void configListTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212878250")) {
            iSurgeon.surgeon$dispatch("-212878250", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ListResult2ContentListConvertHandler listResult2ContentListConvertHandler = new ListResult2ContentListConvertHandler();
        SingleTimePagingHandler singleTimePagingHandler = new SingleTimePagingHandler();
        MixTimePullPagingOnlySplitHandler mixTimePullPagingOnlySplitHandler = new MixTimePullPagingOnlySplitHandler();
        PullRemoteListHandler pullRemoteListHandler = new PullRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        PushAndPullRemoteListHandler pushAndPullRemoteListHandler = new PushAndPullRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        PushRemoteListHandler pushRemoteListHandler = new PushRemoteListHandler(this.mNodeRepository, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        HashMap map = new HashMap();
        map.put(listResult2ContentListConvertHandler, new Config(true));
        map.put(mixTimePullPagingOnlySplitHandler, new Config(true));
        map.put(singleTimePagingHandler, new Config(true));
        map.put(pushAndPullRemoteListHandler, new Config(true));
        map.put(pullRemoteListHandler, new Config(true));
        map.put(pushRemoteListHandler, new Config(true));
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i), new Config(true));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        inject(arrayList, map, 3, 1);
        inject(arrayList, map, 3, 2);
        arrayList.add(singleTimePagingHandler);
        arrayList.add(listResult2ContentListConvertHandler);
        arrayList.add(mixTimePullPagingOnlySplitHandler);
        inject(arrayList, map, 3, 0);
        arrayList.add(pushAndPullRemoteListHandler);
        arrayList.add(pullRemoteListHandler);
        arrayList.add(pushRemoteListHandler);
        arrayList.add(new MirrorTaskHandler());
        arrayList.add(new SessionListTaskHandlerSet.ListTaskHandler(this.mSessionRepository));
        arrayList.add(createLoadSessionMsgListTaskHandler());
        arrayList.add(new NodeTaskHandlerSet.ListTaskHandler());
        chainConfigSupport.setHandlerList(3, "LIST", map, arrayList);
    }

    public void configMountTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904815046")) {
            iSurgeon.surgeon$dispatch("-904815046", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(7, "MOUNT", null, Arrays.asList(new SessionListTaskHandlerSet.MountTaskHandler(this.mIdentifier, this.mSessionRepository), new NodeTaskHandlerSet.MountTaskHandler()));
        }
    }

    public void configOfficialListMessageTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679368688")) {
            iSurgeon.surgeon$dispatch("679368688", new Object[]{this, chainConfigSupport, list});
            return;
        }
        OfficialMessageListTaskHandler officialMessageListTaskHandler = new OfficialMessageListTaskHandler(this.mOfficialMessageRepository, this.mIdentifier);
        OfficialMessageLocalListTaskHandler officialMessageLocalListTaskHandler = new OfficialMessageLocalListTaskHandler(this.mOfficialMessageRepository, this.mIdentifier);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(officialMessageListTaskHandler);
        arrayList.add(officialMessageLocalListTaskHandler);
        chainConfigSupport.setHandlerList(NodeTaskType.LIST_OFFICIAL_MESSAGE, "LIST_OFFICIAL_MESSAGE", null, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new AccountAttrMappingHandler());
        arrayList2.add(new GetAccountTaskHandler(this.mIdentifier, true));
        arrayList2.add(new Message2ContentListConvertHandler());
        arrayList2.add(officialMessageListTaskHandler);
        arrayList2.add(officialMessageLocalListTaskHandler);
        chainConfigSupport.setHandlerList(NodeTaskType.LIST_OFFICIAL_MESSAGE_WITH_ACCOUNT, "LIST_OFFICIAL_MESSAGE_WITH_ACCOUNT", null, arrayList2);
    }

    public void configReadOfficialMessageTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733648775")) {
            iSurgeon.surgeon$dispatch("1733648775", new Object[]{this, chainConfigSupport});
            return;
        }
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_READ_OFFICIAL_MESSAGE_ITEM_BY_ID, "EVENT_READ_OFFICIAL_MESSAGE_ITEM_BY_ID", null, Arrays.asList(new GetLocalOfficialMessageTaskHandler()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(new MessageUpdateReportHandler(this.mIdentifier));
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new AccountAttrMappingHandler());
        arrayList.add(new GetAccountTaskHandler(this.mIdentifier, true));
        arrayList.add(new Message2ContentListConvertHandler());
        arrayList.add(new LocalOfficialMessageUpdateTaskHandler());
        arrayList.add(new RemoteOfficialMessageReadTaskHandler(this.mIdentifier));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_READ_OFFICIAL_MESSAGE_ITEM, "EVENT_READ_OFFICIAL_MESSAGE_ITEM", null, arrayList);
    }

    public void configReadOfficialSessionTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516311530")) {
            iSurgeon.surgeon$dispatch("-1516311530", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new OfficialSessionReadSyncHandler());
        arrayList.add(new RemoteOfficialSessionReadTaskHandler(this.mIdentifier));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_READ_OFFICIAL_SESSION_ITEM, "EVENT_READ_OFFICIAL_SESSION_ITEM", null, arrayList);
    }

    public void configRecallItemTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436246332")) {
            iSurgeon.surgeon$dispatch("436246332", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, true));
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new FolderNonReadNumberChangeHandler(this.mFolderRepository, this.mIdentifier));
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new RemoveMessageLastMessageUpdateHandler());
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new LocalMessageRemoveTaskHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(16, "NodeTaskType.RECALL", null, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new RemindSumClearDispatchHandler("nonReadNumber"));
        arrayList2.add(this.synchronizedHandler);
        arrayList2.add(new NodeChangedReverseConvertHandler());
        arrayList2.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList2.add(new RemindClearRemoteHandler(this.mIdentifier, "nonReadNumber"));
        arrayList2.add(new RemindValueClearAndDeleteConversationHandler("nonReadNumber", "nonReadNumber"));
        arrayList2.add(new LocalConversationTaskHandler("nonReadNumber", "nonReadNumber"));
        arrayList2.add(new NodeChangedConvertHandler());
        arrayList2.add(new DeleteRemoteIMBASession());
        arrayList2.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_DELETE_CONVERSATION, "EVENT_DELETE_CONVERSATION", null, arrayList2);
    }

    public void configRemoveItemTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379399377")) {
            iSurgeon.surgeon$dispatch("-1379399377", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, true));
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new FolderNonReadNumberChangeHandler(this.mFolderRepository, this.mIdentifier));
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new RemoveMessageLastMessageUpdateHandler());
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new RemoteMessageRemoveTaskHandler());
        arrayList.add(new LocalMessageRemoveTaskHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_REMOVE_ITEM, "EVENT_REMOVE_ITEM", null, arrayList);
    }

    public void configSaveDraftTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637403589")) {
            iSurgeon.surgeon$dispatch("637403589", new Object[]{this, chainConfigSupport});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UpdateInvokeHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new SaveDraftTaskHandler());
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        chainConfigSupport.setHandlerList(PlatformTaskType.SAVE_DRAFT, "SAVE_DRAFT", null, arrayList);
    }

    public void configSendMessageTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112545216")) {
            iSurgeon.surgeon$dispatch("1112545216", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(8, "ADD_MESSAGE", null, Arrays.asList(new I18NMessageHandler(), new AccountAttrMappingHandler(), new GetAccountTaskHandler(this.mIdentifier), new MessageDescMappingTaskHandler(), new AddMessageUpdateHandler(), new SessionTaskHandlerSet.AddTaskHandler(this.mMessageRepository)));
        }
    }

    public void configSessionPreLoadTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866298709")) {
            iSurgeon.surgeon$dispatch("-866298709", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EventSessionPreloadHandler(this.mIdentifier));
        arrayList.addAll(list);
        arrayList.add(new ListResult2ContentListConvertHandler());
        arrayList.add(new SessionListTaskHandlerSet.ListTaskHandler(this.mSessionRepository));
        arrayList.add(new NodeTaskHandlerSet.ListTaskHandler());
        chainConfigSupport.setHandlerList(PlatformTaskType.EXTENT_PRELOAD_SESSION, "PlatformTaskType.EXTENT_PRELOAD_SESSION", null, arrayList);
    }

    public void configUpdateMessageLocalDataTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894481502")) {
            iSurgeon.surgeon$dispatch("1894481502", new Object[]{this, chainConfigSupport});
            return;
        }
        chainConfigSupport.setHandlerList(17, "UPDATE_MESSAGE_LOCAL_DATA", null, Arrays.asList(new I18NMessageHandler(), new AccountAttrMappingHandler(), new GetAccountTaskHandler(this.mIdentifier), new MessageDescMappingTaskHandler(), new EventUpdateMessageLocalDataHandler(), new CheckSessionExistHandler(this.mIdentifier, this.mNodeRepository), new EventAddMessageSessionHandler(), new EventAddMessageDispatchHandler()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new LocalMessageLocalDataUpdateTaskHandler());
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_UPDATE_MESSAGE_LOCAL_DATA_ITEM, "EVENT_UPDATE_MESSAGE_LOCAL_DATA_ITEM", null, arrayList);
    }

    public void configUpdateMessageTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160210672")) {
            iSurgeon.surgeon$dispatch("-1160210672", new Object[]{this, chainConfigSupport, list});
            return;
        }
        chainConfigSupport.setHandlerList(13, "UPDATE_MESSAGE", null, Arrays.asList(new I18NMessageHandler(), new AccountAttrMappingHandler(), new GetAccountTaskHandler(this.mIdentifier), new MessageDescMappingTaskHandler(), new EventUpdateMessageHandler(), new CheckSessionExistHandler(this.mIdentifier, this.mNodeRepository), new EventAddMessageSessionHandler(), new EventAddMessageDispatchHandler()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RunOnceTaskHandler());
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, true));
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new NodeChangedReverseConvertHandler());
        arrayList.add(new SessionChangedStoreHandler(this.mSessionRepository));
        arrayList.add(new FolderChangedStoreHandler(this.mFolderRepository));
        arrayList.add(new NodeChangedConvertHandler());
        arrayList.add(new LocalMessageUpdateTaskHandler());
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        arrayList.add(new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_UPDATE_MESSAGE_ITEM, "EVENT_UPDATE_MESSAGE_ITEM", null, arrayList);
    }

    public void configUpdateNodeItemTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161731606")) {
            iSurgeon.surgeon$dispatch("161731606", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NodeUpdateReportHandler(this.mIdentifier, false));
        arrayList.addAll(list);
        arrayList.add(new ContentListConvertHandler());
        arrayList.add(this.synchronizedHandler);
        arrayList.add(new SessionTaskHandlerSet.FetchTaskHandler(this.mSessionRepository));
        arrayList.add(new FolderTaskHandlerSet.FetchTaskHandler(this.mFolderRepository));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_UPDATE_NODE_DATA_ITEM, "EVENT_UPDATE_NODE_DATA_ITEM", null, arrayList);
    }

    public void configUpdateNodeTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026312675")) {
            iSurgeon.surgeon$dispatch("1026312675", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.add(new EventSessionUpdateHandler());
        arrayList.add(new EventAddSessionNodeHandler());
        arrayList.add(new EventAddFolderDispatchHandler());
        arrayList.add(new EventAddSessionDispatchHandler());
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_UPDATE_DATA, "EVENT_UPDATE_DATA", null, arrayList);
    }

    public void configUpdateOfficialSessionsTask(ChainConfigSupport chainConfigSupport, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742867831")) {
            iSurgeon.surgeon$dispatch("-1742867831", new Object[]{this, chainConfigSupport, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.synchronizedOfficialHandler);
        arrayList.add(new FetchOfficialSessionTaskHandler(this.mSessionRepository, this.mIdentifier));
        chainConfigSupport.setHandlerList(NodeTaskType.EVENT_OFFICIAL_SESSION_UPDATE, "EVENT_OFFICIAL_SESSION_UPDATE", null, arrayList);
    }

    public void congigRemoveTask(ChainConfigSupport chainConfigSupport) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233468532")) {
            iSurgeon.surgeon$dispatch("-1233468532", new Object[]{this, chainConfigSupport});
        } else {
            chainConfigSupport.setHandlerList(5, "REMOVE", null, Arrays.asList(new MirrorTaskHandler(), new EventRemoveItemTaskHandler(), new EventAddMessageDispatchHandler()));
        }
    }

    public SessionTaskHandlerSet.LoadSessionMsgListTaskHandler createLoadSessionMsgListTaskHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1363795619") ? (SessionTaskHandlerSet.LoadSessionMsgListTaskHandler) iSurgeon.surgeon$dispatch("1363795619", new Object[]{this}) : new SessionTaskHandlerSet.LoadSessionMsgListTaskHandler(this.mMessageRepository);
    }

    public TaskHandler createRemindListMappingHandle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1084595966") ? (TaskHandler) iSurgeon.surgeon$dispatch("-1084595966", new Object[]{this}) : new RemindListMappingHandler();
    }

    public DefaultConfigHelper(MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository, NodeRepository nodeRepository, OfficialMessageRepository officialMessageRepository, OfficialTabRepository officialTabRepository, String str) {
        this(messageRepository, sessionRepository, folderRepository, nodeRepository, officialMessageRepository, officialTabRepository, null, str);
    }
}
