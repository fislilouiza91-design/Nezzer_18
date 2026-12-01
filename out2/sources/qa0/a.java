package qa0;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.multitab.MultiTabFragment;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LinkedHashMap a = i0.k(new Pair[]{new Pair("hybrid===page_status", new e()), new Pair("HybridNaviBarDecoration", new b())});

    @NotNull
    public final MultiTabFragment b;

    public a(@NotNull MultiTabFragment multiTabFragment) {
        this.b = multiTabFragment;
    }

    public final void a(@NotNull BaseChannelGopPresenter baseChannelGopPresenter) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003639123")) {
            iSurgeon.surgeon$dispatch("1003639123", new Object[]{this, baseChannelGopPresenter});
            return;
        }
        i.f(baseChannelGopPresenter, "presenter");
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((ma0.a) entry.getValue()).e(baseChannelGopPresenter, this.b);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("HybridDecorationManager", ((ma0.a) entry.getValue()).b() + ": " + th2, new Object[0]);
            }
        }
    }

    public final void b(@NotNull ViewGroup viewGroup) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879734086")) {
            iSurgeon.surgeon$dispatch("879734086", new Object[]{this, viewGroup});
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((ma0.a) entry.getValue()).f(viewGroup);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("HybridDecorationManager", ((ma0.a) entry.getValue()).b() + ": " + th2, new Object[0]);
            }
        }
    }

    public final void c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838262312")) {
            iSurgeon.surgeon$dispatch("838262312", new Object[]{this});
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((ma0.a) entry.getValue()).h();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("HybridDecorationManager", ((ma0.a) entry.getValue()).b() + ": " + th2, new Object[0]);
            }
        }
    }

    public final void d(boolean z) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627625756")) {
            iSurgeon.surgeon$dispatch("1627625756", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((ma0.a) entry.getValue()).i(z);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("HybridDecorationManager", ((ma0.a) entry.getValue()).b() + ": " + th2, new Object[0]);
            }
        }
    }

    public final void e(@NotNull x0 x0Var, @NotNull lj0.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244302731")) {
            iSurgeon.surgeon$dispatch("-1244302731", new Object[]{this, x0Var, cVar});
            return;
        }
        i.f(x0Var, "router");
        i.f(cVar, "context");
        for (Map.Entry entry : this.a.entrySet()) {
            try {
                ((ma0.a) entry.getValue()).j(x0Var, cVar);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("HybridDecorationManager", ((ma0.a) entry.getValue()).b() + ": " + th2, new Object[0]);
            }
        }
    }
}
