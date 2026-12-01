package com.taobao.rxm.schedule;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ScheduleResultWrapper<OUT> {
    public int consumeType;
    public boolean isLast;
    public OUT newResult;
    public float progress;
    public Throwable throwable;

    public ScheduleResultWrapper(int i12, boolean z12) {
        this.consumeType = i12;
        this.isLast = z12;
    }

    public String toString() {
        return "type:" + this.consumeType + ",isLast:" + this.isLast;
    }
}
