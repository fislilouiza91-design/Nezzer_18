package com.taobao.message.msgboxtree;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.ConfigurableInfoProvider;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.TreeEngineImpl;
import com.taobao.message.msgboxtree.remote.NodeConverter;
import com.taobao.message.msgboxtree.remote.QueryTreeInfoData;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.QueryStructResult;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChainEngineImpl extends TreeEngineImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ORANGE_TREE_INFO_KEY = "data";
    public static final String ORANGE_TREE_INFO_NAMESPACE = "message_tree_info";
    public static final String ORANGE_TREE_SWITCH = "tree_switch";
    private static final String TAG = "ChainEngineImpl";
    public static final String TREE_INFO = "{\"nodeList\":[{\"childDefaultVirtual\":\"false\",\"computed\":{\"nonReadNumber\":{\"strategy\":\"sum\"}},\"configNode\":\"1\",\"data\":{\"folderId\":\"-1\",\"viewData\":{\"nonReadNumber\":\"0\",\"seqNo\":\"0\",\"viewModifyTime\":null,\"lastMessageTime\":null,\"lastMessageId\":null,\"title\":\"root\",\"content\":null,\"tabIconUrl\":\"https://laz-img-cdn.alicdn.com/tfs/TB1tt4EBCzqK1RjSZFHXXb3CpXa-240-240.png\",\"remindType\":\"0\"},\"viewType\":\"0\"},\"dataId\":\"-1\",\"ext\":{},\"isVirtual\":\"false\",\"namespace\":\"1\",\"nodeId\":\"-1\",\"parentNodeId\":\"0\",\"sortData\":{\"sortParam\":\"seqNo\"},\"sortType\":\"0\",\"status\":\"0\",\"syncMode\":\"2\",\"type\":\"0\"},{\"childDefaultComputed\":{\"nonReadNumber\":{\"strategy\":\"data\"}},\"childDefaultSyncMode\":\"1\",\"childDefaultVirtual\":\"false\",\"computed\":{\"nonReadNumber\":{\"strategy\":\"sum\"}},\"configNode\":\"1\",\"data\":{\"folderId\":\"1\",\"viewData\":{\"seqNo\":\"0\",\"title\":\"Chats\",\"tabIconUrl\":\"https://laz-img-cdn.alicdn.com/tfs/TB1V8A8BmzqK1RjSZPcXXbTepXa-240-240.png\",\"remindType\":\"0\"},\"viewType\":\"0\"},\"dataId\":\"1\",\"ext\":{\"emptyTip\":\"Once you start a new conversation with a seller about a product, you'll see it listed here.\",\"tag\":\"1\"},\"isNeedInit\":\"true\",\"isVirtual\":\"true\",\"namespace\":\"1\",\"nodeId\":\"1\",\"parentNodeId\":\"-1\",\"sortData\":{\"sortParam\":\"seqNo\"},\"sortType\":\"0\",\"status\":\"0\",\"syncMode\":\"2\",\"type\":\"0\"}],\"treeVersion\":\"1522328956634\"}";

    public ChainEngineImpl(String str, NodeRepository nodeRepository) {
        super(str, nodeRepository);
    }

    @Override // com.taobao.message.msgboxtree.engine.TreeEngineImpl
    public QueryStructResult refreshTreeData(CallContext callContext) {
        List<NodeImpl> listHandleNode;
        boolean zIsLogin = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75516210")) {
            return (QueryStructResult) iSurgeon.surgeon$dispatch("75516210", new Object[]{this, callContext});
        }
        try {
            MessageLog.d(TAG, "refreshTreeData. start...");
            ConfigurableInfoProvider configurableInfoProvider = ConfigManager.getInstance().getConfigurableInfoProvider();
            String str = TREE_INFO;
            if (configurableInfoProvider != null) {
                String orangeConfig = configurableInfoProvider.getOrangeConfig(ORANGE_TREE_INFO_NAMESPACE, "data", "");
                if (!TextUtils.isEmpty(orangeConfig)) {
                    str = orangeConfig;
                }
            }
            QueryTreeInfoData queryTreeInfoData = (QueryTreeInfoData) JSON.parseObject(str, QueryTreeInfoData.class);
            if (queryTreeInfoData == null) {
                return null;
            }
            QueryStructResult queryStructResult = new QueryStructResult();
            if (queryTreeInfoData.getNodeList() == null || queryTreeInfoData.getNodeList().isEmpty()) {
                listHandleNode = null;
            } else {
                List<NodeImpl> listConvert = NodeConverter.convert(queryTreeInfoData.getTreeVersion(), queryTreeInfoData.getNodeList());
                if (listConvert != null) {
                    try {
                        zIsLogin = Login.isLogin(this.mIdentifier);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    for (NodeImpl nodeImpl : listConvert) {
                        if (NodeConstant.IM_NODE_CODE.equals(nodeImpl.getNodeCode())) {
                            nodeImpl.setNeedInit(zIsLogin);
                        }
                    }
                }
                listHandleNode = this.mNodeRepository.handleNode(queryTreeInfoData.getTreeVersion(), listConvert, null, 3, callContext);
            }
            queryStructResult.setTreeVersion(queryTreeInfoData.getTreeVersion());
            queryStructResult.setNodeList(listHandleNode);
            return queryStructResult;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public ChainEngineImpl(String str, boolean z, NodeRepository nodeRepository) {
        super(str, z, nodeRepository);
    }
}
