package sa0;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.l;
import d5.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AHERootView a;
    public x0 b;
    public FrameLayout c;
    public sa0.a d;
    public d e;
    public lj0.c f;

    @Nullable
    public na0.b.C0167b g;

    @NotNull
    public final AEBasicFragment h;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHERootView a;
        public final /* synthetic */ b b;

        public a(AHERootView aHERootView, b bVar) {
            this.a = aHERootView;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2121045342")) {
                iSurgeon.surgeon$dispatch("-2121045342", new Object[]{this});
                return;
            }
            b bVar = this.b;
            AHERootView aHERootView = bVar.a;
            if (aHERootView == null || !aHERootView.isAttachedToWindow()) {
                return;
            }
            x0 x0Var = bVar.b;
            if (x0Var != null) {
                x0Var.h().F(this.a);
            } else {
                i.o("router");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: sa0.b$b, reason: collision with other inner class name */
    public static final class C0198b implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0198b() {
        }

        public final void onNotificationListener(@Nullable d5.c cVar) {
            Object next;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-735466861")) {
                iSurgeon.surgeon$dispatch("-735466861", new Object[]{this, cVar});
                return;
            }
            ArrayList arrayList = cVar.a;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        str = ((AHETemplateItem) next).name;
                        i.e(str, "it.name");
                    }
                } while (!w.u(str, "ae_hybrid_nav_bar", false));
                AHETemplateItem aHETemplateItem = (AHETemplateItem) next;
                if (aHETemplateItem != null) {
                    b bVar = b.this;
                    sa0.a aVar = bVar.d;
                    if (aVar == null) {
                        i.o("naviBarData");
                        throw null;
                    }
                    aVar.c(aHETemplateItem);
                    bVar.f(aHETemplateItem);
                }
            }
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1661759749")) {
                iSurgeon.surgeon$dispatch("1661759749", new Object[]{this});
            } else {
                b.a(b.this);
            }
        }
    }

    public b(@NotNull AEBasicFragment aEBasicFragment) {
        i.f(aEBasicFragment, "fragment");
        this.h = aEBasicFragment;
    }

    public static final void a(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363695506")) {
            iSurgeon.surgeon$dispatch("-363695506", new Object[]{bVar});
            return;
        }
        na0.b.C0167b c0167b = bVar.g;
        if (c0167b != null) {
            c0167b.a();
        }
    }

    public final void b(@NotNull x0 x0Var, @NotNull FrameLayout frameLayout, @NotNull lj0.c cVar, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314312915")) {
            iSurgeon.surgeon$dispatch("1314312915", new Object[]{this, x0Var, frameLayout, cVar, dVar});
            return;
        }
        i.f(x0Var, "router");
        i.f(frameLayout, "container");
        i.f(cVar, "userContext");
        i.f(dVar, "naviBarViewModel");
        this.f = cVar;
        this.b = x0Var;
        this.c = frameLayout;
        this.e = dVar;
        this.d = dVar.a();
    }

    public final void c() {
        Object obj;
        AHERootView aHERootView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321403100")) {
            iSurgeon.surgeon$dispatch("-321403100", new Object[]{this});
            return;
        }
        try {
            Context context = this.h.getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            }
            Activity activity = (Activity) context;
            d dVar = this.e;
            if (dVar == null) {
                i.o("viewModel");
                throw null;
            }
            sa0.a aVarA = dVar.a();
            JSONObject jSONObjectB = aVarA.b();
            if (jSONObjectB != null && (aHERootView = this.a) != null) {
                x0 x0Var = this.b;
                if (x0Var == null) {
                    i.o("router");
                    throw null;
                }
                AHEngine aHEngineH = x0Var.h();
                AHETemplateItem aHETemplateItemA = aVarA.a();
                AHERenderOptions.a aVar = new AHERenderOptions.a();
                lj0.c cVar = this.f;
                if (cVar == null) {
                    i.o("userContext");
                    throw null;
                }
                f0 f0VarX = aHEngineH.X(activity, aHERootView, aHETemplateItemA, jSONObjectB, 0, aVar.j(cVar).k(o6.d.f()).c(o6.d.e()).a());
                AHERootView aHERootView2 = this.a;
                if (aHERootView2 != null) {
                    aHERootView2.post(new a(aHERootView, this));
                }
                obj = Result.constructor-impl(f0VarX);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    l.c("HybridNaviBarRender", String.valueOf(th), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259319345")) {
            iSurgeon.surgeon$dispatch("259319345", new Object[]{this});
            return;
        }
        try {
            AHERootView aHERootView = this.a;
            kotlin.l lVar = null;
            if (aHERootView != null) {
                AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
                String str = aHETemplateItem != null ? aHETemplateItem.templateUrl : null;
                sa0.a aVar = this.d;
                if (aVar == null) {
                    i.o("naviBarData");
                    throw null;
                }
                AHETemplateItem aHETemplateItemA = aVar.a();
                if (i.a(str, aHETemplateItemA != null ? aHETemplateItemA.templateUrl : null)) {
                    return;
                }
            }
            sa0.a aVar2 = this.d;
            if (aVar2 == null) {
                i.o("naviBarData");
                throw null;
            }
            AHETemplateItem aHETemplateItemA2 = aVar2.a();
            if (aHETemplateItemA2 != null) {
                x0 x0Var = this.b;
                if (x0Var == null) {
                    i.o("router");
                    throw null;
                }
                AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItemA2);
                if (aHETemplateItemF == null || aHETemplateItemA2.version > aHETemplateItemF.version) {
                    x0 x0Var2 = this.b;
                    if (x0Var2 == null) {
                        i.o("router");
                        throw null;
                    }
                    x0Var2.h().k(q.b(aHETemplateItemA2));
                    x0 x0Var3 = this.b;
                    if (x0Var3 == null) {
                        i.o("router");
                        throw null;
                    }
                    x0Var3.h().d(new C0198b());
                } else {
                    f(aHETemplateItemF);
                }
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                l.c("HybridNaviBarRender", String.valueOf(th), new Object[0]);
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void e(@Nullable na0.b.C0167b c0167b) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101846548")) {
            iSurgeon.surgeon$dispatch("-101846548", new Object[]{this, c0167b});
        } else {
            this.g = c0167b;
        }
    }

    public final void f(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053614647")) {
            iSurgeon.surgeon$dispatch("-2053614647", new Object[]{this, aHETemplateItem});
            return;
        }
        try {
            x0 x0Var = this.b;
            if (x0Var == null) {
                i.o("router");
                throw null;
            }
            AHEngine aHEngineH = x0Var.h();
            Context context = this.h.getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            }
            Activity activity = (Activity) context;
            f0 f0VarM = aHEngineH.M(activity, aHETemplateItem);
            AHERootView aHERootView = f0VarM != null ? (AHERootView) f0VarM.a : null;
            if (aHERootView == null) {
                x0 x0Var2 = this.b;
                if (x0Var2 == null) {
                    i.o("router");
                    throw null;
                }
                FrameLayout frameLayout = this.c;
                if (frameLayout == null) {
                    i.o("container");
                    throw null;
                }
                f0 f0VarD = x0Var2.d(activity, frameLayout, aHETemplateItem);
                aHERootView = f0VarD != null ? (AHERootView) f0VarD.a : null;
            }
            if (aHERootView != null) {
                this.a = aHERootView;
                FrameLayout frameLayout2 = this.c;
                if (frameLayout2 == null) {
                    i.o("container");
                    throw null;
                }
                frameLayout2.removeAllViews();
                FrameLayout frameLayout3 = new FrameLayout(activity);
                frameLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                frameLayout3.addView(aHERootView);
                FrameLayout frameLayout4 = this.c;
                if (frameLayout4 == null) {
                    i.o("container");
                    throw null;
                }
                frameLayout4.addView(frameLayout3);
                aHERootView.post(new c());
            }
            c();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
