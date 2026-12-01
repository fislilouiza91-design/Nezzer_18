package dr1;

import com.t.u.types.PatchType;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Comparable<d>, e {
    public final a a;
    public final PatchType b;
    public final boolean c;
    public final String d;
    public final c e;

    public static class a implements ThreadFactory {
        public AtomicInteger a;
        public PatchType b;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.b.getKey() + "-thread-" + this.a.incrementAndGet());
        }
    }

    public d(PatchType patchType, c cVar, String str, boolean z) {
        this.e = cVar;
        this.b = patchType;
        this.d = str;
        this.c = z;
        a aVar = new a();
        aVar.a = new AtomicInteger();
        aVar.b = patchType;
        this.a = aVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        return this.b.getPriority() - dVar.b.getPriority();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.b == ((d) obj).b;
    }

    public final int hashCode() {
        PatchType patchType = this.b;
        if (patchType != null) {
            return patchType.hashCode();
        }
        return 0;
    }
}
