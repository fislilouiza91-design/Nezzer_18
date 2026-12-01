package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c0 f38590c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i0 f38591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f38592b = new a();

    public class a implements d0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.service.utils.l.a
        public final void a(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-132975134")) {
                iSurgeon.surgeon$dispatch("-132975134", new Object[]{this, str, str2, str3});
            } else {
                com.aliexpress.service.utils.l.f(str, str2, str3);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1145444037")) {
                iSurgeon.surgeon$dispatch("-1145444037", new Object[]{this, str, str2});
            } else {
                com.aliexpress.service.utils.l.k(str, str2);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void c(String str, String str2, Throwable th2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-475419337")) {
                iSurgeon.surgeon$dispatch("-475419337", new Object[]{this, str, str2, th2, objArr});
            } else {
                com.aliexpress.service.utils.l.i(str, str2, th2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void d(String str, String str2, Throwable th2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1217168265")) {
                iSurgeon.surgeon$dispatch("1217168265", new Object[]{this, str, str2, th2, objArr});
            } else {
                com.aliexpress.service.utils.l.b(str, str2, th2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void e(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1899208356")) {
                iSurgeon.surgeon$dispatch("1899208356", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.c(str, str2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void f(String str, Throwable th2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1986256511")) {
                iSurgeon.surgeon$dispatch("1986256511", new Object[]{this, str, th2, objArr});
            } else {
                com.aliexpress.service.utils.l.d(str, th2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void i(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1274359384")) {
                iSurgeon.surgeon$dispatch("-1274359384", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.e(str, str2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void v(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1924778123")) {
                iSurgeon.surgeon$dispatch("-1924778123", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.h(str, str2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void w(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1644428234")) {
                iSurgeon.surgeon$dispatch("-1644428234", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.j(str, str2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void d(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1618858467")) {
                iSurgeon.surgeon$dispatch("1618858467", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.a(str, str2, objArr);
            }
        }

        @Override // com.aliexpress.service.utils.l.a
        public final void e(String str, String str2, Throwable th2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95831896")) {
                iSurgeon.surgeon$dispatch("95831896", new Object[]{this, str, str2, th2, objArr});
            } else {
                com.aliexpress.service.utils.l.g(str, str2, th2, objArr);
            }
        }
    }

    public static void a(Exception exc, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198174030")) {
            iSurgeon.surgeon$dispatch("-1198174030", new Object[]{"Traffic.Traffic", exc, objArr});
            return;
        }
        d0 d0VarD = c().d();
        if (d0VarD != null) {
            d0VarD.f("Traffic.Traffic", exc, objArr);
        }
    }

    public static void b(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284397905")) {
            iSurgeon.surgeon$dispatch("284397905", new Object[]{"Traffic.Traffic", str, objArr});
            return;
        }
        d0 d0VarD = c().d();
        if (d0VarD != null) {
            d0VarD.e("Traffic.Traffic", str, objArr);
        }
    }

    public static c0 c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860390130")) {
            return (c0) iSurgeon.surgeon$dispatch("1860390130", new Object[0]);
        }
        if (f38590c == null) {
            synchronized (c0.class) {
                try {
                    if (f38590c == null) {
                        f38590c = new c0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38590c;
    }

    public static void e(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405797461")) {
            iSurgeon.surgeon$dispatch("1405797461", new Object[]{"Traffic.Traffic", str, objArr});
            return;
        }
        d0 d0VarD = c().d();
        if (d0VarD != null) {
            d0VarD.i("Traffic.Traffic", str, objArr);
        }
    }

    public static void g(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035728611")) {
            iSurgeon.surgeon$dispatch("1035728611", new Object[]{"Traffic.Traffic", str, objArr});
            return;
        }
        d0 d0VarD = c().d();
        if (d0VarD != null) {
            d0VarD.w("Traffic.Traffic", str, objArr);
        }
    }

    public final d0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854261128")) {
            return (d0) iSurgeon.surgeon$dispatch("-1854261128", new Object[]{this});
        }
        i0 i0Var = this.f38591a;
        return i0Var == null ? this.f38592b : i0Var;
    }

    public final void f(i0 i0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684780652")) {
            iSurgeon.surgeon$dispatch("1684780652", new Object[]{this, i0Var});
        } else {
            this.f38591a = i0Var;
        }
    }
}
