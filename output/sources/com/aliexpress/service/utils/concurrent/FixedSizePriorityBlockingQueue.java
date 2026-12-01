package com.aliexpress.service.utils.concurrent;

import com.aliexpress.service.utils.x;
import java.util.Comparator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FixedSizePriorityBlockingQueue<E> extends PriorityBlockingQueue<E> {
    private final int capacity;

    public FixedSizePriorityBlockingQueue(int i12) {
        this(i12, null);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e12) {
        if (size() > this.capacity) {
            poll();
        }
        return super.offer(e12);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(this);
        while (true) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                break;
            }
            sb2.append("," + objPoll.toString());
        }
        String string = sb2.toString();
        return (x.f(string) && string.startsWith(",")) ? string.substring(1) : string;
    }

    public FixedSizePriorityBlockingQueue(int i12, Comparator<? super E> comparator) {
        super(i12, comparator);
        this.capacity = i12;
    }
}
