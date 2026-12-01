package pt;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.android.moduleaidetail.ui.v0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e<T> extends pt.a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;

    @NotNull
    public final e0<h> c;

    @NotNull
    public final e0 d;

    @NotNull
    public final e0<h> e;

    @NotNull
    public final e0 f;

    @NotNull
    public final d g;

    @NotNull
    public final e0<c<T>> h;

    @NotNull
    public final d0 i;

    @NotNull
    public final d0 j;

    @NotNull
    public final d0<T> k;

    @NotNull
    public final d0<T> l;

    @NotNull
    public final e0<Boolean> m;

    @NotNull
    public final e0 n;

    @NotNull
    public final e0<Boolean> o;

    @NotNull
    public final e0 p;

    @NotNull
    public final e0<JSONObject> q;

    @NotNull
    public final e0 r;

    @NotNull
    public final DataSourceCallbackManager s;

    public interface a {
        void a(@Nullable String str, @Nullable Throwable th);

        void b();
    }

    public static final class b<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final T a;

        @Nullable
        public final T b;

        @Nullable
        public final T c;

        public b(@Nullable T t, @Nullable T t2, @Nullable T t3) {
            this.a = t;
            this.b = t2;
            this.c = t3;
        }

        @Nullable
        public final T a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1621505120") ? (T) iSurgeon.surgeon$dispatch("-1621505120", new Object[]{this}) : this.a;
        }

        @Nullable
        public final T b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1083074921") ? (T) iSurgeon.surgeon$dispatch("1083074921", new Object[]{this}) : this.c;
        }

        @Nullable
        public final T c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "805772913") ? (T) iSurgeon.surgeon$dispatch("805772913", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "914589409")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("914589409", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-913089384")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-913089384", new Object[]{this})).intValue();
            }
            T t = this.a;
            int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
            T t2 = this.b;
            int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
            T t3 = this.c;
            return iHashCode2 + (t3 != null ? t3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-600823188")) {
                return (String) iSurgeon.surgeon$dispatch("-600823188", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Data(body=");
            sb.append(this.a);
            sb.append(", top=");
            sb.append(this.b);
            sb.append(", bottom=");
            return anet.channel.session.h.c(sb, this.c, ')');
        }
    }

    public static final class c<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<T> a;

        @Nullable
        public final T b;

        @Nullable
        public final T c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@Nullable List<? extends T> list, @Nullable T t, @Nullable T t2) {
            this.a = list;
            this.b = t;
            this.c = t2;
        }

        @Nullable
        public final List<T> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "449288964") ? (List) iSurgeon.surgeon$dispatch("449288964", new Object[]{this}) : this.a;
        }

        @Nullable
        public final T b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2079573320") ? (T) iSurgeon.surgeon$dispatch("-2079573320", new Object[]{this}) : this.c;
        }

        @Nullable
        public final T c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1960810622") ? (T) iSurgeon.surgeon$dispatch("-1960810622", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1049845744")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1049845744", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-532859993")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-532859993", new Object[]{this})).intValue();
            }
            List<T> list = this.a;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            T t = this.b;
            int iHashCode2 = (iHashCode + (t == null ? 0 : t.hashCode())) * 31;
            T t2 = this.c;
            return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-702844099")) {
                return (String) iSurgeon.surgeon$dispatch("-702844099", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SectionData(body=");
            sb.append(this.a);
            sb.append(", top=");
            sb.append(this.b);
            sb.append(", bottom=");
            return anet.channel.session.h.c(sb, this.c, ')');
        }
    }

    public static final class d extends e0<b<T>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);
        public final /* synthetic */ e<T> m;

        public d(e<T> eVar) {
            this.m = eVar;
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041621614")) {
                iSurgeon.surgeon$dispatch("2041621614", new Object[]{this});
                return;
            }
            boolean zCompareAndSet = this.l.compareAndSet(false, true);
            e<T> eVar = this.m;
            if (zCompareAndSet) {
                eVar.x();
            }
            eVar.b = true;
        }
    }

    public e() {
        e0<h> e0Var = new e0<>();
        this.c = e0Var;
        this.d = e0Var;
        e0<h> e0Var2 = new e0<>();
        this.e = e0Var2;
        this.f = e0Var2;
        d dVar = new d(this);
        this.g = dVar;
        e0<c<T>> e0Var3 = new e0<>();
        this.h = e0Var3;
        this.i = u0.b(dVar, new pt.c());
        this.j = u0.b(e0Var3, new pt.d());
        d0<T> d0Var = new d0<>();
        this.k = d0Var;
        d0<T> d0Var2 = new d0<>();
        this.l = d0Var2;
        e0<Boolean> e0Var4 = new e0<>();
        Boolean bool = Boolean.FALSE;
        e0Var4.m(bool);
        l lVar = l.a;
        this.m = e0Var4;
        this.n = e0Var4;
        e0<Boolean> e0Var5 = new e0<>();
        e0Var5.m(bool);
        this.o = e0Var5;
        this.p = e0Var5;
        e0<JSONObject> e0Var6 = new e0<>();
        this.q = e0Var6;
        this.r = e0Var6;
        this.s = new DataSourceCallbackManager();
        d0Var.n(dVar, new com.aliexpress.android.moduleaidetail.ui.u0(this, 4));
        d0Var.n(e0Var3, new v0(this, 4));
        d0Var2.n(dVar, new com.alibaba.global.payment.ui.fragments.a(this, 5));
        d0Var2.n(e0Var3, new com.alibaba.global.payment.ui.fragments.b(this, 6));
    }

    public static void n(e eVar, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307339774")) {
            iSurgeon.surgeon$dispatch("-1307339774", new Object[]{eVar, cVar});
        } else {
            eVar.v().m(cVar.c());
        }
    }

    public static void o(e eVar, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247218442")) {
            iSurgeon.surgeon$dispatch("-1247218442", new Object[]{eVar, bVar});
        } else {
            eVar.t().m(bVar.b());
        }
    }

    public static void p(e eVar, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118816628")) {
            iSurgeon.surgeon$dispatch("1118816628", new Object[]{eVar, bVar});
        } else {
            eVar.v().m(bVar.c());
        }
    }

    public static void q(e eVar, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937218624")) {
            iSurgeon.surgeon$dispatch("937218624", new Object[]{eVar, cVar});
        } else {
            eVar.t().m(cVar.b());
        }
    }

    public static Object r(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1595503139") ? iSurgeon.surgeon$dispatch("1595503139", new Object[]{bVar}) : bVar.a();
    }

    public static List s(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "610547853") ? (List) iSurgeon.surgeon$dispatch("610547853", new Object[]{cVar}) : cVar.a();
    }

    public final void A(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411072743")) {
            iSurgeon.surgeon$dispatch("411072743", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m.m(Boolean.valueOf(z));
        }
    }

    public final void B(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656749600")) {
            iSurgeon.surgeon$dispatch("656749600", new Object[]{this, hVar});
        } else {
            i.f(hVar, "value");
            this.e.m(hVar);
        }
    }

    public final void C(@Nullable ArrayList arrayList, @Nullable List list, @Nullable List list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726535062")) {
            iSurgeon.surgeon$dispatch("1726535062", new Object[]{this, arrayList, list, list2});
        } else {
            this.h.m(new c(arrayList, list, list2));
        }
    }

    public void D(@Nullable List<? extends T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748159454")) {
            iSurgeon.surgeon$dispatch("1748159454", new Object[]{this, list});
        } else {
            this.h.m(new c(list, this.k.d(), this.l.d()));
        }
    }

    public final void E(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864755461")) {
            iSurgeon.surgeon$dispatch("-1864755461", new Object[]{this, hVar});
        } else {
            i.f(hVar, "value");
            this.c.m(hVar);
        }
    }

    public final void F(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153539227")) {
            iSurgeon.surgeon$dispatch("1153539227", new Object[]{this, jSONObject});
            return;
        }
        if (!this.b && jSONObject != null) {
            jSONObject.put("compensate", Boolean.TRUE);
        }
        this.q.m(jSONObject);
    }

    @Override // pt.g
    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387781377")) {
            iSurgeon.surgeon$dispatch("-1387781377", new Object[]{this});
        }
    }

    @Override // pt.g
    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-673767023") ? (LiveData) iSurgeon.surgeon$dispatch("-673767023", new Object[]{this}) : this.n;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-790028918") ? (LiveData) iSurgeon.surgeon$dispatch("-790028918", new Object[]{this}) : this.f;
    }

    @Override // pt.g
    public final /* bridge */ /* synthetic */ d0 d() {
        return this.l;
    }

    @Override // pt.g
    public void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082847403")) {
            iSurgeon.surgeon$dispatch("-1082847403", new Object[]{this});
        }
    }

    @Override // pt.g
    public final /* bridge */ /* synthetic */ d0 g() {
        return this.k;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<T> getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1525864072") ? (LiveData) iSurgeon.surgeon$dispatch("1525864072", new Object[]{this}) : this.i;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-634268529") ? (LiveData) iSurgeon.surgeon$dispatch("-634268529", new Object[]{this}) : this.d;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980985439") ? (LiveData) iSurgeon.surgeon$dispatch("980985439", new Object[]{this}) : this.p;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474450425") ? (LiveData) iSurgeon.surgeon$dispatch("1474450425", new Object[]{this}) : this.r;
    }

    @Override // pt.g
    @NotNull
    public final LiveData<List<T>> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "129088505") ? (LiveData) iSurgeon.surgeon$dispatch("129088505", new Object[]{this}) : this.j;
    }

    @NotNull
    public final d0<T> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-380096532") ? (d0) iSurgeon.surgeon$dispatch("-380096532", new Object[]{this}) : this.l;
    }

    @NotNull
    public final DataSourceCallbackManager u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-872346482") ? (DataSourceCallbackManager) iSurgeon.surgeon$dispatch("-872346482", new Object[]{this}) : this.s;
    }

    @NotNull
    public final d0<T> v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-622987688") ? (d0) iSurgeon.surgeon$dispatch("-622987688", new Object[]{this}) : this.k;
    }

    public boolean w(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873274408")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("873274408", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "callback");
        return false;
    }

    public void x() {
        a fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207932396")) {
            iSurgeon.surgeon$dispatch("-1207932396", new Object[]{this});
            return;
        }
        e0<h> e0Var = this.c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1868446868")) {
            fVar = (a) iSurgeon2.surgeon$dispatch("-1868446868", new Object[]{this, e0Var, null});
        } else {
            i.f(e0Var, "state");
            fVar = new f(e0Var);
        }
        E(w(fVar) ? h.e : h.d);
    }

    public final void y(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946143601")) {
            iSurgeon.surgeon$dispatch("946143601", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.o.m(Boolean.valueOf(z));
        }
    }

    public void z(@Nullable T t, @Nullable T t2, @Nullable T t3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005945096")) {
            iSurgeon.surgeon$dispatch("-2005945096", new Object[]{this, t, t2, t3});
        } else {
            this.g.m(new b(t, t2, t3));
        }
    }
}
