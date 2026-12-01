package com.taobao.message.sync.sdk.pushandpullv2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.util.SyncContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private SyncContext syncContext;

    @NonNull
    private CommandSyncModel syncModel;

    public SyncInfo(@NonNull CommandSyncModel commandSyncModel, @Nullable SyncContext syncContext) {
        this.syncModel = commandSyncModel;
        this.syncContext = syncContext;
    }

    @Nullable
    public SyncContext getSyncContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362875909") ? (SyncContext) iSurgeon.surgeon$dispatch("362875909", new Object[]{this}) : this.syncContext;
    }

    @NonNull
    public CommandSyncModel getSyncModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2020299000") ? (CommandSyncModel) iSurgeon.surgeon$dispatch("-2020299000", new Object[]{this}) : this.syncModel;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894431122")) {
            return (String) iSurgeon.surgeon$dispatch("-1894431122", new Object[]{this});
        }
        return "SyncInfo{syncModel=" + this.syncModel + ", syncContext=" + this.syncContext + '}';
    }
}
