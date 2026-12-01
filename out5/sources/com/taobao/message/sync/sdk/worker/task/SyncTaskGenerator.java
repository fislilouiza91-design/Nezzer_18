package com.taobao.message.sync.sdk.worker.task;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.BaseSyncModel;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.pushandpullv2.AccsDataDirectTask;
import com.taobao.message.sync.sdk.pushandpullv2.AccsQueueHandler;
import com.taobao.message.sync.sdk.pushandpullv2.AccsQueueLoopOnceTask;
import com.taobao.message.sync.sdk.worker.SessionIdCatchup;
import com.taobao.message.sync.util.AccsFeatureUtils;
import com.taobao.message.sync.util.SyncContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SyncTaskGenerator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mAccountId;
    private int mAccountType;
    private AccsQueueHandler mAccsQueueHandler;
    private int mNamespace;

    public SyncTaskGenerator(int i, int i2, String str) {
        this.mNamespace = i;
        this.mAccountType = i2;
        this.mAccountId = str;
        this.mAccsQueueHandler = new AccsQueueHandler(i, i2, str);
    }

    public SessionIdCatchupTask generateSessionIdCatchup(CommandSyncModel commandSyncModel, SyncContext syncContext, SessionIdCatchup.Completion completion) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-300358279") ? (SessionIdCatchupTask) iSurgeon.surgeon$dispatch("-300358279", new Object[]{this, commandSyncModel, syncContext, completion}) : new SessionIdCatchupTask(this.mNamespace, this.mAccountType, this.mAccountId, commandSyncModel, syncContext, this.mAccsQueueHandler, completion);
    }

    public BaseSyncTask generateTask(int i, int i2, String str, BaseSyncModel baseSyncModel, @Nullable SyncContext syncContext, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771226489")) {
            return (BaseSyncTask) iSurgeon.surgeon$dispatch("1771226489", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, baseSyncModel, syncContext, Boolean.valueOf(z)});
        }
        if (baseSyncModel == null || !(baseSyncModel instanceof CommandSyncModel)) {
            return null;
        }
        String bizDataV2 = baseSyncModel.getBizDataV2();
        if (AccsFeatureUtils.isOpenAccsOnDataTask() && !z) {
            CommandSyncModel commandSyncModel = (CommandSyncModel) baseSyncModel;
            if (commandSyncModel.getFromType() == 7) {
                return new AccsQueueLoopOnceTask(i, i2, str, commandSyncModel, this.mAccsQueueHandler);
            }
            if (!TextUtils.isEmpty(bizDataV2)) {
                return new AccsDataDirectTask(i, i2, str, commandSyncModel, syncContext, this.mAccsQueueHandler);
            }
        }
        return new SyncCommandTask(i, i2, str, (CommandSyncModel) baseSyncModel, syncContext, this.mAccsQueueHandler);
    }
}
