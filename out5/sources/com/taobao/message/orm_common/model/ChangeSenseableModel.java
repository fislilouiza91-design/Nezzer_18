package com.taobao.message.orm_common.model;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ChangeSenseableModel implements IStoreChangeSenseable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected Map<String, Object> mStoreSenseableMap = new HashMap();

    @Override // com.taobao.message.orm_common.model.IStoreChangeSenseable
    public Map<String, Object> getStoreSenseableMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "375057712") ? (Map) iSurgeon.surgeon$dispatch("375057712", new Object[]{this}) : this.mStoreSenseableMap;
    }

    @Override // com.taobao.message.orm_common.model.IStoreChangeSenseable
    public void recordStoreChange(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528709558")) {
            iSurgeon.surgeon$dispatch("1528709558", new Object[]{this, str, obj});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mStoreSenseableMap.put(str, obj);
        }
    }

    public void restoreSenseableData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294099658")) {
            iSurgeon.surgeon$dispatch("-1294099658", new Object[]{this});
        } else {
            restoreSenseableData(this.mStoreSenseableMap);
        }
    }

    public abstract void restoreSenseableData(Map<String, Object> map);

    @Override // com.taobao.message.orm_common.model.IStoreChangeSenseable
    public void setStoreSenseableMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017362270")) {
            iSurgeon.surgeon$dispatch("1017362270", new Object[]{this, map});
        } else {
            this.mStoreSenseableMap = map;
        }
    }
}
