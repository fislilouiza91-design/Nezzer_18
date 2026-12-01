package com.taobao.message.sync.sdk.pushandpullv2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.SyncModelUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsSortedQueue {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private TreeMap<Long, SyncInfo> mTreeMap = new TreeMap<>();

    public void addData(@Nullable SyncInfo syncInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278217753")) {
            iSurgeon.surgeon$dispatch("-278217753", new Object[]{this, syncInfo});
        } else {
            if (syncInfo == null) {
                return;
            }
            this.mTreeMap.put(Long.valueOf(SyncModelUtils.getSyncModelSyncId(syncInfo.getSyncModel())), syncInfo);
        }
    }

    public void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077624565")) {
            iSurgeon.surgeon$dispatch("-1077624565", new Object[]{this});
        } else {
            this.mTreeMap.clear();
        }
    }

    @NonNull
    public List<SyncInfo> getContinuousSyncDataList(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271547962")) {
            return (List) iSurgeon.surgeon$dispatch("-1271547962", new Object[]{this, Long.valueOf(j)});
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<Long, SyncInfo> entry : this.mTreeMap.entrySet()) {
            if (entry.getKey().longValue() >= j) {
                if (entry.getKey().longValue() != j) {
                    break;
                }
                linkedList.add(entry.getValue());
                j = entry.getKey().longValue() + 1;
            }
        }
        return linkedList;
    }

    @NonNull
    public List<Long> getSyncIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703483537")) {
            return (List) iSurgeon.surgeon$dispatch("-1703483537", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        if (!this.mTreeMap.isEmpty()) {
            arrayList.addAll(this.mTreeMap.keySet());
        }
        return arrayList;
    }

    public boolean isEmpty() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687983852") ? ((Boolean) iSurgeon.surgeon$dispatch("1687983852", new Object[]{this})).booleanValue() : this.mTreeMap.isEmpty();
    }

    public void removeLessThanOrEquals(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797744731")) {
            iSurgeon.surgeon$dispatch("-1797744731", new Object[]{this, Long.valueOf(j)});
        } else {
            if (this.mTreeMap.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<Long, SyncInfo>> it = this.mTreeMap.entrySet().iterator();
            while (it.hasNext() && j >= it.next().getKey().longValue()) {
                it.remove();
            }
        }
    }

    public void removeList(@Nullable List<Long> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515744142")) {
            iSurgeon.surgeon$dispatch("1515744142", new Object[]{this, list});
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                this.mTreeMap.remove(it.next());
            }
        }
    }
}
