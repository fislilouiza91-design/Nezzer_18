package anet.channel.detect;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LimitedQueue<E> extends ConcurrentLinkedQueue<E> {
    private static final long serialVersionUID = 6883081710692451520L;
    private int limit;

    public LimitedQueue(int i10) {
        this.limit = i10;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e10) {
        boolean zAdd = super.add(e10);
        while (zAdd && size() > this.limit) {
            super.remove();
        }
        return zAdd;
    }
}
