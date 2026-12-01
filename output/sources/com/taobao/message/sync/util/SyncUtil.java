package com.taobao.message.sync.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.network.syncdata.NetworkSyncDataModel;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String SYNC_TYPE_IM = "im";

    public static int getSyncRebaseStatus(NetworkSyncDataModel networkSyncDataModel) {
        Map<String, Integer> syncRebaseStatusMap;
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569530943")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1569530943", new Object[]{networkSyncDataModel})).intValue();
        }
        if (networkSyncDataModel == null || (syncRebaseStatusMap = networkSyncDataModel.getSyncRebaseStatusMap()) == null || syncRebaseStatusMap.isEmpty() || (num = syncRebaseStatusMap.get("im")) == null || num.intValue() <= 0) {
            return 10;
        }
        return num.intValue();
    }
}
