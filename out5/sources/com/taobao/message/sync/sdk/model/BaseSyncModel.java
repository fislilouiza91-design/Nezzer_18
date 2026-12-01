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

    public void setSerializeType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629388226")) {
            iSurgeon.surgeon$dispatch("1629388226", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.serializeType = i;
        }
    }

    public void setSyncBody(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209809091")) {
            iSurgeon.surgeon$dispatch("209809091", new Object[]{this, t});
        } else {
            this.syncBody = t;
        }
    }

    public void setSyncMsgType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1840368200")) {
            iSurgeon.surgeon$dispatch("1840368200", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.syncMsgType = i;
        }
    }

    public void setVersion(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104712480")) {
            iSurgeon.surgeon$dispatch("-1104712480", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.version = i;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570355923")) {
            return (String) iSurgeon.surgeon$dispatch("570355923", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BaseSyncModel{version=");
        sb.append(this.version);
        sb.append(", serializeType=");
        sb.append(this.serializeType);
        sb.append(", syncMsgType=");
        sb.append(this.syncMsgType);
        sb.append(", syncBody=");
        sb.append(this.syncBody);
        sb.append(", bizData='");
        return a0.b(sb, this.bizDataV2, "'}");
    }

    public BaseSyncModel(int i, int i2, int i3, T t) {
        this.version = i;
        this.serializeType = i2;
        this.syncMsgType = i3;
        this.syncBody = t;
    }
}
