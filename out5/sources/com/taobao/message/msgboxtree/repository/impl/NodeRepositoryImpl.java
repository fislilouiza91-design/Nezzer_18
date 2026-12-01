package com.taobao.message.msgboxtree.repository.impl;

import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.NodeCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.cache.ForeverMemoryCache;
import com.taobao.message.kit.cache.MemoryCache;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.provider.LogProvider;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.CollectionUtil;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.KVStore;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.TreeMonitorConstants;
import com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper;
import com.taobao.message.msgboxtree.local.db.dao.TreeDaoBus;
import com.taobao.message.msgboxtree.local.db.utils.DBModelConvert;
import com.taobao.message.msgboxtree.model.CursorTime;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.remote.InitNodeData;
import com.taobao.message.msgboxtree.remote.NodeConverter;
import com.taobao.message.msgboxtree.remote.QueryNodeListData;
import com.taobao.message.msgboxtree.remote.QueryTreeInfoData;
import com.taobao.message.msgboxtree.remote.TreeRemoteInterface;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionDO;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.InitResult;
import com.taobao.message.msgboxtree.repository.InitSessionResult;
import com.taobao.message.msgboxtree.repository.MessageBoxHookManager;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.QueryPageResult;
import com.taobao.message.msgboxtree.repository.QueryStructResult;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.msgboxtree.util.MessageContainUtil;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.orm_common.model.NodeModel;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeRepositoryImpl implements NodeRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String LOCAL_STORE_KEY = "message_treeVersion";
    private static final String LOCAL_STORE_REMOTE_KEY = "remote_message_treeVersion";
    private static final String TAG = "NodeRepositoryImpl";
    private FolderRepository mFolderRepository;
    private String mIdentifier;
    private MessageRepository mMessageRepository;
    MemoryCache<Code, Node> mNodeMemoryCache = new ForeverMemoryCache();
    private SessionRepository mSessionRepository;

    public NodeRepositoryImpl(String str, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        this.mIdentifier = str;
        this.mMessageRepository = messageRepository;
        this.mSessionRepository = sessionRepository;
        this.mFolderRepository = folderRepository;
    }

    private void addUTMessageMonitor(Message message) {
        ChatMessageBody chatMessageBody;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762940155")) {
            iSurgeon.surgeon$dispatch("-1762940155", new Object[]{this, message});
        } else {
            if (message == null || (chatMessageBody = (ChatMessageBody) message.getBody()) == null || chatMessageBody.getExt() == null) {
                return;
            }
            IMUTMonitorManager.getInstance().addMessageMonitorFromQueryMessageList(message.getFromTaskId(), (String) chatMessageBody.getExt().get("fromAccountId"), (String) chatMessageBody.getExt().get("routeAccountId"), d.b((String) chatMessageBody.getExt().get("fromAccountType"), ""), d.b((String) chatMessageBody.getExt().get("routeAccountType"), ""), message.getMessageCode().getId());
        }
    }

    private String getCurrentVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770396787")) {
            return (String) iSurgeon.surgeon$dispatch("-770396787", new Object[]{this});
        }
        return KVStore.getStringKV(LOCAL_STORE_KEY + this.mIdentifier);
    }

    private String getRemoteVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762715654")) {
            return (String) iSurgeon.surgeon$dispatch("-762715654", new Object[]{this});
        }
        return KVStore.getStringKV(LOCAL_STORE_REMOTE_KEY + this.mIdentifier);
    }

    private QueryPageResult handlePageResult(QueryNodeListData queryNodeListData, int i, CallContext callContext) {
        List<NodeImpl> list;
        NodeImpl nodeImpl;
        List<NodeImpl> list2;
        List<NodeImpl> listConvert;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610477799")) {
            return (QueryPageResult) iSurgeon.surgeon$dispatch("-1610477799", new Object[]{this, queryNodeListData, Integer.valueOf(i), callContext});
        }
        QueryPageResult queryPageResult = new QueryPageResult();
        ArrayList arrayList = new ArrayList();
        if (queryNodeListData.getNodeList() == null || queryNodeListData.getNodeList().isEmpty()) {
            list = null;
        } else {
            CursorTime cursorTime = new CursorTime();
            List<NodeImpl> listConvert2 = NodeConverter.convert(queryNodeListData.getTreeVersion(), queryNodeListData.getNodeList(), cursorTime);
            if (listConvert2 != null && !listConvert2.isEmpty()) {
                queryPageResult.setEndCursorTime(((NodeImpl) a.a(1, listConvert2)).getSortKey());
                queryPageResult.setStartCursorTime(cursorTime.startCursorTime);
                arrayList.addAll(listConvert2);
            }
            list = listConvert2;
        }
        if (queryNodeListData.getCurrentNodeInfo() != null) {
            NodeImpl nodeImplConvert = NodeConverter.convert(queryNodeListData.getTreeVersion(), queryNodeListData.getCurrentNodeInfo());
            arrayList.add(nodeImplConvert);
            nodeImpl = nodeImplConvert;
        } else {
            nodeImpl = null;
        }
        if (queryNodeListData.getUnconfiguredNodeList() == null || queryNodeListData.getUnconfiguredNodeList().isEmpty()) {
            list2 = null;
        } else {
            List<NodeImpl> listConvert3 = NodeConverter.convert(queryNodeListData.getTreeVersion(), queryNodeListData.getUnconfiguredNodeList());
            if (listConvert3 != null) {
                arrayList.addAll(listConvert3);
            }
            list2 = listConvert3;
        }
        if (queryNodeListData.getVirtualNodeList() != null && !queryNodeListData.getVirtualNodeList().isEmpty() && (listConvert = NodeConverter.convert(queryNodeListData.getTreeVersion(), queryNodeListData.getVirtualNodeList())) != null) {
            arrayList.addAll(listConvert);
        }
        ArrayList arrayList2 = new ArrayList();
        if (handleNode(queryNodeListData.getTreeVersion(), arrayList, arrayList2, i, callContext) == null && SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
            return null;
        }
        queryPageResult.setOriginRemoteNodeList(list);
        List<? extends Node> listListCopy = CollectionUtil.listCopy(list);
        if (listListCopy != null) {
            listListCopy.removeAll(arrayList2);
        }
        queryPageResult.setTreeVersion(queryNodeListData.getTreeVersion());
        queryPageResult.setCurrentNode(nodeImpl);
        queryPageResult.setPageNodeList(listListCopy);
        queryPageResult.setUnconfiguredNodeList(list2);
        return queryPageResult;
    }

    private List<? extends Node> listMerge(List<? extends Node> list, List<? extends Node> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381076425")) {
            return (List) iSurgeon.surgeon$dispatch("-381076425", new Object[]{this, list, list2});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 == null) {
            return arrayList;
        }
        arrayList.addAll(list2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String queryTreeStruct(CallContext callContext, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129703605")) {
            return (String) iSurgeon.surgeon$dispatch("-2129703605", new Object[]{this, callContext, Boolean.valueOf(z)});
        }
        Result<QueryTreeInfoData> resultQueryTreeStruct = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).queryTreeStruct();
        if (!resultQueryTreeStruct.isSuccess() || resultQueryTreeStruct.getData() == null) {
            ConfigManager.getInstance().getLogAdapter().log(4, TAG, "TreeInfo Refresh failed:ErrorCode=" + resultQueryTreeStruct.getErrorCode() + " ErrorMsg:" + resultQueryTreeStruct.getErrorMsg());
            return getCurrentVersion();
        }
        MsgMonitor.commitSuccess("im", TreeMonitorConstants.MONITOR_POINT_QUERY_TREEINFO);
        saveRemoteVersion(((QueryTreeInfoData) resultQueryTreeStruct.getData()).getTreeVersion());
        QueryTreeInfoData queryTreeInfoData = (QueryTreeInfoData) resultQueryTreeStruct.getData();
        ConfigManager.getInstance().getLogAdapter().log(1, TAG, "TreeInfo Refresh Success");
        this.mNodeMemoryCache.invalid();
        List<NodeImpl> listHandleNode = (queryTreeInfoData.getNodeList() == null || queryTreeInfoData.getNodeList().isEmpty()) ? null : handleNode(queryTreeInfoData.getTreeVersion(), NodeConverter.convert(queryTreeInfoData.getTreeVersion(), queryTreeInfoData.getNodeList()), null, 3, callContext);
        QueryStructResult queryStructResult = new QueryStructResult();
        queryStructResult.setTreeVersion(queryTreeInfoData.getTreeVersion());
        queryStructResult.setNodeList(listHandleNode);
        return queryStructResult.getTreeVersion();
    }

    private boolean save(String str, List<Node> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236064208")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-236064208", new Object[]{this, str, list, callContext})).booleanValue();
        }
        if (!((INodeDaoWrapper) TreeDaoBus.getInstance().get(INodeDaoWrapper.class, this.mIdentifier)).replaceBatch(DBModelConvert.listParseNodeDoToNodeModel(list), callContext)) {
            return false;
        }
        KVStore.addStringKV(LOCAL_STORE_KEY + this.mIdentifier, str);
        return true;
    }

    private void saveRemoteVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385787555")) {
            iSurgeon.surgeon$dispatch("-385787555", new Object[]{this, str});
            return;
        }
        KVStore.addStringKV(LOCAL_STORE_REMOTE_KEY + this.mIdentifier, str);
    }

    private boolean saveSessionList(List<SessionDO> list) {
        DBDataResult<List<Session>> dBDataResultAddSessions;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936490854")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("936490854", new Object[]{this, list})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SessionDO sessionDO : list) {
            arrayList.add(sessionDO.getSessionCode());
            arrayList2.add(sessionDO);
        }
        String str = this.mIdentifier;
        CallContext callContextObtain = CallContext.obtain(str);
        for (SessionDO sessionDO2 : list) {
            Map<String, String> sessionData = sessionDO2.getSessionData();
            Map<String, String> localData = sessionDO2.getLocalData();
            if (localData == null) {
                localData = new HashMap<>();
                sessionDO2.setLocalData(localData);
            }
            if (sessionData != null) {
                localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_SUMMRY, sessionData.get("content"));
                localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME, sessionData.get(SessionViewMappingKey.VIEW_ATTR_VIEW_MODIFY_TIME));
                int integer = ValueUtil.getInteger(sessionData, "nonReadNumber", 0);
                localData.put("nonReadNumber", String.valueOf(integer));
                sessionData.put("nonReadNumber", String.valueOf(integer));
            }
        }
        SessionDatasource sessionDatasource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, str);
        if (sessionDatasource == null || (dBDataResultAddSessions = sessionDatasource.addSessions(arrayList2, false, callContextObtain)) == null) {
            return false;
        }
        boolean z = dBDataResultAddSessions.success;
        List<Session> list2 = dBDataResultAddSessions.data;
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0136 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:9:0x0040, B:10:0x0058, B:12:0x005e, B:14:0x006a, B:16:0x0072, B:29:0x00be, B:31:0x00c4, B:33:0x00d6, B:19:0x0089, B:21:0x008f, B:23:0x0097, B:24:0x00a7, B:26:0x00ad, B:28:0x00b5, B:35:0x00dd, B:37:0x00e6, B:39:0x00f5, B:41:0x0102, B:44:0x010c, B:45:0x0110, B:47:0x0116, B:50:0x0131, B:52:0x0136, B:56:0x0140, B:59:0x0147, B:61:0x014d, B:63:0x0161, B:65:0x0167, B:66:0x017e, B:68:0x0184, B:69:0x0189, B:71:0x018f), top: B:76:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0139 A[SYNTHETIC] */
    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public List<NodeImpl> handleNode(String str, List<NodeImpl> list, List<NodeImpl> list2, int i, CallContext callContext) {
        int i2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386671706")) {
            return (List) iSurgeon.surgeon$dispatch("1386671706", new Object[]{this, str, list, list2, Integer.valueOf(i), callContext});
        }
        SessionIdWriteAccess.Permit permitNodes = SessionIdWriteAccess.nodes(this.mIdentifier, list);
        if (!permitNodes.allowed) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (NodeImpl nodeImpl : list) {
                if (nodeImpl.getType() == i2 && (nodeImpl.getEntityData() instanceof Message)) {
                    Message message = (Message) nodeImpl.getEntityData();
                    message.setFromTaskId(IMUTMonitorManager.getTaskId());
                    addUTMessageMonitor(message);
                    arrayList.add(message);
                } else if (nodeImpl.getType() == 1 && (nodeImpl.getEntityData() instanceof Session)) {
                    arrayList2.add((Session) nodeImpl.getEntityData());
                } else if (nodeImpl.getType() == 0 && (nodeImpl.getEntityData() instanceof Folder)) {
                    arrayList3.add((Folder) nodeImpl.getEntityData());
                }
                if (!nodeImpl.isMessageNode()) {
                    this.mNodeMemoryCache.put(nodeImpl.getNodeCode(), nodeImpl);
                    nodeImpl.setEntityData(null);
                    if (nodeImpl.getConfigNode() > 0) {
                        arrayList4.add(nodeImpl);
                    }
                }
                i2 = 2;
            }
            save(str, arrayList4, callContext);
            if (!arrayList.isEmpty()) {
                List<Message> listSave = this.mMessageRepository.save(arrayList, i);
                for (int size = list.size() - 1; size >= 0; size--) {
                    NodeImpl nodeImpl2 = list.get(size);
                    if (nodeImpl2.getType() == 2 && (nodeImpl2.getEntityData() instanceof Message)) {
                        if (listSave != null) {
                            Iterator<Message> it = listSave.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    list.remove(size);
                                    if (list2 != null) {
                                        list2.add(nodeImpl2);
                                    }
                                } else if (it.next().getMessageCode().equals(((Message) nodeImpl2.getEntityData()).getMessageCode())) {
                                }
                            }
                        } else {
                            list.remove(size);
                            if (list2 != null) {
                                list2.add(nodeImpl2);
                            }
                        }
                    }
                }
                if (listSave == null || listSave.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        IMUTMonitorManager.getInstance().commitMonitorFail(((Message) arrayList.get(i3)).getFromTaskId(), "201", "insert db error", "200");
                    }
                } else {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        IMUTMonitorManager.getInstance().commitMonitorSuccess(((Message) arrayList.get(i4)).getFromTaskId(), "200");
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                this.mSessionRepository.save(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                this.mFolderRepository.save(arrayList3);
            }
            return list;
        } finally {
            permitNodes.close();
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public InitResult initNode(String str, Code code, int i, long j, CallContext callContext, String str2) {
        InitResult initResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637538049")) {
            return (InitResult) iSurgeon.surgeon$dispatch("-637538049", new Object[]{this, str, code, Integer.valueOf(i), Long.valueOf(j), callContext, str2});
        }
        String nodeId = NodeCodeConverter.getNodeId(code);
        MessageLog.d(TAG, "initNode version:" + str + "nodeId:" + nodeId);
        int i2 = i;
        long j2 = j;
        InitResult initResult2 = null;
        boolean z = false;
        while (!z && i2 > 0) {
            MsgKitTimeUtil.getCurrentTimeStamp();
            Result<InitNodeData> resultInitNode = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).initNode(nodeId, j2, 100, null);
            if (!resultInitNode.isSuccess() || resultInitNode.getData() == null) {
                LogProvider logAdapter = ConfigManager.getInstance().getLogAdapter();
                StringBuilder sbA = androidx.appcompat.view.a.a("Init ", nodeId, " Node failed: ErrorCode");
                sbA.append(resultInitNode.getErrorCode());
                sbA.append(" ErrorMsg");
                sbA.append(resultInitNode.getErrorMsg());
                logAdapter.log(4, TAG, sbA.toString());
                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_initNode", false, "NET_" + resultInitNode.getErrorCode(), resultInitNode.getErrorMsg(), str2);
                return null;
            }
            LogProvider logAdapter2 = ConfigManager.getInstance().getLogAdapter();
            StringBuilder sbA2 = androidx.appcompat.view.a.a("Init ", nodeId, " Node success: ");
            sbA2.append(resultInitNode.getData());
            logAdapter2.log(1, TAG, sbA2.toString());
            if (initResult2 == null) {
                initResult = new InitResult();
                initResult.setSyncData(((InitNodeData) resultInitNode.getData()).getSyncData());
            } else {
                initResult = initResult2;
            }
            if (!((InitNodeData) resultInitNode.getData()).isHasMore()) {
                z = true;
            }
            long endCursorTime = handlePageResult((QueryNodeListData) resultInitNode.getData(), 0, callContext).getEndCursorTime();
            initResult.setHasMore(!z);
            initResult.setEndCursorTime(endCursorTime);
            i2--;
            initResult2 = initResult;
            j2 = endCursorTime;
        }
        return initResult2;
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public InitSessionResult initSessionList(long j, int i, int i2, String str) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682546833")) {
            return (InitSessionResult) iSurgeon.surgeon$dispatch("1682546833", new Object[]{this, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2), str});
        }
        long nextStartTime = j;
        String nextFromSessionList = str;
        InitSessionResult initSessionResult = null;
        while (!z) {
            int i3 = i2;
            Result<SessionListData> resultQuerySessionList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).querySessionList(nextStartTime, 100, i3, nextFromSessionList);
            if (!resultQuerySessionList.isSuccess() || resultQuerySessionList.getData() == null) {
                return null;
            }
            nextFromSessionList = ((SessionListData) resultQuerySessionList.getData()).getNextFromSessionList();
            if (initSessionResult == null) {
                initSessionResult = new InitSessionResult();
                initSessionResult.setSyncData(((SessionListData) resultQuerySessionList.getData()).getSyncDatas());
            }
            if (initSessionResult.getSyncData() == null || initSessionResult.getSyncData().isEmpty()) {
                initSessionResult.setSyncData(((SessionListData) resultQuerySessionList.getData()).getSyncDatas());
            }
            z = (!Env.isSeller() || ((SessionListData) resultQuerySessionList.getData()).getSessionViewDTOList() == null || ((SessionListData) resultQuerySessionList.getData()).getSessionViewDTOList().size() < i) ? !((SessionListData) resultQuerySessionList.getData()).isHasMore() : true;
            if (!saveSessionList(((SessionListData) resultQuerySessionList.getData()).getSessionViewDTOList()) && SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
                return null;
            }
            nextStartTime = ((SessionListData) resultQuerySessionList.getData()).getNextStartTime();
            initSessionResult.setHasMore(!z);
            initSessionResult.setNextStartTime(nextStartTime);
            i2 = i3;
        }
        return initSessionResult;
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public QueryPageResult listLinkPathNode(String str, int i, Code code, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337442525")) {
            return (QueryPageResult) iSurgeon.surgeon$dispatch("-337442525", new Object[]{this, str, Integer.valueOf(i), code, callContext});
        }
        Result<QueryNodeListData> resultQueryLinkPathNodeList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).queryLinkPathNodeList(i, NodeCodeConverter.getDataId(code));
        if (!resultQueryLinkPathNodeList.isSuccess() || resultQueryLinkPathNodeList.getData() == null) {
            return null;
        }
        return handlePageResult((QueryNodeListData) resultQueryLinkPathNodeList.getData(), 3, callContext);
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    public QueryStructResult listNode(String str, List<Code> list, boolean z, CallContext callContext) {
        List<NodeImpl> listHandleNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797438929")) {
            return (QueryStructResult) iSurgeon.surgeon$dispatch("-797438929", new Object[]{this, str, list, Boolean.valueOf(z), callContext});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Code> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(NodeCodeConverter.getNodeId(it.next()));
        }
        if (!z) {
            NodeModel nodeModel = new NodeModel();
            nodeModel.setVersion(str);
            return new QueryStructResult(str, DBModelConvert.listParseNodeModelToNodeDo(((INodeDaoWrapper) TreeDaoBus.getInstance().get(INodeDaoWrapper.class, this.mIdentifier)).query(nodeModel, -1, arrayList, callContext)));
        }
        long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        Result<QueryNodeListData> resultQueryBatchNodeList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).queryBatchNodeList(arrayList);
        ImMonitorTrackUtil.trackIMSdkMessagePull("im_monitor_dimen_message_pull_mtop", MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp);
        QueryStructResult queryStructResult = new QueryStructResult();
        queryStructResult.setTreeVersion(((QueryNodeListData) resultQueryBatchNodeList.getData()).getTreeVersion());
        if (((QueryNodeListData) resultQueryBatchNodeList.getData()).getNodeList() == null || ((QueryNodeListData) resultQueryBatchNodeList.getData()).getNodeList().isEmpty()) {
            listHandleNode = null;
        } else {
            List<NodeImpl> listConvert = NodeConverter.convert(((QueryNodeListData) resultQueryBatchNodeList.getData()).getTreeVersion(), ((QueryNodeListData) resultQueryBatchNodeList.getData()).getNodeList());
            queryStructResult.setNodeList(listConvert);
            listHandleNode = handleNode(queryStructResult.getTreeVersion(), listConvert, null, 3, callContext);
        }
        queryStructResult.setNodeList(listHandleNode);
        return queryStructResult;
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    public QueryPageResult listNodeContent(String str, Code code, long j, FetchType fetchType, int i, int i2, CallContext callContext) {
        NodeRepositoryImpl nodeRepositoryImpl = this;
        int i3 = i;
        CallContext callContext2 = callContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126085146")) {
            return (QueryPageResult) iSurgeon.surgeon$dispatch("1126085146", new Object[]{nodeRepositoryImpl, str, code, Long.valueOf(j), fetchType, Integer.valueOf(i3), Integer.valueOf(i2), callContext2});
        }
        String nodeId = NodeCodeConverter.getNodeId(code);
        QueryPageResult queryPageResult = null;
        if (nodeId == null) {
            return null;
        }
        long j2 = j;
        String extendedData = null;
        QueryPageResult queryPageResult2 = null;
        int i4 = 3;
        boolean z = true;
        while (true) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                QueryPageResult queryPageResult3 = queryPageResult;
                int i5 = i4;
                Result<QueryNodeListData> resultQueryMessageList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, nodeRepositoryImpl.mIdentifier)).queryMessageList(nodeId, i3, j2);
                if (resultQueryMessageList.isSuccess() && resultQueryMessageList.getData() != null) {
                    if (z) {
                        extendedData = ((QueryNodeListData) resultQueryMessageList.getData()).getExtendedData();
                    }
                    ImMonitorTrackUtil.commitMessageSuccess();
                    ImMonitorTrackUtil.trackIMSdkMessagePull("im_monitor_dimen_message_pull_mtop", System.currentTimeMillis() - jCurrentTimeMillis);
                    MessageLog.d(TAG, "拉取listNodeContent成功");
                    QueryPageResult queryPageResultHandlePageResult = nodeRepositoryImpl.handlePageResult((QueryNodeListData) resultQueryMessageList.getData(), i2, callContext2);
                    if (queryPageResultHandlePageResult != null && queryPageResultHandlePageResult.getPageNodeList() != null) {
                        if (queryPageResult2 == null) {
                            queryPageResult2 = queryPageResultHandlePageResult;
                        } else {
                            queryPageResult2.setPageNodeList(nodeRepositoryImpl.listMerge(queryPageResult2.getPageNodeList(), queryPageResultHandlePageResult.getPageNodeList()));
                            queryPageResult2.compareAndSetStartCursorTime(queryPageResultHandlePageResult.getStartCursorTime());
                        }
                        if (queryPageResultHandlePageResult.getOriginRemoteNodeList().size() < i3) {
                            MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                            return queryPageResult2;
                        }
                        if (queryPageResult2.getPageNodeList().size() >= i3) {
                            MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                            return queryPageResult2;
                        }
                        if (queryPageResultHandlePageResult.getOriginRemoteNodeList() != null && !queryPageResultHandlePageResult.getOriginRemoteNodeList().isEmpty()) {
                            long j3 = j2;
                            for (Node node : queryPageResultHandlePageResult.getOriginRemoteNodeList()) {
                                if (node instanceof ContentNode) {
                                    long sortKey = ((ContentNode) node).getSortKey();
                                    if (z) {
                                        j3 = sortKey;
                                    }
                                    if (sortKey < j3) {
                                        j3 = sortKey;
                                    }
                                    z = false;
                                } else if (Env.isDebug()) {
                                    throw new IllegalStateException("nodeObj = " + node);
                                }
                            }
                            MessageLog.e(TAG, "cursorTime = " + j3 + ", partCursorTime = " + queryPageResultHandlePageResult.getStartCursorTime() + ", pageCursorTime = " + queryPageResult2.getStartCursorTime());
                            if (j3 == j2) {
                                MessageLog.d(TAG, "拉取listNodeContent成功,翻页结束");
                                MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                                return queryPageResult2;
                            }
                            i4 = i5 - 1;
                            if (i4 <= 0) {
                                MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                                return queryPageResult2;
                            }
                            queryPageResult = queryPageResult3;
                            callContext2 = callContext;
                            j2 = j3;
                            nodeRepositoryImpl = this;
                            i3 = i;
                        }
                        MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                        return queryPageResult2;
                    }
                    if (queryPageResult2 == null) {
                        MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                        return queryPageResultHandlePageResult;
                    }
                    MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                    return queryPageResult2;
                }
                MessageLog.e(TAG, "Get listNodeContent failed:ErrorCode=" + resultQueryMessageList.getErrorCode() + " ErrorMsg:" + resultQueryMessageList.getErrorMsg());
                ImMonitorTrackUtil.commitMessageFail(resultQueryMessageList.getErrorCode(), resultQueryMessageList.getErrorMsg());
                MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                return queryPageResult3;
            } catch (Throwable th) {
                MessageBoxHookManager.beforeQueryNodeList(code, fetchType, extendedData);
                throw th;
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public QueryPageResult listNodeContentLocationMessageId(String str, Code code, long j, FetchType fetchType, int i, int i2, String str2, CallContext callContext) {
        Result<QueryNodeListData> resultQueryMessageList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692267421")) {
            return (QueryPageResult) iSurgeon.surgeon$dispatch("-1692267421", new Object[]{this, str, code, Long.valueOf(j), fetchType, Integer.valueOf(i), Integer.valueOf(i2), str2, callContext});
        }
        String nodeId = NodeCodeConverter.getNodeId(code);
        QueryPageResult queryPageResult = null;
        if (nodeId == null) {
            return null;
        }
        long j2 = j;
        int i3 = i2;
        QueryPageResult queryPageResult2 = null;
        boolean z = true;
        while (true) {
            if (j2 != -1) {
                i3 = 3;
            }
            MessageLog.e(TAG, "listNodeContentLocationMessageId 发起服务端请求，cursorTime：" + j2 + " pagesize：" + i + " nodeId: " + nodeId);
            resultQueryMessageList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, this.mIdentifier)).queryMessageList(nodeId, i, j2);
            if (!resultQueryMessageList.isSuccess() || resultQueryMessageList.getData() == null) {
                break;
            }
            MessageLog.d(TAG, "listNodeContentLocationMessageId 拉取成功");
            QueryPageResult queryPageResultHandlePageResult = handlePageResult((QueryNodeListData) resultQueryMessageList.getData(), i3, callContext);
            if (queryPageResultHandlePageResult == null || queryPageResultHandlePageResult.getPageNodeList() == null) {
                return queryPageResult2 == null ? queryPageResultHandlePageResult : queryPageResult2;
            }
            if (queryPageResult2 == null) {
                queryPageResult2 = queryPageResultHandlePageResult;
            } else {
                queryPageResult2.setPageNodeList(listMerge(queryPageResult2.getPageNodeList(), queryPageResultHandlePageResult.getPageNodeList()));
                queryPageResult2.compareAndSetStartCursorTime(queryPageResultHandlePageResult.getStartCursorTime());
            }
            if (queryPageResultHandlePageResult.getOriginRemoteNodeList().size() < i) {
                MessageLog.d(TAG, "listNodeContentLocationMessageId queryPageResult 服务原始数据小于1页,被return");
                return queryPageResult2;
            }
            if (MessageContainUtil.hasMessagIdInNodeList(queryPageResultHandlePageResult.getOriginRemoteNodeList(), str2)) {
                MessageLog.d(TAG, "listNodeContentLocationMessageId shouldRemoteLoadData messageId 已经被包含，所以直接返回");
                return queryPageResult2;
            }
            if (queryPageResultHandlePageResult.getOriginRemoteNodeList() == null || queryPageResultHandlePageResult.getOriginRemoteNodeList().isEmpty()) {
                return queryPageResult2;
            }
            long j3 = j2;
            for (Node node : queryPageResultHandlePageResult.getOriginRemoteNodeList()) {
                QueryPageResult queryPageResult3 = queryPageResult;
                if (node instanceof ContentNode) {
                    long sortKey = ((ContentNode) node).getSortKey();
                    if (z) {
                        j3 = sortKey;
                    }
                    if (sortKey < j3) {
                        j3 = sortKey;
                    }
                    z = false;
                } else if (Env.isDebug()) {
                    throw new IllegalStateException(com.alibaba.fastjson.serializer.a.c(node, "nodeObj = "));
                }
                queryPageResult = queryPageResult3;
            }
            QueryPageResult queryPageResult4 = queryPageResult;
            if (j3 == j2) {
                MessageLog.d(TAG, "拉取listNodeContent成功,翻页结束");
                return queryPageResult2;
            }
            queryPageResult = queryPageResult4;
            j2 = j3;
            nodeId = nodeId;
        }
        QueryPageResult queryPageResult5 = queryPageResult;
        MessageLog.d(TAG, "Get listNodeContentLocationMessageId 服务端返回失败，failed:ErrorCode=" + resultQueryMessageList.getErrorCode() + " ErrorMsg:" + resultQueryMessageList.getErrorMsg());
        return queryPageResult5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    @Nullable
    public String refresh(final CallContext callContext, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278180053")) {
            return (String) iSurgeon.surgeon$dispatch("-1278180053", new Object[]{this, callContext, Boolean.valueOf(z)});
        }
        if (!z) {
            String currentVersion = getCurrentVersion();
            if (TextUtils.isEmpty(currentVersion)) {
                z = true;
            } else {
                String remoteVersion = getRemoteVersion();
                if (TextUtils.isEmpty(remoteVersion) || !currentVersion.equals(remoteVersion)) {
                    z = true;
                }
            }
        }
        if (z) {
            return queryTreeStruct(callContext, true);
        }
        Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.msgboxtree.repository.impl.NodeRepositoryImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1704004000")) {
                    iSurgeon2.surgeon$dispatch("-1704004000", new Object[]{this});
                } else {
                    NodeRepositoryImpl.this.queryTreeStruct(callContext, false);
                }
            }
        });
        return getCurrentVersion();
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    public QueryStructResult listNode(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930034748")) {
            return (QueryStructResult) iSurgeon.surgeon$dispatch("-930034748", new Object[]{this, str, callContext});
        }
        if (this.mNodeMemoryCache.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.mNodeMemoryCache.valueSet());
            return new QueryStructResult(str, arrayList);
        }
        NodeModel nodeModel = new NodeModel();
        nodeModel.setVersion(str);
        return new QueryStructResult(str, DBModelConvert.listParseNodeModelToNodeDo(((INodeDaoWrapper) TreeDaoBus.getInstance().get(INodeDaoWrapper.class, this.mIdentifier)).query(nodeModel, -1, null, callContext)));
    }

    @Override // com.taobao.message.msgboxtree.repository.NodeRepository
    public QueryPageResult listNodeContent(String str, Code code, long j, FetchType fetchType, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1178716027") ? (QueryPageResult) iSurgeon.surgeon$dispatch("-1178716027", new Object[]{this, str, code, Long.valueOf(j), fetchType, Integer.valueOf(i), callContext}) : listNodeContent(str, code, j, fetchType, i, 0, callContext);
    }
}
