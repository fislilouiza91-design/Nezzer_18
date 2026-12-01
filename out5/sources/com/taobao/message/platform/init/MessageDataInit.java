package com.taobao.message.platform.init;

import ag0.i;
import android.taobao.windvane.embed.a;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.provider.LoginProvider;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.remote.SyncItem;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.sync.ReInitHandler;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDataInit {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int INITING = 1;
    private static final int INIT_FAILED = 2;
    private static final int INIT_SUCCESS = 3;
    private static final String ORANGE_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT = "enable_delete_message_in_current_chat";
    private static final String ORANGE_KEY_ENABLE_FIX_APP_LAUNCH_MTOP_REQUEST = "enable_fix_app_launch_mtop_request";
    private static final String ORANGE_NAMESPACE_IM_CONFIG = "im_config";
    private static final String ORANGE_SP_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT = "im_config_enable_delete_message_in_current_chat";
    private static final String ORANGE_SP_KEY_ENABLE_FIX_APP_LAUNCH_MTOP_REQUEST = "im_config_enable_fix_app_launch_mtop_request";
    private static final String TAG = "IM_MessageDataInit";
    private static Map<String, Integer> initStatus = new HashMap();
    private static Set<String> pendingEmptyStartupRecovery = new HashSet();

    public interface StartupCallback extends ReInitHandler.Callback {
        boolean beforeSuccess();

        boolean isCurrent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void completeStartupRoot(String str, List<SyncItem> list, int i, Set<String> set, StartupCallback startupCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312702199")) {
            iSurgeon.surgeon$dispatch("-1312702199", new Object[]{str, list, Integer.valueOf(i), set, startupCallback});
            return;
        }
        try {
            if (startupCallback.isCurrent()) {
                boolean z = list != null && list.isEmpty();
                if (!z && !hasStartupSyncPoints(list, i, set)) {
                    failStartup(str, startupCallback, "STARTUP_SYNC_POINTS");
                    return;
                }
                if (!z) {
                    String userId = Login.getUserId(str);
                    int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                    for (SyncItem syncItem : list) {
                        MessageSyncFacade.getInstance().initSyncQueue(syncItem.getSyncNamespace(), accountType, userId, syncItem.getSyncDataType(), syncItem.getSyncId(), 1);
                    }
                }
                if (!startupCallback.beforeSuccess()) {
                    failStartup(str, startupCallback, "STARTUP_COMPLETE_STORE");
                    return;
                }
                if (!z) {
                    setInitStatus(str, 3, true);
                }
                if (!z) {
                    SessionIdDiagnostics.record("startup_root", "SUCCESS");
                    try {
                        startupCallback.onCompleted();
                    } catch (Exception e) {
                        SessionIdDiagnostics.exception("startup_root_callback", e, false);
                    }
                    try {
                        if (startupCallback.isCurrent()) {
                            postSuccessEvent(str);
                        }
                    } catch (Exception e2) {
                        SessionIdDiagnostics.exception("startup_root_notify", e2, false);
                    }
                    try {
                        if (startupCallback.isCurrent()) {
                            initOfficialSession(str);
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        SessionIdDiagnostics.exception("startup_official_init", e3, false);
                        return;
                    }
                }
                if (startupCallback.isCurrent()) {
                    markEmptyStartupRecovery(str);
                    SessionIdDiagnostics.detail("startup_empty_recovery", "START", "空位点迁移检查点已完成，等待 READY 触发普通 ROOT", new Object[]{"accountScope", diagnosticAccountScope(str)});
                }
                SessionIdDiagnostics.detail("startup_root", "EMPTY", "ROOT 未返回同步位点，迁移完成并保持数据初始化失败", new Object[0]);
                try {
                    if (startupCallback.isCurrent()) {
                        initOfficialSession(str);
                    }
                } catch (Exception e4) {
                    SessionIdDiagnostics.exception("startup_official_init", e4, false);
                }
                try {
                    if (startupCallback.isCurrent()) {
                        postFailedEvent(str);
                    }
                } catch (Exception e5) {
                    SessionIdDiagnostics.exception("startup_root_notify", e5, false);
                }
                try {
                    startupCallback.onCompleted();
                } catch (Exception e6) {
                    SessionIdDiagnostics.exception("startup_root_callback", e6, false);
                }
            }
        } catch (Exception e7) {
            SessionIdDiagnostics.exception("startup_root_complete", e7, true);
            failStartup(str, startupCallback, "STARTUP_COMPLETE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String diagnosticAccountScope(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123755556")) {
            return (String) iSurgeon.surgeon$dispatch("123755556", new Object[]{str});
        }
        try {
            return SessionIdDiagnostics.accountScope(Login.getUserId(str));
        } catch (Exception unused) {
            return "UNAVAILABLE";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void failStartup(String str, StartupCallback startupCallback, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844574829")) {
            iSurgeon.surgeon$dispatch("844574829", new Object[]{str, startupCallback, str2});
            return;
        }
        if (startupCallback == null || str == null) {
            return;
        }
        try {
            if (startupCallback.isCurrent()) {
                setInitStatus(str, 2, false);
                SessionIdDiagnostics.record("startup_root", "ERROR");
                try {
                    postFailedEvent(str);
                } catch (Exception e) {
                    SessionIdDiagnostics.exception("startup_root_notify", e, false);
                }
                try {
                    if (startupCallback.isCurrent()) {
                        startupCallback.onError(str2, "启动数据初始化失败", "");
                    }
                } catch (Exception e2) {
                    SessionIdDiagnostics.exception("startup_root_callback", e2, false);
                }
            }
        } catch (Exception e3) {
            SessionIdDiagnostics.exception("startup_root_fail", e3, true);
        }
    }

    private static synchronized Integer getInitStatus(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432048899")) {
            return (Integer) iSurgeon.surgeon$dispatch("1432048899", new Object[]{str});
        }
        Integer numValueOf = initStatus.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(SharedPreferencesUtil.getIntSharedPreference(getSpKey(str), 2));
            initStatus.put(str, numValueOf);
        }
        return numValueOf;
    }

    private static String getSpKey(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-403823102") ? (String) iSurgeon.surgeon$dispatch("-403823102", new Object[]{str}) : a.c("message_data_init_", str);
    }

    public static boolean hasStartupSyncPoints(List<SyncItem> list, int i, Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135484432")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("135484432", new Object[]{list, Integer.valueOf(i), set})).booleanValue();
        }
        if (list == null || list.isEmpty() || set == null || set.isEmpty()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (SyncItem syncItem : list) {
            if (syncItem == null || syncItem.getSyncNamespace() != i || syncItem.getSyncId() < 0 || syncItem.getSyncDataType() == null || syncItem.getSyncDataType().length() == 0) {
                return false;
            }
            hashSet.add(syncItem.getSyncDataType());
        }
        return hashSet.containsAll(set);
    }

    public static boolean init(@NonNull String str, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1115109982") ? ((Boolean) iSurgeon.surgeon$dispatch("1115109982", new Object[]{str, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue() : init(str, z, 6, null, z2);
    }

    private static void initImpl(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929888922")) {
            iSurgeon.surgeon$dispatch("929888922", new Object[]{str});
        } else {
            initImpl(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initOfficialSession(@NonNull String str) {
        TreeEngine treeEngine;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248407577")) {
            iSurgeon.surgeon$dispatch("1248407577", new Object[]{str});
            return;
        }
        LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
        if (loginAdapter == null || !loginAdapter.isLogin(str) || (treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, str)) == null) {
            return;
        }
        treeEngine.execute(Task.obtain(NodeTaskType.INIT_OFFICIAL_SESSION, NodeConstant.IM_NODE_CODE), null, CallContext.obtain(str));
    }

    public static boolean isEnableDeleteMessageInCurrentChat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963127673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1963127673", new Object[0])).booleanValue();
        }
        try {
            return Boolean.parseBoolean(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeSpConfig(ORANGE_SP_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, ORANGE_NAMESPACE_IM_CONFIG, ORANGE_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT));
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean isEnableFixAppLaunchMtopRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145685267")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("145685267", new Object[0])).booleanValue();
        }
        try {
            String orangeSpConfig = ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeSpConfig(ORANGE_SP_KEY_ENABLE_FIX_APP_LAUNCH_MTOP_REQUEST, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, ORANGE_NAMESPACE_IM_CONFIG, ORANGE_KEY_ENABLE_FIX_APP_LAUNCH_MTOP_REQUEST);
            boolean z = Boolean.parseBoolean(orangeSpConfig);
            System.out.println("IM_MessageDataInit: isEnableFixAppLaunchMtopRequest configValue:" + orangeSpConfig + ", enable:" + z);
            return z;
        } catch (Exception e) {
            System.out.println("IM_MessageDataInit: isEnableFixAppLaunchMtopRequest exception:" + e.toString() + ", defaultValue:true");
            System.out.println("IM_MessageDataInit: isEnableFixAppLaunchMtopRequest : true");
            return true;
        }
    }

    public static boolean isInitSuccess(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459145905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-459145905", new Object[]{str})).booleanValue();
        }
        return getInitStatus(str).intValue() == 3;
    }

    private static synchronized void markEmptyStartupRecovery(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868874904")) {
            iSurgeon.surgeon$dispatch("868874904", new Object[]{str});
        } else {
            pendingEmptyStartupRecovery.add(str);
        }
    }

    private static void postEvent(String str, Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55171720")) {
            iSurgeon.surgeon$dispatch("-55171720", new Object[]{str, event});
            return;
        }
        EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, str);
        if (eventChannelSupport != null) {
            eventChannelSupport.postEvent(event);
            return;
        }
        LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
        String identifier = loginAdapter != null ? loginAdapter.getIdentifier() : "loginAdapter is null";
        Map all = Module.getInstance().getAll(EventChannelSupport.class);
        StringBuilder sbC = i.c("EventChannelSupport is null, identifier = ", str, ", newIdentifier = ", identifier, ", map = ");
        sbC.append(all);
        MessageLog.e(TAG, sbC.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postFailedEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539809335")) {
            iSurgeon.surgeon$dispatch("539809335", new Object[]{str});
            return;
        }
        setInitStatus(str, 2, false);
        SessionIdDiagnostics.detail("startup_init_event", "FAILED", "业务初始化状态已设置，准备发布失败事件", new Object[]{"accountScope", diagnosticAccountScope(str)});
        Event event = new Event();
        event.type = EventType.DataInitEventType.name();
        event.name = PlatformEventConstants.DATA_INIT_FAILED_EVENT_NAME;
        postEvent(str, event);
    }

    private static void postInitingEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138089918")) {
            iSurgeon.surgeon$dispatch("-1138089918", new Object[]{str});
            return;
        }
        SessionIdDiagnostics.detail("startup_init_event", "INITING", "准备发布初始化中事件", new Object[]{"accountScope", diagnosticAccountScope(str)});
        Event event = new Event();
        event.type = EventType.DataInitEventType.name();
        event.name = PlatformEventConstants.DATA_INITING_EVENT_NAME;
        postEvent(str, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postSuccessEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784710093")) {
            iSurgeon.surgeon$dispatch("-1784710093", new Object[]{str});
            return;
        }
        setInitStatus(str, 3, true);
        SessionIdDiagnostics.detail("startup_init_event", "SUCCESS", "业务初始化状态已设置，准备发布成功事件", new Object[]{"accountScope", diagnosticAccountScope(str)});
        Event event = new Event();
        event.type = EventType.DataInitEventType.name();
        event.name = PlatformEventConstants.DATA_INIT_SUCCESS_EVENT_NAME;
        postEvent(str, event);
    }

    public static boolean reInit(@NonNull String str, ReInitHandler.Callback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559014401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1559014401", new Object[]{str, callback})).booleanValue();
        }
        MessageLog.e(TAG, "beginReInit");
        if (getInitStatus(str).intValue() == 3) {
            setInitStatus(str, 2, true);
        }
        return init(str, false, callback);
    }

    public static boolean reInitForSessionIdSwitch(String str, int i, Set<String> set, StartupCallback startupCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630650713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("630650713", new Object[]{str, Integer.valueOf(i), set, startupCallback})).booleanValue();
        }
        if (str != null && startupCallback != null && set != null) {
            try {
                if (!set.isEmpty() && startupCallback.isCurrent()) {
                    synchronized (MessageDataInit.class) {
                        try {
                            if (getInitStatus(str).intValue() == 1) {
                                return false;
                            }
                            setInitStatus(str, 1, false);
                            initImpl(str, startupCallback, i, new HashSet(set), false);
                            return true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("startup_root_start", e, true);
                failStartup(str, startupCallback, "STARTUP_ROOT_START");
            }
        }
        return false;
    }

    public static boolean resetForSessionIdSwitch(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153762573")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1153762573", new Object[]{str})).booleanValue();
        }
        if (str != null && str.length() != 0) {
            try {
                synchronized (MessageDataInit.class) {
                    try {
                        if (!SharedPreferencesUtil.addSharedPreferenceByCommit(getSpKey(str), (String) null)) {
                            return false;
                        }
                        initStatus.remove(str);
                        pendingEmptyStartupRecovery.remove(str);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("init_reset", e, true);
            }
        }
        return false;
    }

    private static synchronized void setInitStatus(@NonNull String str, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323184769")) {
            iSurgeon.surgeon$dispatch("1323184769", new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        initStatus.put(str, Integer.valueOf(i));
        if (z) {
            SharedPreferencesUtil.addIntSharedPreference(getSpKey(str), i);
        }
    }

    private static synchronized boolean takeEmptyStartupRecovery(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49936862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-49936862", new Object[]{str})).booleanValue();
        }
        return pendingEmptyStartupRecovery.remove(str);
    }

    public static void triggerSync(@NonNull final String str, final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787645054")) {
            iSurgeon.surgeon$dispatch("-787645054", new Object[]{str, Integer.valueOf(i)});
            return;
        }
        MessageLog.e(TAG, "triggerSync, identifier:" + str + ",fromType:" + i);
        if (isEnableFixAppLaunchMtopRequest() && !Login.isLogin(str)) {
            System.out.println("IM_MessageDataInit: triggerSync skipped, not login, identifier:" + str);
            return;
        }
        if (getInitStatus(str).intValue() == 3) {
            if (i == 6) {
                FetchOfficialSessionsUtils.fetchOfficialSessions(str, null);
            }
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.init.MessageDataInit.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1511113315")) {
                        iSurgeon2.surgeon$dispatch("1511113315", new Object[]{this});
                    } else {
                        MessageSyncFacade.getInstance().syncByIdentifier(str, i);
                    }
                }
            });
        }
    }

    public static boolean init(@NonNull String str, boolean z, ReInitHandler.Callback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1492037906") ? ((Boolean) iSurgeon.surgeon$dispatch("1492037906", new Object[]{str, Boolean.valueOf(z), callback})).booleanValue() : init(str, z, 6, callback, false);
    }

    private static void initImpl(@NonNull String str, ReInitHandler.Callback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800338414")) {
            iSurgeon.surgeon$dispatch("1800338414", new Object[]{str, callback});
        } else {
            initImpl(str, callback, 0, null, false);
        }
    }

    public static boolean init(@NonNull String str, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1115093645") ? ((Boolean) iSurgeon.surgeon$dispatch("1115093645", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i)})).booleanValue() : init(str, z, i, null, false);
    }

    private static void initImpl(@NonNull final String str, final ReInitHandler.Callback callback, final int i, final Set<String> set, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103147830")) {
            iSurgeon.surgeon$dispatch("-103147830", new Object[]{str, callback, Integer.valueOf(i), set, Boolean.valueOf(z)});
            return;
        }
        StartupCallback startupCallback = set == null ? null : (StartupCallback) callback;
        SessionIdDiagnostics.detail("startup_root_observer", "START", "进入 ROOT 初始化任务", new Object[]{"strictStartup", Boolean.valueOf(startupCallback != null), "hasCallback", Boolean.valueOf(callback != null), "accountScope", diagnosticAccountScope(str)});
        postInitingEvent(str);
        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, str);
        if (treeEngine == null) {
            SessionIdDiagnostics.detail("startup_root_observer", "ERROR", "ROOT 初始化缺少 TreeEngine", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, "TREE_MISSING", "strictStartup", Boolean.valueOf(startupCallback != null)});
            if (z) {
                SessionIdDiagnostics.detail("startup_empty_recovery", "ERROR", "普通 ROOT 恢复失败", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, "TREE_MISSING", "accountScope", diagnosticAccountScope(str)});
            }
            if (startupCallback != null) {
                failStartup(str, startupCallback, "STARTUP_TREE_MISSING");
                return;
            }
            LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
            String identifier = loginAdapter != null ? loginAdapter.getIdentifier() : "loginAdapter is null";
            Map all = Module.getInstance().getAll(TreeEngine.class);
            StringBuilder sbC = i.c("TreeEngine is null, identifier = ", str, ", newIdentifier: ", identifier, ", all TreeEngine: ");
            sbC.append(all);
            MessageLog.e(TAG, sbC.toString());
            return;
        }
        final StartupCallback startupCallback2 = startupCallback;
        treeEngine.execute(Task.obtain(1, NodeConstant.ROOT_NODE_CODE), new TaskObserver<List<SyncItem>>() { // from class: com.taobao.message.platform.init.MessageDataInit.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private List<SyncItem> cacheData = new ArrayList();
            private final AtomicBoolean startupFinished = new AtomicBoolean();

            private void finishEmptyStartupRecovery(String str2, String str3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1033673773")) {
                    iSurgeon2.surgeon$dispatch("1033673773", new Object[]{this, str2, str3});
                } else if (z && this.startupFinished.compareAndSet(false, true)) {
                    SessionIdDiagnostics.detail("startup_empty_recovery", str2, "普通 ROOT 恢复结束", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, str3, "itemCount", Integer.valueOf(this.cacheData.size()), "accountScope", MessageDataInit.diagnosticAccountScope(str)});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1674427341")) {
                    iSurgeon2.surgeon$dispatch("1674427341", new Object[]{this});
                    return;
                }
                SessionIdDiagnostics.detail("startup_root_observer", "COMPLETED", "ROOT 完成回调，尚未设置同步队列", new Object[]{"itemCount", Integer.valueOf(this.cacheData.size()), "strictStartup", Boolean.valueOf(startupCallback2 != null), "accountScope", MessageDataInit.diagnosticAccountScope(str)});
                if (startupCallback2 != null) {
                    if (this.startupFinished.compareAndSet(false, true)) {
                        MessageDataInit.completeStartupRoot(str, this.cacheData, i, set, startupCallback2);
                        return;
                    }
                    return;
                }
                MessageLog.d(MessageDataInit.TAG, str + "=>INIT_NODE onComplete(), cacheData =" + this.cacheData);
                MessageDataInit.initOfficialSession(str);
                List<SyncItem> list = this.cacheData;
                if (list == null || list.isEmpty()) {
                    SessionIdDiagnostics.detail("startup_root_observer", "EMPTY", "ROOT 无同步位点，原路径可能完成回调但发布初始化失败事件", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, "NO_SYNC_POINTS", "hasCallback", Boolean.valueOf(callback != null)});
                    MessageLog.e(MessageDataInit.TAG, str + "=>INIT_NODE cacheData is null!!!!!");
                    if (Login.isLogin(str)) {
                        ReInitHandler.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onCompleted();
                        }
                        MessageDataInit.postFailedEvent(str);
                        finishEmptyStartupRecovery("STILL_EMPTY", "NO_SYNC_POINTS");
                        return;
                    }
                } else {
                    try {
                        String userId = Login.getUserId(str);
                        int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                        for (SyncItem syncItem : this.cacheData) {
                            MessageSyncFacade.getInstance().initSyncQueue(syncItem.getSyncNamespace(), accountType, userId, syncItem.getSyncDataType(), syncItem.getSyncId(), 1);
                            MessageSyncFacade.getInstance().sync(syncItem.getSyncNamespace(), accountType, userId, 3);
                        }
                    } catch (Exception e) {
                        SessionIdDiagnostics.exception("startup_root_queue_init", e, true);
                        finishEmptyStartupRecovery("ERROR", "QUEUE_INIT");
                        if (Env.isDebug()) {
                            throw new RuntimeException("initImpl error", e);
                        }
                        MessageLog.e(MessageDataInit.TAG, e, new Object[0]);
                    }
                }
                ReInitHandler.Callback callback3 = callback;
                if (callback3 != null) {
                    callback3.onCompleted();
                }
                MessageDataInit.postSuccessEvent(str);
                finishEmptyStartupRecovery("SUCCESS", "SYNC_POINTS_READY");
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str2, String str3, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2123007904")) {
                    iSurgeon2.surgeon$dispatch("-2123007904", new Object[]{this, str2, str3, obj});
                    return;
                }
                SessionIdDiagnostics.detail("startup_root_observer", "ERROR", "ROOT 初始化失败，不记录服务端报文", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, "ROOT_CALLBACK_ERROR", "strictStartup", Boolean.valueOf(startupCallback2 != null)});
                if (startupCallback2 != null) {
                    if (this.startupFinished.compareAndSet(false, true)) {
                        MessageDataInit.failStartup(str, startupCallback2, str2);
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder();
                com.lazada.msg.ui.component.translationpanel.i.b(sb, str, "=>INIT_NODE on error()", str2, ", ");
                sb.append(str3);
                MessageLog.e(MessageDataInit.TAG, sb.toString());
                MessageDataInit.initOfficialSession(str);
                ReInitHandler.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onError(str2, str3, "");
                }
                MessageDataInit.postFailedEvent(str);
                finishEmptyStartupRecovery("ERROR", "ROOT_CALLBACK_" + str2);
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(List<SyncItem> list, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1112130677")) {
                    iSurgeon2.surgeon$dispatch("-1112130677", new Object[]{this, list, dataInfo});
                    return;
                }
                if (startupCallback2 == null || !this.startupFinished.get()) {
                    SessionIdDiagnostics.detail("startup_root_observer", "DATA", "ROOT 返回同步位点集合", new Object[]{"itemCount", Integer.valueOf(list == null ? 0 : list.size()), "strictStartup", Boolean.valueOf(startupCallback2 != null)});
                    MessageLog.d(MessageDataInit.TAG, str + "=>INIT_NODE onData(" + list + ")");
                    if (list == null || list.size() <= 0) {
                        return;
                    }
                    this.cacheData.addAll(list);
                }
            }
        }, 120000L, CallContext.obtain(str));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0137  */
    /* JADX WARN: Code duplicated, block: B:29:0x0149  */
    /* JADX WARN: Code duplicated, block: B:31:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0154  */
    /* JADX WARN: Code duplicated, block: B:38:0x016c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0174  */
    /* JADX WARN: Code duplicated, block: B:44:0x0182 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:42:0x0177, B:44:0x0182, B:45:0x0189, B:49:0x018d, B:51:0x0193, B:52:0x01ab, B:53:0x01b3), top: B:61:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x018d A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:42:0x0177, B:44:0x0182, B:45:0x0189, B:49:0x018d, B:51:0x0193, B:52:0x01ab, B:53:0x01b3), top: B:61:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0193 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:42:0x0177, B:44:0x0182, B:45:0x0189, B:49:0x018d, B:51:0x0193, B:52:0x01ab, B:53:0x01b3), top: B:61:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean init(@NonNull final String str, boolean z, final int i, ReInitHandler.Callback callback, boolean z2) {
        boolean zTakeEmptyStartupRecovery;
        boolean z3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998036325")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-998036325", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i), callback, Boolean.valueOf(z2)})).booleanValue();
        }
        MessageLog.d(TAG, "begin init identifier = " + str);
        Integer initStatus2 = getInitStatus(str);
        MessageLog.d(TAG, "init status = " + initStatus2);
        SessionIdDiagnostics.detail("startup_init_admission", "CHECK", "检查业务初始化状态及是否要求队列复核", new Object[]{"status", initStatus2, "reinit", Boolean.valueOf(z2), "accountScope", diagnosticAccountScope(str)});
        if (initStatus2.intValue() == 3) {
            if (z2) {
                try {
                    if (Login.isLogin(str)) {
                        int namespace = ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str);
                        int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(str);
                        Set<String> initSuccessSyncDataTypes = SyncDataSource.getInstance().getInitSuccessSyncDataTypes(namespace, accountType, userId);
                        try {
                            z3 = true;
                            try {
                                SessionIdDiagnostics.detail("startup_queue_check", "OBSERVED", "原复核仅判断成功队列集合是否为空，不保证 im 队列存在", new Object[]{OfficialTabModelKey.NAMESPACE, Integer.valueOf(namespace), "accountType", Integer.valueOf(accountType), "accountScope", SessionIdDiagnostics.accountScope(userId), "itemCount", Integer.valueOf(initSuccessSyncDataTypes.size()), "hasImQueue", Boolean.valueOf(initSuccessSyncDataTypes.contains("im"))});
                                if (initSuccessSyncDataTypes.isEmpty()) {
                                    MessageLog.d(TAG, "init status = success but sync data is error");
                                    initStatus2 = 2;
                                }
                            } catch (Exception e) {
                                e = e;
                                MessageLog.e(TAG, e, new Object[0]);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            MessageLog.e(TAG, e, new Object[0]);
                            if (initStatus2.intValue() == 3) {
                                MessageLog.d(TAG, "init status == success");
                                if (z) {
                                    if (i == 6) {
                                        FetchOfficialSessionsUtils.fetchOfficialSessions(str, null);
                                    }
                                    Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.init.MessageDataInit.1
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                        public void execute() {
                                            ISurgeon iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "1804516322")) {
                                                iSurgeon2.surgeon$dispatch("1804516322", new Object[]{this});
                                            } else {
                                                MessageSyncFacade.getInstance().syncByIdentifier(str, i);
                                            }
                                        }
                                    });
                                }
                                return z3;
                            }
                            if (initStatus2.intValue() == 1) {
                                MessageLog.w(TAG, "init status == initing");
                                return false;
                            }
                            synchronized (MessageDataInit.class) {
                                try {
                                    if (getInitStatus(str).intValue() == 1) {
                                        MessageLog.w(TAG, "init status == initing");
                                        return false;
                                    }
                                    zTakeEmptyStartupRecovery = takeEmptyStartupRecovery(str);
                                    if (zTakeEmptyStartupRecovery) {
                                        SessionIdDiagnostics.detail("startup_empty_recovery", "ROOT_DISPATCH", "READY 后已触发普通 ROOT", new Object[]{"accountScope", diagnosticAccountScope(str)});
                                    }
                                    setInitStatus(str, 1, false);
                                    initImpl(str, callback, 0, null, zTakeEmptyStartupRecovery);
                                    return false;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } else {
                        z3 = true;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } else {
                z3 = true;
            }
            if (initStatus2.intValue() == 3) {
                MessageLog.d(TAG, "init status == success");
                if (z) {
                    if (i == 6) {
                        FetchOfficialSessionsUtils.fetchOfficialSessions(str, null);
                    }
                    Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.init.MessageDataInit.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1804516322")) {
                                iSurgeon2.surgeon$dispatch("1804516322", new Object[]{this});
                            } else {
                                MessageSyncFacade.getInstance().syncByIdentifier(str, i);
                            }
                        }
                    });
                }
                return z3;
            }
        }
        if (initStatus2.intValue() == 1) {
            MessageLog.w(TAG, "init status == initing");
            return false;
        }
        synchronized (MessageDataInit.class) {
            if (getInitStatus(str).intValue() == 1) {
                MessageLog.w(TAG, "init status == initing");
                return false;
            }
            zTakeEmptyStartupRecovery = takeEmptyStartupRecovery(str);
            if (zTakeEmptyStartupRecovery) {
                SessionIdDiagnostics.detail("startup_empty_recovery", "ROOT_DISPATCH", "READY 后已触发普通 ROOT", new Object[]{"accountScope", diagnosticAccountScope(str)});
            }
            setInitStatus(str, 1, false);
            initImpl(str, callback, 0, null, zTakeEmptyStartupRecovery);
            return false;
        }
    }

    public static boolean init(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789901730") ? ((Boolean) iSurgeon.surgeon$dispatch("-789901730", new Object[]{str})).booleanValue() : init(str, false, false);
    }
}
