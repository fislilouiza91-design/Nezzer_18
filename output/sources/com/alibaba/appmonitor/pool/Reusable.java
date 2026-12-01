package com.alibaba.appmonitor.pool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface Reusable {
    void clean();

    void fill(Object... objArr);
}
