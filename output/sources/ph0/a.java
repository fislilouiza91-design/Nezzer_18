package ph0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f65710c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0854a f65711a = new C0854a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0854a f65712b = new C0854a();

    /* JADX INFO: renamed from: ph0.a$a, reason: collision with other inner class name */
    public class C0854a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f65713a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f65714b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65715c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65716d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f65717e = -1;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-861602486") ? ((Long) iSurgeon.surgeon$dispatch("-861602486", new Object[]{this})).longValue() : this.f65717e;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1609131797") ? ((Integer) iSurgeon.surgeon$dispatch("-1609131797", new Object[]{this})).intValue() : this.f65716d;
        }

        public final float c() {
            int i12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1932582706")) {
                return ((Float) iSurgeon.surgeon$dispatch("1932582706", new Object[]{this})).floatValue();
            }
            int i13 = this.f65715c;
            if (i13 <= 0 || (i12 = this.f65716d) < 0) {
                return -1.0f;
            }
            return i12 / (i13 * 1.0f);
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1007192820")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1007192820", new Object[]{this})).longValue();
            }
            long j12 = this.f65713a;
            if (j12 < 0) {
                return -1L;
            }
            long j13 = this.f65714b;
            if (j13 >= 0) {
                return j13 - j12;
            }
            return -1L;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-166762889") ? ((Integer) iSurgeon.surgeon$dispatch("-166762889", new Object[]{this})).intValue() : this.f65715c;
        }

        public final void f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582346478")) {
                iSurgeon.surgeon$dispatch("-582346478", new Object[]{this});
            } else {
                this.f65716d++;
            }
        }

        public final void g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "860022430")) {
                iSurgeon.surgeon$dispatch("860022430", new Object[]{this});
            } else {
                this.f65715c++;
            }
        }

        public final void h(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811396922")) {
                iSurgeon.surgeon$dispatch("1811396922", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f65717e = j12;
            }
        }

        public final void i(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-236584479")) {
                iSurgeon.surgeon$dispatch("-236584479", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f65714b = j12;
            }
        }

        public final void j(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1778997108")) {
                iSurgeon.surgeon$dispatch("-1778997108", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f65713a = j12;
            }
        }
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627479402")) {
            return (a) iSurgeon.surgeon$dispatch("627479402", new Object[0]);
        }
        if (f65710c == null) {
            synchronized (a.class) {
                try {
                    if (f65710c == null) {
                        f65710c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65710c;
    }

    public final C0854a a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479346573")) {
            return (C0854a) iSurgeon.surgeon$dispatch("-1479346573", new Object[]{this, Boolean.valueOf(z12)});
        }
        if (z12) {
            return c();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-286461364") ? (C0854a) iSurgeon2.surgeon$dispatch("-286461364", new Object[]{this}) : this.f65711a;
    }

    public final C0854a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-564681541") ? (C0854a) iSurgeon.surgeon$dispatch("-564681541", new Object[]{this}) : this.f65712b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720195334")) {
            iSurgeon.surgeon$dispatch("1720195334", new Object[]{this, Boolean.TRUE});
        }
    }
}
