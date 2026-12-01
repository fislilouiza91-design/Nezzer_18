package ey;

import am1.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule$onCreate$1;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public c a;

    @Nullable
    public f b;

    public final void a(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18476871")) {
            iSurgeon.surgeon$dispatch("18476871", new Object[]{this, cVar});
            return;
        }
        this.a = cVar;
        a2 a2VarA = d.a();
        ax1.b bVar = q0.a;
        this.b = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        d(cVar);
    }

    public final void b() {
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261119550")) {
            iSurgeon.surgeon$dispatch("-261119550", new Object[]{this});
            return;
        }
        e();
        c cVar = this.a;
        if (cVar != null && (searchEventBusB = cVar.b()) != null) {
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
    public final e0 c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112226096") ? (e0) iSurgeon.surgeon$dispatch("-1112226096", new Object[]{this}) : this.b;
    }

    public void d(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332193681")) {
            iSurgeon.surgeon$dispatch("332193681", new Object[]{this, cVar});
        }
    }

    public void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572928954")) {
            iSurgeon.surgeon$dispatch("1572928954", new Object[]{this});
        }
    }

    public void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456994814")) {
            iSurgeon.surgeon$dispatch("1456994814", new Object[]{this});
        }
    }

    public void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430014519")) {
            iSurgeon.surgeon$dispatch("-430014519", new Object[]{this});
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857542401")) {
            iSurgeon.surgeon$dispatch("-1857542401", new Object[]{this});
        } else {
            f();
        }
    }

    public final void i(@Nullable Object obj, @NotNull String str) {
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430133908")) {
            iSurgeon.surgeon$dispatch("-430133908", new Object[]{this, str, obj});
            return;
        }
        i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        c cVar = this.a;
        if (cVar == null || (searchEventBusB = cVar.b()) == null) {
            return;
        }
        searchEventBusB.c(obj, str);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101453080")) {
            iSurgeon.surgeon$dispatch("-101453080", new Object[]{this});
        } else {
            g();
        }
    }

    public final void k(@NotNull CategorySearchBarModule$onCreate$1 categorySearchBarModule$onCreate$1) {
        c cVar;
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236960156")) {
            iSurgeon.surgeon$dispatch("236960156", new Object[]{this, "category_child_pull_refresh", categorySearchBarModule$onCreate$1});
            return;
        }
        e0 e0Var = this.b;
        if (e0Var == null || (cVar = this.a) == null || (searchEventBusB = cVar.b()) == null) {
            return;
        }
        searchEventBusB.d("category_child_pull_refresh", this, e0Var, categorySearchBarModule$onCreate$1);
    }

    public final <T> void l(@NotNull String str, @NotNull l<? super T, kotlin.l> lVar) {
        c cVar;
        SearchEventBus searchEventBusB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236989947")) {
            iSurgeon.surgeon$dispatch("236989947", new Object[]{this, str, lVar});
            return;
        }
        e0 e0Var = this.b;
        if (e0Var == null || (cVar = this.a) == null || (searchEventBusB = cVar.b()) == null) {
            return;
        }
        searchEventBusB.e(str, this, e0Var, lVar);
    }
}
