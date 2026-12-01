package com.aliexpress.service.eventcenter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class EventBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public EventType eventType;
    public Object object;

    public static EventBean build(EventType eventType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648201093")) {
            return (EventBean) iSurgeon.surgeon$dispatch("648201093", new Object[]{eventType});
        }
        EventBean eventBean = new EventBean();
        eventBean.eventType = eventType;
        eventBean.object = null;
        return eventBean;
    }

    public int getEventId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1248647819")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1248647819", new Object[]{this})).intValue();
        }
        EventType eventType = this.eventType;
        if (eventType != null) {
            return eventType.id;
        }
        return -1;
    }

    public String getEventName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780171982")) {
            return (String) iSurgeon.surgeon$dispatch("780171982", new Object[]{this});
        }
        EventType eventType = this.eventType;
        if (eventType != null) {
            return eventType.name;
        }
        return null;
    }

    public Object getObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065599390") ? iSurgeon.surgeon$dispatch("1065599390", new Object[]{this}) : this.object;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860788523")) {
            return (String) iSurgeon.surgeon$dispatch("1860788523", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.eventType != null) {
            sb2.append("EventType\n");
            sb2.append(this.eventType.toString());
        }
        if (this.object != null) {
            sb2.append("\n Object:" + this.object.toString());
        }
        return sb2.toString();
    }

    public static EventBean build(EventType eventType, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256269033")) {
            return (EventBean) iSurgeon.surgeon$dispatch("256269033", new Object[]{eventType, obj});
        }
        EventBean eventBean = new EventBean();
        eventBean.eventType = eventType;
        eventBean.object = obj;
        return eventBean;
    }
}
