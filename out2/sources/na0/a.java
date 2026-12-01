package na0;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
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
    public final LinkedHashMap a;

    @NotNull
    public final AEBasicFragment b;

    public a(@NotNull AEBasicFragment aEBasicFragment) {
        i.f(aEBasicFragment, "fragment");
        this.b = aEBasicFragment;
        this.a = i0.k(new Pair[]{new Pair("hybrid===page_status", new d()), new Pair("hybridPage", new c()), new Pair("HybridNaviBarDecoration", new b())});
    }

    public final void a(@NotNull BaseChannelGopPresenter baseChannelGopPresenter) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806638091")) {
            iSurgeon.surgeon$dispatch("-806638091", new Object[]{this, baseChannelGopPresenter});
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
        if (InstrumentAPI.support(iSurgeon, "-1690415128")) {
            iSurgeon.surgeon$dispatch("-1690415128", new Object[]{this, viewGroup});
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
        if (InstrumentAPI.support(iSurgeon, "-1754232634")) {
            iSurgeon.surgeon$dispatch("-1754232634", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "909140158")) {
            iSurgeon.surgeon$dispatch("909140158", new Object[]{this, Boolean.valueOf(z)});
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
        if (InstrumentAPI.support(iSurgeon, "375202327")) {
            iSurgeon.surgeon$dispatch("375202327", new Object[]{this, x0Var, cVar});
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
