package dr1;

import com.t.u.types.PatchType;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Comparable<d>, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f51534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PatchType f51535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f51538e;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AtomicInteger f51539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PatchType f51540b;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f51540b.getKey() + "-thread-" + this.f51539a.incrementAndGet());
        }
    }

    public d(PatchType patchType, c cVar, String str, boolean z12) {
        this.f51538e = cVar;
        this.f51535b = patchType;
        this.f51537d = str;
        this.f51536c = z12;
        a aVar = new a();
        aVar.f51539a = new AtomicInteger();
        aVar.f51540b = patchType;
        this.f51534a = aVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        return this.f51535b.getPriority() - dVar.f51535b.getPriority();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f51535b == ((d) obj).f51535b;
    }

    public final int hashCode() {
        PatchType patchType = this.f51535b;
        if (patchType != null) {
            return patchType.hashCode();
        }
        return 0;
    }
}
