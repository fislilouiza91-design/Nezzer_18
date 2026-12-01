package qa0;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.f0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import qj0.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends ma0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public f d;
    public ViewGroup e;
    public final boolean f = true;

    public static final class a implements f.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onRefresh() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-850598023")) {
                iSurgeon.surgeon$dispatch("-850598023", new Object[]{this});
            } else {
                e.this.c().r();
            }
        }
    }

    public static final class b<T> implements f0<h> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEBasicFragment a;
        public final /* synthetic */ e b;

        public b(AEBasicFragment aEBasicFragment, e eVar) {
            this.a = aEBasicFragment;
            this.b = eVar;
        }

        public final void onChanged(Object obj) {
            h hVar = (h) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1725910196")) {
                iSurgeon.surgeon$dispatch("1725910196", new Object[]{this, hVar});
                return;
            }
            boolean zA = i.a(hVar, h.e);
            e eVar = this.b;
            if (zA) {
                f fVar = eVar.d;
                if (fVar != null) {
                    fVar.d();
                    return;
                }
                return;
            }
            if (hVar == null || !hVar.a()) {
                e.k(eVar, true);
                f fVar2 = eVar.d;
                if (fVar2 != null) {
                    fVar2.e();
                    return;
                }
                return;
            }
            if (!eVar.c().h()) {
                f fVar3 = eVar.d;
                if (fVar3 != null) {
                    fVar3.c();
                }
                e.k(eVar, false);
                return;
            }
            GdmBaseException gdmBaseException = hVar.c;
            if (gdmBaseException instanceof AkException) {
                AEBasicFragment aEBasicFragment = this.a;
                if (aEBasicFragment.getActivity() != null) {
                    if (gdmBaseException == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.common.io.net.akita.exception.AkException");
                    }
                    ug0.i.c((AkException) gdmBaseException, aEBasicFragment.getActivity());
                }
            }
        }
    }

    public static final void k(e eVar, boolean z) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979686328")) {
            iSurgeon.surgeon$dispatch("-1979686328", new Object[]{eVar, Boolean.valueOf(z)});
            return;
        }
        ViewGroup viewGroup = eVar.e;
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(2131363833) : null;
        if (z) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
    }

    @Override // ma0.a
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1305080231") ? (String) iSurgeon.surgeon$dispatch("-1305080231", new Object[]{this}) : "hybrid===page_status";
    }

    @Override // ma0.a
    public final void g(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991901249")) {
            iSurgeon.surgeon$dispatch("1991901249", new Object[]{this, viewGroup});
        } else {
            this.e = viewGroup;
            this.d = new f(viewGroup, new a(), 2131232155, this.f);
        }
    }

    @Override // ma0.a
    public final void j(@NotNull x0 x0Var, @NotNull lj0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015022320")) {
            iSurgeon.surgeon$dispatch("2015022320", new Object[]{this, x0Var, cVar});
            return;
        }
        i.f(x0Var, "router");
        i.f(cVar, "context");
        AEBasicFragment aEBasicFragmentA = a();
        try {
            d().getState().f(aEBasicFragmentA, new b(aEBasicFragmentA, this));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
