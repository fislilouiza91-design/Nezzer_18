package com.taobao.message.msgboxtree.tree.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngineImpl;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.QueryPageResult;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class MessageBoxTreeImpl implements MessageBoxTree, Tree {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "IM_MessageBoxTreeImpl";
    private EventListener mEventListener;
    private Map<Code, List<Node>> mExternalNodeId2NodeCacheMap;
    private FolderRepository mFolderRepository;
    private String mIdentifier;
    private MessageRepository mMessageRepository;
    private NodeRepository mNodeRepository;
    private SessionRepository mSessionRepository;
    protected Tree mTree;
    private TreeEngineImpl mTreeEngine;

    @Nullable
    private TreeExternalProvider mTreeExternalProvider;

    public MessageBoxTreeImpl(String str, TreeEngineImpl treeEngineImpl, NodeRepository nodeRepository, FolderRepository folderRepository, SessionRepository sessionRepository, MessageRepository messageRepository) {
        this(str, treeEngineImpl, nodeRepository, folderRepository, sessionRepository, messageRepository, null);
    }

    private void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096698978")) {
            iSurgeon.surgeon$dispatch("-1096698978", new Object[]{this});
            return;
        }
        Map<Code, List<Node>> map = this.mExternalNodeId2NodeCacheMap;
        if (map == null) {
            this.mExternalNodeId2NodeCacheMap = new ConcurrentHashMap(8);
        } else {
            map.clear();
        }
    }

    private void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997477815")) {
            iSurgeon.surgeon$dispatch("997477815", new Object[]{this});
        } else {
            this.mTreeEngine.lockRead();
        }
    }

    private void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120571234")) {
            iSurgeon.surgeon$dispatch("-120571234", new Object[]{this});
        } else {
            this.mTreeEngine.lockWrite();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460570522")) {
            iSurgeon.surgeon$dispatch("460570522", new Object[]{this, event});
            return;
        }
        EventListener eventListener = this.mEventListener;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    private void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889679682")) {
            iSurgeon.surgeon$dispatch("-889679682", new Object[]{this});
        } else {
            this.mTreeEngine.unlockRead();
        }
    }

    private void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507088503")) {
            iSurgeon.surgeon$dispatch("1507088503", new Object[]{this});
        } else {
            this.mTreeEngine.lockWrite();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public void addNode(List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "1351125408")) {
            throw new RuntimeException("Stub!");
        }
        iSurgeon.surgeon$dispatch("1351125408", new Object[]{this, list});
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public void build(String str, @NonNull List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913274465")) {
            iSurgeon.surgeon$dispatch("-1913274465", new Object[]{this, str, list});
        } else {
            this.mTree.build(str, list);
            this.mTreeEngine.getTree().build(str, list);
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.MessageBoxTree
    public void getCurrentContent(Code code, GetResultListener<ContentNode, Object> getResultListener, CallContext callContext) {
        List<ContentNode> listAssembleNodeList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470768256")) {
            iSurgeon.surgeon$dispatch("470768256", new Object[]{this, code, getResultListener, callContext});
            return;
        }
        tryInit();
        lockRead();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.mTree.getNode(code));
            List<ContentNode> listAssembleNodeList2 = ContentNodeBuilder.assembleNodeList(arrayList, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
            if (listAssembleNodeList2 == null || listAssembleNodeList2.size() <= 0) {
                QueryPageResult queryPageResultListNodeContent = this.mNodeRepository.listNodeContent(this.mTree.getTreeVersion(), code, -1L, FetchType.FetchTypeNew, 0, callContext);
                if (queryPageResultListNodeContent != null && queryPageResultListNodeContent.getCurrentNode() != null && (listAssembleNodeList = ContentNodeBuilder.assembleNodeList(arrayList, this.mMessageRepository, this.mSessionRepository, this.mFolderRepository)) != null && listAssembleNodeList.size() > 0) {
                    if (getResultListener != null) {
                        getResultListener.onSuccess(listAssembleNodeList.get(0), (Object) null);
                    }
                } else if (getResultListener != null) {
                    getResultListener.onError(ErrorCode.NOT_FIND_NODE_DATA, "not find data. nodeId: " + code, (Object) null);
                }
            } else if (getResultListener != null) {
                getResultListener.onSuccess(listAssembleNodeList2.get(0), (Object) null);
            }
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public Node getNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042802997")) {
            return (Node) iSurgeon.surgeon$dispatch("-1042802997", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.getNode(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    @Nullable
    public Node getParentNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727843883")) {
            return (Node) iSurgeon.surgeon$dispatch("-727843883", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            Node node = getNode(code);
            if (node == null) {
                return null;
            }
            return getNode(node.getParentCode());
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public Node getRootNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110209534")) {
            return (Node) iSurgeon.surgeon$dispatch("-1110209534", new Object[]{this});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.getRootNode();
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765249716")) {
            return (String) iSurgeon.surgeon$dispatch("-765249716", new Object[]{this});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.getTreeVersion();
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listChildNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401669182")) {
            return (List) iSurgeon.surgeon$dispatch("1401669182", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listChildNode(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.MessageBoxTree
    public void listContent(Code code, long j, FetchType fetchType, int i, GetResultListener<List<ContentNode>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747263798")) {
            iSurgeon.surgeon$dispatch("1747263798", new Object[]{this, code, Long.valueOf(j), fetchType, Integer.valueOf(i), getResultListener, callContext});
            return;
        }
        tryInit();
        lockRead();
        MessageLog.d(TAG, new Object[]{Thread.currentThread().getName(), " listContent getLock."});
        try {
            listContentImpl(code, j, fetchType, i, getResultListener, callContext);
        } finally {
            unlockRead();
        }
    }

    public void listContentImpl(Code code, long j, FetchType fetchType, int i, final GetResultListener<List<ContentNode>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151192054")) {
            iSurgeon.surgeon$dispatch("151192054", new Object[]{this, code, Long.valueOf(j), fetchType, Integer.valueOf(i), getResultListener, callContext});
        } else {
            this.mTreeEngine.execute(Task.obtain(3, this.mTree, code, new ListData(j, fetchType, i)), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.msgboxtree.tree.impl.MessageBoxTreeImpl.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private List<ContentNode> successData = null;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1615739956")) {
                        iSurgeon2.surgeon$dispatch("1615739956", new Object[]{this});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onSuccess(this.successData, (Object) null);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "432992519")) {
                        iSurgeon2.surgeon$dispatch("432992519", new Object[]{this, str, str2, obj});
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
                    if (InstrumentAPI.support(iSurgeon2, "-1704207694")) {
                        iSurgeon2.surgeon$dispatch("-1704207694", new Object[]{this, list, dataInfo});
                        return;
                    }
                    if (dataInfo.getSource() == 0) {
                        GetResultCacheListener getResultCacheListener = getResultListener;
                        if (getResultCacheListener instanceof GetResultCacheListener) {
                            getResultCacheListener.onCache(list, (Object) null);
                            this.successData = list;
                        }
                    }
                    this.successData = list;
                }
            }, callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listDirectLinkNode(int i, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582530650")) {
            return (List) iSurgeon.surgeon$dispatch("582530650", new Object[]{this, Integer.valueOf(i), code});
        }
        if (code == null) {
            return null;
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listDirectLinkNode(i, code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listLinkNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351861642")) {
            return (List) iSurgeon.surgeon$dispatch("351861642", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listLinkNode(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    @Nullable
    public List<Node> listLogicChildNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713493274")) {
            return (List) iSurgeon.surgeon$dispatch("-713493274", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listLogicChildNode(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listRootPathNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770592067")) {
            return (List) iSurgeon.surgeon$dispatch("-1770592067", new Object[]{this, code});
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listRootPathNode(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.MessageBoxTree
    public void refreshContent(int i, Code code, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129555270")) {
            iSurgeon.surgeon$dispatch("-129555270", new Object[]{this, Integer.valueOf(i), code, callContext});
        } else {
            this.mNodeRepository.listLinkPathNode(this.mTree.getTreeVersion(), i, code, callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.MessageBoxTree
    public void refreshTree(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192543181")) {
            iSurgeon.surgeon$dispatch("-192543181", new Object[]{this, callContext});
        } else {
            this.mTreeEngine.refreshImpl(callContext);
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.MessageBoxTree
    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43615950")) {
            iSurgeon.surgeon$dispatch("-43615950", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public boolean tryInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-67983733") ? ((Boolean) iSurgeon.surgeon$dispatch("-67983733", new Object[]{this})).booleanValue() : this.mTreeEngine.tryInit();
    }

    public MessageBoxTreeImpl(String str, TreeEngineImpl treeEngineImpl, NodeRepository nodeRepository, FolderRepository folderRepository, SessionRepository sessionRepository, MessageRepository messageRepository, @Nullable TreeExternalProvider treeExternalProvider) {
        this.mIdentifier = str;
        this.mTreeEngine = treeEngineImpl;
        this.mNodeRepository = nodeRepository;
        this.mMessageRepository = messageRepository;
        this.mSessionRepository = sessionRepository;
        this.mFolderRepository = folderRepository;
        this.mTreeExternalProvider = treeExternalProvider;
        this.mTree = treeEngineImpl.getTree();
        this.mTreeEngine.setEventListener(new EventListener() { // from class: com.taobao.message.msgboxtree.tree.impl.MessageBoxTreeImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onEvent(Event<?> event) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "735684494")) {
                    iSurgeon.surgeon$dispatch("735684494", new Object[]{this, event});
                } else {
                    MessageBoxTreeImpl.this.postEvent(event);
                }
            }
        });
        initData();
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listLinkNode(int i, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481363823")) {
            return (List) iSurgeon.surgeon$dispatch("-1481363823", new Object[]{this, Integer.valueOf(i), code});
        }
        if (code == null) {
            return null;
        }
        tryInit();
        lockRead();
        try {
            return this.mTree.listLinkNode(i, code);
        } finally {
            unlockRead();
        }
    }
}
