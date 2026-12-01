package com.taobao.message.kit.monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TraceNode<T> {
    public String code;
    public T data;
    public long startTime;

    public TraceNode(String str) {
        this(str, null);
    }

    public TraceNode(String str, T t7) {
        this.code = str;
        this.data = t7;
        this.startTime = System.currentTimeMillis();
    }
}
