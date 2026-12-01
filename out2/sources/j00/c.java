package j00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import kotlin.coroutines.h;
import kotlin.l;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public d a;

    @Nullable
    public f b;

    public final void a(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964839435")) {
            iSurgeon.surgeon$dispatch("-1964839435", new Object[]{this, dVar});
            return;
        }
        this.a = dVar;
        a2 a2VarA = am1.d.a();
        ax1.b bVar = q0.a;
        this.b = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        f(dVar);
    }

    public final void b() {
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564351960")) {
            iSurgeon.surgeon$dispatch("-1564351960", new Object[]{this});
            return;
        }
        g();
        d dVar = this.a;
        if (dVar != null && (searchEventBusB = dVar.b()) != null) {
            searchEventBusB.h(this);
        }
        f fVar = this.b;
        if (fVar != null) {
            f0.b(fVar);
        }
        this.b = null;
        this.a = null;
    }

    @Nullable
    public final d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1668356129") ? (d) iSurgeon.surgeon$dispatch("1668356129", new Object[]{this}) : this.a;
    }

    @Nullable
    public final e0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1231844142") ? (e0) iSurgeon.surgeon$dispatch("1231844142", new Object[]{this}) : this.b;
    }

    @NotNull
    public abstract String e();

    public void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1167047155")) {
            iSurgeon.surgeon$dispatch("1167047155", new Object[]{this, dVar});
        }
    }

    public void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560586852")) {
            iSurgeon.surgeon$dispatch("-1560586852", new Object[]{this});
        }
    }

    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450174368")) {
            iSurgeon.surgeon$dispatch("-450174368", new Object[]{this});
        }
    }

    public void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577282983")) {
            iSurgeon.surgeon$dispatch("577282983", new Object[]{this});
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237556649")) {
            iSurgeon.surgeon$dispatch("1237556649", new Object[]{this});
        } else {
            h();
        }
    }

    public final void k(@Nullable Object obj, @NotNull String str) {
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778400562")) {
            iSurgeon.surgeon$dispatch("-778400562", new Object[]{this, str, obj});
            return;
        }
        d dVar = this.a;
        if (dVar == null || (searchEventBusB = dVar.b()) == null) {
            return;
        }
        searchEventBusB.c(obj, str);
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932933582")) {
            iSurgeon.surgeon$dispatch("932933582", new Object[]{this});
        } else {
            i();
        }
    }

    public void m(@Nullable wx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615546330")) {
            iSurgeon.surgeon$dispatch("1615546330", new Object[]{this, bVar});
        }
    }

    public final void n(@NotNull String str, @NotNull kv1.a<l> aVar) {
        d dVar;
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194945282")) {
            iSurgeon.surgeon$dispatch("-1194945282", new Object[]{this, str, aVar});
            return;
        }
        e0 e0Var = this.b;
        if (e0Var == null || (dVar = this.a) == null || (searchEventBusB = dVar.b()) == null) {
            return;
        }
        searchEventBusB.d(str, this, e0Var, aVar);
    }

    public final <T> void o(@NotNull String str, @NotNull kv1.l<? super T, l> lVar) {
        d dVar;
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194915491")) {
            iSurgeon.surgeon$dispatch("-1194915491", new Object[]{this, str, lVar});
            return;
        }
        e0 e0Var = this.b;
        if (e0Var == null || (dVar = this.a) == null || (searchEventBusB = dVar.b()) == null) {
            return;
        }
        searchEventBusB.e(str, this, e0Var, lVar);
    }
}
