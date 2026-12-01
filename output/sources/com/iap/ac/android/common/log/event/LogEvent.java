package com.iap.ac.android.common.log.event;

import aq0.a0;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LogEvent extends BaseLogEvent {
    public String eventName;
    public LogEventType eventType = LogEventType.BEHAVIOR_LOG;

    public LogEvent(String str, Map<String, String> map) {
        this.eventName = str;
        this.params = map;
    }

    @Override // com.iap.ac.android.common.log.event.BaseLogEvent
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LogEvent{eventName='");
        sb2.append(this.eventName);
        sb2.append("', params=");
        sb2.append(this.params);
        sb2.append(", bizCode='");
        return a0.b(sb2, this.bizCode, "'}");
    }
}
