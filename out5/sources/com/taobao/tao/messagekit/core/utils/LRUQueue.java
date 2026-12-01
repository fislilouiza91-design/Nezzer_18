package com.taobao.tao.messagekit.core.utils;

import java.lang.Comparable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LRUQueue<T extends Comparable<T>> extends LinkedBlockingQueue<T> {
    public LRUQueue(int i) {
        super(i);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public synchronized boolean add(T t) {
        boolean z = false;
        if (t == null) {
            return false;
        }
        try {
            for (T t2 : this) {
                if (t2.compareTo(t) == 0) {
                    remove(t2);
                    z = true;
                    break;
                }
            }
            if (remainingCapacity() <= 0) {
                remove();
            }
            super.add(t);
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }
}
