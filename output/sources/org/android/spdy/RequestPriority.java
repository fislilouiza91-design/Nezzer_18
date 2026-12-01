package org.android.spdy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum RequestPriority {
    HIGHEST(1),
    HIGH(2),
    MEDIUM(3),
    LOW(4),
    LOWEST(5),
    IDLE(6),
    DEFAULT_PRIORITY(3);

    private int priority;

    RequestPriority(int i12) {
        this.priority = i12;
    }

    public int getPriorityInt() {
        return this.priority;
    }
}
