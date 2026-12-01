package com.taobao.message.sync.sdk.pushandpullv2;

import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.RebaseStatusHelper;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.BizModel;
import com.taobao.message.sync.executor.TaskExecutorFacade;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.model.SyncModelUtils;
import com.taobao.message.sync.util.AccsFeatureUtils;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsQueueHandler implements IAccsDataCmdHandler, AccsWatchDog.OnWatchDogListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mAccountId;
    private int mAccountType;
    private AccsWatchDog mAccsWatchDog;
    private int mNamespace;
    private final String TAG = "AccsDataCmdHandler";
    private boolean mIsOpen = true;
    private AccsSortedQueue mQueue = new AccsSortedQueue();

    public AccsQueueHandler(int i, int i2, String str) {
        this.mNamespace = i;
        this.mAccountType = i2;
        this.mAccountId = str;
        AccsWatchDog accsWatchDog = new AccsWatchDog(AccsFeatureUtils.getAccsWatchDogThreshold());
        this.mAccsWatchDog = accsWatchDog;
        accsWatchDog.setOnWatchDogListener(this);
    }

    private void appendSyncCommandTask(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422310845")) {
            iSurgeon.surgeon$dispatch("1422310845", new Object[]{this, str});
        } else {
            releaseLog(d.b(str, " append new syncCommand"));
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.sync.sdk.pushandpullv2.AccsQueueHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1866260698")) {
                        iSurgeon2.surgeon$dispatch("-1866260698", new Object[]{this});
                    } else {
                        SyncSdkFacade.getInstance().sync(AccsQueueHandler.this.mNamespace, AccsQueueHandler.this.mAccountType, AccsQueueHandler.this.mAccountId, 4, true);
                    }
                }
            });
        }
    }

    private void debugLog(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092201515")) {
            iSurgeon.surgeon$dispatch("-2092201515", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            MessageLog.d("AccsDataCmdHandler", str);
        }
    }

    private boolean handleContinuousSyncDataList(List<SyncInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993959287")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1993959287", new Object[]{this, list})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
            ArrayList arrayList2 = new ArrayList();
            for (SyncInfo syncInfo : list) {
                if (syncInfo != null) {
                    arrayList2.add(syncInfo.getSyncModel());
                }
            }
            if (!SessionIdSyncDataFilter.acceptPush(this.mNamespace, this.mAccountType, this.mAccountId, arrayList2)) {
                return false;
            }
        }
        for (SyncInfo syncInfo2 : list) {
            if (syncInfo2 != null) {
                Long l = syncInfo2.getSyncModel().getSyncBody().getTypeAndIdMap().get("im");
                debugLog("save memory syncid:" + l);
                SyncDataSource.getInstance().saveMemSyncId(this.mNamespace, this.mAccountType, this.mAccountId, "im", l.longValue());
                if (syncInfo2.getSyncModel().getSyncBody() == null || TextUtils.isEmpty(syncInfo2.getSyncModel().getBizDataV2())) {
                    if (Env.isDebug()) {
                        throw new RuntimeException("syncModel.body or syncModel.data is null");
                    }
                    MessageLog.e("AccsDataCmdHandler", "AccsDataBlockingQueue syncModel.body or syncModel.data is null");
                } else {
                    BizModel bizModel = new BizModel(l.longValue(), 1, syncInfo2.getSyncModel().getBizDataV2());
                    bizModel.setFirstSync(false);
                    bizModel.setHasMore(false);
                    bizModel.setSyncContext(syncInfo2.getSyncContext());
                    arrayList.add(bizModel);
                    bizModel.setFromTaskId(syncInfo2.getSyncModel().getFromTaskId());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            String strValueOf = String.valueOf(UUID.randomUUID());
            MessageLog.i("AccsDataCmdHandler", "bizModels 往数据MessageAndSessionTask 处理 bizModels size： " + arrayList.size());
            TaskExecutorFacade.getInstance().execute(this.mNamespace, this.mAccountType, this.mAccountId, "im", arrayList, false, strValueOf, SyncReqScene.parseFromSource(list.get(0).getSyncModel().getSource().intValue()), null);
        }
        return true;
    }

    private void handleQueueDataReady(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135646392")) {
            iSurgeon.surgeon$dispatch("2135646392", new Object[]{this, Long.valueOf(j)});
            return;
        }
        debugLog("handleQueueDataReady mQueue list: " + this.mQueue.getSyncIds().toString());
        if (this.mQueue.isEmpty()) {
            this.mAccsWatchDog.stopWatch();
            return;
        }
        List<SyncInfo> continuousSyncDataList = this.mQueue.getContinuousSyncDataList(j + 1);
        if (continuousSyncDataList.isEmpty()) {
            debugLog("continuous is empty, ignore");
        } else {
            debugLog("continuous is not empty, handle it");
            this.mAccsWatchDog.stopWatch();
            List<Long> syncModelSyncIds = SyncModelUtils.getSyncModelSyncIds(continuousSyncDataList);
            releaseLog("continuous syncIds:" + syncModelSyncIds.toString());
            this.mQueue.removeList(syncModelSyncIds);
            handleContinuousSyncDataList(continuousSyncDataList);
        }
        debugLog("handle queue left, mQueue list: " + this.mQueue.getSyncIds().toString());
        if (this.mQueue.isEmpty()) {
            this.mAccsWatchDog.stopWatch();
        } else {
            this.mAccsWatchDog.startWatch();
        }
    }

    private void releaseLog(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995837897")) {
            iSurgeon.surgeon$dispatch("1995837897", new Object[]{this, str});
        } else {
            MessageLog.e("AccsDataCmdHandler", str);
        }
    }

    private void trackTimeOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018839130")) {
            iSurgeon.surgeon$dispatch("-2018839130", new Object[]{this});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider == null) {
            return;
        }
        utTrackProvider.commitCustomEvent("im_client_accs_direct_timeout", (Map) null);
    }

    @Override // com.taobao.message.sync.sdk.pushandpullv2.IAccsDataCmdHandler
    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460930314")) {
            iSurgeon.surgeon$dispatch("-1460930314", new Object[]{this});
            return;
        }
        debugLog("close from outside");
        this.mIsOpen = false;
        this.mAccsWatchDog.stopWatch();
    }

    public void insertMsg(@NonNull CommandSyncModel commandSyncModel, @Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145098803")) {
            iSurgeon.surgeon$dispatch("-145098803", new Object[]{this, commandSyncModel, syncContext});
            return;
        }
        debugLog("insertMsg, model:" + commandSyncModel + ",context:" + syncContext);
        if (RebaseStatusHelper.isRebasing()) {
            debugLog("insertMsg rebasing, add task");
            appendSyncCommandTask("insertMsg rebasing");
            return;
        }
        long jLongValue = SyncDataSource.getInstance().getMemSyncId(this.mNamespace, this.mAccountType, this.mAccountId, "im").longValue();
        this.mAccsWatchDog.pauseWatch();
        this.mQueue.addData(new SyncInfo(commandSyncModel, syncContext));
        debugLog("insertMsg, remove LessThanOrEquals:" + jLongValue);
        this.mQueue.removeLessThanOrEquals(jLongValue);
        if (this.mIsOpen) {
            handleQueueDataReady(jLongValue);
        } else {
            debugLog("insertMsg not open, hold");
        }
    }

    @Override // com.taobao.message.sync.sdk.pushandpullv2.IAccsDataCmdHandler
    public boolean isOpen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596627724") ? ((Boolean) iSurgeon.surgeon$dispatch("596627724", new Object[]{this})).booleanValue() : this.mIsOpen;
    }

    public void loopOnce() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820775671")) {
            iSurgeon.surgeon$dispatch("1820775671", new Object[]{this});
            return;
        }
        debugLog("loopOnce");
        if (!this.mIsOpen) {
            debugLog("loopOnce not open, return");
            return;
        }
        if (RebaseStatusHelper.isRebasing()) {
            debugLog("loopOnce rebasing, return");
            return;
        }
        long jLongValue = SyncDataSource.getInstance().getMemSyncId(this.mNamespace, this.mAccountType, this.mAccountId, "im").longValue();
        this.mAccsWatchDog.pauseWatch();
        debugLog("loopOnce, remove LessThanOrEquals:" + jLongValue);
        this.mQueue.removeLessThanOrEquals(jLongValue);
        handleQueueDataReady(jLongValue);
    }

    @Override // com.taobao.message.sync.sdk.pushandpullv2.AccsWatchDog.OnWatchDogListener
    public void onTimeOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68438988")) {
            iSurgeon.surgeon$dispatch("68438988", new Object[]{this});
        } else {
            trackTimeOut();
            appendSyncCommandTask("onTimeOut");
        }
    }

    @Override // com.taobao.message.sync.sdk.pushandpullv2.IAccsDataCmdHandler
    public void open() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148225362")) {
            iSurgeon.surgeon$dispatch("1148225362", new Object[]{this});
        } else {
            debugLog("open from outside");
            this.mIsOpen = true;
        }
    }
}
