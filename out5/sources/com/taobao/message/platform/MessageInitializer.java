package com.taobao.message.platform;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.BaseMessageService;
import com.taobao.message.common.inter.service.MessageBoxService;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ModuleEntry;
import com.taobao.message.msgboxtree.debug.DatabaseDump;
import com.taobao.message.msgboxtree.debug.InfoWriteProxyHandler;
import com.taobao.message.msgboxtree.engine.ChainConfigSupport;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.orm_common.constant.AccountModelKey;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.platform.eventlistener.NodeEventChannelSupport;
import com.taobao.message.platform.eventlistener.NodeEventListenerManager;
import com.taobao.message.platform.eventlistener.PlatformEventListenerManager;
import com.taobao.message.platform.eventlistener.forward.MessageChangedTypeNewOnlyCodeForward;
import com.taobao.message.platform.eventlistener.forward.NodeChangedTypeUpdateForward;
import com.taobao.message.platform.init.MessageDataInit;
import com.taobao.message.platform.manager.impl.ChatManagerImpl;
import com.taobao.message.platform.service.impl.MessageBoxServiceImpl;
import com.taobao.message.platform.service.impl.MessageServiceImpl;
import com.taobao.message.profile.DataSourceManager;
import com.taobao.message.profile.datasource.AccountDatasource;
import com.taobao.message.profile.datasource.impl.AccountDatasourceImpl;
import com.taobao.message.profile.remote.ProfileRemoteInterface;
import com.taobao.message.profile.remote.impl.ProfileRemoteImpl;
import com.taobao.message.ripple.RippleManager;
import com.taobao.message.ripple.db.DatabaseHelper;
import com.taobao.message.ripple.listener.RippleDatabaseChangeListener;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.statis.ReachClientUtils;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.greendao.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MessageInitializer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "IM_MessageInitializer";
    private static PlatformExternalProvider mPlatformExternalProvider;
    private static TreeExternalProvider mTreeExternalProvider;
    private static volatile StartupFactory startupFactory;
    private static Map<String, Boolean> initStatus = new ConcurrentHashMap();
    private static final Object lock = new Object();
    private static Map<String, List<SoftReference<MessageInitListener>>> initListener = new ConcurrentHashMap();
    private static final ConcurrentHashMap<String, StartupLifecycle> pendingStartups = new ConcurrentHashMap<>();

    public interface MessageInitListener {
        void onInitSuccess();
    }

    public interface StartupFactory {
        boolean start(String str);
    }

    public interface StartupLifecycle {
        void onComponentsReady(Runnable runnable);

        boolean prepare();

        void retry();
    }

    public static void cancelSessionIdStartup(String str, StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330892608")) {
            iSurgeon.surgeon$dispatch("330892608", new Object[]{str, startupLifecycle});
            return;
        }
        if (str == null || startupLifecycle == null) {
            return;
        }
        synchronized (lock) {
            try {
                if (pendingStartups.remove(str, startupLifecycle)) {
                    initStatus.remove(str);
                    initListener.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean checkMessageDataInit(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281270147")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1281270147", new Object[]{str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        Boolean bool = initStatus.get(str);
        if (bool != null && bool.booleanValue()) {
            return MessageDataInit.init(str);
        }
        reInit(str);
        Boolean bool2 = initStatus.get(str);
        return bool2 != null && bool2.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static void clearSyncIds(int i, int i2, String str) {
        boolean z;
        int accountType;
        UTTrackProvider utTrackProvider;
        HashMap map;
        String message;
        String userId = "";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754405886")) {
            iSurgeon.surgeon$dispatch("-1754405886", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        int i3 = -1;
        try {
            int namespace = ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str);
            try {
                accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                try {
                    z = true;
                    try {
                        userId = ConfigManager.getInstance().getLoginAdapter().getUserId(str);
                        try {
                            SyncDataSource.getInstance().clearSyncDataSourceModelLocal(namespace, accountType, userId);
                            UTTrackProvider utTrackProvider2 = ConfigManager.getInstance().getUtTrackProvider();
                            HashMap map2 = new HashMap();
                            if (utTrackProvider2 != null) {
                                map2.put("success", String.valueOf(true));
                                map2.put("identifier", str);
                                map2.put(OfficialTabModelKey.NAMESPACE, String.valueOf(namespace));
                                map2.put("accountType", String.valueOf(accountType));
                                map2.put(AccountModelKey.ACCOUNT_ID, userId);
                                map2.put(ReachClientUtils.KEY_TYPE_MSG, "");
                                map2.put("oldVer", String.valueOf(i));
                                map2.put("newVer", String.valueOf(i2));
                                utTrackProvider2.commitCustomEvent("im_client_db_clear_sync", map2);
                            }
                        } catch (Throwable th) {
                            th = th;
                            accountType = accountType;
                            i3 = namespace;
                            try {
                                message = th.getMessage();
                                utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
                                map = new HashMap();
                                if (utTrackProvider != null) {
                                    map.put("success", String.valueOf(false));
                                    map.put("identifier", str);
                                    map.put(OfficialTabModelKey.NAMESPACE, String.valueOf(i3));
                                    map.put("accountType", String.valueOf(accountType));
                                    map.put(AccountModelKey.ACCOUNT_ID, userId);
                                    map.put(ReachClientUtils.KEY_TYPE_MSG, message);
                                }
                            } finally {
                                utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
                                map = new HashMap();
                                if (utTrackProvider != null) {
                                    map.put("success", String.valueOf(z));
                                    map.put("identifier", str);
                                    map.put(OfficialTabModelKey.NAMESPACE, String.valueOf(i3));
                                    map.put("accountType", String.valueOf(accountType));
                                    map.put(AccountModelKey.ACCOUNT_ID, userId);
                                    map.put(ReachClientUtils.KEY_TYPE_MSG, "");
                                    map.put("oldVer", String.valueOf(i));
                                    map.put("newVer", String.valueOf(i2));
                                    utTrackProvider.commitCustomEvent("im_client_db_clear_sync", map);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        userId = "";
                        i3 = namespace;
                        message = th.getMessage();
                        utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
                        map = new HashMap();
                        if (utTrackProvider != null) {
                            map.put("success", String.valueOf(false));
                            map.put("identifier", str);
                            map.put(OfficialTabModelKey.NAMESPACE, String.valueOf(i3));
                            map.put("accountType", String.valueOf(accountType));
                            map.put(AccountModelKey.ACCOUNT_ID, userId);
                            map.put(ReachClientUtils.KEY_TYPE_MSG, message);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                }
            } catch (Throwable th4) {
                th = th4;
                z = true;
                i3 = namespace;
                accountType = -1;
                message = th.getMessage();
                utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
                map = new HashMap();
                if (utTrackProvider != null) {
                    map.put("success", String.valueOf(false));
                    map.put("identifier", str);
                    map.put(OfficialTabModelKey.NAMESPACE, String.valueOf(i3));
                    map.put("accountType", String.valueOf(accountType));
                    map.put(AccountModelKey.ACCOUNT_ID, userId);
                    map.put(ReachClientUtils.KEY_TYPE_MSG, message);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            z = true;
        }
    }

    public static void injectDependency(@NonNull DependencyProvider dependencyProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654366402")) {
            iSurgeon.surgeon$dispatch("-1654366402", new Object[]{dependencyProvider});
            return;
        }
        ConfigManager.getInstance().setEnvParamsProvider(dependencyProvider.getEnvParamsProvider());
        MessageLog.d(TAG, "injectDependency provider.getEnvParamsProvider()" + dependencyProvider.getEnvParamsProvider());
        ConfigManager.getInstance().setLogAdapter(dependencyProvider.getLogAdapter());
        ConfigManager.getInstance().setLoginAdapter(dependencyProvider.getLoginAdapter());
        ConfigManager.getInstance().setTimeProvider(dependencyProvider.getTimeProvider());
        ConfigManager.getInstance().setKvStoreProvider(dependencyProvider.getKVStoreProvider());
        ConfigManager.getInstance().setConfigurableInfoProvider(dependencyProvider.getConfigurableInfoProvider());
        ConfigManager.getInstance().setMultiLanguageProvider(dependencyProvider.getMultiLanguageProvider());
        ConfigManager.getInstance().setMonitorAdapter(dependencyProvider.getMonitorProvider());
        ConfigManager.getInstance().setMessageUTTrackProvider(dependencyProvider.getMessageUTTrackProvider());
        ConfigManager.getInstance().setOpenKVStoreProvider(dependencyProvider.getOpenKVStoreProvider());
        ConfigManager.getInstance().setMsgUIParamsProvider(dependencyProvider.getMsgUIParamsProvider());
        ConfigManager.getInstance().setUtTrackProvider(dependencyProvider.getUTTrackProvider());
        ConfigManager.getInstance().setNotificationTrackProvider(dependencyProvider.getNotificationTrackProvider());
    }

    public static void notifyWhenStartupReady(String str, MessageInitListener messageInitListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199523893")) {
            iSurgeon.surgeon$dispatch("199523893", new Object[]{str, messageInitListener});
            return;
        }
        if (str == null || messageInitListener == null) {
            return;
        }
        synchronized (lock) {
            try {
                if (Boolean.TRUE.equals(initStatus.get(str))) {
                    messageInitListener.onInitSuccess();
                    return;
                }
                List<SoftReference<MessageInitListener>> arrayList = initListener.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    initListener.put(str, arrayList);
                }
                arrayList.add(new SoftReference<>(messageInitListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void preLoadSession(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549652453")) {
            iSurgeon.surgeon$dispatch("549652453", new Object[]{str});
            return;
        }
        if (str == null || !pendingStartups.containsKey(str)) {
            MessageLog.d(TAG, new Object[]{"pre load session:", str});
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, str);
            if (treeEngine == null) {
                return;
            }
            ListData listData = new ListData();
            listData.setCursor(-1L);
            listData.setFetchType(FetchType.FetchTypeNew);
            listData.setPageSize(Env.pageSize());
            listData.setPagingMode(0);
            treeEngine.execute(Task.obtain(PlatformTaskType.EXTENT_PRELOAD_SESSION, NodeConstant.IM_NODE_CODE, listData), null, CallContext.obtain(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void publishStartup(String str, StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291081000")) {
            iSurgeon.surgeon$dispatch("1291081000", new Object[]{str, startupLifecycle});
            return;
        }
        synchronized (lock) {
            try {
                ConcurrentHashMap<String, StartupLifecycle> concurrentHashMap = pendingStartups;
                if (concurrentHashMap.get(str) != startupLifecycle) {
                    return;
                }
                initStatus.put(str, Boolean.TRUE);
                concurrentHashMap.remove(str, startupLifecycle);
                List<SoftReference<MessageInitListener>> listRemove = initListener.remove(str);
                if (listRemove != null) {
                    Iterator<SoftReference<MessageInitListener>> it = listRemove.iterator();
                    while (it.hasNext()) {
                        MessageInitListener messageInitListener = it.next().get();
                        if (messageInitListener != null) {
                            try {
                                messageInitListener.onInitSuccess();
                            } catch (Exception e) {
                                SessionIdDiagnostics.exception("startup_listener", e, false);
                            }
                        }
                    }
                }
                SessionIdDiagnostics.record("startup_available", "SUCCESS");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void reInit(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87094545")) {
            iSurgeon.surgeon$dispatch("-87094545", new Object[]{str});
            return;
        }
        MessageLog.d(TAG, new Object[]{"checkMessageDataInit reInit:", str});
        if (str == null) {
            return;
        }
        StartupLifecycle startupLifecycle = pendingStartups.get(str);
        if (startupLifecycle != null) {
            retryStartup(startupLifecycle);
            return;
        }
        Boolean bool = initStatus.get(str);
        if (bool == null || !bool.booleanValue()) {
            MessageLog.d(TAG, new Object[]{"checkMessageDataInit reInit - start:", str});
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            start(arrayList);
        }
    }

    public static boolean registerSessionIdStartup(String str, StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205639827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-205639827", new Object[]{str, startupLifecycle})).booleanValue();
        }
        if (str == null || startupLifecycle == null) {
            return false;
        }
        synchronized (lock) {
            try {
                StartupLifecycle startupLifecyclePutIfAbsent = pendingStartups.putIfAbsent(str, startupLifecycle);
                if (startupLifecyclePutIfAbsent != null && startupLifecyclePutIfAbsent != startupLifecycle) {
                    return false;
                }
                initStatus.put(str, Boolean.FALSE);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean reset(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762153128")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1762153128", new Object[]{list})).booleanValue();
        }
        return true;
    }

    private static void retryStartup(StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164297415")) {
            iSurgeon.surgeon$dispatch("-1164297415", new Object[]{startupLifecycle});
            return;
        }
        try {
            startupLifecycle.retry();
        } catch (Exception e) {
            SessionIdDiagnostics.exception("startup_retry", e, true);
        }
    }

    public static void setStartupFactory(StartupFactory startupFactory2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706360391")) {
            iSurgeon.surgeon$dispatch("-706360391", new Object[]{startupFactory2});
        } else {
            startupFactory = startupFactory2;
        }
    }

    public static boolean start(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330353483") ? ((Boolean) iSurgeon.surgeon$dispatch("-330353483", new Object[]{list})).booleanValue() : start(list, true);
    }

    public static boolean startForSessionId(String str, StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903425330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-903425330", new Object[]{str, startupLifecycle})).booleanValue();
        }
        if (str != null && startupLifecycle != null) {
            try {
                if (str.equals(ConfigManager.getInstance().getLoginAdapter().getIdentifier()) && registerSessionIdStartup(str, startupLifecycle) && startupLifecycle.prepare() && pendingStartups.get(str) == startupLifecycle) {
                    return start(Collections.singletonList(str), true, startupLifecycle);
                }
                return false;
            } catch (Exception e) {
                SessionIdDiagnostics.exception("startup_components", e, true);
            }
        }
        return false;
    }

    public static boolean start(@Nullable List<String> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650977721")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1650977721", new Object[]{list, Boolean.valueOf(z)})).booleanValue();
        }
        StartupFactory startupFactory2 = startupFactory;
        if (startupFactory2 == null || list == null) {
            return start(list, z, null);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                if (!startupFactory2.start(str)) {
                    arrayList.add(str);
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("startup_factory", e, true);
                return false;
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        return start(arrayList, z, null);
    }

    public static boolean checkMessageDataInit(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064623233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1064623233", new Object[]{str, Boolean.valueOf(z)})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        Boolean bool = initStatus.get(str);
        if (bool != null && bool.booleanValue()) {
            return MessageDataInit.init(str, z, false);
        }
        reInit(str);
        Boolean bool2 = initStatus.get(str);
        return bool2 != null && bool2.booleanValue();
    }

    private static boolean start(@Nullable List<String> list, boolean z, final StartupLifecycle startupLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21810445")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("21810445", new Object[]{list, Boolean.valueOf(z), startupLifecycle})).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MessageLog.d("EventChannelSupport", "开始初始化..." + list.size());
        for (final String str : list) {
            StartupLifecycle startupLifecycle2 = pendingStartups.get(str);
            if (startupLifecycle2 != null && startupLifecycle2 != startupLifecycle) {
                retryStartup(startupLifecycle2);
            } else {
                MessageLog.d("EventChannelSupport", "当前的账号：..." + str);
                if (Module.getInstance().get(EventChannelSupport.class, str) == null) {
                    PlatformEventListenerManager platformEventListenerManager = new PlatformEventListenerManager();
                    Module.getInstance().register(EventChannelSupport.class, str, platformEventListenerManager);
                    platformEventListenerManager.addEventListener(new MessageChangedTypeNewOnlyCodeForward(str));
                    platformEventListenerManager.addEventListener(new NodeChangedTypeUpdateForward(str));
                }
                EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, str);
                if (eventChannelSupport != null) {
                    MessageLog.d("EventChannelSupport", "MessageInitializer-EventChannelSupport hashCode: " + eventChannelSupport.hashCode() + "mIdentifier: " + str);
                }
                Module.getInstance().register(com.taobao.message.platform.manager.ChatManager.class, str, new ChatManagerImpl());
                RippleManager.init(str);
                RippleManager.setRippleDatabaseChangedListener(new RippleDatabaseChangeListener() { // from class: com.taobao.message.platform.MessageInitializer.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.ripple.listener.RippleDatabaseChangeListener
                    public void daoSessionPlugin(Map<String, c> map, SQLiteDatabase sQLiteDatabase) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1252257254")) {
                            iSurgeon2.surgeon$dispatch("-1252257254", new Object[]{this, map, sQLiteDatabase});
                        }
                    }

                    @Override // com.taobao.message.ripple.listener.RippleDatabaseChangeListener
                    public void onChange(SQLiteDatabase sQLiteDatabase, int i, int i2, boolean z2) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-725621393")) {
                            iSurgeon2.surgeon$dispatch("-725621393", new Object[]{this, sQLiteDatabase, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z2)});
                        } else if (DatabaseHelper.isNeedDropSyncId(i, i2)) {
                            MessageInitializer.clearSyncIds(i, i2, str);
                        }
                    }

                    @Override // com.taobao.message.ripple.listener.RippleDatabaseChangeListener
                    public void onCreate(SQLiteDatabase sQLiteDatabase) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "309849625")) {
                            iSurgeon2.surgeon$dispatch("309849625", new Object[]{this, sQLiteDatabase});
                        }
                    }

                    @Override // com.taobao.message.ripple.listener.RippleDatabaseChangeListener
                    public void onDrop(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "405220070")) {
                            iSurgeon2.surgeon$dispatch("405220070", new Object[]{this, sQLiteDatabase, Integer.valueOf(i), Integer.valueOf(i2)});
                        }
                    }
                });
                DataSourceManager.getInstance().register(AccountDatasource.class, str, new AccountDatasourceImpl(str));
                DataSourceManager.getInstance().register(ProfileRemoteInterface.class, str, new ProfileRemoteImpl(str));
                ModuleEntry.prepare(str, mTreeExternalProvider);
                new SellerDefaultConfigHelper((MessageRepository) Module.getInstance().get(MessageRepository.class, str), (SessionRepository) Module.getInstance().get(SessionRepository.class, str), (FolderRepository) Module.getInstance().get(FolderRepository.class, str), (NodeRepository) Module.getInstance().get(NodeRepository.class, str), (OfficialMessageRepository) Module.getInstance().get(OfficialMessageRepository.class, str), (OfficialTabRepository) Module.getInstance().get(OfficialTabRepository.class, str), mTreeExternalProvider, str).config((ChainConfigSupport) Module.getInstance().get(TreeEngine.class, str));
                ModuleEntry.start(str);
                Module.getInstance().register(NodeEventChannelSupport.class, str, new NodeEventListenerManager(((TreeEngine) Module.getInstance().get(TreeEngine.class, str)).getTree()));
                Object messageBoxServiceImpl = new MessageBoxServiceImpl(str, (MessageBoxTree) Module.getInstance().get(MessageBoxTree.class, str), (FolderRepository) Module.getInstance().get(FolderRepository.class, str), (NodeRepository) Module.getInstance().get(NodeRepository.class, str), mPlatformExternalProvider);
                if (Env.isDebug()) {
                    messageBoxServiceImpl = (MessageBoxService) InfoWriteProxyHandler.createProxy(messageBoxServiceImpl);
                }
                ServiceBus.getInstance().register(MessageBoxService.class, str, messageBoxServiceImpl);
                ServiceBus.getInstance().register(BaseMessageService.class, str, new MessageServiceImpl(str));
                if (startupLifecycle != null) {
                    startupLifecycle.onComponentsReady(new Runnable() { // from class: com.taobao.message.platform.MessageInitializer.2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // java.lang.Runnable
                        public void run() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "879043525")) {
                                iSurgeon2.surgeon$dispatch("879043525", new Object[]{this});
                            } else {
                                MessageInitializer.publishStartup(str, startupLifecycle);
                            }
                        }
                    });
                } else {
                    initStatus.put(str, Boolean.TRUE);
                    synchronized (lock) {
                        try {
                            MessageLog.d(TAG, new Object[]{"MessageDataInit finish", str});
                            List<SoftReference<MessageInitListener>> list2 = initListener.get(str);
                            if (list2 != null && list2.size() > 0) {
                                Iterator<SoftReference<MessageInitListener>> it = list2.iterator();
                                while (it.hasNext()) {
                                    MessageInitListener messageInitListener = it.next().get();
                                    if (messageInitListener != null) {
                                        messageInitListener.onInitSuccess();
                                    }
                                }
                            }
                            if (pendingStartups.isEmpty()) {
                                initListener.clear();
                            } else {
                                initListener.remove(str);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    MessageDataInit.init(str, z, true);
                    if (Env.isDebug()) {
                        new DatabaseDump().packAndUpload(str);
                    }
                }
            }
        }
        PlatformExternalProvider platformExternalProvider = mPlatformExternalProvider;
        if (platformExternalProvider != null) {
            platformExternalProvider.initExternal();
        }
        ImMonitorTrackUtil.trackIMSdkInit(System.currentTimeMillis() - jCurrentTimeMillis);
        return true;
    }

    public static boolean checkMessageDataInit(final String str, final MessageInitListener messageInitListener) {
        StartupLifecycle startupLifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963963145")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("963963145", new Object[]{str, messageInitListener})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        synchronized (lock) {
            try {
                startupLifecycle = pendingStartups.get(str);
                if (startupLifecycle != null && messageInitListener != null) {
                    List<SoftReference<MessageInitListener>> arrayList = initListener.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        initListener.put(str, arrayList);
                    }
                    arrayList.add(new SoftReference<>(messageInitListener));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (startupLifecycle != null) {
            retryStartup(startupLifecycle);
            return false;
        }
        MessageLog.d(TAG, new Object[]{"checkMessageDataInit:", str});
        Boolean bool = initStatus.get(str);
        if (bool != null && bool.booleanValue()) {
            return MessageDataInit.init(str);
        }
        Coordinator.doBackGroundSerialTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.MessageInitializer.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1020004452")) {
                    iSurgeon2.surgeon$dispatch("-1020004452", new Object[]{this});
                    return;
                }
                synchronized (MessageInitializer.lock) {
                    try {
                        List arrayList2 = (List) MessageInitializer.initListener.get(str);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            MessageInitializer.initListener.put(str, arrayList2);
                        }
                        arrayList2.add(new SoftReference(messageInitListener));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                MessageInitializer.reInit(str);
            }
        });
        return false;
    }

    public static void injectDependency(@NonNull DependencyProvider dependencyProvider, ModuleExtendProvider moduleExtendProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069144853")) {
            iSurgeon.surgeon$dispatch("2069144853", new Object[]{dependencyProvider, moduleExtendProvider});
            return;
        }
        injectDependency(dependencyProvider);
        if (moduleExtendProvider != null) {
            mTreeExternalProvider = moduleExtendProvider.getTreeExternalProvider();
            mPlatformExternalProvider = moduleExtendProvider.getPlatformExternalProvider();
        }
    }
}
