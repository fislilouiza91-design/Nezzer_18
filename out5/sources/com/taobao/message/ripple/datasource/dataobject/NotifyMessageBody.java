package com.taobao.message.ripple.datasource.dataobject;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NotifyMessageBody {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, Object> data;
    private String event;

    public Map<String, Object> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-512311173") ? (Map) iSurgeon.surgeon$dispatch("-512311173", new Object[]{this}) : this.data;
    }

    public String getEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "786130912") ? (String) iSurgeon.surgeon$dispatch("786130912", new Object[]{this}) : this.event;
    }

    public void setData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003210763")) {
            iSurgeon.surgeon$dispatch("2003210763", new Object[]{this, map});
        } else {
            this.data = map;
        }
    }

    public void setEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091622038")) {
            iSurgeon.surgeon$dispatch("1091622038", new Object[]{this, str});
        } else {
            this.event = str;
        }
    }
}
