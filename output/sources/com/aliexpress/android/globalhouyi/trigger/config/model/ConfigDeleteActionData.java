package com.aliexpress.android.globalhouyi.trigger.config.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ConfigDeleteActionData extends ConfigActionData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<String> bizTypes;
    private boolean deleteAll = false;
    private List<String> indexIDs;
    private List<String> uuids;

    public List<String> getBizTypes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1570486038") ? (List) iSurgeon.surgeon$dispatch("1570486038", new Object[]{this}) : this.bizTypes;
    }

    public List<String> getIndexIDs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-151543658") ? (List) iSurgeon.surgeon$dispatch("-151543658", new Object[]{this}) : this.indexIDs;
    }

    public List<String> getUuids() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899297844") ? (List) iSurgeon.surgeon$dispatch("-899297844", new Object[]{this}) : this.uuids;
    }

    public boolean isDeleteAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "329004997") ? ((Boolean) iSurgeon.surgeon$dispatch("329004997", new Object[]{this})).booleanValue() : this.deleteAll;
    }

    public void setBizTypes(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950881654")) {
            iSurgeon.surgeon$dispatch("950881654", new Object[]{this, list});
        } else {
            this.bizTypes = list;
        }
    }

    public void setDeleteAll(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380147051")) {
            iSurgeon.surgeon$dispatch("380147051", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.deleteAll = z12;
        }
    }

    public void setIndexIDs(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892431370")) {
            iSurgeon.surgeon$dispatch("-892431370", new Object[]{this, list});
        } else {
            this.indexIDs = list;
        }
    }

    public void setUuids(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215665432")) {
            iSurgeon.surgeon$dispatch("215665432", new Object[]{this, list});
        } else {
            this.uuids = list;
        }
    }
}
