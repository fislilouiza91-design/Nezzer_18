package com.taobao.message.platform.init;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.NodeCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdMigrationTracker;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.task.InitNodePageHelper;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.SyncSessionDataSource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.db.DatabaseManager;
import com.taobao.message.ripple.db.SessionIdStore;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import com.taobao.message.sync.ReInitHandler;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDataReInitHandler implements ReInitHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void cleanFolderData(String str) {
        List<Folder> folderList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675273950")) {
            iSurgeon.surgeon$dispatch("-1675273950", new Object[]{this, str});
            return;
        }
        if (Module.getInstance().get(FolderRepository.class, str) == null || (folderList = ((FolderRepository) Module.getInstance().get(FolderRepository.class, str)).getFolderList()) == null || folderList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Folder folder : folderList) {
            ChangedRecoder changedRecoder = new ChangedRecoder();
            changedRecoder.setEntryCode(new Code(folder.getFolderId()));
            HashMap map = new HashMap();
            map.put("localData", null);
            changedRecoder.setChangedMap(map);
            arrayList.add(changedRecoder);
        }
        ((FolderRepository) Module.getInstance().get(FolderRepository.class, str)).update(arrayList);
    }

    private void cleanLocalData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978387119")) {
            iSurgeon.surgeon$dispatch("1978387119", new Object[]{this, str});
            return;
        }
        try {
            MessageLog.v(SyncConstants.SYNC_TAG, "cleanLocalData(" + str + ")");
            cleanFolderData(str);
            cleanSessionData(str);
            cleanMixInbox(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cleanMixInbox(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605400784")) {
            iSurgeon.surgeon$dispatch("605400784", new Object[]{this, str});
        } else {
            new MixInboxHelper(str).deleteAll(CallContext.obtain(str));
        }
    }

    private void cleanSessionData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623867228")) {
            iSurgeon.surgeon$dispatch("-1623867228", new Object[]{this, str});
        } else {
            ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, str)).updateLocalData(CallContext.obtain(str));
        }
    }

    private static SessionIdStore.State failedPreparation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733293904")) {
            return (SessionIdStore.State) iSurgeon.surgeon$dispatch("-733293904", new Object[]{str});
        }
        SessionIdDiagnostics.record(str, "ERROR");
        return null;
    }

    public SessionIdStore.State prepareStartup(String str, SessionIdPolicy sessionIdPolicy, List<Code> list, Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1770858222") ? (SessionIdStore.State) iSurgeon.surgeon$dispatch("-1770858222", new Object[]{this, str, sessionIdPolicy, list, set}) : prepareStartup(str, sessionIdPolicy, list, set, null);
    }

    @Override // com.taobao.message.sync.ReInitHandler
    public void reInit(int i, int i2, String str, String str2, ReInitHandler.Callback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138699414")) {
            iSurgeon.surgeon$dispatch("1138699414", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2, callback});
            return;
        }
        MessageLog.v(SyncConstants.SYNC_TAG, "start rebase");
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        cleanLocalData(identifier);
        MessageDataInit.reInit(identifier, callback);
    }

    public boolean startPreparedRoot(final String str, SessionIdStore.State state, Set<String> set, final MessageDataInit.StartupCallback startupCallback) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599027332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1599027332", new Object[]{this, str, state, set, startupCallback})).booleanValue();
        }
        if (state != null) {
            try {
                if (!state.initialized && startupCallback != null) {
                    final int namespace = ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str);
                    final int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                    final String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(str);
                    final String str3 = state.generation;
                    final SessionIdStore sessionIdStore = new SessionIdStore(str);
                    return MessageDataInit.reInitForSessionIdSwitch(str, namespace, set, new MessageDataInit.StartupCallback() { // from class: com.taobao.message.platform.init.MessageDataReInitHandler.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.init.MessageDataInit.StartupCallback
                        public boolean beforeSuccess() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-2087449882")) {
                                return ((Boolean) iSurgeon2.surgeon$dispatch("-2087449882", new Object[]{this})).booleanValue();
                            }
                            return isCurrent() && startupCallback.beforeSuccess() && sessionIdStore.markInitialized(str3);
                        }

                        @Override // com.taobao.message.platform.init.MessageDataInit.StartupCallback
                        public boolean isCurrent() {
                            SessionIdStore.State stateInspect;
                            String str4;
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "147547675")) {
                                return ((Boolean) iSurgeon2.surgeon$dispatch("147547675", new Object[]{this})).booleanValue();
                            }
                            return startupCallback.isCurrent() && str.equals(ConfigManager.getInstance().getLoginAdapter().getIdentifier()) && (stateInspect = sessionIdStore.inspect()) != null && (str4 = str3) != null && str4.equals(stateInspect.generation);
                        }

                        @Override // com.taobao.message.sync.ReInitHandler.Callback
                        public void onCompleted() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "962558586")) {
                                iSurgeon2.surgeon$dispatch("962558586", new Object[]{this});
                                return;
                            }
                            if (!isCurrent()) {
                                SessionIdDiagnostics.skipped("startup_root_completed", "STALE_CALLBACK", "IGNORE_CALLBACK");
                                return;
                            }
                            try {
                                SyncSdkFacade.getInstance().requestSessionIdCatchup(namespace, accountType, userId);
                            } catch (Exception e) {
                                SessionIdDiagnostics.exception("startup_catchup", e, false);
                            }
                            startupCallback.onCompleted();
                        }

                        @Override // com.taobao.message.sync.ReInitHandler.Callback
                        public void onError(String str4, String str5, String str6) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "593497019")) {
                                iSurgeon2.surgeon$dispatch("593497019", new Object[]{this, str4, str5, str6});
                            } else if (isCurrent()) {
                                startupCallback.onError(str4, str5, str6);
                            } else {
                                SessionIdDiagnostics.skipped("startup_root_error", "STALE_CALLBACK", "IGNORE_CALLBACK");
                            }
                        }
                    });
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("startup_root_dispatch", e, true);
                return false;
            }
        }
        if (state == null) {
            str2 = "MISSING_PREPARATION";
        } else {
            str2 = state.initialized ? "ALREADY_INITIALIZED" : "MISSING_OWNER";
        }
        SessionIdDiagnostics.skipped("startup_root_dispatch", str2, "NO_ROOT_DISPATCH");
        return false;
    }

    public SessionIdStore.State prepareStartup(String str, SessionIdPolicy sessionIdPolicy, List<Code> list, Set<String> set, SessionIdMigrationTracker sessionIdMigrationTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66069384")) {
            return (SessionIdStore.State) iSurgeon.surgeon$dispatch("-66069384", new Object[]{this, str, sessionIdPolicy, list, set, sessionIdMigrationTracker});
        }
        SessionIdWriteAccess.beginReset();
        try {
            try {
                if (str != null) {
                    try {
                        if (str.length() != 0 && list != null && !list.isEmpty() && set != null && !set.isEmpty() && !set.contains(null) && !set.contains("")) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<Code> it = list.iterator();
                            while (it.hasNext()) {
                                String nodeId = NodeCodeConverter.getNodeId(it.next());
                                if (nodeId != null && nodeId.length() != 0) {
                                    arrayList.add(nodeId);
                                }
                                SessionIdStore.State stateFailedPreparation = failedPreparation("startup_prepare");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation;
                            }
                            if (!str.equals(ConfigManager.getInstance().getLoginAdapter().getIdentifier())) {
                                SessionIdStore.State stateFailedPreparation2 = failedPreparation("startup_account_mismatch");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation2;
                            }
                            int namespace = ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str);
                            int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
                            String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(str);
                            if (userId == null || userId.length() == 0) {
                                SessionIdStore.State stateFailedPreparation3 = failedPreparation("startup_prepare");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation3;
                            }
                            if (sessionIdPolicy == null || sessionIdPolicy.status != SessionIdPolicy.Status.AVAILABLE) {
                                SessionIdStore.State stateFailedPreparation4 = failedPreparation("startup_prepare");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation4;
                            }
                            SessionIdStore sessionIdStore = new SessionIdStore(str);
                            SessionIdStore.State stateInspect = sessionIdStore.inspect();
                            if (sessionIdPolicy.mode == SessionIdPolicy.Mode.PLAIN && stateInspect != null && stateInspect.initialized && "PLAIN".equals(stateInspect.mode) && "".equals(stateInspect.generation)) {
                                SessionIdSyncDataFilter.disable();
                                SessionIdDiagnostics.skipped("startup_local_prepare", "ORIGINAL_PLAIN_DATASET", "ORIGINAL_INIT");
                                SessionIdWriteAccess.endReset();
                                return stateInspect;
                            }
                            SessionIdSyncDataFilter.Scope scopeBegin = SessionIdSyncDataFilter.begin(str, namespace, accountType, userId, sessionIdPolicy.mode, set);
                            SessionIdStore.State statePrepare = sessionIdStore.prepare(sessionIdPolicy, arrayList);
                            if (statePrepare == null) {
                                SessionIdStore.State stateFailedPreparation5 = failedPreparation("startup_table_prepare");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation5;
                            }
                            if (!sessionIdPolicy.mode.name().equals(statePrepare.mode)) {
                                SessionIdStore.State stateFailedPreparation6 = failedPreparation("startup_table_mode_mismatch");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation6;
                            }
                            if (statePrepare.initialized) {
                                SessionIdSyncDataFilter.prepared(scopeBegin);
                                SessionIdDiagnostics.skipped("startup_local_prepare", "DATASET_ALREADY_INITIALIZED", "REUSE_DATASET");
                                SessionIdWriteAccess.endReset();
                                return statePrepare;
                            }
                            if (SyncDataSource.getInstance().resetForSessionIdSwitch(namespace, accountType, userId, set) && SyncSessionDataSource.getInstance().resetForSessionIdSwitch(namespace, accountType, userId)) {
                                if (!InitNodePageHelper.resetForSessionIdSwitch(str, list)) {
                                    SessionIdStore.State stateFailedPreparation7 = failedPreparation("pagination_reset");
                                    SessionIdWriteAccess.endReset();
                                    return stateFailedPreparation7;
                                }
                                if (MessageDataInit.resetForSessionIdSwitch(str) && FetchOfficialSessionsUtils.resetForSessionIdSwitch(str, namespace, String.valueOf(accountType))) {
                                    if (!DatabaseManager.getInstance(str).rebindAfterSessionIdSwitch()) {
                                        SessionIdStore.State stateFailedPreparation8 = failedPreparation("dao_rebind");
                                        SessionIdWriteAccess.endReset();
                                        return stateFailedPreparation8;
                                    }
                                    sessionIdStore.probeReads(statePrepare.generation);
                                    SessionIdSyncDataFilter.prepared(scopeBegin);
                                    SessionIdDiagnostics.record("startup_local_prepare", "SUCCESS");
                                    SessionIdWriteAccess.endReset();
                                    return statePrepare;
                                }
                                SessionIdStore.State stateFailedPreparation9 = failedPreparation("init_reset");
                                SessionIdWriteAccess.endReset();
                                return stateFailedPreparation9;
                            }
                            SessionIdStore.State stateFailedPreparation10 = failedPreparation("sync_reset");
                            SessionIdWriteAccess.endReset();
                            return stateFailedPreparation10;
                        }
                    } catch (Exception e) {
                        e = e;
                        SessionIdDiagnostics.exception("startup_prepare", e, true);
                        if (sessionIdMigrationTracker != null) {
                            sessionIdMigrationTracker.error("startup_prepare", "EXCEPTION", e);
                        }
                        SessionIdWriteAccess.endReset();
                        return null;
                    }
                }
                SessionIdStore.State stateFailedPreparation11 = failedPreparation("startup_prepare");
                SessionIdWriteAccess.endReset();
                return stateFailedPreparation11;
            } catch (Throwable th) {
                SessionIdWriteAccess.endReset();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
