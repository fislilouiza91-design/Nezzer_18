package com.taobao.message.sync.sdk.pushandpull;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.BizModel;
import com.taobao.message.sync.executor.TaskExecutorFacade;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsDataBlockingQueue {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long DELAYTIME = 500;
    private static final String TAG = "AccsOnDataTask";
    private static AccsDataBlockingQueue instance;
    private String accountId;
    private int accountType;
    private Handler handler;
    private int namespace;
    private List<CommandSyncModel> mAccsDatas = new CopyOnWriteArrayList();
    private volatile boolean blockDealQueue = false;
    private volatile boolean delayingQueue = false;

    private AccsDataBlockingQueue() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealQueue1(List<CommandSyncModel> list, boolean z) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290548370")) {
            iSurgeon.surgeon$dispatch("290548370", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (list == null || list.isEmpty()) {
            MessageLog.e(TAG, "AccsDataBlockingQueue 队列是空的，直接返回");
            return;
        }
        if (this.blockDealQueue) {
            this.mAccsDatas.addAll(list);
            return;
        }
        sortAccsData(list);
        if (isAccsDataListConitnue(list)) {
            if (handleDataSyncModelList(list)) {
                return;
            }
            MessageLog.e(TAG, "AccsDataBlockingQueue 当前数据段连续，但是因为入库处理失败，调用sync进行补偿");
            startSync(list);
            if (list.isEmpty()) {
                return;
            }
            while (i < list.size()) {
                IMUTMonitorManager.getInstance().commitMonitorFail(list.get(i).getFromTaskId(), "201", "AccsDataBlockingQueue 当前数据段连续，但是因为入库处理失败，调用sync进行补偿", "200");
                i++;
            }
            return;
        }
        if (z) {
            MessageLog.e(TAG, "AccsDataBlockingQueue 调用sync 进行处理");
            startSync(list);
            if (list.isEmpty()) {
                return;
            }
            while (i < list.size()) {
                IMUTMonitorManager.getInstance().commitMonitorFail(list.get(i).getFromTaskId(), "51", "AccsDataBlockingQueue 调用sync 进行处理", "50");
                i++;
            }
            return;
        }
        this.blockDealQueue = true;
        this.mAccsDatas.addAll(list);
        if (this.delayingQueue) {
            return;
        }
        this.delayingQueue = true;
        MessageLog.e(TAG, "AccsDataBlockingQueue 不连续，启动延时流程");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.message.sync.sdk.pushandpull.AccsDataBlockingQueue.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // java.lang.Runnable
            public void run() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1877186193")) {
                    iSurgeon2.surgeon$dispatch("-1877186193", new Object[]{this});
                    return;
                }
                AccsDataBlockingQueue.this.delayingQueue = false;
                AccsDataBlockingQueue.this.blockDealQueue = false;
                AccsDataThreadPool.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.sync.sdk.pushandpull.AccsDataBlockingQueue.1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-515678766")) {
                            iSurgeon3.surgeon$dispatch("-515678766", new Object[]{this});
                            return;
                        }
                        StringBuilder sb = new StringBuilder("AccsDataBlockingQueue 500ms延时结束，重新处理队列，此时queue 队列size ");
                        sb.append(AccsDataBlockingQueue.this.mAccsDatas == null ? "0" : Integer.valueOf(AccsDataBlockingQueue.this.mAccsDatas.size()));
                        MessageLog.e(AccsDataBlockingQueue.TAG, sb.toString());
                        AccsDataBlockingQueue accsDataBlockingQueue = AccsDataBlockingQueue.this;
                        accsDataBlockingQueue.dealQueue1(accsDataBlockingQueue.getAllAccsDatas(), true);
                    }
                });
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized List<CommandSyncModel> getAllAccsDatas() {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492795014")) {
            return (List) iSurgeon.surgeon$dispatch("492795014", new Object[]{this});
        }
        if (this.mAccsDatas != null) {
            arrayList = new ArrayList(this.mAccsDatas);
            this.mAccsDatas.clear();
        } else {
            arrayList = null;
        }
        return arrayList;
    }

    public static AccsDataBlockingQueue getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091351374")) {
            return (AccsDataBlockingQueue) iSurgeon.surgeon$dispatch("1091351374", new Object[0]);
        }
        if (instance == null) {
            synchronized (AccsDataBlockingQueue.class) {
                instance = new AccsDataBlockingQueue();
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getSyncModelSyncId(CommandSyncModel commandSyncModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286059835")) {
            return ((Long) iSurgeon.surgeon$dispatch("1286059835", new Object[]{this, commandSyncModel})).longValue();
        }
        if (commandSyncModel == null || commandSyncModel.getSyncBody() == null || commandSyncModel.getSyncBody().getTypeAndIdMap() == null) {
            return -1L;
        }
        return commandSyncModel.getSyncBody().getTypeAndIdMap().get("im").longValue();
    }

    private boolean handleDataSyncModelList(List<CommandSyncModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249628024")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1249628024", new Object[]{this, list})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (SessionIdSwitch.isEnabled() && !SessionIdSyncDataFilter.acceptPush(this.namespace, this.accountType, this.accountId, list)) {
            return false;
        }
        for (CommandSyncModel commandSyncModel : list) {
            if (commandSyncModel != null) {
                Long l = commandSyncModel.getSyncBody().getTypeAndIdMap().get("im");
                SyncDataSource.getInstance().saveMemSyncId(this.namespace, this.accountType, this.accountId, "im", l.longValue());
                if (commandSyncModel.getSyncBody() == null || TextUtils.isEmpty(commandSyncModel.getBizDataV2())) {
                    if (Env.isDebug()) {
                        throw new RuntimeException("syncModel.body or syncModel.data is null");
                    }
                    MessageLog.e(TAG, "AccsDataBlockingQueue syncModel.body or syncModel.data is null");
                    IMUTMonitorManager.getInstance().commitMonitorFail(commandSyncModel.getFromTaskId(), "error-21", "AccsDataBlockingQueue syncModel.body or syncModel.data is null", "20");
                } else {
                    BizModel bizModel = new BizModel(l.longValue(), 1, commandSyncModel.getBizDataV2());
                    bizModel.setFirstSync(false);
                    bizModel.setHasMore(false);
                    arrayList.add(bizModel);
                    bizModel.setFromTaskId(commandSyncModel.getFromTaskId());
                    IMUTMonitorManager.getInstance().updateMonitorProgressStep(commandSyncModel.getFromTaskId(), "20");
                }
            }
        }
        if (!arrayList.isEmpty()) {
            String strValueOf = String.valueOf(UUID.randomUUID());
            MessageLog.i(TAG, "AccsDataBlockingQueue bizModels 往数据MessageAndSessionTask 处理 bizModels size： " + arrayList.size());
            TaskExecutorFacade.getInstance().execute(this.namespace, this.accountType, this.accountId, "im", arrayList, false, strValueOf, SyncReqScene.parseFromSource(list.get(0).getSource().intValue()), null);
        }
        return true;
    }

    private boolean isAccsDataListConitnue(List<CommandSyncModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345414531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-345414531", new Object[]{this, list})).booleanValue();
        }
        if (list != null && !list.isEmpty()) {
            long syncModelSyncId = -1;
            for (CommandSyncModel commandSyncModel : list) {
                if (syncModelSyncId == -1) {
                    syncModelSyncId = getSyncModelSyncId(commandSyncModel);
                } else {
                    long syncModelSyncId2 = getSyncModelSyncId(commandSyncModel);
                    if (syncModelSyncId2 - syncModelSyncId != 1) {
                        return false;
                    }
                    syncModelSyncId = syncModelSyncId2;
                }
            }
            if (getSyncModelSyncId(list.get(0)) - SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, "im").longValue() == 1) {
                return true;
            }
        }
        return false;
    }

    private void notifyConsumer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410326814")) {
            iSurgeon.surgeon$dispatch("410326814", new Object[]{this});
        } else {
            dealQueue1(getAllAccsDatas(), false);
        }
    }

    private void sortAccsData(List<CommandSyncModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711263244")) {
            iSurgeon.surgeon$dispatch("-1711263244", new Object[]{this, list});
        } else {
            Collections.sort(list, new Comparator<CommandSyncModel>() { // from class: com.taobao.message.sync.sdk.pushandpull.AccsDataBlockingQueue.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.util.Comparator
                public int compare(CommandSyncModel commandSyncModel, CommandSyncModel commandSyncModel2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1513787833")) {
                        return ((Integer) iSurgeon2.surgeon$dispatch("1513787833", new Object[]{this, commandSyncModel, commandSyncModel2})).intValue();
                    }
                    return AccsDataBlockingQueue.this.getSyncModelSyncId(commandSyncModel) > AccsDataBlockingQueue.this.getSyncModelSyncId(commandSyncModel2) ? 1 : -1;
                }
            });
        }
    }

    private void startSync(final List<CommandSyncModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936453183")) {
            iSurgeon.surgeon$dispatch("-1936453183", new Object[]{this, list});
        } else {
            AccsDataThreadPool.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.sync.sdk.pushandpull.AccsDataBlockingQueue.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "798973639")) {
                        iSurgeon2.surgeon$dispatch("798973639", new Object[]{this});
                        return;
                    }
                    SyncSdkFacade.getInstance().sync(AccsDataBlockingQueue.this.namespace, AccsDataBlockingQueue.this.accountType, AccsDataBlockingQueue.this.accountId, 4, true);
                    list.clear();
                    AccsDataBlockingQueue.this.mAccsDatas.clear();
                }
            });
        }
    }

    public void init(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172997239")) {
            iSurgeon.surgeon$dispatch("172997239", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        this.namespace = i;
        this.accountType = i2;
        this.accountId = str;
    }

    public synchronized void put(CommandSyncModel commandSyncModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81888534")) {
            iSurgeon.surgeon$dispatch("81888534", new Object[]{this, commandSyncModel});
        } else {
            this.mAccsDatas.add(commandSyncModel);
            notifyConsumer();
        }
    }
}
