package anet.channel.detect;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LimitedQueue<E> extends ConcurrentLinkedQueue<E> {
    private static final long serialVersionUID = 6883081710692451520L;
    private int limit;

    public LimitedQueue(int i12) {
        this.limit = i12;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e12) {
        boolean zAdd = super.add(e12);
        while (zAdd && size() > this.limit) {
            super.remove();
        }
        return zAdd;
    }
}
