package d61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f50923c = new a(-1, true);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f50924d = new a(0, true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f50925e = new a(1, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50927b;

        public a(int i12, boolean z12) {
            this.f50926a = i12;
            this.f50927b = z12;
        }
    }

    public static class b<T> implements f.d<T>, Comparable<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AtomicLong f50928e = new AtomicLong(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f.a<T> f50929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f50931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f50932d = f50928e.getAndIncrement();

        public b(f.a<T> aVar, int i12, boolean z12) {
            this.f50929a = aVar;
            this.f50930b = i12;
            this.f50931c = z12;
        }

        @Override // d61.f.d
        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811739517")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1811739517", new Object[]{this})).intValue();
            }
            f.a<T> aVar = this.f50929a;
            if (aVar instanceof f.d) {
                return ((f.d) aVar).b();
            }
            return 1;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int i12 = 1;
            b bVar2 = bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-640367511")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-640367511", new Object[]{this, bVar2})).intValue();
            }
            int i13 = bVar2.f50930b;
            int i14 = this.f50930b;
            if (i14 > i13) {
                return -1;
            }
            if (i14 < i13) {
                return 1;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "730669135")) {
                return ((Integer) iSurgeon2.surgeon$dispatch("730669135", new Object[]{this, bVar2})).intValue();
            }
            long j12 = bVar2.f50932d;
            long j13 = this.f50932d;
            if (j13 < j12) {
                i12 = -1;
            } else if (j13 <= j12) {
                i12 = 0;
            }
            return this.f50931c ? i12 : -i12;
        }

        @Override // d61.f.a
        public final T run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "738400882") ? (T) iSurgeon.surgeon$dispatch("738400882", new Object[]{this, bVar}) : this.f50929a.run(bVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        int i12 = f.f50935d;
        this("priority-thread-pool", i12 + 1, i12 + 1);
    }

    @Override // d61.f
    public final <T> d61.a<T> a(f.a<T> aVar, d61.b<T> bVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-344042377") ? (d61.a) iSurgeon.surgeon$dispatch("-344042377", new Object[]{this, aVar, bVar, Boolean.TRUE}) : d(aVar, bVar, a.f50924d, true);
    }

    public final <T> d61.a<T> b(f.a<T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60074377") ? (d61.a) iSurgeon.surgeon$dispatch("60074377", new Object[]{this, aVar}) : c(aVar, null, null);
    }

    public final <T> d61.a<T> c(f.a<T> aVar, d61.b<T> bVar, a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1365840390") ? (d61.a) iSurgeon.surgeon$dispatch("1365840390", new Object[]{this, aVar, bVar, aVar2}) : d(aVar, bVar, aVar2, false);
    }

    public final <T> d61.a<T> d(f.a<T> aVar, d61.b<T> bVar, a aVar2, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780596702")) {
            return (d61.a) iSurgeon.surgeon$dispatch("-780596702", new Object[]{this, aVar, bVar, aVar2, Boolean.valueOf(z12)});
        }
        if (aVar2 == null) {
            aVar2 = a.f50924d;
        }
        return super.a(new b(aVar, aVar2.f50926a, aVar2.f50927b), bVar, z12);
    }

    public final void e(f.a aVar, d61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391023855")) {
        } else {
            c(aVar, bVar, null);
        }
    }

    public final void f(f.a aVar, a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698831486")) {
        } else {
            c(aVar, null, aVar2);
        }
    }

    public d(String str, int i12, int i13) {
        super(str, i12, i13, new PriorityBlockingQueue());
    }
}
