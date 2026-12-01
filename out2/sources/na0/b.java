package na0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.f0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ma0.a implements com.alibaba.aliexpress.masonry.track.visibility.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FrameLayout d;
    public sa0.b e;

    public static final class a<T> implements f0<sa0.a.C0197a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ sa0.d a;
        public final /* synthetic */ b b;

        public a(sa0.d dVar, b bVar) {
            this.a = dVar;
            this.b = bVar;
        }

        public final void onChanged(Object obj) {
            sa0.a.C0197a c0197a = (sa0.a.C0197a) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1826483889")) {
                iSurgeon.surgeon$dispatch("-1826483889", new Object[]{this, c0197a});
                return;
            }
            if (c0197a != null) {
                this.a.a().d(c0197a);
                sa0.b bVar = this.b.e;
                if (bVar != null) {
                    bVar.d();
                } else {
                    i.o("naviBarRender");
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: na0.b$b, reason: collision with other inner class name */
    public static final class C0167b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0167b() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1158549193")) {
                iSurgeon.surgeon$dispatch("-1158549193", new Object[]{this});
            } else {
                b.this.c().g().q1().m(Boolean.TRUE);
            }
        }
    }

    @Override // ma0.a
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1049045568") ? (String) iSurgeon.surgeon$dispatch("1049045568", new Object[]{this}) : "HybridNaviBarDecoration";
    }

    @Override // ma0.a
    public final void g(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460683688")) {
            iSurgeon.surgeon$dispatch("460683688", new Object[]{this, viewGroup});
            return;
        }
        super.g(viewGroup);
        this.e = new sa0.b(a());
        View viewFindViewById = viewGroup.findViewById(2131363832);
        i.e(viewFindViewById, "rootView.findViewById(R.id.hybrid_navi_bar_layout)");
        this.d = (FrameLayout) viewFindViewById;
        a().getVisibilityLifecycle().b(this);
    }

    @Override // ma0.a
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758544134")) {
            iSurgeon.surgeon$dispatch("758544134", new Object[]{this});
        } else {
            super.h();
        }
    }

    @Override // ma0.a
    public final void j(@NotNull x0 x0Var, @NotNull lj0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899342807")) {
            iSurgeon.surgeon$dispatch("1899342807", new Object[]{this, x0Var, cVar});
            return;
        }
        i.f(x0Var, "router");
        i.f(cVar, "context");
        try {
            BaseChannelGopPresenter baseChannelGopPresenterC = c();
            if (baseChannelGopPresenterC == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.channel.hybrid.impl.HybridChannelGopPresenter");
            }
            sa0.d dVarV = ((oa0.a) baseChannelGopPresenterC).v();
            sa0.b bVar = this.e;
            if (bVar == null) {
                i.o("naviBarRender");
                throw null;
            }
            FrameLayout frameLayout = this.d;
            if (frameLayout == null) {
                i.o("mNaviContainer");
                throw null;
            }
            bVar.b(x0Var, frameLayout, cVar, dVarV);
            sa0.b bVar2 = this.e;
            if (bVar2 == null) {
                i.o("naviBarRender");
                throw null;
            }
            bVar2.c();
            dVarV.b().f(a(), new a(dVarV, this));
            sa0.b bVar3 = this.e;
            if (bVar3 == null) {
                i.o("naviBarRender");
                throw null;
            }
            bVar3.e(new C0167b());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705119532")) {
            iSurgeon.surgeon$dispatch("-705119532", new Object[]{this, aVar});
        }
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322255153")) {
            iSurgeon.surgeon$dispatch("-1322255153", new Object[]{this, aVar});
        }
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274350714")) {
            iSurgeon.surgeon$dispatch("1274350714", new Object[]{this, aVar, visibleState});
        } else {
            i.f(visibleState, "visibleState");
        }
    }
}
