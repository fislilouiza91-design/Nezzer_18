package com.taobao.message.sync.sdk.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.pushandpullv2.SyncInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncModelUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long getSyncModelSyncId(@Nullable CommandSyncModel commandSyncModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275741069")) {
            return ((Long) iSurgeon.surgeon$dispatch("275741069", new Object[]{commandSyncModel})).longValue();
        }
        if (commandSyncModel == null || commandSyncModel.getSyncBody() == null || commandSyncModel.getSyncBody().getTypeAndIdMap() == null) {
            return -1L;
        }
        return commandSyncModel.getSyncBody().getTypeAndIdMap().get("im").longValue();
    }

    @NonNull
    public static List<Long> getSyncModelSyncIds(@Nullable List<SyncInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809063424")) {
            return (List) iSurgeon.surgeon$dispatch("-809063424", new Object[]{list});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<SyncInfo> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(getSyncModelSyncId(it.next().getSyncModel())));
            }
        }
        return arrayList;
    }
}
