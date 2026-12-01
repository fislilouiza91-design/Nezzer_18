package ha0;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final g.a a = new g.a();
    public final ConcurrentLinkedQueue<b> b = new ConcurrentLinkedQueue<>();
    public final ConcurrentHashMap<b, ha0.a> c = new ConcurrentHashMap<>();
    public final AtomicInteger d = new AtomicInteger(0);

    public static class a {
        public static final k a = new k();
    }

    public static void c(k kVar, b bVar, boolean z, n nVar) {
        kVar.c.remove(bVar);
        if (nVar.a()) {
            if (z) {
                kVar.m(bVar, null, null);
                return;
            } else {
                kVar.l(bVar, null, null);
                return;
            }
        }
        if (!bVar.h(nVar.a)) {
            if (z) {
                kVar.m(bVar, nVar.a, nVar.b);
                return;
            } else {
                kVar.l(bVar, nVar.a, nVar.b);
                return;
            }
        }
        AtomicInteger atomicInteger = kVar.d;
        if (z) {
            String str = nVar.a;
            Object obj = nVar.c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "944859931")) {
                iSurgeon.surgeon$dispatch("944859931", new Object[]{kVar, bVar, str, obj});
                return;
            }
            com.aliexpress.service.utils.l.a("CPMFlow", "request retry success", new Object[0]);
            atomicInteger.decrementAndGet();
            kVar.e(bVar, str, obj);
            return;
        }
        String str2 = nVar.a;
        Object obj2 = nVar.c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "898670185")) {
            iSurgeon2.surgeon$dispatch("898670185", new Object[]{kVar, bVar, str2, obj2});
            return;
        }
        com.aliexpress.service.utils.l.a("CPMFlow", " send request success", new Object[0]);
        kVar.e(bVar, str2, obj2);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2139862656")) {
            iSurgeon3.surgeon$dispatch("2139862656", new Object[]{kVar});
            return;
        }
        kVar.a.getClass();
        int i = 5 - atomicInteger.get();
        if (i > 0) {
            com.aliexpress.service.utils.l.a("CPMFlow", androidx.appcompat.view.menu.c.a(i, "retry all fail request, availableRetryCount =  "), new Object[0]);
            ArrayList arrayList = new ArrayList();
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                b bVarPoll = kVar.b.poll();
                if (bVarPoll != null) {
                    arrayList.add(bVarPoll);
                }
                i = i2;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                kVar.i((b) it.next(), true);
            }
        }
    }

    public static k j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1777849578") ? (k) iSurgeon.surgeon$dispatch("-1777849578", new Object[0]) : a.a;
    }

    @Override // ha0.g
    public final c b(ka0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703537901")) {
            return (c) iSurgeon.surgeon$dispatch("-703537901", new Object[]{this, dVar});
        }
        if (!dVar.g()) {
            dVar.j(Looper.myLooper());
        }
        return i(dVar, false);
    }

    public final void d(b bVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072110739")) {
            iSurgeon.surgeon$dispatch("-1072110739", new Object[]{this, bVar, str, str2});
        } else if (bVar.a() != null) {
            f(bVar, new com.aliexpress.adc.monitor.f(1, str2, bVar, str));
        }
    }

    public final void e(final b bVar, final String str, final Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985229489")) {
            iSurgeon.surgeon$dispatch("-1985229489", new Object[]{this, bVar, str, obj});
        } else if (bVar.a() != null) {
            f(bVar, new Runnable() { // from class: ha0.j
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar2 = bVar;
                    bVar2.a().c(obj, Integer.valueOf(bVar2.e().a.get()), str);
                }
            });
        }
    }

    public final void f(b bVar, Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179104829")) {
            iSurgeon.surgeon$dispatch("-179104829", new Object[]{this, bVar, runnable});
            return;
        }
        Handler handlerB = bVar.b();
        if (handlerB != null) {
            handlerB.post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void g(b bVar, String str, String str2) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202055149")) {
            iSurgeon.surgeon$dispatch("1202055149", new Object[]{this, bVar, str, str2});
        } else if (bVar.a() != null) {
            f(bVar, new i(bVar, str, str2, i));
        }
    }

    public final void h() {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307795606")) {
            iSurgeon.surgeon$dispatch("307795606", new Object[]{this});
            return;
        }
        ArrayList<b> arrayList = new ArrayList();
        while (true) {
            ConcurrentLinkedQueue<b> concurrentLinkedQueue = this.b;
            int size = concurrentLinkedQueue.size();
            this.a.getClass();
            if (size < 500) {
                break;
            }
            b bVarPoll = concurrentLinkedQueue.poll();
            if (bVarPoll != null) {
                arrayList.add(bVarPoll);
            }
        }
        for (b bVar : arrayList) {
            f(bVar, new s(bVar, i));
        }
    }

    public final c i(b bVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4690696")) {
            return (c) iSurgeon.surgeon$dispatch("-4690696", new Object[]{this, bVar, Boolean.valueOf(z)});
        }
        ha0.a aVarA = e.a(bVar);
        if (bVar == null || bVar.e() == null) {
            return null;
        }
        if (z) {
            bVar.e().a.incrementAndGet();
            this.d.incrementAndGet();
        }
        this.c.put(bVar, aVarA);
        aVarA.a(bVar, new h(this, bVar, z));
        d dVar = new d();
        dVar.a = bVar;
        return dVar;
    }

    public final boolean k(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946738041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("946738041", new Object[]{this, bVar})).booleanValue();
        }
        return bVar.d().a > 0 && bVar.e().a.get() < bVar.d().a;
    }

    public final void l(b bVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877648526")) {
            iSurgeon.surgeon$dispatch("-1877648526", new Object[]{this, bVar, str, str2});
            return;
        }
        if (!k(bVar)) {
            com.aliexpress.service.utils.l.a("CPMFlow", "request error, final fail >>>", new Object[0]);
            d(bVar, str, str2);
            return;
        }
        com.aliexpress.service.utils.l.a("CPMFlow", "request error, temp fail, retry later, cur retry count = " + bVar.e().a, new Object[0]);
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = this.b;
        if (!concurrentLinkedQueue.contains(bVar)) {
            h();
            concurrentLinkedQueue.add(bVar);
        }
        g(bVar, str, str2);
    }

    public final void m(b bVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247433564")) {
            iSurgeon.surgeon$dispatch("-1247433564", new Object[]{this, bVar, str, str2});
            return;
        }
        this.d.decrementAndGet();
        if (!k(bVar)) {
            com.aliexpress.service.utils.l.a("CPMFlow", "request retry error, final fail >>>", new Object[0]);
            d(bVar, str, str2);
            return;
        }
        com.aliexpress.service.utils.l.a("CPMFlow", "request retry error, temp fail, retry later, cur retry count = " + bVar.e().a, new Object[0]);
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = this.b;
        if (!concurrentLinkedQueue.contains(bVar)) {
            h();
            concurrentLinkedQueue.add(bVar);
        }
        g(bVar, str, str2);
    }

    public final void n(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045097377")) {
            iSurgeon.surgeon$dispatch("2045097377", new Object[]{this, bVar});
            return;
        }
        if (bVar != null) {
            ConcurrentLinkedQueue<b> concurrentLinkedQueue = this.b;
            if (concurrentLinkedQueue.contains(bVar) && concurrentLinkedQueue.remove(bVar)) {
                i(bVar, true);
            }
        }
    }
}
