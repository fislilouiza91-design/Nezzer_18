package com.taobao.tcommon.core;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Pool<T> {
    T offer();

    boolean recycle(T t7);
}
