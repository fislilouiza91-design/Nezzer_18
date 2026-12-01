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
    public ConcurrentHashMap<K, V> f54368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConcurrentLinkedDeque<K> f54369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ReentrantReadWriteLock f54370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54371d;

    public final Object a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641646227")) {
            return iSurgeon.surgeon$dispatch("641646227", new Object[]{this, str});
        }
        V v12 = this.f54368a.get(str);
        if (v12 == null) {
            return v12;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f54370c;
        reentrantReadWriteLock.readLock().lock();
        ConcurrentLinkedDeque<K> concurrentLinkedDeque = this.f54369b;
        try {
            if (concurrentLinkedDeque.removeLastOccurrence(str)) {
                concurrentLinkedDeque.offer(str);
            }
            return v12;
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
        ReentrantReadWriteLock reentrantReadWriteLock = this.f54370c;
        reentrantReadWriteLock.writeLock().lock();
        ConcurrentHashMap<K, V> concurrentHashMap = this.f54368a;
        try {
            boolean zContainsKey = concurrentHashMap.containsKey(str);
            ConcurrentLinkedDeque<K> concurrentLinkedDeque = this.f54369b;
            if (zContainsKey) {
                concurrentLinkedDeque.removeLastOccurrence(str);
            }
            if (concurrentLinkedDeque.size() == this.f54371d) {
                concurrentHashMap.remove(concurrentLinkedDeque.poll());
            }
            concurrentHashMap.put(str, num);
            concurrentLinkedDeque.offer(str);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
