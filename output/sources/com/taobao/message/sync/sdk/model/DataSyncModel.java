package com.taobao.message.sync.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.body.DataSyncMsgBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataSyncModel extends BaseSyncModel<DataSyncMsgBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizData;

    public DataSyncModel() {
    }

    public String getBizData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513919403") ? (String) iSurgeon.surgeon$dispatch("-513919403", new Object[]{this}) : this.bizData;
    }

    public void setBizData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367885887")) {
            iSurgeon.surgeon$dispatch("-367885887", new Object[]{this, str});
        } else {
            this.bizData = str;
        }
    }

    public DataSyncModel(int i12, int i13, int i14, DataSyncMsgBody dataSyncMsgBody, String str) {
        super(i12, i13, i14, dataSyncMsgBody);
        this.bizData = str;
    }
}
