package com.taobao.metrickit.collector.memory.leak;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class KeyedWeakReference extends WeakReference<Object> {
    private final String classStr;
    private final String tag;
    private final long watchUptimeMillis;

    public KeyedWeakReference(@NonNull Object obj, @NonNull String str, long j12) {
        super(obj);
        this.tag = str;
        this.watchUptimeMillis = j12;
        this.classStr = obj.toString();
    }

    public String getClassStr() {
        return this.classStr;
    }

    public String getTag() {
        return this.tag;
    }

    public long getWatchUptimeMillis() {
        return this.watchUptimeMillis;
    }

    public String toString() {
        return this.classStr + "^^" + this.tag + "^^" + this.watchUptimeMillis;
    }
}
