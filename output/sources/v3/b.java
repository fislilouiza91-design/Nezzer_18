package v3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f71217a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ReentrantReadWriteLock.ReadLock f71218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock.WriteLock f71219c;

    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b3.a f71220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f71221b;

        public a(b3.a aVar, c cVar) {
            this.f71220a = aVar;
            this.f71221b = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            aVar.getClass();
            return 0;
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f71218b = reentrantReadWriteLock.readLock();
        f71219c = reentrantReadWriteLock.writeLock();
    }

    public static void a(b3.a aVar, c cVar) {
        ReentrantReadWriteLock.WriteLock writeLock = f71219c;
        try {
            if (cVar == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            writeLock.lock();
            ArrayList arrayList = f71217a;
            arrayList.add(new a(aVar, cVar));
            Collections.sort(arrayList);
            writeLock.unlock();
        } catch (Throwable th2) {
            writeLock.unlock();
            throw th2;
        }
    }
}
