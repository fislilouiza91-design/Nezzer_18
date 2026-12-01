package ek;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f52255a = new a();
    }

    public static class b<T> implements f.c<T>, Comparable<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final AtomicLong f52256c = new AtomicLong(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f.a<T> f52257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52258b = f52256c.getAndIncrement();

        public b(f.a aVar) {
            this.f52257a = aVar;
        }

        @Override // ek.f.a
        public final Object a(f.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1847707621") ? iSurgeon.surgeon$dispatch("-1847707621", new Object[]{this, dVar}) : this.f52257a.a(dVar);
        }

        @Override // ek.f.c
        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-98070122")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-98070122", new Object[]{this})).intValue();
            }
            f.a<T> aVar = this.f52257a;
            if (aVar instanceof f.c) {
                return ((f.c) aVar).b();
            }
            return 1;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-332775480")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-332775480", new Object[]{this, bVar2})).intValue();
            }
            bVar2.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-66503600")) {
                return ((Integer) iSurgeon2.surgeon$dispatch("-66503600", new Object[]{this, bVar2})).intValue();
            }
            long j12 = bVar2.f52258b;
            long j13 = this.f52258b;
            if (j13 < j12) {
                return -1;
            }
            return j13 > j12 ? 1 : 0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        int i12 = f.f52260d + 1;
        super(i12, i12, new PriorityBlockingQueue());
    }

    @Override // ek.f
    public final <T> ek.a<T> a(f.a<T> aVar, ek.b<T> bVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413615288") ? (ek.a) iSurgeon.surgeon$dispatch("-413615288", new Object[]{this, aVar, bVar, Boolean.TRUE}) : b(aVar, bVar, a.f52255a, true);
    }

    public final <T> ek.a<T> b(f.a<T> aVar, ek.b<T> bVar, a aVar2, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959222949") ? (ek.a) iSurgeon.surgeon$dispatch("-959222949", new Object[]{this, aVar, bVar, aVar2, Boolean.valueOf(z12)}) : super.a(new b(aVar), bVar, z12);
    }

    public final void c(com.alibaba.global.payment.sdk.front.repo.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925151756")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2119019459")) {
        } else {
            b(aVar, null, null, false);
        }
    }
}
