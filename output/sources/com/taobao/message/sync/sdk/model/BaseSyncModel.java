package com.taobao.message.sync.sdk.model;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.body.BaseSyncMsgBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BaseSyncModel<T extends BaseSyncMsgBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizDataV2;
    private int serializeType;
    private T syncBody;
    private int syncMsgType;
    private int version;

    public BaseSyncModel() {
    }

    public String getBizDataV2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-418351382") ? (String) iSurgeon.surgeon$dispatch("-418351382", new Object[]{this}) : this.bizDataV2;
    }

    public int getSerializeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1873382472") ? ((Integer) iSurgeon.surgeon$dispatch("1873382472", new Object[]{this})).intValue() : this.serializeType;
    }

    public T getSyncBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-394659287") ? (T) iSurgeon.surgeon$dispatch("-394659287", new Object[]{this}) : this.syncBody;
    }

    public int getSyncMsgType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692255234") ? ((Integer) iSurgeon.surgeon$dispatch("1692255234", new Object[]{this})).intValue() : this.syncMsgType;
    }

    public int getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1641052054") ? ((Integer) iSurgeon.surgeon$dispatch("-1641052054", new Object[]{this})).intValue() : this.version;
    }

    public void setBizDataV2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049195828")) {
            iSurgeon.surgeon$dispatch("-2049195828", new Object[]{this, str});
        } else {
            this.bizDataV2 = str;
        }
    }

    public void setSerializeType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629388226")) {
            iSurgeon.surgeon$dispatch("1629388226", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.serializeType = i12;
        }
    }

    public void setSyncBody(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209809091")) {
            iSurgeon.surgeon$dispatch("209809091", new Object[]{this, t7});
        } else {
            this.syncBody = t7;
        }
    }

    public void setSyncMsgType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1840368200")) {
            iSurgeon.surgeon$dispatch("1840368200", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.syncMsgType = i12;
        }
    }

    public void setVersion(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104712480")) {
            iSurgeon.surgeon$dispatch("-1104712480", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.version = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570355923")) {
            return (String) iSurgeon.surgeon$dispatch("570355923", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("BaseSyncModel{version=");
        sb2.append(this.version);
        sb2.append(", serializeType=");
        sb2.append(this.serializeType);
        sb2.append(", syncMsgType=");
        sb2.append(this.syncMsgType);
        sb2.append(", syncBody=");
        sb2.append(this.syncBody);
        sb2.append(", bizData='");
        return a0.b(sb2, this.bizDataV2, "'}");
    }

    public BaseSyncModel(int i12, int i13, int i14, T t7) {
        this.version = i12;
        this.serializeType = i13;
        this.syncMsgType = i14;
        this.syncBody = t7;
    }
}
