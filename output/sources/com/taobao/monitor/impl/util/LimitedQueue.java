package com.taobao.monitor.impl.util;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LimitedQueue<E> extends ConcurrentLinkedQueue<E> {
    private static final long serialVersionUID = 1;
    private final int limit;
    private final Object lock = new Object();

    public LimitedQueue(int i12) {
        this.limit = i12;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e12) {
        synchronized (this.lock) {
            try {
                super.add(e12);
                while (size() > this.limit) {
                    super.remove();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        synchronized (this.lock) {
            super.clear();
        }
    }
}
