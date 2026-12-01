package gf1;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f53648a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f53649b = new b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f53650a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f53651b;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque f53652a = new ArrayDeque();

        public final a a() {
            a aVar;
            synchronized (this.f53652a) {
                aVar = (a) this.f53652a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        public final void b(a aVar) {
            synchronized (this.f53652a) {
                try {
                    if (this.f53652a.size() < 10) {
                        this.f53652a.offer(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(String str) {
        a aVar;
        synchronized (this) {
            try {
                Object obj = this.f53648a.get(str);
                l.c(obj, "Argument must not be null");
                aVar = (a) obj;
                int i12 = aVar.f53651b;
                if (i12 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f53651b);
                }
                int i13 = i12 - 1;
                aVar.f53651b = i13;
                if (i13 == 0) {
                    a aVar2 = (a) this.f53648a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f53649b.b(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVar.f53650a.unlock();
    }
}
