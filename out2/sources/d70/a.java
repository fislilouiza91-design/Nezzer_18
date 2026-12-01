package d70;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.types.toolbar.DetailToolbarScrollResolver;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @NotNull
    public final e0<ToolbarState> c;

    @NotNull
    public final e0 d;

    @NotNull
    public final e0<Integer> e;

    @NotNull
    public final e0 f;

    @NotNull
    public final e0<Boolean> g;

    @NotNull
    public final e0 h;

    @NotNull
    public final e0<Boolean> i;

    @NotNull
    public final e0 j;

    @NotNull
    public final e0<Float> k;

    @NotNull
    public final e0 l;

    @NotNull
    public final e0<Float> m;

    @NotNull
    public final e0 n;

    @NotNull
    public final e0<Float> o;

    @NotNull
    public final e0 p;
    public boolean q;
    public int r;
    public boolean s;

    public a() {
        this(false);
    }

    @NotNull
    public final LiveData<Integer> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809956249") ? (LiveData) iSurgeon.surgeon$dispatch("809956249", new Object[]{this}) : this.f;
    }

    @NotNull
    public final LiveData<Float> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1254896540") ? (LiveData) iSurgeon.surgeon$dispatch("-1254896540", new Object[]{this}) : this.n;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-596016489") ? ((Boolean) iSurgeon.surgeon$dispatch("-596016489", new Object[]{this})).booleanValue() : this.a;
    }

    @NotNull
    public final LiveData<Float> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1038977774") ? (LiveData) iSurgeon.surgeon$dispatch("1038977774", new Object[]{this}) : this.l;
    }

    @NotNull
    public final LiveData<Boolean> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1123408722") ? (LiveData) iSurgeon.surgeon$dispatch("1123408722", new Object[]{this}) : this.h;
    }

    @NotNull
    public final LiveData<Boolean> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "862000216") ? (LiveData) iSurgeon.surgeon$dispatch("862000216", new Object[]{this}) : this.j;
    }

    @NotNull
    public final LiveData<ToolbarState> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1858920821") ? (LiveData) iSurgeon.surgeon$dispatch("-1858920821", new Object[]{this}) : this.d;
    }

    @NotNull
    public final LiveData<Float> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "307219259") ? (LiveData) iSurgeon.surgeon$dispatch("307219259", new Object[]{this}) : this.p;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702771925") ? ((Boolean) iSurgeon.surgeon$dispatch("-702771925", new Object[]{this})).booleanValue() : this.b;
    }

    public final void j(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684027729")) {
            iSurgeon.surgeon$dispatch("-1684027729", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        DetailToolbarScrollResolver detailToolbarScrollResolver = DetailToolbarScrollResolver.a;
        boolean z = this.b;
        DetailToolbarScrollResolver.a aVarC = detailToolbarScrollResolver.c(i, z);
        l(this.e, Integer.valueOf(aVarC.a()));
        l(this.k, Float.valueOf(aVarC.c()));
        l(this.m, Float.valueOf(aVarC.b()));
        l(this.o, Float.valueOf(detailToolbarScrollResolver.e(i)));
        DetailToolbarScrollResolver.b bVarF = detailToolbarScrollResolver.f(i, z);
        l(this.g, Boolean.valueOf(bVarF.b()));
        l(this.i, Boolean.valueOf(bVarF.a()));
        l(this.c, i < 100 ? ToolbarState.IMMERSIVE : ToolbarState.NORMAL);
    }

    public final void k(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757390273")) {
            iSurgeon.surgeon$dispatch("757390273", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.q = z;
        DetailToolbarScrollResolver detailToolbarScrollResolver = DetailToolbarScrollResolver.a;
        int iB = detailToolbarScrollResolver.b(this.r, this.s, z);
        if (detailToolbarScrollResolver.i(iB)) {
            j(iB);
        }
    }

    public final <T> void l(e0<T> e0Var, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736642808")) {
            iSurgeon.surgeon$dispatch("-736642808", new Object[]{this, e0Var, t});
        } else {
            if (i.a(e0Var.d(), t)) {
                return;
            }
            e0Var.m(t);
        }
    }

    public final void m(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096755275")) {
            iSurgeon.surgeon$dispatch("1096755275", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        this.r = i;
        this.s = z;
        DetailToolbarScrollResolver detailToolbarScrollResolver = DetailToolbarScrollResolver.a;
        int iB = detailToolbarScrollResolver.b(i, z, this.q);
        if (detailToolbarScrollResolver.i(iB)) {
            j(iB);
        }
    }

    public a(boolean z) {
        this.a = z;
        boolean zJ = DetailToolbarScrollResolver.a.j(z);
        this.b = zJ;
        e0<ToolbarState> e0Var = new e0<>(ToolbarState.IMMERSIVE);
        this.c = e0Var;
        this.d = e0Var;
        e0<Integer> e0Var2 = new e0<>(0);
        this.e = e0Var2;
        this.f = e0Var2;
        e0<Boolean> e0Var3 = new e0<>(Boolean.valueOf(!zJ));
        this.g = e0Var3;
        this.h = e0Var3;
        e0<Boolean> e0Var4 = new e0<>(Boolean.valueOf(zJ));
        this.i = e0Var4;
        this.j = e0Var4;
        e0<Float> e0Var5 = new e0<>(Float.valueOf(zJ ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : 1.0f));
        this.k = e0Var5;
        this.l = e0Var5;
        e0<Float> e0Var6 = new e0<>(Float.valueOf(1.0f));
        this.m = e0Var6;
        this.n = e0Var6;
        e0<Float> e0Var7 = new e0<>(Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
        this.o = e0Var7;
        this.p = e0Var7;
        this.s = true;
    }
}
