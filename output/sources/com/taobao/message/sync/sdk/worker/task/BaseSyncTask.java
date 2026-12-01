package com.taobao.message.sync.sdk.worker.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.common.filter.LoginDataProvider;
import com.taobao.message.sync.sdk.worker.task.IMergeTaskV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseSyncTask<T extends IMergeTaskV2> implements LoginDataProvider, IMergeTaskV2<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected String accountId;
    protected int accountType;
    protected boolean isFirstSync;
    protected int namespace;

    public BaseSyncTask(int i12, int i13, String str) {
        this.namespace = i12;
        this.accountType = i13;
        this.accountId = str;
    }

    public abstract void execute(TaskContext taskContext);

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1791842127") ? ((Integer) iSurgeon.surgeon$dispatch("1791842127", new Object[]{this})).intValue() : this.accountType;
    }

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1872616443") ? ((Integer) iSurgeon.surgeon$dispatch("1872616443", new Object[]{this})).intValue() : this.namespace;
    }

    @Override // com.taobao.message.sync.common.filter.LoginDataProvider
    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-114755489") ? (String) iSurgeon.surgeon$dispatch("-114755489", new Object[]{this}) : this.accountId;
    }

    public boolean isTaskSupportMerge() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616962233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1616962233", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void setFirstSync(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52008368")) {
            iSurgeon.surgeon$dispatch("-52008368", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isFirstSync = z12;
        }
    }
}
