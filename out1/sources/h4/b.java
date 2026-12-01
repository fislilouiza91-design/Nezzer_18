package h4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap<K, V> f13650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConcurrentLinkedDeque<K> f13651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ReentrantReadWriteLock f13652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13653d;

    public final Object a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641646227")) {
            return iSurgeon.surgeon$dispatch("641646227", new Object[]{this, str});
        }
        V v10 = this.f13650a.get(str);
        if (v10 == null) {
            return v10;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f13652c;
        reentrantReadWriteLock.readLock().lock();
        ConcurrentLinkedDeque<K> concurrentLinkedDeque = this.f13651b;
        try {
            if (concurrentLinkedDeque.removeLastOccurrence(str)) {
                concurrentLinkedDeque.offer(str);
            }
            return v10;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void b(Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795343042")) {
            iSurgeon.surgeon$dispatch("1795343042", new Object[]{this, str, num});
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f13652c;
        reentrantReadWriteLock.writeLock().lock();
        ConcurrentHashMap<K, V> concurrentHashMap = this.f13650a;
        try {
            boolean zContainsKey = concurrentHashMap.containsKey(str);
            ConcurrentLinkedDeque<K> concurrentLinkedDeque = this.f13651b;
            if (zContainsKey) {
                concurrentLinkedDeque.removeLastOccurrence(str);
            }
            if (concurrentLinkedDeque.size() == this.f13653d) {
                concurrentHashMap.remove(concurrentLinkedDeque.poll());
            }
            concurrentHashMap.put(str, num);
            concurrentLinkedDeque.offer(str);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
