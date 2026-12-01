package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements fd0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final h a = new h();
    public static long b = -1;

    @NotNull
    public static final AtomicReference<i> c;

    static {
        new ConcurrentHashMap();
        c = new AtomicReference<>(null);
    }

    public static l g(i iVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251966786")) {
            return (l) iSurgeon.surgeon$dispatch("1251966786", new Object[]{iVar, eVar});
        }
        ke.i.u("pagePerformance", iVar.z());
        return l.a;
    }

    @Override // fd0.b
    public final void a(@Nullable String str, @Nullable ec.l lVar) {
        Long lI;
        Long lI2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624267")) {
            iSurgeon.surgeon$dispatch("1624267", new Object[]{this, str, lVar});
            return;
        }
        if (str != null) {
            i iVar = a.h().get();
            if (!x.a(str, iVar == null ? null : iVar.e())) {
                return;
            }
        }
        i iVar2 = c.get();
        if (iVar2 != null && iVar2.f() < 0) {
            iVar2.u(k.a.a());
            if (lVar == null) {
                return;
            }
            iVar2.w(lVar.f);
            String str2 = lVar.t;
            long jLongValue = -1;
            iVar2.s((str2 == null || (lI = s.i(str2)) == null) ? -1L : lI.longValue());
            String str3 = lVar.u;
            if (str3 != null && (lI2 = s.i(str3)) != null) {
                jLongValue = lI2.longValue();
            }
            iVar2.t(jLongValue);
            iVar2.p(lVar.q);
            iVar2.o(lVar.r);
            iVar2.i(lVar.s);
            String str4 = lVar.n;
            String str5 = InitSecurityBridge.BLANK_STRING;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            iVar2.n(str4);
            String str6 = lVar.o;
            if (str6 == null) {
                str6 = InitSecurityBridge.BLANK_STRING;
            }
            iVar2.q(str6);
            String str7 = lVar.p;
            if (str7 != null) {
                str5 = str7;
            }
            iVar2.r(str5);
        }
    }

    @Override // fd0.b
    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178451440")) {
            iSurgeon.surgeon$dispatch("-1178451440", new Object[]{this, str, null});
            return;
        }
        i iVar = c.get();
        if (iVar != null && iVar.h() < 0) {
            iVar.y(k.a.a());
            iVar.x(a.a.a());
        }
    }

    @Override // fd0.b
    public final void c(@Nullable String str) {
        i iVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172095698")) {
            iSurgeon.surgeon$dispatch("1172095698", new Object[]{this, str});
            return;
        }
        i iVar2 = a.h().get();
        if (x.a(str, iVar2 == null ? null : iVar2.e()) && (iVar = c.get()) != null && iVar.c() < 0) {
            iVar.i(k.a.a());
        }
    }

    @Override // fd0.b
    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335908642")) {
            iSurgeon.surgeon$dispatch("-1335908642", new Object[]{this, str});
            return;
        }
        h hVar = a;
        if (str != null) {
            i iVar = hVar.h().get();
            if (!x.a(str, iVar == null ? null : iVar.e())) {
                return;
            }
        }
        i andSet = c.getAndSet(null);
        if (andSet != null) {
            andSet.l(k.a.a());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "644927074")) {
                iSurgeon2.surgeon$dispatch("644927074", new Object[]{hVar, andSet});
            } else {
                d61.e.b().b(new g(andSet, 0));
            }
            com.aliexpress.service.utils.l.a("PageMonitor", kotlin.jvm.internal.i.l(andSet.e(), "PageListener: onTrackPagePerfData: "), new Object[0]);
        }
        com.aliexpress.service.utils.l.a("PageMonitor", kotlin.jvm.internal.i.l(andSet.e(), "PageListener: onPageLeave: "), new Object[0]);
    }

    @Override // fd0.b
    public final void e(@NotNull ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195283008")) {
            iSurgeon.surgeon$dispatch("1195283008", new Object[]{this, fVar});
            return;
        }
        String canonicalName = fVar.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "invalidPage";
        }
        String page = fVar.getPage();
        if (page == null) {
            page = "Page_Unknown";
        }
        i iVar = new i(canonicalName, page, b);
        k kVar = k.a;
        iVar.m(kVar.a());
        i andSet = c.getAndSet(iVar);
        if (andSet != null) {
            if (andSet.d() <= 0) {
                andSet.l(kVar.a());
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "644927074")) {
                iSurgeon2.surgeon$dispatch("644927074", new Object[]{this, andSet});
            } else {
                d61.e.b().b(new g(andSet, 0));
            }
        }
        com.aliexpress.service.utils.l.a("PageMonitor", kotlin.jvm.internal.i.l(fVar.getClass().getCanonicalName(), "PageListener: onPageCreate: "), new Object[0]);
    }

    @Override // fd0.b
    public final void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771071130")) {
            iSurgeon.surgeon$dispatch("-1771071130", new Object[]{this, str});
            return;
        }
        if (str != null) {
            i iVar = a.h().get();
            if (!x.a(str, iVar == null ? null : iVar.e())) {
                return;
            }
        }
        i iVar2 = c.get();
        if (iVar2 != null && iVar2.g() < 0) {
            iVar2.v(k.a.a());
        }
    }

    @NotNull
    public final AtomicReference<i> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-318711908") ? (AtomicReference) iSurgeon.surgeon$dispatch("-318711908", new Object[]{this}) : c;
    }

    public final void i(int i, long j, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836625714")) {
            iSurgeon.surgeon$dispatch("1836625714", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        AtomicReference<i> atomicReference = c;
        i iVar = atomicReference.get();
        if (iVar != null && x.a(iVar.e(), str)) {
            k kVar = k.a;
            h hVar = a;
            if (i == 2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-209615159")) {
                    iSurgeon2.surgeon$dispatch("-209615159", new Object[]{hVar});
                    return;
                }
                i iVar2 = atomicReference.get();
                if (iVar2 == null) {
                    return;
                }
                iVar2.j(kVar.a());
                return;
            }
            if (i != 3) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "827538026")) {
                iSurgeon3.surgeon$dispatch("827538026", new Object[]{hVar});
                return;
            }
            i iVar3 = atomicReference.get();
            if (iVar3 == null) {
                return;
            }
            iVar3.k(kVar.a());
        }
    }

    public final void j(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-411865320")) {
            iSurgeon.surgeon$dispatch("-411865320", new Object[]{this, Long.valueOf(j)});
        } else {
            b = j;
        }
    }
}
