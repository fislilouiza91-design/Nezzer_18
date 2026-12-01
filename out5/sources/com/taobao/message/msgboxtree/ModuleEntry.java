package com.taobao.message.msgboxtree;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.provider.ConfigurableInfoProvider;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.debug.InfoWriteProxyHandler;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.engine.TreeEngineImpl;
import com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper;
import com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper;
import com.taobao.message.msgboxtree.local.db.dao.TreeDaoBus;
import com.taobao.message.msgboxtree.local.db.dao.impl.FolderDaoWrapperImpl;
import com.taobao.message.msgboxtree.local.db.dao.impl.NodeDaoWrapperImpl;
import com.taobao.message.msgboxtree.remote.TreeRemoteInterface;
import com.taobao.message.msgboxtree.remote.mtop.MtopTreeRemote;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.repository.impl.FolderRepositoryImpl;
import com.taobao.message.msgboxtree.repository.impl.MessageRepositoryImpl;
import com.taobao.message.msgboxtree.repository.impl.NodeRepositoryImpl;
import com.taobao.message.msgboxtree.repository.impl.OfficialMessageRepositoryImpl;
import com.taobao.message.msgboxtree.repository.impl.OfficialTabRepositoryImpl;
import com.taobao.message.msgboxtree.repository.impl.SessionRepositoryImpl;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.impl.MessageBoxTreeImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ModuleEntry {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void prepare(String str, TreeExternalProvider treeExternalProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503883563")) {
            iSurgeon.surgeon$dispatch("1503883563", new Object[]{str, treeExternalProvider});
            return;
        }
        Object mtopTreeRemote = new MtopTreeRemote(str);
        if (Env.isDebug()) {
            mtopTreeRemote = (TreeRemoteInterface) InfoWriteProxyHandler.createProxy(mtopTreeRemote);
        }
        Module.getInstance().register(TreeRemoteInterface.class, str, mtopTreeRemote);
        TreeDaoBus.getInstance().register(IFolderDaoWrapper.class, str, new FolderDaoWrapperImpl(str));
        TreeDaoBus.getInstance().register(INodeDaoWrapper.class, str, new NodeDaoWrapperImpl(str));
        MessageRepositoryImpl messageRepositoryImpl = new MessageRepositoryImpl(str);
        SessionRepositoryImpl sessionRepositoryImpl = new SessionRepositoryImpl(str);
        FolderRepositoryImpl folderRepositoryImpl = new FolderRepositoryImpl(str);
        NodeRepositoryImpl nodeRepositoryImpl = new NodeRepositoryImpl(str, messageRepositoryImpl, sessionRepositoryImpl, folderRepositoryImpl);
        Module.getInstance().register(MessageRepository.class, str, messageRepositoryImpl);
        Module.getInstance().register(SessionRepository.class, str, sessionRepositoryImpl);
        Module.getInstance().register(NodeRepository.class, str, nodeRepositoryImpl);
        Module.getInstance().register(FolderRepository.class, str, folderRepositoryImpl);
        Module.getInstance().register(OfficialMessageRepository.class, str, new OfficialMessageRepositoryImpl(str));
        Module.getInstance().register(OfficialTabRepository.class, str, new OfficialTabRepositoryImpl(str));
        ConfigurableInfoProvider configurableInfoProvider = ConfigManager.getInstance().getConfigurableInfoProvider();
        TreeEngineImpl chainEngineImpl = (configurableInfoProvider == null || !TextUtils.equals(configurableInfoProvider.getOrangeConfig(ChainEngineImpl.ORANGE_TREE_INFO_NAMESPACE, ChainEngineImpl.ORANGE_TREE_SWITCH, ""), "0")) ? new ChainEngineImpl(str, nodeRepositoryImpl) : new TreeEngineImpl(str, nodeRepositoryImpl);
        chainEngineImpl.setExternalProvider(treeExternalProvider);
        Module.getInstance().register(TreeEngine.class, str, chainEngineImpl);
        Module.getInstance().register(MessageBoxTree.class, str, new MessageBoxTreeImpl(str, chainEngineImpl, nodeRepositoryImpl, folderRepositoryImpl, sessionRepositoryImpl, messageRepositoryImpl, null));
    }

    public static void start(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074301384")) {
            iSurgeon.surgeon$dispatch("2074301384", new Object[]{str});
        } else {
            ((TreeEngineImpl) Module.getInstance().get(TreeEngine.class, str)).start();
        }
    }
}
