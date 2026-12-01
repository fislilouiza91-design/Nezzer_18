package com.aliexpress.android.aesearch.srp.module.perftrack;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import ec.l;
import f10.c;
import gd0.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AtomicInteger p = new AtomicInteger(0);

    @NotNull
    public final g10.a c;
    public long k;
    public boolean l;
    public boolean m;

    @Nullable
    public AERequestPerformanceModel o;

    @NotNull
    public final String d = "__perf_track__";

    @NotNull
    public c e = new c(0);

    @NotNull
    public final LinkedHashMap f = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap g = new LinkedHashMap();

    @NotNull
    public final ConcurrentHashMap<String, f10.a> h = new ConcurrentHashMap<>();

    @NotNull
    public final AtomicInteger i = new AtomicInteger(0);
    public boolean j = true;
    public int n = 1;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g10.a a = new g10.a();

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-698022670")) {
                return (T) iSurgeon.surgeon$dispatch("-698022670", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            if (cls.isAssignableFrom(b.class)) {
                return new b(this.a);
            }
            throw new IllegalArgumentException("Unknown ViewModel class: ".concat(cls.getName()));
        }
    }

    public b(@NotNull g10.a aVar) {
        this.c = aVar;
    }

    public final void P0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222582185")) {
            iSurgeon.surgeon$dispatch("-222582185", new Object[]{this, str});
            return;
        }
        i.f(str, "traceId");
        try {
            AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel("ProductList", str, System.currentTimeMillis() - this.k);
            aERequestPerformanceModel.setCustomBizParams(T0());
            e.a.a().f(aERequestPerformanceModel);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "commitRequestPerformance: " + e.getMessage(), null);
        }
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40604244")) {
            iSurgeon.surgeon$dispatch("-40604244", new Object[]{this});
            return;
        }
        AERequestPerformanceModel aERequestPerformanceModel = this.o;
        if (aERequestPerformanceModel == null) {
            return;
        }
        try {
            aERequestPerformanceModel.setCustomBizParams(T0());
            e.a.a().f(aERequestPerformanceModel);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "commitStreamPerformance: " + e.getMessage(), null);
        } finally {
            this.o = null;
        }
    }

    public final Map<String, String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632262446") ? (Map) iSurgeon.surgeon$dispatch("-1632262446", new Object[]{this}) : i0.k(new Pair[]{new Pair("page", String.valueOf(this.n))});
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1277274080") ? ((Boolean) iSurgeon.surgeon$dispatch("1277274080", new Object[]{this})).booleanValue() : this.j;
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402026863")) {
            iSurgeon.surgeon$dispatch("-402026863", new Object[]{this});
        } else {
            this.e = c.a(this.e, 0L, 0L, 0L, 0L, 0L, System.currentTimeMillis(), 0L, 0L, null, null, 0L, 0L, false, 65503);
        }
    }

    public final void W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156518422")) {
            iSurgeon.surgeon$dispatch("-156518422", new Object[]{this});
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e = c.a(this.e, 0L, 0L, 0L, 0L, jCurrentTimeMillis, 0L, jCurrentTimeMillis, 0L, null, null, 0L, 0L, false, 65455);
        }
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698372138")) {
            iSurgeon.surgeon$dispatch("-698372138", new Object[]{this});
            return;
        }
        try {
            e.a.a().q("ProductList");
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "onBizDataParsed: " + e.getMessage(), null);
        }
    }

    public final void Y0(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249392977")) {
            iSurgeon.surgeon$dispatch("-249392977", new Object[]{this, str, str2});
        } else {
            this.e = c.a(this.e, 0L, System.currentTimeMillis(), 0L, 0L, 0L, 0L, 0L, 0L, str, str2, 0L, 0L, false, 64765);
        }
    }

    public final void Z0(@NotNull String str, long j, long j2, int i, int i2, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313416610")) {
            iSurgeon.surgeon$dispatch("313416610", new Object[]{this, str, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i), Integer.valueOf(i2), str2, str3});
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(str2, "threadName");
        i.f(str3, "renderType");
        g10.a aVar = this.c;
        if (aVar.j(i, i2) || aVar.i(str2)) {
            return;
        }
        ConcurrentHashMap<String, f10.a> concurrentHashMap = this.h;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        int andIncrement = this.i.getAndIncrement();
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("PerfTrack"));
            sb.append(": ");
            sb.append("imageLoaded: index=" + andIncrement + ", url=" + str + ", cost=" + (j2 - j) + "ms");
            System.out.println((Object) sb.toString());
        }
        concurrentHashMap.put(str, new f10.a(str, str3, andIncrement, j, j2, j2 - j));
        if (j2 > this.e.f()) {
            this.e = c.a(this.e, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, j2, 0L, false, 64511);
        }
    }

    public final void a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821253890")) {
            iSurgeon.surgeon$dispatch("-1821253890", new Object[]{this});
        } else {
            this.e = c.a(this.e, 0L, 0L, 0L, System.currentTimeMillis(), 0L, 0L, 0L, 0L, null, null, 0L, 0L, false, 65527);
        }
    }

    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765908759")) {
            iSurgeon.surgeon$dispatch("1765908759", new Object[]{this});
        } else {
            this.e = c.a(this.e, 0L, 0L, System.currentTimeMillis(), 0L, 0L, 0L, 0L, 0L, null, null, 0L, 0L, false, 65531);
        }
    }

    public final void c1(@Nullable Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424460192")) {
            iSurgeon.surgeon$dispatch("-424460192", new Object[]{this, obj, str});
            return;
        }
        i.f(str, "traceId");
        try {
            l lVar = obj instanceof l ? (l) obj : null;
            if (lVar == null) {
                return;
            }
            e eVar = e.a;
            eVar.a().a("ProductList", lVar);
            eVar.a().l("ProductList", str, T0());
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "onReceiveRequest: " + e.getMessage(), null);
        }
    }

    public final void d1(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906315635")) {
            iSurgeon.surgeon$dispatch("-906315635", new Object[]{this, Long.valueOf(j)});
            return;
        }
        c cVarA = c.a(this.e, 0L, 0L, 0L, 0L, 0L, 0L, 0L, j, null, null, 0L, 0L, this.m, 28543);
        this.e = cVarA;
        if (cVarA.l()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-472880481")) {
            iSurgeon2.surgeon$dispatch("-472880481", new Object[]{this});
            return;
        }
        if (this.e.l()) {
            return;
        }
        this.e = c.a(this.e, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 0L, 0L, false, 57343);
        LinkedHashMap linkedHashMap = this.g;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        LinkedHashMap linkedHashMap2 = this.f;
        if (!zIsEmpty) {
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap.clear();
        }
        linkedHashMap2.put("harnessSearch", "true");
        c cVar = this.e;
        g10.a aVar = this.c;
        linkedHashMap2.put("mainReportData", aVar.a(cVar));
        linkedHashMap2.put("other_info", aVar.b(this.e.e()));
        linkedHashMap2.put("searchPageEnterTimes", String.valueOf(p.incrementAndGet()));
        linkedHashMap2.put("renderType", aVar.h(this.e.o()));
        linkedHashMap2.put("TTI", String.valueOf(aVar.f(this.e.j(), this.e.g())));
        linkedHashMap2.put("apm", String.valueOf(aVar.d(this.e.b(), this.e.g())));
        try {
            gd0.a aVarA = e.a.a();
            String str = (String) linkedHashMap2.get("TTI");
            aVarA.n("ProductList", linkedHashMap2, false, null, str != null ? s.i(str) : null);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "recordRendered: " + e.getMessage(), null);
        }
        this.j = false;
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685090868")) {
            iSurgeon.surgeon$dispatch("685090868", new Object[]{this});
            return;
        }
        try {
            e.a.a().p("ProductList", false);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "onRequestStarted: " + e.getMessage(), null);
        }
    }

    public final void f1(@Nullable Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115518916")) {
            iSurgeon.surgeon$dispatch("-115518916", new Object[]{this, obj, str});
            return;
        }
        i.f(str, "traceId");
        this.m = true;
        try {
            l lVar = obj instanceof l ? (l) obj : null;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            e eVar = e.a;
            if (lVar != null) {
                eVar.a().h("ProductList", jCurrentTimeMillis, lVar);
            }
            if (this.l || str.length() <= 0) {
                return;
            }
            this.l = true;
            eVar.a().l("ProductList", str, T0());
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "onStreamChunkReceived: " + e.getMessage(), null);
        }
    }

    public final void g1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640935357")) {
            iSurgeon.surgeon$dispatch("640935357", new Object[]{this, str});
            return;
        }
        i.f(str, "traceId");
        this.m = true;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            AERequestPerformanceModel aERequestPerformanceModel = this.o;
            if (aERequestPerformanceModel == null) {
                aERequestPerformanceModel = new AERequestPerformanceModel("ProductList", str, jCurrentTimeMillis);
                aERequestPerformanceModel.setRequestToChunkTimeList(new ArrayList());
                this.o = aERequestPerformanceModel;
            }
            List<Long> requestToChunkTimeList = aERequestPerformanceModel.getRequestToChunkTimeList();
            if (requestToChunkTimeList != null) {
                requestToChunkTimeList.add(Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "onStreamChunkReceivedNonFirst: " + e.getMessage(), null);
        }
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1804080075") ? (String) iSurgeon.surgeon$dispatch("1804080075", new Object[]{this}) : this.d;
    }

    public final void h1(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946280057")) {
            iSurgeon.surgeon$dispatch("946280057", new Object[]{this, Long.valueOf(j)});
            return;
        }
        c cVarA = c.a(this.e, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 0L, j, false, 63487);
        this.e = cVarA;
        if (cVarA.l()) {
            this.f.put("apm", String.valueOf(this.c.d(j, this.e.g())));
        }
    }

    public final void i1(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135569688")) {
            iSurgeon.surgeon$dispatch("-2135569688", new Object[]{this, Long.valueOf(j)});
        } else {
            this.e = c.a(this.e, j, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 0L, 0L, false, 65534);
        }
    }

    public final void j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938148876")) {
            iSurgeon.surgeon$dispatch("-938148876", new Object[]{this});
        } else {
            this.k = System.currentTimeMillis();
            this.m = false;
        }
    }

    public final void m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424662302")) {
            iSurgeon.surgeon$dispatch("-424662302", new Object[]{this});
            return;
        }
        if (this.e.n()) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        this.e = c.a(this.e, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 0L, 0L, false, 49151);
        ArrayList arrayList = new ArrayList(this.h.values());
        long jF = this.e.f();
        long jG = this.e.g();
        g10.a aVar = this.c;
        linkedHashMap.put("image_finish_render", String.valueOf(aVar.e(jF, jG)));
        linkedHashMap.put("renderParams", aVar.c(arrayList));
        try {
            e.a.a().c();
        } catch (Exception e) {
            qx.a.a.a("ProductList", "srp_send_analysis_error", "sendTrack: " + e.getMessage(), null);
        }
    }

    public final void n1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140458275")) {
            iSurgeon.surgeon$dispatch("-140458275", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.n = i;
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495371384")) {
            iSurgeon.surgeon$dispatch("495371384", new Object[]{this});
            return;
        }
        super.onCleared();
        this.e = new c(0);
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.i.set(0);
        this.j = true;
        this.l = false;
        this.m = false;
        this.k = 0L;
        this.n = 1;
        this.o = null;
    }
}
