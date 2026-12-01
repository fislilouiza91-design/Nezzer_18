package ia0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.business.cpm.AdModel;
import ha0.c;
import ha0.f;
import ha0.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import ka0.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ConcurrentHashMap<String, c> c = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedQueue<String> d = new ConcurrentLinkedQueue<>();
    public String a;
    public AdModel b;

    /* JADX INFO: renamed from: ia0.a$a, reason: collision with other inner class name */
    public final class C0142a implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0142a() {
        }

        @Override // ha0.f
        public final void a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "631998079")) {
                iSurgeon.surgeon$dispatch("631998079", new Object[]{this, str, str2, num, map});
            } else {
                ga0.a.a.a(a.this.b, "business_ad_exposure_temp_failed", num);
            }
        }

        @Override // ha0.f
        public final void b(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-696577397")) {
                iSurgeon.surgeon$dispatch("-696577397", new Object[]{this, str, str2, num, map});
                return;
            }
            ga0.a aVar = ga0.a.a;
            a aVar2 = a.this;
            aVar.a(aVar2.b, "business_ad_exposure_final_fail", num);
            a.c.remove(aVar2.a);
        }

        @Override // ha0.f
        public final void c(@Nullable Object obj, @Nullable Integer num, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1284722280")) {
                iSurgeon.surgeon$dispatch("-1284722280", new Object[]{this, str, obj, num});
                return;
            }
            ConcurrentHashMap<String, c> concurrentHashMap = a.c;
            a aVar = a.this;
            concurrentHashMap.remove(aVar.a);
            ConcurrentLinkedQueue<String> concurrentLinkedQueue = a.d;
            if (concurrentLinkedQueue.size() >= 1000) {
                concurrentLinkedQueue.poll();
            }
            concurrentLinkedQueue.offer(aVar.a);
            ga0.a.a.a(aVar.b, "business_ad_exposure_success", num);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997480390")) {
            iSurgeon.surgeon$dispatch("-1997480390", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1827682293")) {
            iSurgeon2.surgeon$dispatch("1827682293", new Object[]{this});
            return;
        }
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = d;
        String str = this.a;
        boolean zContains = concurrentLinkedQueue.contains(str);
        ga0.a aVar = ga0.a.a;
        if (zContains) {
            e.f("CPMFlow", new Object[]{"cache queue hit, skip"});
            aVar.a(this.b, "business_ad_exposure_duplicated", 0);
            return;
        }
        ConcurrentHashMap<String, c> concurrentHashMap = c;
        c cVar = concurrentHashMap.get(str);
        AdModel adModel = this.b;
        if (cVar != null) {
            cVar.a();
            e.f("CPMFlow", new Object[]{" exist pendingFuture request retry directly, id = " + adModel.getId()});
            return;
        }
        aVar.a(adModel, "business_ad_exposure_start", 0);
        e.f("CPMFlow", new Object[]{" build new request, id = " + adModel.getId()});
        d.a aVar2 = new d.a("mtop.ae.ad.expose.put");
        aVar2.b(adModel.getEurlParamMap());
        aVar2.a("displayFrame", adModel.getDisplayFrame());
        aVar2.a("cachedStatus", adModel.getCachedStatus());
        aVar2.c();
        d dVar = new d(aVar2);
        dVar.i(new C0142a());
        c cVarB = g.a().b(dVar);
        i.b(cVarB, "newFuture");
        concurrentHashMap.put(str, cVarB);
    }
}
