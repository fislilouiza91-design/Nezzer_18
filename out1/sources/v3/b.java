package v3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f16576a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ReentrantReadWriteLock.ReadLock f16577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock.WriteLock f16578c;

    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b3.a f16579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f16580b;

        public a(b3.a aVar, c cVar) {
            this.f16579a = aVar;
            this.f16580b = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            aVar.getClass();
            return 0;
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f16577b = reentrantReadWriteLock.readLock();
        f16578c = reentrantReadWriteLock.writeLock();
    }

    public static void a(b3.a aVar, c cVar) {
        ReentrantReadWriteLock.WriteLock writeLock = f16578c;
        try {
            if (cVar == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            writeLock.lock();
            ArrayList arrayList = f16576a;
            arrayList.add(new a(aVar, cVar));
            Collections.sort(arrayList);
            writeLock.unlock();
        } catch (Throwable th2) {
            writeLock.unlock();
            throw th2;
        }
    }
}
