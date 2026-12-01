package com.aliexpress.service.eventcenter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class EventType implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int id;
    public String name;
    public ThreadMode type = ThreadMode.MainThread;

    public enum ThreadMode {
        MainThread,
        Async
    }

    public static EventType build(String str, int i12, ThreadMode threadMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801136973")) {
            return (EventType) iSurgeon.surgeon$dispatch("-1801136973", new Object[]{str, Integer.valueOf(i12), threadMode});
        }
        EventType eventType = new EventType();
        eventType.name = str;
        eventType.id = i12;
        eventType.type = threadMode;
        return eventType;
    }

    public String asKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755985370")) {
            return (String) iSurgeon.surgeon$dispatch("1755985370", new Object[]{this});
        }
        return "Name:" + this.name + " Id:" + this.id;
    }

    public boolean equals(Object obj) {
        EventType eventType;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755309320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-755309320", new Object[]{this, obj})).booleanValue();
        }
        return obj != null && (obj instanceof EventType) && (str = (eventType = (EventType) obj).name) != null && str.equals(this.name) && eventType.id == this.id;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828076235")) {
            return (String) iSurgeon.surgeon$dispatch("-828076235", new Object[]{this});
        }
        return "Name:" + this.name + " Id:" + this.id + " Type:" + this.type;
    }

    public static EventType build(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259616282")) {
            return (EventType) iSurgeon.surgeon$dispatch("-1259616282", new Object[]{str, Integer.valueOf(i12)});
        }
        EventType eventType = new EventType();
        eventType.name = str;
        eventType.id = i12;
        eventType.type = ThreadMode.MainThread;
        return eventType;
    }
}
