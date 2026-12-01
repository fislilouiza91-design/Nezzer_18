package com.taobao.message.sync.common.filter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.common.TaskFilter;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.inter.BaseTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InitTaskFilter implements TaskFilter<BaseTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private int accountType;
    private int namespace;
    private String syncDataType;

    public InitTaskFilter(int i12, int i13, String str, String str2) {
        this.namespace = i12;
        this.accountType = i13;
        this.accountId = str;
        this.syncDataType = str2;
    }

    @Override // com.taobao.message.sync.common.TaskFilter
    public boolean filter(BaseTask baseTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995018906") ? ((Boolean) iSurgeon.surgeon$dispatch("-1995018906", new Object[]{this, baseTask})).booleanValue() : !SyncDataSource.getInstance().isInitSuccess(this.namespace, this.accountType, this.accountId, this.syncDataType);
    }
}
