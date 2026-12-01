package com.taobao.message.sync.network.syncdata;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncDataResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private NetworkSyncDataModel data;

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1533119478") ? iSurgeon.surgeon$dispatch("1533119478", new Object[]{this}) : this.data;
    }

    public void setData(NetworkSyncDataModel networkSyncDataModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814326091")) {
            iSurgeon.surgeon$dispatch("1814326091", new Object[]{this, networkSyncDataModel});
        } else {
            this.data = networkSyncDataModel;
        }
    }
}
