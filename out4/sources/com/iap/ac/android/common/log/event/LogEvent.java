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
        StringBuilder sb = new StringBuilder("LogEvent{eventName='");
        sb.append(this.eventName);
        sb.append("', params=");
        sb.append(this.params);
        sb.append(", bizCode='");
        return a0.b(sb, this.bizCode, "'}");
    }
}
