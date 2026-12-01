package y9;

import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager;
import com.alibaba.aliexpress.android.search.core.net.datasource.page.Pager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ke.f;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b<T extends w9.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u9.b f17254e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public ia.b f17259j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference<f> f17263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ea.a f17264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ConcurrentHashMap<String, JSONObject> f17265p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pager f17251b = new Pager();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17252c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17253d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17255f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17256g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17257h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17258i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17260k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17261l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f17262m = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final da.d f17250a = x();

    public class a implements ba.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f17267b;

        public a(boolean z10, c cVar) {
            this.f17266a = z10;
            this.f17267b = cVar;
        }

        @Override // ba.e
        public final void a(@NonNull JSONObject jSONObject, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1081059440")) {
                iSurgeon.surgeon$dispatch("1081059440", new Object[]{this, jSONObject, str});
                return;
            }
            b bVar = b.this;
            if (jSONObject != null) {
                jSONObject.put("isNew", (Object) Boolean.valueOf(this.f17266a));
                jSONObject.put("isCache", (Object) Boolean.valueOf(bVar.n(this.f17267b)));
            }
            bVar.L(jSONObject, str);
        }

        @Override // ba.e
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1172656675")) {
                iSurgeon.surgeon$dispatch("-1172656675", new Object[]{this});
                return;
            }
            b bVar = b.this;
            bVar.f17252c = false;
            bVar.f17258i = false;
            u9.b bVar2 = bVar.f17254e;
            if (bVar2 != null) {
                bVar2.onFinish();
            }
        }
    }

    /* JADX INFO: renamed from: y9.b$b, reason: collision with other inner class name */
    public class C0233b implements ba.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f17270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.alibaba.aliexpress.android.search.recommend.core.b f17271c;

        public C0233b(com.alibaba.aliexpress.android.search.recommend.core.b bVar, boolean z10, c cVar) {
            this.f17271c = bVar;
            this.f17269a = z10;
            this.f17270b = cVar;
        }

        @Override // ba.e
        public final void a(@NonNull JSONObject jSONObject, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-605120398")) {
                iSurgeon.surgeon$dispatch("-605120398", new Object[]{this, jSONObject, str});
                return;
            }
            com.alibaba.aliexpress.android.search.recommend.core.b bVar = this.f17271c;
            if (jSONObject != null) {
                jSONObject.put("isNew", (Object) Boolean.valueOf(this.f17269a));
                jSONObject.put("isCache", (Object) Boolean.valueOf(bVar.n(this.f17270b)));
            }
            bVar.L(jSONObject, str);
        }

        @Override // ba.e
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2111193371")) {
                iSurgeon.surgeon$dispatch("2111193371", new Object[]{this});
                return;
            }
            com.alibaba.aliexpress.android.search.recommend.core.b bVar = this.f17271c;
            bVar.f17252c = false;
            bVar.f17258i = false;
        }
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f17272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f17273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final JSONObject f17274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f17275d = false;

        public static class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f17276a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f17277b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public JSONObject f17278c;

            public final c a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "572450507") ? (c) iSurgeon.surgeon$dispatch("572450507", new Object[]{this}) : new c(this);
            }

            public final a b(boolean z10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "176643381")) {
                    return (a) iSurgeon.surgeon$dispatch("176643381", new Object[]{this, Boolean.valueOf(z10)});
                }
                this.f17276a = z10;
                return this;
            }

            public final a c(JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-749807112")) {
                    return (a) iSurgeon.surgeon$dispatch("-749807112", new Object[]{this, jSONObject});
                }
                this.f17278c = jSONObject;
                return this;
            }

            public final a d() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1549605730")) {
                    return (a) iSurgeon.surgeon$dispatch("1549605730", new Object[]{this, Boolean.TRUE});
                }
                this.f17277b = true;
                return this;
            }
        }

        public c(a aVar) {
            this.f17272a = aVar.f17276a;
            this.f17273b = aVar.f17277b;
            this.f17274c = aVar.f17278c;
        }

        public static a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1904784394") ? (a) iSurgeon.surgeon$dispatch("1904784394", new Object[0]) : new a();
        }

        public static c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-913934505") ? (c) iSurgeon.surgeon$dispatch("-913934505", new Object[0]) : a().b(true).d().a();
        }

        public static c c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1877532283") ? (c) iSurgeon.surgeon$dispatch("1877532283", new Object[0]) : a().b(true).a();
        }

        public static c d(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1859054189") ? (c) iSurgeon.surgeon$dispatch("-1859054189", new Object[]{jSONObject}) : a().b(true).c(jSONObject).a();
        }

        public static c e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-842290741") ? (c) iSurgeon.surgeon$dispatch("-842290741", new Object[0]) : a().b(false).a();
        }
    }

    public final void A(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73137150")) {
            iSurgeon.surgeon$dispatch("-73137150", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject != null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("pageInfo");
            if (jSONObject2 != null) {
                this.f17256g = jSONObject2.getString("streamId");
                this.f17257h = jSONObject2.getString("researched");
            }
            z();
        }
    }

    public final void B(JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525787550")) {
            iSurgeon.surgeon$dispatch("-1525787550", new Object[]{this, jSONObject, str});
            return;
        }
        if ((za.b.f17439a.c() && jSONObject == null) || str == null) {
            return;
        }
        if (this.f17265p == null) {
            this.f17265p = new ConcurrentHashMap<>();
        }
        this.f17265p.put(str, jSONObject);
    }

    public boolean C(final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099554916")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1099554916", new Object[]{this, cVar})).booleanValue();
        }
        final boolean z10 = cVar.f17272a;
        this.f17253d = z10;
        boolean z11 = cVar.f17273b;
        if (this.f17252c) {
            return false;
        }
        this.f17252c = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final ea.a aVar = new ea.a();
        u();
        aVar.f13090b = jCurrentTimeMillis;
        final boolean z12 = z11 && this.f17259j != null;
        y(cVar);
        final Map<String, String> mapA = a();
        if (this.f17251b.getCurrentPage() == 0) {
            mapA.remove("pageMaxPrice");
            mapA.remove("pageMinPrice");
        }
        if (this.f17260k && ya.a.f17282a.d()) {
            h(cVar, mapA, this.f17250a, aVar, this.f17259j, new a(z10, cVar));
            return true;
        }
        ab.c.f106a.a(new Runnable() { // from class: y9.a
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f17244a;
                boolean z13 = z10;
                boolean z14 = z12;
                b.c cVar2 = cVar;
                Map map = mapA;
                ea.a aVar2 = aVar;
                bVar.J(z13, z14);
                if (bVar.f17260k) {
                    bVar.h(cVar2, map, bVar.f17250a, aVar2, bVar.f17259j, new c(bVar, z13, cVar2));
                } else {
                    JSONObject jSONObjectG = bVar.g(cVar2, map, bVar.f17250a, aVar2, bVar.f17259j);
                    if (jSONObjectG != null) {
                        jSONObjectG.put("isNew", (Object) Boolean.valueOf(z13));
                        jSONObjectG.put("isCache", (Object) Boolean.valueOf(bVar.n(cVar2)));
                    }
                    aVar2.f13091c = System.currentTimeMillis() - aVar2.f13090b;
                    if (!bVar.n(cVar2) || bVar.f17259j == null) {
                        bVar.I(jSONObjectG);
                    } else {
                        bVar.K(jSONObjectG);
                    }
                    bVar.f17252c = false;
                    bVar.f17258i = false;
                }
                if (bVar.f17264o == null && bVar.o() != null && bVar.o().isSuccess()) {
                    bVar.f17264o = aVar2;
                }
            }
        });
        return true;
    }

    public final void D(@Nullable ia.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180831697")) {
            iSurgeon.surgeon$dispatch("-1180831697", new Object[]{this, bVar});
        } else {
            this.f17259j = bVar;
        }
    }

    public final void E(u9.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848932633")) {
            iSurgeon.surgeon$dispatch("1848932633", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1482382555")) {
            iSurgeon2.surgeon$dispatch("1482382555", new Object[]{this, bVar, Boolean.FALSE});
            return;
        }
        if (!w()) {
            this.f17254e = bVar;
        }
        za.b.f17439a.c();
    }

    public final void F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352721034")) {
            iSurgeon.surgeon$dispatch("352721034", new Object[]{this});
        } else {
            this.f17251b.increasePage();
        }
    }

    public final void G(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19516951")) {
            iSurgeon.surgeon$dispatch("-19516951", new Object[]{this, fVar});
        } else {
            this.f17263n = new WeakReference<>(fVar);
        }
    }

    public final void H(c cVar) {
        b<T> bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669024965")) {
            iSurgeon.surgeon$dispatch("1669024965", new Object[]{this, cVar});
            return;
        }
        boolean z10 = cVar.f17272a;
        this.f17253d = z10;
        boolean z11 = cVar.f17273b;
        if (this.f17252c) {
            return;
        }
        this.f17252c = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ea.a aVar = new ea.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVar.f13089a = InstrumentAPI.support(iSurgeon2, "-2016231832") ? (String) iSurgeon2.surgeon$dispatch("-2016231832", new Object[]{this}) : null;
        u();
        aVar.f13090b = jCurrentTimeMillis;
        boolean z12 = z11 && this.f17259j != null;
        y(cVar);
        Map<String, String> mapA = a();
        J(z10, z12);
        if (this.f17260k) {
            bVar = this;
            bVar.h(cVar, mapA, this.f17250a, aVar, this.f17259j, new C0233b((com.alibaba.aliexpress.android.search.recommend.core.b) this, z10, cVar));
        } else {
            bVar = this;
            JSONObject jSONObjectG = bVar.g(cVar, mapA, bVar.f17250a, aVar, bVar.f17259j);
            if (jSONObjectG != null) {
                jSONObjectG.put("isNew", (Object) Boolean.valueOf(z10));
                jSONObjectG.put("isCache", (Object) Boolean.valueOf(n(cVar)));
            }
            aVar.f13091c = System.currentTimeMillis() - aVar.f13090b;
            if (!n(cVar) || bVar.f17259j == null) {
                I(jSONObjectG);
            } else {
                K(jSONObjectG);
            }
            bVar.f17252c = false;
        }
        if (bVar.f17264o == null) {
            ia.c cVar2 = (ia.c) bVar;
            if (cVar2.o() == null || !cVar2.o().isSuccess()) {
                return;
            }
            bVar.f17264o = aVar;
        }
    }

    public final void I(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529007336")) {
            iSurgeon.surgeon$dispatch("-1529007336", new Object[]{this, jSONObject});
            return;
        }
        u9.b bVar = this.f17254e;
        if (bVar != null) {
            bVar.b(jSONObject, false, null, false);
        } else {
            B(jSONObject, null);
        }
        A(jSONObject);
    }

    public final void J(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149881719")) {
            iSurgeon.surgeon$dispatch("1149881719", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
        }
    }

    public final void K(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070939628")) {
            iSurgeon.surgeon$dispatch("-2070939628", new Object[]{this, jSONObject});
            return;
        }
        u9.b bVar = this.f17254e;
        if (bVar != null) {
            bVar.b(jSONObject, false, null, true);
        }
        A(jSONObject);
    }

    public final void L(JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9974298")) {
            iSurgeon.surgeon$dispatch("-9974298", new Object[]{this, jSONObject, Boolean.TRUE, str});
            return;
        }
        u9.b bVar = this.f17254e;
        if (bVar != null) {
            bVar.b(jSONObject, true, str, false);
        } else {
            B(jSONObject, str);
        }
        if (TextUtils.equals(str, "1")) {
            A(jSONObject);
        }
    }

    @NonNull
    public abstract Map<String, String> a();

    @CallSuper
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816478708")) {
            iSurgeon.surgeon$dispatch("1816478708", new Object[]{this});
        } else {
            if (this.f17255f) {
                return;
            }
            this.f17254e = null;
            this.f17255f = true;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102250151")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-102250151", new Object[]{this})).getClass();
        } else {
            if (this.f17252c) {
                return;
            }
            C(c.b());
        }
    }

    public final void d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320849827")) {
            ((Boolean) iSurgeon.surgeon$dispatch("320849827", new Object[]{this, jSONObject})).getClass();
        } else {
            C(c.d(jSONObject));
        }
    }

    public boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1350785675") ? ((Boolean) iSurgeon.surgeon$dispatch("-1350785675", new Object[]{this})).booleanValue() : C(c.c());
    }

    public boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229298965")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1229298965", new Object[]{this})).booleanValue();
        }
        if (this.f17252c) {
            return false;
        }
        return C(c.e());
    }

    @WorkerThread
    public JSONObject g(c cVar, Map map, @NonNull da.d dVar, ea.a aVar, ia.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025176762")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1025176762", new Object[]{this, cVar, map, dVar, aVar, bVar});
        }
        boolean z10 = cVar.f17273b && bVar != null;
        try {
            JSONObject jSONObject = cVar.f17274c;
            if (jSONObject != null) {
                cVar.f17275d = false;
                return jSONObject;
            }
            if (z10) {
                String strC = bVar.c();
                if (!TextUtils.isEmpty(strC)) {
                    JSONObject object = JSON.parseObject(strC);
                    cVar.f17275d = true;
                    return object;
                }
            }
            cVar.f17275d = false;
            return dVar.b(map, aVar, bVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    @WorkerThread
    public final void h(c cVar, Map map, @NonNull da.d dVar, ea.a aVar, ia.b bVar, ba.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552091714")) {
            iSurgeon.surgeon$dispatch("-552091714", new Object[]{this, cVar, map, dVar, aVar, bVar, eVar});
            return;
        }
        boolean z10 = cVar.f17273b && bVar != null;
        try {
            JSONObject jSONObject = cVar.f17274c;
            if (jSONObject != null) {
                cVar.f17275d = false;
                eVar.a(jSONObject, null);
                return;
            }
            if (z10) {
                String strC = bVar.c();
                if (!TextUtils.isEmpty(strC)) {
                    cVar.f17275d = true;
                    eVar.a(JSON.parseObject(strC), null);
                    return;
                }
            }
            cVar.f17275d = false;
            dVar.a(map, aVar, bVar, eVar);
        } catch (Throwable unused) {
        }
    }

    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-476124941") ? (String) iSurgeon.surgeon$dispatch("-476124941", new Object[]{this}) : (String) this.f17262m.get(SearchPageParams.KEY_QUERY);
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981652259") ? ((Integer) iSurgeon.surgeon$dispatch("-1981652259", new Object[]{this})).intValue() : this.f17251b.getCurrentPage();
    }

    public final String k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133513723") ? (String) iSurgeon.surgeon$dispatch("133513723", new Object[]{this, str}) : (String) this.f17262m.get(str);
    }

    public final Map<String, String> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1595814737") ? (Map) iSurgeon.surgeon$dispatch("1595814737", new Object[]{this}) : this.f17262m;
    }

    public final ea.a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1186037222") ? (ea.a) iSurgeon.surgeon$dispatch("-1186037222", new Object[]{this}) : this.f17264o;
    }

    public final boolean n(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-900378681") ? ((Boolean) iSurgeon.surgeon$dispatch("-900378681", new Object[]{this, cVar})).booleanValue() : cVar.f17275d;
    }

    public abstract T o();

    public final JSONObject p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464751119")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("464751119", new Object[]{this});
        }
        return null;
    }

    public final int q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2124457225") ? ((Integer) iSurgeon.surgeon$dispatch("2124457225", new Object[]{this})).intValue() : this.f17251b.getNextPageNum();
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1779664069") ? ((Integer) iSurgeon.surgeon$dispatch("-1779664069", new Object[]{this})).intValue() : this.f17251b.getPageSize();
    }

    public f s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7660305")) {
            return (f) iSurgeon.surgeon$dispatch("7660305", new Object[]{this});
        }
        WeakReference<f> weakReference = this.f17263n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @NonNull
    public final IPager t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1665335385") ? (IPager) iSurgeon.surgeon$dispatch("1665335385", new Object[]{this}) : this.f17251b;
    }

    public void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073087606")) {
        }
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130606259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("130606259", new Object[]{this})).booleanValue();
        }
        return (k(SearchPageParams.KEY_STORE_NUMBER) == null && k(SearchPageParams.KEY_COMPANY_ID) == null && k(SearchPageParams.KEY_SELLER_ADMIN_SEQ) == null) ? false : true;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435209346") ? ((Boolean) iSurgeon.surgeon$dispatch("435209346", new Object[]{this})).booleanValue() : this.f17252c;
    }

    @NonNull
    public abstract da.d x();

    public void y(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294237621")) {
            iSurgeon.surgeon$dispatch("-294237621", new Object[]{this, cVar});
        } else if (cVar.f17272a) {
            this.f17251b.reset();
        }
    }

    public void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234373544")) {
            iSurgeon.surgeon$dispatch("1234373544", new Object[]{this});
        }
    }
}
