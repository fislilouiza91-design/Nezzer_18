package com.taobao.metrickit.collector;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultCollectorResult {
    protected final Map<String, ?> eventData;
    private final int eventType;

    public DefaultCollectorResult(int i12, Map<String, ?> map) {
        this.eventType = i12;
        this.eventData = map;
    }

    public boolean containsKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.eventData.containsKey(str);
    }

    public boolean getEventBoolData(String str, boolean z12) {
        if (!TextUtils.isEmpty(str)) {
            Object obj = this.eventData.get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z12;
    }

    public <T> T getEventData(String str, T t7) {
        return TextUtils.isEmpty(str) ? t7 : (T) this.eventData.get(str);
    }

    public float getEventFloatData(String str, float f12) {
        if (!TextUtils.isEmpty(str)) {
            Object obj = this.eventData.get(str);
            if (obj instanceof Float) {
                return ((Float) obj).floatValue();
            }
        }
        return f12;
    }

    public int getEventIntData(String str, int i12) {
        if (!TextUtils.isEmpty(str)) {
            Object obj = this.eventData.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i12;
    }

    public long getEventLongData(String str, long j12) {
        if (!TextUtils.isEmpty(str)) {
            Object obj = this.eventData.get(str);
            if (obj instanceof Long) {
                return ((Long) obj).longValue();
            }
        }
        return j12;
    }

    public String getEventStringData(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Object obj = this.eventData.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public int getEventType() {
        return this.eventType;
    }

    public Map<String, ?> getEventData() {
        return new HashMap(this.eventData);
    }
}
