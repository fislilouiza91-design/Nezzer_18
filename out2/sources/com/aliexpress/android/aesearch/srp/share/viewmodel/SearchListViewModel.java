package com.aliexpress.android.aesearch.srp.share.viewmodel;

import androidx.credentials.d1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dy.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchListViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a w = new a();

    @NotNull
    public static final SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1 x = SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1.INSTANCE;

    @NotNull
    public static final SearchListViewModel$Companion$DEFAULT_MAIN_POST$1 y = SearchListViewModel$Companion$DEFAULT_MAIN_POST$1.INSTANCE;

    @NotNull
    public final nz.b a;

    @NotNull
    public final b20.b b;

    @NotNull
    public final b20.d c;

    @Nullable
    public final kx.b d;

    @NotNull
    public final l<Runnable, kotlin.l> e;

    @NotNull
    public final l<Runnable, kotlin.l> f;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.share.viewmodel.a g;

    @NotNull
    public final e h;

    @NotNull
    public final e0<nz.d> i;

    @NotNull
    public final e0<c> j;

    @NotNull
    public final e0<b> k;
    public int l;

    @NotNull
    public Map<String, String> m;

    @NotNull
    public LinkedHashMap n;

    @NotNull
    public final ArrayList o;
    public int p;
    public boolean q;

    @NotNull
    public String r;

    @NotNull
    public final LinkedHashSet s;
    public int t;
    public boolean u;
    public boolean v;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final l<Runnable, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "177812041") ? (l) iSurgeon.surgeon$dispatch("177812041", new Object[]{this}) : SearchListViewModel.x;
        }

        @NotNull
        public final l<Runnable, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1101771994") ? (l) iSurgeon.surgeon$dispatch("-1101771994", new Object[]{this}) : SearchListViewModel.y;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final String b;
        public final boolean c;

        public b(int i, @NotNull String str, boolean z) {
            i.f(str, "errorMessage");
            this.a = i;
            this.b = str;
            this.c = z;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "668960098") ? ((Integer) iSurgeon.surgeon$dispatch("668960098", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1812527577") ? (String) iSurgeon.surgeon$dispatch("1812527577", new Object[]{this}) : this.b;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1770592879") ? ((Boolean) iSurgeon.surgeon$dispatch("1770592879", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "707937263")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("707937263", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && i.a(this.b, bVar.b) && this.c == bVar.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-95816282")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-95816282", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a * 31, 31, this.b);
            boolean z = this.c;
            return iA + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1582894878")) {
                return (String) iSurgeon.surgeon$dispatch("1582894878", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ErrorPayload(errorCode=");
            sb.append(this.a);
            sb.append(", errorMessage=");
            sb.append(this.b);
            sb.append(", isRefresh=");
            return androidx.recyclerview.widget.c.c(sb, this.c, ')');
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<wx.a> a;
        public final boolean b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull List<? extends wx.a> list, boolean z) {
            i.f(list, "floors");
            this.a = list;
            this.b = z;
        }

        @NotNull
        public final List<wx.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "870228321") ? (List) iSurgeon.surgeon$dispatch("870228321", new Object[]{this}) : this.a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-342105546") ? ((Boolean) iSurgeon.surgeon$dispatch("-342105546", new Object[]{this})).booleanValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1111747256")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1111747256", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return i.a(this.a, cVar.a) && this.b == cVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1133799169")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1133799169", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.b;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007249637")) {
                return (String) iSurgeon.surgeon$dispatch("1007249637", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PendingRender(floors=");
            sb.append(this.a);
            sb.append(", isRefresh=");
            return androidx.recyclerview.widget.c.c(sb, this.b, ')');
        }
    }

    public SearchListViewModel(nz.b bVar, b20.b bVar2, b20.d dVar, kx.b bVar3, l lVar, l lVar2) {
        com.aliexpress.android.aesearch.srp.share.viewmodel.a aVar = com.aliexpress.android.aesearch.srp.share.viewmodel.a.a;
        i.f(bVar, ManifestProperty.FetchType.CONFIG);
        i.f(bVar2, "paramsUseCase");
        i.f(dVar, "requestUseCase");
        i.f(lVar, "backgroundSubmit");
        i.f(lVar2, "mainPost");
        this.a = bVar;
        this.b = bVar2;
        this.c = dVar;
        this.d = bVar3;
        this.e = lVar;
        this.f = lVar2;
        this.g = aVar;
        this.h = new e();
        this.i = new e0<>(nz.d.h.a());
        this.j = new e0<>();
        this.k = new e0<>();
        this.m = i0.e();
        this.n = new LinkedHashMap();
        this.o = new ArrayList();
        this.r = InitSecurityBridge.BLANK_STRING;
        this.s = new LinkedHashSet();
    }

    public static void N0(boolean z, SearchListViewModel searchListViewModel, Map map, Ref.BooleanRef booleanRef, int i, int i2) {
        b20.a aVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351207504")) {
            iSurgeon.surgeon$dispatch("1351207504", new Object[]{Boolean.valueOf(z), searchListViewModel, map, booleanRef, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i.f(searchListViewModel, "this$0");
        i.f(map, "$params");
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1871111298")) {
                iSurgeon2.surgeon$dispatch("1871111298", new Object[]{searchListViewModel, map});
            } else if (searchListViewModel.a.b() && (aVarE = searchListViewModel.b.e(map)) != null) {
                try {
                    searchListViewModel.g.b(aVarE.a(), aVarE.c(), aVarE.b());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        if (searchListViewModel.c.b(map, new SearchListViewModel$dispatchRequest$1$started$1(searchListViewModel, i, z, i2))) {
            return;
        }
        booleanRef.element = false;
        searchListViewModel.f.invoke(new com.alibaba.aliexpress.featuremanager.l(searchListViewModel, 1));
    }

    public static void O0(SearchListViewModel searchListViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882228598")) {
            iSurgeon.surgeon$dispatch("-882228598", new Object[]{searchListViewModel});
            return;
        }
        i.f(searchListViewModel, "this$0");
        if (searchListViewModel.v) {
            return;
        }
        searchListViewModel.q = false;
        searchListViewModel.Z0(false);
    }

    public static final void P0(SearchListViewModel searchListViewModel, z10.b bVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033262039")) {
            iSurgeon.surgeon$dispatch("1033262039", new Object[]{searchListViewModel, bVar, Boolean.valueOf(z)});
            return;
        }
        if (searchListViewModel.v) {
            return;
        }
        searchListViewModel.q = false;
        e0<b> e0Var = searchListViewModel.k;
        int iA = bVar.a();
        StringBuilder sb = new StringBuilder("traceId=");
        sb.append(searchListViewModel.r);
        sb.append("; ");
        String strC = bVar.c();
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        sb.append(strC);
        e0Var.m(new b(iA, sb.toString(), z));
        searchListViewModel.Z0(false);
    }

    public static final void S0(SearchListViewModel searchListViewModel, b20.c cVar, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374046463")) {
            iSurgeon.surgeon$dispatch("-374046463", new Object[]{searchListViewModel, cVar, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (searchListViewModel.v) {
            return;
        }
        searchListViewModel.q = false;
        ArrayList arrayList = searchListViewModel.o;
        if (z) {
            arrayList.clear();
            searchListViewModel.s.clear();
            searchListViewModel.p = 0;
        }
        arrayList.addAll(cVar.a());
        searchListViewModel.p = z ? cVar.c() : searchListViewModel.p + cVar.c();
        searchListViewModel.u = cVar.b();
        searchListViewModel.r = cVar.d();
        searchListViewModel.l = i;
        searchListViewModel.j.m(new c(y.i0(arrayList), z));
        searchListViewModel.Z0(false);
    }

    @NotNull
    public final List<wx.a> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "403404301") ? (List) iSurgeon.surgeon$dispatch("403404301", new Object[]{this}) : this.h.a(false);
    }

    public final boolean U0(final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065768307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2065768307", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        }
        final Map<String, String> mapA = this.b.a(this.a, this.t, this.m, this.n);
        final int i = this.t;
        final int size = z ? 0 : this.o.size();
        this.q = true;
        Z0(true);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        this.e.invoke(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.share.viewmodel.b
            @Override // java.lang.Runnable
            public final void run() {
                SearchListViewModel.N0(z, this, mapA, booleanRef, size, i);
            }
        });
        return booleanRef.element;
    }

    @NotNull
    public final LiveData<b> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1341951662") ? (LiveData) iSurgeon.surgeon$dispatch("1341951662", new Object[]{this}) : this.k;
    }

    @NotNull
    public final LiveData<c> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1762522377") ? (LiveData) iSurgeon.surgeon$dispatch("1762522377", new Object[]{this}) : this.j;
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705689991")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-705689991", new Object[]{this})).booleanValue();
        }
        if (this.v || this.q || this.l == 0 || !this.u) {
            return false;
        }
        List<String> listD = this.b.d(this.a, this.m);
        if (listD.isEmpty()) {
            this.t = this.l + 1;
            return U0(false);
        }
        this.k.m(new b(-4, "missing required params: " + listD, false));
        return false;
    }

    public final void Y0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692342025")) {
            iSurgeon.surgeon$dispatch("-1692342025", new Object[]{this, Integer.valueOf(i)});
        } else if (!this.v && this.s.add(Integer.valueOf(i))) {
            this.p++;
            Z0(this.q);
        }
    }

    public final void Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336953261")) {
            iSurgeon.surgeon$dispatch("336953261", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e0<nz.d> e0Var = this.i;
        int i = this.l;
        ArrayList arrayList = this.o;
        e0Var.m(new nz.d(i, arrayList.size(), this.p, this.u, arrayList.isEmpty(), z, this.r));
    }

    public final boolean a1(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462605174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-462605174", new Object[]{this, map})).booleanValue();
        }
        i.f(map, "overrideParams");
        if (this.v || this.q) {
            return false;
        }
        this.m = map;
        b20.b bVar = this.b;
        List<String> listD = bVar.d(this.a, map);
        if (!listD.isEmpty()) {
            this.k.m(new b(-4, "missing required params: " + listD, true));
            return false;
        }
        this.n = i0.s(bVar.b(this.n));
        this.o.clear();
        this.s.clear();
        this.p = 0;
        this.t = 1;
        return U0(true);
    }

    @NotNull
    public final LiveData<nz.d> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-188052731") ? (LiveData) iSurgeon.surgeon$dispatch("-188052731", new Object[]{this}) : this.i;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147760813")) {
            iSurgeon.surgeon$dispatch("1147760813", new Object[]{this});
            return;
        }
        super.onCleared();
        this.v = true;
        c20.b.a.b("search_list_request");
    }
}
