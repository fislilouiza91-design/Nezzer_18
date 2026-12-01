package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.sample.AlarmConfig;
import com.alibaba.appmonitor.sample.CounterConfig;
import com.alibaba.appmonitor.sample.StatConfig;
import com.taobao.android.tlog.protocol.Constants;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum EventType {
    ALARM(65501, 30, "alarmData", 1000, "ap_alarm", AlarmConfig.class),
    COUNTER(65502, 30, "counterData", 1000, "ap_counter", CounterConfig.class),
    STAT(65503, 30, Constants.KEY_STAT_DATA, 1000, "ap_stat", StatConfig.class);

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

    EventType(int i12, int i13, String str, int i14, String str2, Class cls) {
        this.eventId = i12;
        this.triggerCount = i13;
        this.aggregateEventArgsKey = str;
        this.defaultSampling = i14;
        this.namespce = str2;
        this.cls = cls;
    }

    public static EventType getEventType(int i12) {
        for (EventType eventType : values()) {
            if (eventType != null && eventType.getEventId() == i12) {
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

    public void setDefaultSampling(int i12) {
        this.defaultSampling = i12;
    }

    public void setOpen(boolean z12) {
        this.open = z12;
    }

    public void setStatisticsInterval(int i12) {
        this.foregroundStatisticsInterval = i12;
    }

    @Deprecated
    public void setTriggerCount(int i12) {
        e.f(TAG, "[setTriggerCount]", this.aggregateEventArgsKey, i12 + "");
        this.triggerCount = i12;
    }
}
