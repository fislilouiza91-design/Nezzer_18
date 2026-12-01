package gd0;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.analysis.v3.NetworkAbilitySpanImpl;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.powermsg.model.ReportInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList A;

    @NotNull
    public final ArrayList B;

    @NotNull
    public final ArrayList C;

    @NotNull
    public final LinkedHashMap D;

    @Nullable
    public String E;

    @Nullable
    public Boolean F;

    @Nullable
    public String G;

    @NotNull
    public final LinkedHashMap H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f53607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f53608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f53609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f53610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f53611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f53612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f53613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f53614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f53615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f53616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f53617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f53618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f53619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f53620n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f53621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f53622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f53623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public String f53624r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public Map<String, String> f53625s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public String f53626t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f53627u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public String f53628v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public String f53629w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final ArrayList f53630x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final ArrayList f53631y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final ArrayList f53632z;

    public f(@NotNull String pageName) {
        i.f(pageName, "pageName");
        this.f53607a = pageName;
        this.f53608b = -1L;
        this.f53609c = -1L;
        this.f53610d = -1L;
        this.f53611e = -1L;
        this.f53618l = -1L;
        this.f53619m = -1L;
        this.f53620n = -1L;
        this.f53621o = -1L;
        this.f53622p = -1L;
        this.f53623q = -1L;
        this.f53627u = -1L;
        this.f53630x = new ArrayList();
        this.f53631y = new ArrayList();
        this.f53632z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new LinkedHashMap();
        this.H = new LinkedHashMap();
    }

    public final void A(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521490342")) {
            iSurgeon.surgeon$dispatch("521490342", new Object[]{this, str});
        } else {
            this.f53617k = str;
        }
    }

    public final void B(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331502151")) {
            iSurgeon.surgeon$dispatch("331502151", new Object[]{this, str});
        } else {
            this.f53629w = str;
        }
    }

    public final void C(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645399786")) {
            iSurgeon.surgeon$dispatch("1645399786", new Object[]{this, str});
        } else {
            this.f53614h = str;
        }
    }

    public final void D(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777698871")) {
            iSurgeon.surgeon$dispatch("-1777698871", new Object[]{this, str});
        } else {
            this.E = str;
        }
    }

    public final void E(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032006154")) {
            iSurgeon.surgeon$dispatch("1032006154", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53610d = j12;
        }
    }

    public final void F(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945240699")) {
            iSurgeon.surgeon$dispatch("-1945240699", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53627u = j12;
        }
    }

    public final void G(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8560427")) {
            iSurgeon.surgeon$dispatch("-8560427", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53618l = j12;
        }
    }

    public final void H(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852455590")) {
            iSurgeon.surgeon$dispatch("852455590", new Object[]{this, str});
        } else {
            this.f53613g = str;
        }
    }

    public final void I(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944765804")) {
            iSurgeon.surgeon$dispatch("-1944765804", new Object[]{this, str});
        } else {
            this.f53616j = str;
        }
    }

    public final void J(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323534929")) {
            iSurgeon.surgeon$dispatch("-323534929", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53608b = j12;
        }
    }

    public final void K(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920295738")) {
            iSurgeon.surgeon$dispatch("1920295738", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53609c = j12;
        }
    }

    public final void L(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563086245")) {
            iSurgeon.surgeon$dispatch("-563086245", new Object[]{this, str});
        } else {
            this.f53628v = str;
        }
    }

    public final void M(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739782118")) {
            iSurgeon.surgeon$dispatch("1739782118", new Object[]{this, str});
        } else {
            this.f53624r = str;
        }
    }

    public final void N(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070853445")) {
            iSurgeon.surgeon$dispatch("1070853445", new Object[]{this, str});
        } else {
            this.f53612f = str;
        }
    }

    public final void O(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73337345")) {
            iSurgeon.surgeon$dispatch("-73337345", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53622p = j12;
        }
    }

    public final void P(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617533652")) {
            iSurgeon.surgeon$dispatch("-617533652", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53621o = j12;
        }
    }

    public final void Q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694957833")) {
            iSurgeon.surgeon$dispatch("-694957833", new Object[]{this, str});
        } else {
            this.G = str;
        }
    }

    public final void R(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907896945")) {
            iSurgeon.surgeon$dispatch("-907896945", new Object[]{this, bool});
        } else {
            this.F = bool;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Map<String, String> S() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732734394")) {
            return (Map) iSurgeon.surgeon$dispatch("732734394", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(this.f53608b, "startRequestTime", linkedHashMap);
        b("sendDataSize", this.f53613g, linkedHashMap);
        b("recDataSize", this.f53614h, linkedHashMap);
        b("firstDataRecTime", this.f53615i, linkedHashMap);
        b("shipTo", tg0.e.q().g(), linkedHashMap);
        b(ReportInfo.COL_BTAG, this.f53607a, linkedHashMap);
        b(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, this.f53612f, linkedHashMap);
        b(NetworkAbilitySpanImpl.SERVER_RT, this.f53616j, linkedHashMap);
        a(this.f53619m, "allDataTime", linkedHashMap);
        a(this.f53620n, "bizParseTime", linkedHashMap);
        a(this.f53621o, "uiRenderTime", linkedHashMap);
        b("mtopName", this.f53617k, linkedHashMap);
        b("connectionType", this.f53626t, linkedHashMap);
        b("streamResCallback", this.f53628v, linkedHashMap);
        b("oneWayTime", this.f53629w, linkedHashMap);
        a(this.f53618l, "requestToRenderedTime", linkedHashMap);
        a(this.f53627u, "requestToChunkTime", linkedHashMap);
        b("renderType", this.E, linkedHashMap);
        a(this.f53622p, "TTI", linkedHashMap);
        a(this.f53623q, ProcedureStorage.DEFAULT_SAVE_DIR, linkedHashMap);
        b("subBiz", this.f53624r, linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, String> map = this.f53625s;
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        LinkedHashMap linkedHashMap3 = this.D;
        if (linkedHashMap3 != null) {
            linkedHashMap2.putAll(linkedHashMap3);
        }
        LinkedHashMap linkedHashMap4 = this.H;
        if (linkedHashMap4 != null) {
            linkedHashMap2.putAll(linkedHashMap4);
        }
        ArrayList arrayList = this.C;
        Throwable th2 = null;
        if (arrayList != null) {
            int i12 = 0;
            for (Object obj : arrayList) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    r.l();
                    throw null;
                }
                String str = (String) obj;
                if (i12 == 0) {
                    b("chunkType", str, linkedHashMap2);
                } else {
                    b(i.l(Integer.valueOf(i13), "chunkType"), str, linkedHashMap2);
                }
                i12 = i13;
            }
        }
        if (!linkedHashMap2.isEmpty()) {
            linkedHashMap.put("bizData", JSON.toJSONString(linkedHashMap2));
        }
        ArrayList arrayList2 = this.B;
        if (arrayList2 != null) {
            int i14 = 0;
            for (Object obj2 : arrayList2) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    Throwable th3 = th2;
                    r.l();
                    throw th3;
                }
                Throwable th4 = th2;
                int i16 = i14;
                long jLongValue = ((Number) obj2).longValue();
                if (i16 == 0) {
                    a(jLongValue, "requestToChunkTime", linkedHashMap);
                } else {
                    a(jLongValue, i.l(Integer.valueOf(i15), "requestToChunkTime"), linkedHashMap);
                }
                i14 = i15;
                th2 = th4;
            }
        }
        Throwable th5 = th2;
        ArrayList arrayList3 = this.f53630x;
        if (arrayList3 != null) {
            int i17 = 0;
            for (Object obj3 : arrayList3) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    r.l();
                    throw th5;
                }
                long jLongValue2 = ((Number) obj3).longValue();
                if (i17 == 0) {
                    a(jLongValue2, "bizParseTime", linkedHashMap);
                } else {
                    a(jLongValue2, i.l(Integer.valueOf(i18), "bizParseTime"), linkedHashMap);
                }
                i17 = i18;
            }
        }
        ArrayList arrayList4 = this.f53632z;
        if (arrayList4 != null) {
            int i19 = 0;
            for (Object obj4 : arrayList4) {
                int i22 = i19 + 1;
                if (i19 < 0) {
                    r.l();
                    throw th5;
                }
                long jLongValue3 = ((Number) obj4).longValue();
                if (i19 == 0) {
                    a(jLongValue3, "uiRenderTime", linkedHashMap);
                } else {
                    a(jLongValue3, i.l(Integer.valueOf(i22), "uiRenderTime"), linkedHashMap);
                }
                i19 = i22;
            }
        }
        if (arrayList2 != null && (!arrayList2.isEmpty())) {
            Long l12 = (Long) y.R(arrayList2);
            if (l12 != null) {
                a(l12.longValue(), "allDataTime", linkedHashMap);
            }
            a(((Long) arrayList2.get(0)).longValue() + (arrayList3 == null ? th5 : (Long) arrayList3.get(0)).longValue() + (arrayList4 == null ? th5 : (Long) arrayList4.get(0)).longValue(), "requestToRenderedTime", linkedHashMap);
        }
        return linkedHashMap;
    }

    public final void a(long j12, String str, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651922771")) {
            iSurgeon.surgeon$dispatch("651922771", new Object[]{this, linkedHashMap, str, Long.valueOf(j12)});
        } else if (j12 > 0) {
            linkedHashMap.put(str, String.valueOf(j12));
        }
    }

    public final void b(String str, String str2, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466214117")) {
            iSurgeon.surgeon$dispatch("-466214117", new Object[]{this, linkedHashMap, str, str2});
        } else {
            if (x.e(str2)) {
                return;
            }
            i.c(str2);
            linkedHashMap.put(str, str2);
        }
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "902097163") ? ((Long) iSurgeon.surgeon$dispatch("902097163", new Object[]{this})).longValue() : this.f53619m;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415612350") ? ((Long) iSurgeon.surgeon$dispatch("-1415612350", new Object[]{this})).longValue() : this.f53620n;
    }

    @NotNull
    public final List<Long> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "854084087") ? (List) iSurgeon.surgeon$dispatch("854084087", new Object[]{this}) : this.f53630x;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-382169518") ? ((Long) iSurgeon.surgeon$dispatch("-382169518", new Object[]{this})).longValue() : this.f53611e;
    }

    @NotNull
    public final List<Long> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-917704338") ? (List) iSurgeon.surgeon$dispatch("-917704338", new Object[]{this}) : this.f53631y;
    }

    @NotNull
    public final List<Long> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909956555") ? (List) iSurgeon.surgeon$dispatch("-1909956555", new Object[]{this}) : this.A;
    }

    @NotNull
    public final Map<String, String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-615907474") ? (Map) iSurgeon.surgeon$dispatch("-615907474", new Object[]{this}) : this.H;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991113186") ? ((Long) iSurgeon.surgeon$dispatch("991113186", new Object[]{this})).longValue() : this.f53610d;
    }

    @NotNull
    public final List<Long> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726501766") ? (List) iSurgeon.surgeon$dispatch("-726501766", new Object[]{this}) : this.B;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-178764105") ? ((Long) iSurgeon.surgeon$dispatch("-178764105", new Object[]{this})).longValue() : this.f53618l;
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-907923915") ? ((Long) iSurgeon.surgeon$dispatch("-907923915", new Object[]{this})).longValue() : this.f53608b;
    }

    public final long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-612115278") ? ((Long) iSurgeon.surgeon$dispatch("-612115278", new Object[]{this})).longValue() : this.f53609c;
    }

    @Nullable
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1472154193") ? (String) iSurgeon.surgeon$dispatch("1472154193", new Object[]{this}) : this.f53612f;
    }

    public final long p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306970904") ? ((Long) iSurgeon.surgeon$dispatch("306970904", new Object[]{this})).longValue() : this.f53621o;
    }

    @NotNull
    public final List<Long> q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1343752863") ? (List) iSurgeon.surgeon$dispatch("-1343752863", new Object[]{this}) : this.f53632z;
    }

    @Nullable
    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "40975711") ? (String) iSurgeon.surgeon$dispatch("40975711", new Object[]{this}) : this.G;
    }

    @Nullable
    public final Boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1123661689") ? (Boolean) iSurgeon.surgeon$dispatch("-1123661689", new Object[]{this}) : this.F;
    }

    public final void t(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1179694591")) {
            iSurgeon.surgeon$dispatch("-1179694591", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53619m = j12;
        }
    }

    public final void u(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855170868")) {
            iSurgeon.surgeon$dispatch("1855170868", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53623q = j12;
        }
    }

    public final void v(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370595229")) {
            iSurgeon.surgeon$dispatch("-370595229", new Object[]{this, map});
        } else {
            this.f53625s = map;
        }
    }

    public final void w(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816960322")) {
            iSurgeon.surgeon$dispatch("1816960322", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53620n = j12;
        }
    }

    public final void x(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426754202")) {
            iSurgeon.surgeon$dispatch("426754202", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f53611e = j12;
        }
    }

    public final void y(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948791167")) {
            iSurgeon.surgeon$dispatch("-1948791167", new Object[]{this, str});
        } else {
            this.f53626t = str;
        }
    }

    public final void z(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919197814")) {
            iSurgeon.surgeon$dispatch("919197814", new Object[]{this, str});
        } else {
            this.f53615i = str;
        }
    }
}
