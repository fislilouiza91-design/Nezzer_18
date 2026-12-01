package com.taobao.message.sync;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.TaskExecutorFacade;
import com.taobao.message.sync.executor.inter.BaseTaskFactory;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.smartheart.SmartHeartRefreshSycnHandler;
import com.taobao.message.sync.util.SyncContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncFacade {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageSyncFacade";
    private static MessageSyncFacade instance;
    private SmartHeartRefreshSycnHandler mSmartHeartRrefreshHandler = new SmartHeartRefreshSycnHandler();
    private ReInitHandler reInitHandler;
    private SyncSessionHandler syncSessionHandler;

    private MessageSyncFacade() {
    }

    public static MessageSyncFacade getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598692660")) {
            return (MessageSyncFacade) iSurgeon.surgeon$dispatch("-1598692660", new Object[0]);
        }
        if (instance == null) {
            synchronized (MessageSyncFacade.class) {
                try {
                    if (instance == null) {
                        instance = new MessageSyncFacade();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public ReInitHandler getReInitHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "40929587") ? (ReInitHandler) iSurgeon.surgeon$dispatch("40929587", new Object[]{this}) : this.reInitHandler;
    }

    public SmartHeartRefreshSycnHandler getSmartHeartRrefreshHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "633277200") ? (SmartHeartRefreshSycnHandler) iSurgeon.surgeon$dispatch("633277200", new Object[]{this}) : this.mSmartHeartRrefreshHandler;
    }

    public SyncSessionHandler getSyncSessionHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-571296359") ? (SyncSessionHandler) iSurgeon.surgeon$dispatch("-571296359", new Object[]{this}) : this.syncSessionHandler;
    }

    public void initSyncQueue(int i12, int i13, String str, String str2, long j12, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772181898")) {
            iSurgeon.surgeon$dispatch("-1772181898", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12), Integer.valueOf(i14)});
        } else {
            SyncDataSource.getInstance().init(i12, i13, str, str2, j12, i14);
        }
    }

    public void registerReInitHandler(ReInitHandler reInitHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1262998962")) {
            iSurgeon.surgeon$dispatch("-1262998962", new Object[]{this, reInitHandler});
        } else {
            this.reInitHandler = reInitHandler;
        }
    }

    public void registerSyncSessionHandler(SyncSessionHandler syncSessionHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43776182")) {
            iSurgeon.surgeon$dispatch("43776182", new Object[]{this, syncSessionHandler});
        } else {
            this.syncSessionHandler = syncSessionHandler;
        }
    }

    public void registerTaskFactory(BaseTaskFactory baseTaskFactory) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080943128")) {
            iSurgeon.surgeon$dispatch("1080943128", new Object[]{this, baseTaskFactory});
        } else {
            TaskExecutorFacade.getInstance().registerTaskFactory(baseTaskFactory);
        }
    }

    public void sync(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477648")) {
            iSurgeon.surgeon$dispatch("-477648", new Object[]{this, str});
        } else {
            sync(str, null);
        }
    }

    public void syncByIdentifier(@NonNull String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617535789")) {
            iSurgeon.surgeon$dispatch("-1617535789", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            try {
                SyncSdkFacade.getInstance().sync(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str), ConfigManager.getInstance().getLoginAdapter().getAccountType(str), ConfigManager.getInstance().getLoginAdapter().getUserId(str), i12, true);
            } catch (Exception unused) {
            }
        }
    }

    public void sync(String str, @Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140369055")) {
            iSurgeon.surgeon$dispatch("140369055", new Object[]{this, str, syncContext});
            return;
        }
        SessionIdDiagnostics.detail("push_sync_entry", "RECEIVED", "同步 SDK 原始数据入口，位于业务协议解析及明密文处理之前", "entry", "MessageSyncFacade.sync", "serviceId", syncContext == null ? null : syncContext.serviceId, "transportId", syncContext != null ? syncContext.dataId : null, "payloadLength", Integer.valueOf(str == null ? 0 : str.length()));
        MessageLog.i(SyncConstants.SYNC_TAG, "接收到ACCS 下发的数据（Accs onData() received sync data) >>>>>> " + str);
        SyncSdkFacade.getInstance().sync(str, syncContext);
    }

    public void sync(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563987184")) {
            iSurgeon.surgeon$dispatch("-563987184", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str});
        } else {
            sync(i12, i13, str, 0);
        }
    }

    public void sync(int i12, int i13, String str, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303704077")) {
            iSurgeon.surgeon$dispatch("-303704077", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, Integer.valueOf(i14)});
        } else {
            SyncSdkFacade.getInstance().sync(i12, i13, str, i14, true);
        }
    }
}
