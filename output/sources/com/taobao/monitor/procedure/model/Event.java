package com.taobao.monitor.procedure.model;

import androidx.appcompat.view.menu.a;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Event {
    private final String name;
    private Map<String, Object> properties;
    private final long timestamp;

    public Event(String str, Map<String, Object> map) {
        this(str, System.currentTimeMillis());
        this.properties = map;
    }

    public String name() {
        return this.name;
    }

    public Map<String, Object> properties() {
        return this.properties;
    }

    public Event setProperties(Map<String, Object> map) {
        this.properties = map;
        return this;
    }

    public long timestamp() {
        return this.timestamp;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Event{name='");
        sb2.append(this.name);
        sb2.append("', timestamp=");
        return a.b(sb2, this.timestamp, '}');
    }

    public Event(String str, long j12) {
        this.name = str;
        this.timestamp = j12;
    }
}
