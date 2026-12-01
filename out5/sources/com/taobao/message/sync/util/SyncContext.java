package com.taobao.message.sync.util;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.statis.pojo.ReachClientEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncContext implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String accsTraceId;

    @Nullable
    public ReachClientEvent.DataFrom dataFrom;

    @Nullable
    public String dataId;

    @Nullable
    public String serviceId;

    @Nullable
    public ReachClientEvent.TriggerType triggerType;

    @Nullable
    public String userId;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364814089")) {
            return (String) iSurgeon.surgeon$dispatch("364814089", new Object[]{this});
        }
        return "SyncContext{serviceId='" + this.serviceId + "', userId='" + this.userId + "', dataId='" + this.dataId + "', accsTraceId='" + this.accsTraceId + "', dataFrom=" + this.dataFrom + ", triggerType=" + this.triggerType + '}';
    }
}
