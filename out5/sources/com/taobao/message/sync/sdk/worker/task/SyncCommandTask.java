package com.taobao.message.sync.sdk.worker.task;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.sync.ReInitHandler;
import com.taobao.message.sync.RebaseStatusHelper;
import com.taobao.message.sync.SyncSessionHandler;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.BizModel;
import com.taobao.message.sync.executor.TaskExecutorFacade;
import com.taobao.message.sync.network.syncdata.NetworkSyncDataModel;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.model.DataSyncModel;
import com.taobao.message.sync.sdk.pushandpullv2.AccsQueueHandler;
import com.taobao.message.sync.smartheart.GlobalSynStatusListener;
import com.taobao.message.sync.util.AccsFeatureUtils;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncLoadingUtil;
import com.taobao.message.sync.util.SyncReqScene;
import com.taobao.message.sync.util.SyncUtil;
import com.taobao.orange.OConstant;
import com.taobao.tao.powermsg.model.ReportInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncCommandTask extends BaseSyncTask<SyncCommandTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ORANGE_SYNC_INTERVAL_KEY = "key_sync_interval";
    private static final String TAG = "SyncCommandTask";

    @NonNull
    private CommandSyncModel commandSyncModel;
    private long curRequsetId;
    private AccsQueueHandler mAccsQueueHandler;
    private long mtopBeforeTime;
    private long preRequestId;
    private SyncContext syncContext;
    public boolean taskNeedBroadCast;

    public interface MtopFinishCallback {
        void onError();

        void onSuccess();
    }

    public static class RebaseCoreInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private long rebaseType;
        private long reqSyncId;
        private long respSyncId;
        private String triggerType;

        private RebaseCoreInfo() {
        }

        @NonNull
        public static RebaseCoreInfo buildFrom(@NonNull SyncCommandTask syncCommandTask, @NonNull Map<String, Long> map, long j, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "248943225")) {
                return (RebaseCoreInfo) iSurgeon.surgeon$dispatch("248943225", new Object[]{syncCommandTask, map, Long.valueOf(j), Integer.valueOf(i)});
            }
            long jLongValue = (map == null || !map.containsKey("im")) ? -1L : map.get("im").longValue();
            String typeStr = (syncCommandTask.syncContext == null || syncCommandTask.syncContext.triggerType == null) ? "unknownType" : syncCommandTask.syncContext.triggerType.getTypeStr();
            RebaseCoreInfo rebaseCoreInfo = new RebaseCoreInfo();
            rebaseCoreInfo.reqSyncId = jLongValue;
            rebaseCoreInfo.respSyncId = j;
            rebaseCoreInfo.triggerType = typeStr;
            rebaseCoreInfo.rebaseType = i;
            return rebaseCoreInfo;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "883984590")) {
                return (String) iSurgeon.surgeon$dispatch("883984590", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RebaseCoreInfo{reqSyncId=");
            sb.append(this.reqSyncId);
            sb.append(", respSyncId=");
            sb.append(this.respSyncId);
            sb.append(", triggerType='");
            sb.append(this.triggerType);
            sb.append("', rebaseType=");
            return a.b(sb, this.rebaseType, '}');
        }
    }

    public class TaskContextWrapper extends TaskContext {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        private AccsQueueHandler mAccsQueueHandler;

        @NonNull
        private TaskContext mOriginalTaskContext;

        public TaskContextWrapper(@NonNull TaskContext taskContext, AccsQueueHandler accsQueueHandler) {
            this.mOriginalTaskContext = taskContext;
            this.mAccsQueueHandler = accsQueueHandler;
        }

        @Override // com.taobao.message.sync.common.TaskContext
        public void onComplete() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1703029298")) {
                iSurgeon.surgeon$dispatch("-1703029298", new Object[]{this});
            } else {
                this.mOriginalTaskContext.onComplete();
                SyncCommandTask.this.handleAccsQueue();
            }
        }

        @Override // com.taobao.message.sync.common.TaskContext
        public void onError() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1093105797")) {
                iSurgeon.surgeon$dispatch("-1093105797", new Object[]{this});
            } else {
                this.mOriginalTaskContext.onError();
                SyncCommandTask.this.handleAccsQueue();
            }
        }
    }

    public SyncCommandTask(int i, int i2, String str, @NonNull CommandSyncModel commandSyncModel, @Nullable SyncContext syncContext, @NonNull AccsQueueHandler accsQueueHandler) {
        super(i, i2, str);
        this.taskNeedBroadCast = false;
        this.commandSyncModel = commandSyncModel;
        this.syncContext = syncContext;
        this.mAccsQueueHandler = accsQueueHandler;
    }

    private void commitFailUTMonitor(Map<String, List<DataSyncModel>> map, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959490228")) {
            iSurgeon.surgeon$dispatch("1959490228", new Object[]{this, map, str, str2, str3});
            return;
        }
        try {
            Iterator<Map.Entry<String, List<DataSyncModel>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                List<DataSyncModel> value = it.next().getValue();
                if (value != null && !value.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    String taskId = IMUTMonitorManager.getTaskId();
                    for (DataSyncModel dataSyncModel : value) {
                        if (dataSyncModel.getSyncBody() != null && !TextUtils.isEmpty(dataSyncModel.getBizData())) {
                            if (IMUTMonitorManager.isMonitorSession(dataSyncModel.getBizData())) {
                                IMUTMonitorManager.getInstance().parseMonitorFromBizData(taskId, dataSyncModel.getBizData(), "syncRequest");
                            } else {
                                String taskId2 = IMUTMonitorManager.getTaskId();
                                arrayList.add(taskId2);
                                IMUTMonitorManager.getInstance().parseMonitorFromBizData(taskId2, dataSyncModel.getBizData(), "syncRequest");
                            }
                        }
                    }
                    IMUTMonitorManager.getInstance().commitMonitorFail(taskId, str, str2, str3);
                    if (!arrayList.isEmpty()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            IMUTMonitorManager.getInstance().commitMonitorFail((String) arrayList.get(i), str, str2, str3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private boolean handleDataSyncModels(int i, int i2, String str, Map<String, List<DataSyncModel>> map, String str2, boolean z) {
        boolean z2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757633935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1757633935", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, map, str2, Boolean.valueOf(z)})).booleanValue();
        }
        if (map == null || map.isEmpty()) {
            MessageLog.e(SyncConstants.SYNC_TAG, "syncCommonTask handleDataSyncModels valueMap == null return");
            return false;
        }
        boolean z3 = true;
        for (Map.Entry<String, List<DataSyncModel>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<DataSyncModel> value = entry.getValue();
            if (value == null || value.isEmpty()) {
                z3 = false;
            } else {
                DataSyncModel dataSyncModel = (DataSyncModel) a.a(1, value);
                if (dataSyncModel.getSyncBody() != null) {
                    long syncId = dataSyncModel.getSyncBody().getSyncId();
                    MessageLog.e(SyncConstants.SYNC_TAG, "syncCommonTask handleDataSyncModels saveMemSyncId :" + Long.valueOf(syncId));
                    SyncDataSource.getInstance().saveMemSyncId(i, i2, str, key, syncId);
                    key = key;
                }
                ArrayList arrayList = new ArrayList();
                String taskId = IMUTMonitorManager.getTaskId();
                for (DataSyncModel dataSyncModel2 : value) {
                    if (dataSyncModel2.getSyncBody() == null || TextUtils.isEmpty(dataSyncModel2.getBizData())) {
                        if (Env.isDebug()) {
                            throw new RuntimeException("syncModel.body or syncModel.data is null");
                        }
                    } else {
                        BizModel bizModel = new BizModel(dataSyncModel2.getSyncBody().getSyncId(), dataSyncModel2.getSyncBody().getDataSerializeType(), dataSyncModel2.getBizData());
                        bizModel.setFirstSync(this.isFirstSync);
                        bizModel.setHasMore(z);
                        if (IMUTMonitorManager.isMonitorSession(dataSyncModel2.getBizData())) {
                            IMUTMonitorManager.getInstance().parseMonitorFromBizData(taskId, dataSyncModel2.getBizData(), "syncRequest");
                            bizModel.setFromTaskId(taskId);
                        } else {
                            String taskId2 = IMUTMonitorManager.getTaskId();
                            bizModel.setFromTaskId(taskId2);
                            IMUTMonitorManager.getInstance().parseMonitorFromBizData(taskId2, dataSyncModel2.getBizData(), "syncRequest");
                        }
                        arrayList.add(bizModel);
                    }
                }
                CommandSyncModel commandSyncModel = this.commandSyncModel;
                boolean z4 = commandSyncModel != null ? commandSyncModel.getFromType() == 1 : false;
                if (arrayList.isEmpty()) {
                    MessageLog.i(SyncConstants.SYNC_TAG, "syncCommonTask bizModels is null");
                    z2 = false;
                } else {
                    MessageLog.i(SyncConstants.SYNC_TAG, "syncCommonTask bizModels size is " + arrayList.size() + " ,add to localDB");
                    z2 = z3;
                }
                TaskExecutorFacade.getInstance().execute(i, i2, str, key, arrayList, z4, str2, SyncReqScene.parseFromSource(this.commandSyncModel.getSource().intValue()), this.syncContext);
                z3 = z2;
            }
        }
        MessageLog.i(SyncConstants.SYNC_TAG, "syncCommonTask dataSyncModel has data  = " + z3);
        if (!z3) {
            MsgKitMonitor.putMonitorMtopTime(str2, this.mtopBeforeTime);
            ImMonitorTrackUtil.trackChainCostTime("constant_sync2DB", str2);
        }
        return z3;
    }

    private void mergeSyncIds(Map<String, Long> map, Map<String, Long> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273111792")) {
            iSurgeon.surgeon$dispatch("273111792", new Object[]{this, map, map2});
            return;
        }
        for (Map.Entry<String, Long> entry : map2.entrySet()) {
            Long l = map.get(entry.getKey());
            if (l == null) {
                map.put(entry.getKey(), entry.getValue());
            } else if (entry.getValue().longValue() > l.longValue()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    private void mtop(Set<String> set, MtopFinishCallback mtopFinishCallback, String str, TaskContext taskContext) {
        char c;
        char c2;
        char c3;
        char c4;
        String str2;
        Map<String, List<DataSyncModel>> map;
        Iterator<Map.Entry<String, List<DataSyncModel>>> it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571080603")) {
            iSurgeon.surgeon$dispatch("-1571080603", new Object[]{this, set, mtopFinishCallback, str, taskContext});
            return;
        }
        if (!ConfigManager.getInstance().getLoginAdapter().isLogin(this.accountId)) {
            MessageLog.e(SyncConstants.SYNC_TAG, "mtop request return because is unlogin");
            return;
        }
        HashMap map2 = new HashMap();
        for (String str3 : set) {
            Long lRequestSyncId = requestSyncId(str3);
            if (lRequestSyncId != null && lRequestSyncId.longValue() != -1) {
                map2.put(str3, lRequestSyncId);
            }
        }
        NetworkSyncData networkSyncData = new NetworkSyncData();
        if (this.commandSyncModel != null) {
            GlobalSynStatusListener.getInstance().onStart(this.commandSyncModel.getFromType());
        }
        onNetworkRequest();
        SessionIdDiagnostics.detail("sync_network", "START", "按当前同步位点拉取数据", new Object[]{ReportInfo.COL_TASK, str, "requestSyncIds", map2, "source", this.commandSyncModel.getSource()});
        NetworkSyncDataModel networkSyncDataModelSyncData = networkSyncData.syncData(this.namespace, this.accountType, this.accountId, map2, this.commandSyncModel.getSource());
        if (networkSyncDataModelSyncData == null) {
            SessionIdDiagnostics.detail("sync_network", "ERROR", "同步响应为空，进入原失败处理", new Object[]{ReportInfo.COL_TASK, str});
            MessageLog.e(SyncConstants.SYNC_TAG, "sync data mtop return null");
            MsgKitMonitor.putMonitorMtopTime(str, this.mtopBeforeTime);
            ImMonitorTrackUtil.trackChainCostTime("constant_sync2DB", str);
            mtopFinishCallback.onError();
            return;
        }
        if (SessionIdSwitch.isEnabled()) {
            c = 0;
            c2 = 2;
            if (!SessionIdSyncDataFilter.accept(this.namespace, this.accountType, this.accountId, null)) {
                if (SessionIdSyncDataFilter.isManaged(this.namespace, this.accountType, this.accountId)) {
                    SessionIdSyncDataFilter.requestCatchupAfterDiscard();
                }
                mtopFinishCallback.onError();
                return;
            }
        } else {
            c = 0;
            c2 = 2;
        }
        long lastSyncId = networkSyncDataModelSyncData.getLastSyncId();
        if (lastSyncId <= 0) {
            c3 = 4;
            c4 = 5;
            MsgMonitor.commitCount("im", "sync_idzero", "accountId： " + this.accountId, 1.0d);
        } else {
            c3 = 4;
            c4 = 5;
        }
        int syncRebaseStatus = SyncUtil.getSyncRebaseStatus(networkSyncDataModelSyncData);
        Long lValueOf = Long.valueOf(lastSyncId);
        Integer numValueOf = Integer.valueOf(syncRebaseStatus);
        Map<String, Long> syncDataStatusMap = networkSyncDataModelSyncData.getSyncDataStatusMap();
        Object[] objArr = new Object[8];
        objArr[c] = ReportInfo.COL_TASK;
        objArr[1] = str;
        objArr[c2] = "lastSyncId";
        objArr[3] = lValueOf;
        objArr[c3] = "fetchType";
        objArr[c4] = numValueOf;
        objArr[6] = "statusMap";
        objArr[7] = syncDataStatusMap;
        SessionIdDiagnostics.detail("sync_network", "SUCCESS", "同步响应已解析，按服务端指令决定普通消费、列表补拉或 rebase", objArr);
        RebaseCoreInfo rebaseCoreInfoBuildFrom = RebaseCoreInfo.buildFrom(this, map2, lastSyncId, syncRebaseStatus);
        MessageLog.e(TAG, "after mtop resp:" + rebaseCoreInfoBuildFrom.toString());
        if (syncRebaseStatus == 11) {
            trackRebase(rebaseCoreInfoBuildFrom);
            SyncSessionHandler syncSessionHandler = MessageSyncFacade.getInstance().getSyncSessionHandler();
            if (syncSessionHandler != null) {
                MessageLog.e(TAG, "syncBySession start:" + rebaseCoreInfoBuildFrom.toString());
                if (syncSessionHandler.syncSession(this.namespace, this.accountType, this.accountId, taskContext, SyncReqScene.parseFromSource(this.commandSyncModel.getSource().intValue()))) {
                    MessageLog.e(TAG, "syncBySession suc:" + rebaseCoreInfoBuildFrom.toString());
                    mtopFinishCallback.onSuccess();
                    commitFailUTMonitor(networkSyncDataModelSyncData.getSyncDataValuesMap(), OConstant.CODE_POINT_EXP_BIND_SERVICE, "不可以执行入库，执行sessionlist", OConstant.CODE_POINT_EXP_BIND_SERVICE);
                    return;
                }
                MessageLog.e(TAG, "syncBySession failed:" + rebaseCoreInfoBuildFrom.toString());
            }
        } else if (syncRebaseStatus == 12) {
            trackRebase(rebaseCoreInfoBuildFrom);
            reinit("im", rebaseCoreInfoBuildFrom);
            mtopFinishCallback.onSuccess();
            commitFailUTMonitor(networkSyncDataModelSyncData.getSyncDataValuesMap(), OConstant.CODE_POINT_EXP_LOAD_CACHE, "不可以执行入库，执行sessionlist", OConstant.CODE_POINT_EXP_LOAD_CACHE);
            return;
        }
        if (SessionIdSwitch.isEnabled() && !SessionIdSyncDataFilter.accept(this.namespace, this.accountType, this.accountId, networkSyncDataModelSyncData.getSyncDataValuesMap())) {
            if (SessionIdSyncDataFilter.isManaged(this.namespace, this.accountType, this.accountId)) {
                SessionIdSyncDataFilter.requestCatchupAfterDiscard();
            }
            mtopFinishCallback.onError();
            return;
        }
        Map<String, Long> syncDataStatusMap2 = networkSyncDataModelSyncData.getSyncDataStatusMap();
        if (syncDataStatusMap2 == null || syncDataStatusMap2.isEmpty()) {
            MessageLog.e((String) r3, "statusMap is null");
            MsgKitMonitor.putMonitorMtopTime(str, this.mtopBeforeTime);
            ImMonitorTrackUtil.trackChainCostTime("constant_sync2DB", str);
            mtopFinishCallback.onError();
            return;
        }
        HashSet hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        for (Map.Entry<String, Long> entry : syncDataStatusMap2.entrySet()) {
            if (entry.getValue().longValue() == 1) {
                hashSet.add(entry.getKey());
            } else if (entry.getValue().longValue() == 2) {
                hashSet2.add(entry.getKey());
            }
        }
        if (Env.isSeller() && networkSyncDataModelSyncData.getSyncDataValuesMap() != null && !networkSyncDataModelSyncData.getSyncDataValuesMap().isEmpty()) {
            Iterator<Map.Entry<String, List<DataSyncModel>>> it2 = networkSyncDataModelSyncData.getSyncDataValuesMap().entrySet().iterator();
            while (it2.hasNext()) {
                List<DataSyncModel> value = it2.next().getValue();
                if (value != null) {
                    if (!value.isEmpty()) {
                        DataSyncModel dataSyncModel = (DataSyncModel) a.a(1, value);
                        if (dataSyncModel.getSyncBody() == null || !"im".equalsIgnoreCase(dataSyncModel.getSyncBody().getSyncDataType())) {
                            it = it2;
                        } else {
                            long syncId = dataSyncModel.getSyncBody().getSyncId();
                            Long lValueOf2 = Long.valueOf(syncId);
                            String config = ConfigManager.getInstance().getConfigurableInfoProvider().getConfig(ORANGE_SYNC_INTERVAL_KEY, "2000");
                            int toInt = SyncLoadingUtil.parseToInt(config);
                            Long lValueOf3 = Long.valueOf(networkSyncDataModelSyncData.getLastSyncId());
                            it = it2;
                            Object[] objArr2 = new Object[5];
                            objArr2[c] = "lastSyncId：";
                            objArr2[1] = lValueOf3;
                            objArr2[c2] = " syncId：" + lValueOf2;
                            objArr2[3] = "orangeId:";
                            objArr2[c3] = config;
                            MessageLog.v(SyncConstants.SYNC_TAG, objArr2);
                            if (toInt > 0 && networkSyncDataModelSyncData.getLastSyncId() - syncId >= toInt) {
                                hashSet2.add("im");
                                hashSet.remove("im");
                            }
                        }
                        it2 = it;
                    }
                }
            }
        }
        boolean zIsEmpty = hashSet.isEmpty();
        boolean z = !zIsEmpty;
        if (hashSet2.isEmpty()) {
            int namespace = networkSyncDataModelSyncData.getNamespace();
            int accountType = networkSyncDataModelSyncData.getAccountType();
            String accountId = networkSyncDataModelSyncData.getAccountId();
            Map<String, List<DataSyncModel>> syncDataValuesMap = networkSyncDataModelSyncData.getSyncDataValuesMap();
            if (hashSet2.isEmpty()) {
                map = syncDataValuesMap;
                str2 = str;
            } else {
                str2 = "";
                map = syncDataValuesMap;
            }
            boolean zHandleDataSyncModels = handleDataSyncModels(namespace, accountType, accountId, map, str2, z);
            this.taskNeedBroadCast = !zHandleDataSyncModels;
            String str4 = zHandleDataSyncModels ? "SUBMITTED" : "NOT_SUBMITTED";
            Boolean boolValueOf = Boolean.valueOf(z);
            Object[] objArr3 = new Object[4];
            objArr3[c] = r9;
            objArr3[1] = str;
            objArr3[c2] = "hasMorePage";
            objArr3[3] = boolValueOf;
            SessionIdDiagnostics.detail("sync_consume", str4, "同步数据消费任务提交结果，不是逐条落库确认", objArr3);
        } else {
            for (String str5 : hashSet2) {
                if (SyncDataSource.getInstance().isInitSuccess(this.namespace, this.accountType, this.accountId, str5)) {
                    reinit(str5, rebaseCoreInfoBuildFrom);
                }
            }
            this.taskNeedBroadCast = true;
        }
        if (!zIsEmpty) {
            Object[] objArr4 = new Object[2];
            objArr4[c] = ReportInfo.COL_TASK;
            objArr4[1] = str;
            SessionIdDiagnostics.detail("sync_page", "NEXT_PAGE", "服务端仍有后续数据，继续原分页同步", objArr4);
            mtop(hashSet, mtopFinishCallback, str, taskContext);
            return;
        }
        MsgKitMonitor.putMonitorMtopTime(str, this.mtopBeforeTime);
        Object[] objArr5 = new Object[2];
        objArr5[c] = r9;
        objArr5[1] = str;
        SessionIdDiagnostics.detail("sync_page", "FINISHED", "本轮网络分页完成，消费落库需查看 db_write_result", objArr5);
        mtopFinishCallback.onSuccess();
    }

    private void reinit(String str, final RebaseCoreInfo rebaseCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318925668")) {
            iSurgeon.surgeon$dispatch("318925668", new Object[]{this, str, rebaseCoreInfo});
            return;
        }
        onRebaseSkipped();
        MessageLog.e(TAG, "syncByRebase start: " + rebaseCoreInfo.toString());
        RebaseStatusHelper.setRebasing(true);
        ReInitHandler reInitHandler = MessageSyncFacade.getInstance().getReInitHandler();
        if (reInitHandler != null) {
            MessageLog.e(TAG, "syncByRebase execute: " + rebaseCoreInfo.toString());
            reInitHandler.reInit(this.namespace, this.accountType, this.accountId, str, new ReInitHandler.Callback() { // from class: com.taobao.message.sync.sdk.worker.task.SyncCommandTask.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.sync.ReInitHandler.Callback
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-771874153")) {
                        iSurgeon2.surgeon$dispatch("-771874153", new Object[]{this});
                        return;
                    }
                    MessageLog.e(SyncCommandTask.TAG, "syncByRebase suc: " + rebaseCoreInfo.toString());
                    RebaseStatusHelper.setRebasing(false);
                    SyncCommandTask.this.handleAccsQueue();
                    MessageLog.i(SyncConstants.SYNC_TAG, "syncCommonTask reinit onCompleted");
                    ImMonitorTrackUtil.commitMonitorSuccess("sync_rebase_success_rate");
                }

                @Override // com.taobao.message.sync.ReInitHandler.Callback
                public void onError(String str2, String str3, String str4) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "180818584")) {
                        iSurgeon2.surgeon$dispatch("180818584", new Object[]{this, str2, str3, str4});
                        return;
                    }
                    MessageLog.e(SyncCommandTask.TAG, "syncByRebase onError: " + rebaseCoreInfo.toString());
                    RebaseStatusHelper.setRebasing(false);
                    SyncCommandTask.this.handleAccsQueue();
                    ImMonitorTrackUtil.commitMonitorFailWithArg("sync_rebase_success_rate", str4, str2, str3);
                }
            });
        }
    }

    private void trackRebase(RebaseCoreInfo rebaseCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133682258")) {
            iSurgeon.surgeon$dispatch("-2133682258", new Object[]{this, rebaseCoreInfo});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider == null) {
            return;
        }
        HashMap map = new HashMap(4);
        map.put("req_sync_id", String.valueOf(rebaseCoreInfo.reqSyncId));
        map.put("resp_sync_id", String.valueOf(rebaseCoreInfo.respSyncId));
        map.put("trigger_type", rebaseCoreInfo.triggerType);
        map.put("rebase_type", String.valueOf(rebaseCoreInfo.rebaseType));
        utTrackProvider.commitCustomEvent("im_client_sync_rebase_start", map);
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask
    public void execute(final TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780575952")) {
            iSurgeon.surgeon$dispatch("-1780575952", new Object[]{this, taskContext});
            return;
        }
        MessageLog.i(SyncConstants.SYNC_TAG, "SyncCommandTask  execute start...");
        if (AccsFeatureUtils.isOpenAccsOnDataTask()) {
            this.mAccsQueueHandler.close();
            taskContext = new TaskContextWrapper(taskContext, this.mAccsQueueHandler);
        }
        Map<String, Long> typeAndIdMap = this.commandSyncModel.getSyncBody().getTypeAndIdMap();
        if (typeAndIdMap == null || typeAndIdMap.isEmpty()) {
            MessageLog.e(SyncConstants.SYNC_TAG, "modelSyncIds = null");
            if (Env.isDebug()) {
                throw new RuntimeException("model syncIds is empty");
            }
            taskContext.onComplete();
            return;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, Long> entry : typeAndIdMap.entrySet()) {
            Long memSyncId = SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, entry.getKey());
            MessageLog.i(SyncConstants.SYNC_TAG, "namespace " + this.namespace + ", accountType " + this.accountType + ", accountId " + this.accountId + ", memSyncId = " + memSyncId + "; needSyncId = " + entry.getValue());
            if (memSyncId == null || memSyncId.longValue() < entry.getValue().longValue()) {
                map.put(entry.getKey(), entry.getValue());
            } else {
                MessageLog.e(SyncConstants.SYNC_TAG, "memSyncId >= needSyncId, return");
            }
        }
        if (map.isEmpty()) {
            MessageLog.e(SyncConstants.SYNC_TAG, "mtop sync ids is null, will not request mtopAPI,so return");
            taskContext.onComplete();
        } else if (RebaseStatusHelper.isRebasing()) {
            onRebaseSkipped();
            MessageLog.e(SyncConstants.SYNC_TAG, "execute rebase, return");
            taskContext.onComplete();
        } else {
            this.curRequsetId = System.currentTimeMillis();
            this.mtopBeforeTime = MsgKitTimeUtil.getCurrentTimeStamp();
            String chainId = MsgKitMonitor.getChainId();
            MsgKitMonitor.putMonitorInCache(chainId);
            mtop(map.keySet(), new MtopFinishCallback() { // from class: com.taobao.message.sync.sdk.worker.task.SyncCommandTask.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask.MtopFinishCallback
                public void onError() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2039219783")) {
                        iSurgeon2.surgeon$dispatch("-2039219783", new Object[]{this});
                        return;
                    }
                    taskContext.onError();
                    if (SyncCommandTask.this.preRequestId != SyncCommandTask.this.curRequsetId) {
                        SyncCommandTask syncCommandTask = SyncCommandTask.this;
                        syncCommandTask.preRequestId = syncCommandTask.curRequsetId;
                        if (SyncCommandTask.this.commandSyncModel != null) {
                            GlobalSynStatusListener.getInstance().onError(SyncCommandTask.this.commandSyncModel.getFromType());
                        } else {
                            GlobalSynStatusListener.getInstance().onError(0);
                        }
                    }
                }

                @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask.MtopFinishCallback
                public void onSuccess() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "793010910")) {
                        iSurgeon2.surgeon$dispatch("793010910", new Object[]{this});
                        return;
                    }
                    taskContext.onComplete();
                    SyncCommandTask syncCommandTask = SyncCommandTask.this;
                    syncCommandTask.preRequestId = syncCommandTask.curRequsetId;
                    if (SyncCommandTask.this.commandSyncModel != null) {
                        GlobalSynStatusListener.getInstance().onSuccess(SyncCommandTask.this.commandSyncModel.getFromType());
                    } else {
                        GlobalSynStatusListener.getInstance().onSuccess(0);
                    }
                }
            }, chainId, taskContext);
        }
    }

    public void handleAccsQueue() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1552734658")) {
            iSurgeon.surgeon$dispatch("-1552734658", new Object[]{this});
            return;
        }
        this.mAccsQueueHandler.open();
        SyncSdkFacade.getInstance().sync(this.namespace, this.accountType, this.accountId, 7, false);
        SyncSdkFacade.getInstance().resumeSessionIdCatchup(this.namespace, this.accountType, this.accountId);
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask, com.taobao.message.sync.sdk.worker.task.IMergeTaskV2
    public boolean isTaskSupportMerge() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026156129")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1026156129", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onNetworkRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059390411")) {
            iSurgeon.surgeon$dispatch("-2059390411", new Object[]{this});
        }
    }

    public void onRebaseSkipped() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947692056")) {
            iSurgeon.surgeon$dispatch("-947692056", new Object[]{this});
        }
    }

    public Long requestSyncId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1073196485") ? (Long) iSurgeon.surgeon$dispatch("-1073196485", new Object[]{this, str}) : SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, str);
    }

    @Override // com.taobao.message.sync.sdk.worker.task.IMergeTask
    public void mergeTask(SyncCommandTask syncCommandTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766119557")) {
            iSurgeon.surgeon$dispatch("-766119557", new Object[]{this, syncCommandTask});
            return;
        }
        CommandSyncModel commandSyncModel = syncCommandTask.commandSyncModel;
        if (commandSyncModel != null) {
            Map<String, Long> typeAndIdMap = this.commandSyncModel.getSyncBody().getTypeAndIdMap();
            Map<String, Long> typeAndIdMap2 = commandSyncModel.getSyncBody().getTypeAndIdMap();
            if (typeAndIdMap == null || typeAndIdMap2 == null) {
                return;
            }
            mergeSyncIds(typeAndIdMap, typeAndIdMap2);
        }
    }
}
