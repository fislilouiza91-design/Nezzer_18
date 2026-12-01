package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.sample.AlarmConfig;
import com.alibaba.appmonitor.sample.CounterConfig;
import com.alibaba.appmonitor.sample.StatConfig;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum EventType {
    ALARM(65501, 30, "alarmData", 1000, "ap_alarm", AlarmConfig.class),
    COUNTER(65502, 30, "counterData", 1000, "ap_counter", CounterConfig.class),
    STAT(65503, 30, "statData", 1000, "ap_stat", StatConfig.class);

    static String TAG = "EventType";
    private String aggregateEventArgsKey;
    private Class cls;
    private int defaultSampling;
    private int eventId;
    private String namespce;
    private int triggerCount;
    private int foregroundStatisticsInterval = 25;
    private int backgroundStatisticsInterval = 300;
    private boolean open = true;

    EventType(int i10, int i11, String str, int i12, String str2, Class cls) {
        this.eventId = i10;
        this.triggerCount = i11;
        this.aggregateEventArgsKey = str;
        this.defaultSampling = i12;
        this.namespce = str2;
        this.cls = cls;
    }

    public static EventType getEventType(int i10) {
        for (EventType eventType : values()) {
            if (eventType != null && eventType.getEventId() == i10) {
                return eventType;
            }
        }
        return null;
    }

    public static EventType getEventTypeByNameSpace(String str) {
        if (str == null) {
            return null;
        }
        for (EventType eventType : values()) {
            if (eventType != null && str.equalsIgnoreCase(eventType.getNameSpace())) {
                return eventType;
            }
        }
        return null;
    }

    private String getNameSpace() {
        return this.namespce;
    }

    public String getAggregateEventArgsKey() {
        return this.aggregateEventArgsKey;
    }

    public int getBackgroundStatisticsInterval() {
        return this.backgroundStatisticsInterval;
    }

    public Class getCls() {
        return this.cls;
    }

    public int getDefaultSampling() {
        return this.defaultSampling;
    }

    public int getEventId() {
        return this.eventId;
    }

    public int getForegroundStatisticsInterval() {
        return this.foregroundStatisticsInterval;
    }

    public int getTriggerCount() {
        return this.triggerCount;
    }

    public boolean isOpen() {
        return this.open;
    }

    public void setDefaultSampling(int i10) {
        this.defaultSampling = i10;
    }

    public void setOpen(boolean z10) {
        this.open = z10;
    }

    public void setStatisticsInterval(int i10) {
        this.foregroundStatisticsInterval = i10;
    }

    @Deprecated
    public void setTriggerCount(int i10) {
        e.f(TAG, "[setTriggerCount]", this.aggregateEventArgsKey, i10 + CodeInputView.EMPTY_TEXT);
        this.triggerCount = i10;
    }
}
