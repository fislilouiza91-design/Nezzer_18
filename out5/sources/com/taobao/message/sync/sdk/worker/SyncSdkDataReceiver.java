package com.taobao.message.sync.sdk.worker;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.sync.ReInitHandler;
import com.taobao.message.sync.RebaseStatusHelper;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.network.syncdata.SyncDataRequest;
import com.taobao.message.sync.sdk.model.BaseSyncModel;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.model.SyncModelConverter;
import com.taobao.message.sync.sdk.model.body.BaseSyncMsgBody;
import com.taobao.message.sync.sdk.model.body.CommandSyncMsgBody;
import com.taobao.message.sync.statis.ReachClientUtils;
import com.taobao.message.sync.statis.pojo.ReachClientEvent;
import com.taobao.message.sync.statis.pojo.ReachClientItem;
import com.taobao.message.sync.util.AccsFeatureUtils;
import com.taobao.message.sync.util.KeyGenerator;
import com.taobao.message.sync.util.SyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncSdkDataReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "IM_SyncSdkDataReceiver";
    private List<DataReceiverFilter> dataReceiverFilters;
    private long previousSyncTimestamp = 0;
    private final Map<String, SessionIdCatchup> sessionIdCatchups = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dispatchSessionIdCatchup(int i, int i2, String str, SessionIdCatchup.Completion completion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697137621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1697137621", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, completion})).booleanValue();
        }
        try {
            if (!ConfigManager.getInstance().getConfigurableInfoProvider().isDowngrade() && !RebaseStatusHelper.isRebasing()) {
                String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
                if (Login.isLogin(identifier) && i == ConfigManager.getInstance().getEnvParamsProvider().getNamespace(identifier) && i2 == ConfigManager.getInstance().getLoginAdapter().getAccountType(identifier) && str.equals(ConfigManager.getInstance().getLoginAdapter().getUserId(identifier))) {
                    Set<String> initSuccessSyncDataTypes = SyncDataSource.getInstance().getInitSuccessSyncDataTypes(i, i2, str);
                    if (initSuccessSyncDataTypes.isEmpty()) {
                        return false;
                    }
                    CommandSyncMsgBody commandSyncMsgBody = new CommandSyncMsgBody();
                    HashMap map = new HashMap();
                    Iterator<String> it = initSuccessSyncDataTypes.iterator();
                    while (it.hasNext()) {
                        map.put(it.next(), Long.MAX_VALUE);
                    }
                    commandSyncMsgBody.setTypeAndIdMap(map);
                    CommandSyncModel commandSyncModel = new CommandSyncModel(1, 1, 1, commandSyncMsgBody, SyncDataRequest.SOURCE_VALUE_ACTIVE, 8);
                    SyncContext syncContext = new SyncContext();
                    syncContext.dataFrom = ReachClientEvent.DataFrom.MTOP;
                    syncContext.triggerType = ReachClientEvent.TriggerType.CLIENT_SYNC_PULL;
                    return SyncWorkerFactory.getSyncWorker(i, i2, str).addSessionIdCatchup(commandSyncModel, syncContext, completion);
                }
            }
            return false;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("catchup_admission", e, false);
            return false;
        }
    }

    private BaseSyncModel filter(BaseSyncModel baseSyncModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229713129")) {
            return (BaseSyncModel) iSurgeon.surgeon$dispatch("1229713129", new Object[]{this, baseSyncModel});
        }
        List<DataReceiverFilter> list = this.dataReceiverFilters;
        if (list == null || list.isEmpty()) {
            return baseSyncModel;
        }
        Iterator<DataReceiverFilter> it = this.dataReceiverFilters.iterator();
        while (it.hasNext()) {
            baseSyncModel = it.next().filter(baseSyncModel);
            if (baseSyncModel == null) {
                MessageLog.e(TAG, "filter ：syncModel == null");
                return null;
            }
        }
        return baseSyncModel;
    }

    private void reInitSync(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494420005")) {
            iSurgeon.surgeon$dispatch("-494420005", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        Set<String> invalidSyncId = SyncDataSource.getInstance().getInvalidSyncId(i, i2, str);
        if (invalidSyncId == null || invalidSyncId.isEmpty()) {
            return;
        }
        MessageLog.e(TAG, "reInitSync ：syncDataTypes = " + invalidSyncId.toString());
        ReInitHandler reInitHandler = MessageSyncFacade.getInstance().getReInitHandler();
        if (reInitHandler != null) {
            reInitHandler.reInit(i, i2, str, null, null);
        }
    }

    public void addDataReceiverFilter(DataReceiverFilter dataReceiverFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824045116")) {
            iSurgeon.surgeon$dispatch("-1824045116", new Object[]{this, dataReceiverFilter});
        } else {
            if (dataReceiverFilter == null) {
                return;
            }
            if (this.dataReceiverFilters == null) {
                this.dataReceiverFilters = new ArrayList();
            }
            this.dataReceiverFilters.add(dataReceiverFilter);
        }
    }

    public void closeSessionIdCatchup(int i, int i2, String str) {
        SessionIdCatchup sessionIdCatchupRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721524616")) {
            iSurgeon.surgeon$dispatch("721524616", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        synchronized (this.sessionIdCatchups) {
            sessionIdCatchupRemove = this.sessionIdCatchups.remove(KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str));
        }
        if (sessionIdCatchupRemove != null) {
            sessionIdCatchupRemove.close();
        }
    }

    public void receive(String str, @Nullable SyncContext syncContext) {
        SyncContext syncContext2 = syncContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58728209")) {
            iSurgeon.surgeon$dispatch("58728209", new Object[]{this, str, syncContext2});
            return;
        }
        SessionIdDiagnostics.detail("push_receive", "START", "收到真实 ACCS 下行，开始原协议解析", new Object[]{"payloadLength", Integer.valueOf(str == null ? 0 : str.length())});
        CommandSyncModel commandSyncModel = (CommandSyncModel) SyncModelConverter.convert(str, CommandSyncModel.class);
        if (commandSyncModel == null || commandSyncModel.getSyncBody() == null) {
            SessionIdDiagnostics.detail("push_parse", "ERROR", "ACCS 解析为空或缺少同步体，本次不提交任务", new Object[0]);
            MessageLog.e("SyncSdkDataReceiver, syncModel is null || syncModel.getSyncBody is null", new Object[0]);
            return;
        }
        if (syncContext2 == null || !ReachClientUtils.enableCollect()) {
            syncContext2 = null;
        } else {
            ReachClientEvent.Builder builderPhaseType = new ReachClientEvent.Builder().accsTraceId(syncContext2.accsTraceId).accsDataId(syncContext2.dataId).handleTime(String.valueOf(TimeStamp.getCurrentTimeStamp())).triggerType(ReachClientEvent.TriggerType.SERVER_SYNC_PUSH).phaseType(ReachClientEvent.PhaseType.SYNC_CMD_RECEIVE);
            CommandSyncMsgBody syncBody = commandSyncModel.getSyncBody();
            if (TextUtils.isEmpty(syncBody.getMessageId())) {
                builderPhaseType.addItem(new ReachClientItem(ReachClientUtils.buildSessionUniqueId(syncBody.getSessionId(), syncBody.getServerTime()), "session"));
            } else {
                builderPhaseType.addItem(new ReachClientItem(syncBody.getMessageId(), ReachClientUtils.KEY_TYPE_MSG));
            }
            if (TextUtils.isEmpty(commandSyncModel.getBizDataV2())) {
                builderPhaseType.dataFrom(ReachClientEvent.DataFrom.MTOP);
            } else if (AccsFeatureUtils.isOpenAccsOnDataTask()) {
                builderPhaseType.dataFrom(ReachClientEvent.DataFrom.ACCS);
            } else {
                builderPhaseType.dataFrom(ReachClientEvent.DataFrom.ACCS_DIRECT_CLOSE);
            }
            ReachClientUtils.onReachClient(builderPhaseType.build());
        }
        if (syncContext2 != null) {
            if (TextUtils.isEmpty(commandSyncModel.getBizDataV2())) {
                syncContext2.dataFrom = ReachClientEvent.DataFrom.MTOP;
            } else if (AccsFeatureUtils.isOpenAccsOnDataTask()) {
                syncContext2.dataFrom = ReachClientEvent.DataFrom.ACCS;
            } else {
                syncContext2.dataFrom = ReachClientEvent.DataFrom.ACCS_DIRECT_CLOSE;
            }
        }
        if (ConfigManager.getInstance().getMessageUTTrackProvider() != null) {
            CommandSyncMsgBody syncBody2 = commandSyncModel.getSyncBody();
            MessageLog.i(TAG, "msgBody:" + syncBody2);
            if (!TextUtils.isEmpty(syncBody2.getMessageId())) {
                ConfigManager.getInstance().getMessageUTTrackProvider().onMessageAccsReceive(syncBody2.getMessageId(), String.valueOf(syncBody2.getSendTime()), syncBody2.getDirection(), syncBody2.getBuyerUserId(), syncBody2.getSellerId(), syncBody2.getAccountId());
            }
        }
        commandSyncModel.setSource(SyncDataRequest.SOURCE_VALUE_PASSIVE);
        try {
            SessionIdDiagnostics.detail("push_parse", "SUCCESS", "ACCS 解析完成；含业务载荷与仅同步提示分别由原链路处理", new Object[]{"hasBizData", Boolean.valueOf(!TextUtils.isEmpty(commandSyncModel.getBizDataV2()))});
        } catch (Throwable unused) {
        }
        if (SessionIdSwitch.isEnabled()) {
            CommandSyncMsgBody syncBody3 = commandSyncModel.getSyncBody();
            SessionIdCatchup sessionIdCatchup = this.sessionIdCatchups.get(KeyGenerator.generate(Integer.valueOf(syncBody3.getNamespace()), Integer.valueOf(syncBody3.getAccountType()), syncBody3.getAccountId()));
            if (sessionIdCatchup != null) {
                sessionIdCatchup.onSyncHint();
            }
        }
        BaseSyncModel baseSyncModelFilter = filter(commandSyncModel);
        if (baseSyncModelFilter == null) {
            SessionIdDiagnostics.detail("push_filter", "DISCARDED", "原 ACCS 过滤器拒绝该通知，本次不入同步队列", new Object[0]);
            MessageLog.e("SyncSdkDataReceiver, syncModel is null || syncModel.getSyncBody is null", new Object[0]);
            return;
        }
        BaseSyncMsgBody syncBody4 = baseSyncModelFilter.getSyncBody();
        MessageLog.i(TAG, "filterSyncModel:" + baseSyncModelFilter);
        SyncWorkerFactory.getSyncWorker(syncBody4.getNamespace(), syncBody4.getAccountType(), syncBody4.getAccountId()).addTask(baseSyncModelFilter, syncContext2, false);
        SessionIdDiagnostics.detail("push_dispatch", "SUBMITTED", "已调用原同步任务入口，不表示消费或落库完成", new Object[0]);
    }

    public void requestSessionIdCatchup(final int i, final int i2, final String str) {
        SessionIdCatchup sessionIdCatchup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249322095")) {
            iSurgeon.surgeon$dispatch("-249322095", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        String strGenerate = KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str);
        synchronized (this.sessionIdCatchups) {
            try {
                sessionIdCatchup = this.sessionIdCatchups.get(strGenerate);
                if (sessionIdCatchup == null) {
                    sessionIdCatchup = new SessionIdCatchup(new SessionIdCatchup.Dispatcher() { // from class: com.taobao.message.sync.sdk.worker.SyncSdkDataReceiver.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.sync.sdk.worker.SessionIdCatchup.Dispatcher
                        public boolean dispatch(SessionIdCatchup.Completion completion) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon2, "2078571715") ? ((Boolean) iSurgeon2.surgeon$dispatch("2078571715", new Object[]{this, completion})).booleanValue() : SyncSdkDataReceiver.this.dispatchSessionIdCatchup(i, i2, str, completion);
                        }
                    });
                    this.sessionIdCatchups.put(strGenerate, sessionIdCatchup);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sessionIdCatchup.request();
    }

    public void resumeSessionIdCatchup(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359163353")) {
            iSurgeon.surgeon$dispatch("-1359163353", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        SessionIdCatchup sessionIdCatchup = this.sessionIdCatchups.get(KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str));
        if (sessionIdCatchup != null) {
            sessionIdCatchup.tryDispatch();
        }
    }

    public void receive(int i, int i2, String str, int i3, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43753779")) {
            iSurgeon.surgeon$dispatch("43753779", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, Integer.valueOf(i3), Boolean.valueOf(z)});
            return;
        }
        SessionIdDiagnostics.detail("sync_trigger", "START", "收到主动同步触发，先检查初始化与节流条件", new Object[]{"fromType", Integer.valueOf(i3), "forcePull", Boolean.valueOf(z)});
        if (SessionIdSwitch.isEnabled() && i3 != 7) {
            resumeSessionIdCatchup(i, i2, str);
        }
        Set<String> initSuccessSyncDataTypes = SyncDataSource.getInstance().getInitSuccessSyncDataTypes(i, i2, str);
        if (initSuccessSyncDataTypes.isEmpty()) {
            SessionIdDiagnostics.detail("sync_trigger", "SKIPPED", "没有已初始化的同步类型，本次不发请求", new Object[0]);
            MessageLog.e("SyncSdkDataReceiver, syncDataTypes isEmpty：", new Object[0]);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.previousSyncTimestamp <= 1000 && i3 != 1) {
            SessionIdDiagnostics.detail("sync_trigger", "SKIPPED", "命中原一秒同步节流，本次不重复请求", new Object[0]);
            MessageLog.e("SyncSdkDataReceiver, two sync request is less than 1 second should return ", new Object[0]);
            return;
        }
        this.previousSyncTimestamp = jElapsedRealtime;
        CommandSyncMsgBody commandSyncMsgBody = new CommandSyncMsgBody();
        CommandSyncModel commandSyncModel = new CommandSyncModel(1, 1, 1, commandSyncMsgBody, SyncDataRequest.SOURCE_VALUE_ACTIVE, i3);
        HashMap map = new HashMap();
        Iterator<String> it = initSuccessSyncDataTypes.iterator();
        while (it.hasNext()) {
            map.put(it.next(), Long.MAX_VALUE);
        }
        commandSyncMsgBody.setTypeAndIdMap(map);
        SyncWorker syncWorker = SyncWorkerFactory.getSyncWorker(i, i2, str);
        MessageLog.i("SyncSdkDataReceiver, syncCommandTask is add in syncWorker", new Object[0]);
        SyncContext syncContext = new SyncContext();
        if (i3 == 4) {
            syncContext.triggerType = ReachClientEvent.TriggerType.SERVER_SYNC_PUSH;
            syncContext.dataFrom = ReachClientEvent.DataFrom.ACCS_2_MTOP;
        } else {
            syncContext.dataFrom = ReachClientEvent.DataFrom.MTOP;
            syncContext.triggerType = ReachClientEvent.TriggerType.CLIENT_SYNC_PULL;
        }
        syncWorker.addTask(commandSyncModel, syncContext, z);
        SessionIdDiagnostics.detail("sync_dispatch", "SUBMITTED", "已提交原同步任务入口，后续查看网络与消费结果", new Object[]{"fromType", Integer.valueOf(i3), "types", initSuccessSyncDataTypes});
    }
}
