package com.taobao.tao.messagekit.core.utils;

import java.lang.Comparable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LRUQueue<T extends Comparable<T>> extends LinkedBlockingQueue<T> {
    public LRUQueue(int i12) {
        super(i12);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public synchronized boolean add(T t7) {
        boolean z12 = false;
        if (t7 == null) {
            return false;
        }
        try {
            for (T t12 : this) {
                if (t12.compareTo(t7) == 0) {
                    remove(t12);
                    z12 = true;
                    break;
                }
            }
            if (remainingCapacity() <= 0) {
                remove();
            }
            super.add(t7);
            return z12;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
