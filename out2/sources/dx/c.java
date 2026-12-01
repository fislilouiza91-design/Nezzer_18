package dx;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.event.PopGravity;
import com.aliexpress.android.aesearch.category.module.content.CategoryEventEffectsImpl$showPopWindow$window$1;
import com.aliexpress.android.aesearch.category.usecase.PopWindowStatus;
import com.aliexpress.android.aesearch.category.usecase.h0;
import com.aliexpress.android.aesearch.category.usecase.p0;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d61.e;
import d61.f;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xw.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final x0 b;

    @NotNull
    public final CategoryEventEffectsImpl$showPopWindow$window$1 c;

    @NotNull
    public final h0 d;

    @NotNull
    public final p0 e;

    @Nullable
    public Dialog f;

    @Nullable
    public AHERootView g;
    public boolean h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FrameLayout a;

        @NotNull
        public final x0 b;

        @NotNull
        public final d c;

        @NotNull
        public final AHETemplateItem d;

        public a(@NotNull FrameLayout frameLayout, @NotNull x0 x0Var, @NotNull d dVar, @NotNull AHETemplateItem aHETemplateItem) {
            i.f(x0Var, "router");
            i.f(dVar, "event");
            this.a = frameLayout;
            this.b = x0Var;
            this.c = dVar;
            this.d = aHETemplateItem;
        }

        @NotNull
        public final FrameLayout a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1996795721") ? (FrameLayout) iSurgeon.surgeon$dispatch("1996795721", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-185781643") ? (String) iSurgeon.surgeon$dispatch("-185781643", new Object[]{this}) : "Page_Category_MainPage";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-504622709") ? (String) iSurgeon.surgeon$dispatch("-504622709", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
        }

        @NotNull
        public final d d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "940893021") ? (d) iSurgeon.surgeon$dispatch("940893021", new Object[]{this}) : this.c;
        }

        @NotNull
        public final x0 e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1600227779") ? (x0) iSurgeon.surgeon$dispatch("-1600227779", new Object[]{this}) : this.b;
        }

        @NotNull
        public final AHETemplateItem f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-843835425") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-843835425", new Object[]{this}) : this.d;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PopGravity.values().length];
            iArr[PopGravity.CENTER.ordinal()] = 1;
            iArr[PopGravity.BOTTOM.ordinal()] = 2;
            a = iArr;
        }
    }

    public c(@NotNull Context context, @Nullable x0 x0Var, @NotNull CategoryEventEffectsImpl$showPopWindow$window$1 categoryEventEffectsImpl$showPopWindow$window$1) {
        i.f(categoryEventEffectsImpl$showPopWindow$window$1, "onDismissed");
        this.a = context;
        this.b = x0Var;
        this.c = categoryEventEffectsImpl$showPopWindow$window$1;
        this.d = new h0();
        this.e = new p0();
    }

    public static void a(c cVar, boolean z, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922874569")) {
            iSurgeon.surgeon$dispatch("1922874569", new Object[]{cVar, Boolean.valueOf(z), aVar});
            return;
        }
        i.f(cVar, "this$0");
        if (!cVar.h || cVar.d.a() == PopWindowStatus.DESTROYED) {
            return;
        }
        AHETemplateItem aHETemplateItemF = z ? cVar.f(aVar.e(), aVar.f()) : null;
        if (aHETemplateItemF == null) {
            cVar.g();
        } else {
            cVar.h(aVar, aHETemplateItemF);
        }
    }

    public static void b(c cVar, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039192775")) {
            iSurgeon.surgeon$dispatch("2039192775", new Object[]{cVar, dialogInterface});
            return;
        }
        i.f(cVar, "this$0");
        if (cVar.d.b()) {
            cVar.c.invoke();
        }
    }

    public static Boolean c(final c cVar, final a aVar, f.e eVar) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784491839")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1784491839", new Object[]{cVar, aVar, eVar});
        }
        i.f(cVar, "this$0");
        try {
            AHEngine aHEngineH = aVar.e().h();
            if (aHEngineH != null) {
                aHEngineH.k(q.b(aVar.f()));
                lVar = l.a;
            } else {
                lVar = null;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        final boolean z = Result.isSuccess-impl(obj);
        return Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: dx.b
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.a, z, aVar);
            }
        }));
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342158526")) {
            iSurgeon.surgeon$dispatch("-342158526", new Object[]{this});
        } else if (this.d.b()) {
            i();
        }
    }

    public final AHERootView e(FrameLayout frameLayout, x0 x0Var, AHETemplateItem aHETemplateItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404460763")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("404460763", new Object[]{this, frameLayout, x0Var, aHETemplateItem});
        }
        if (this.g == null) {
            f0 f0VarK = x0Var.k(this.a, aHETemplateItem);
            if (f0VarK.c() || (obj = f0VarK.a) == null) {
                return null;
            }
            this.g = (AHERootView) obj;
            frameLayout.removeAllViews();
            View view = this.g;
            View view2 = view != null ? view : null;
            if (view2 != null) {
                frameLayout.addView(view2);
            }
        }
        return this.g;
    }

    public final AHETemplateItem f(x0 x0Var, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891050592")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("891050592", new Object[]{this, x0Var, aHETemplateItem});
        }
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF != null) {
            return aHETemplateItemF;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            return aHEngineH.l(aHETemplateItem);
        }
        return null;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606749729")) {
            iSurgeon.surgeon$dispatch("1606749729", new Object[]{this});
            return;
        }
        h0 h0Var = this.d;
        h0Var.c();
        h0Var.b();
        i();
    }

    public final void h(a aVar, AHETemplateItem aHETemplateItem) {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806716429")) {
            iSurgeon.surgeon$dispatch("1806716429", new Object[]{this, aVar, aHETemplateItem});
            return;
        }
        try {
            AHERootView aHERootViewE = e(aVar.a(), aVar.e(), aHETemplateItem);
            if (aHERootViewE == null) {
                g();
                return;
            }
            aHERootViewE.setAHETemplateItem(aHETemplateItem);
            if (aVar.e().s(this.a, this.e.a(aVar.d().a(), aVar.b(), aVar.c()), aHERootViewE, 0, new AHERenderOptions.a().a()).c() || (aHEngineH = aVar.e().h()) == null) {
                return;
            }
            aHEngineH.F(aHERootViewE);
        } catch (Exception e) {
            d dVarD = aVar.d();
            String strB = aVar.b();
            String message = e.getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-942314760")) {
                iSurgeon2.surgeon$dispatch("-942314760", new Object[]{this, dVarD, strB, "30002", message});
            } else {
                qx.a.a.a(strB, "30002", "popWindow template=" + dVarD.c() + ", version=" + dVarD.e() + ", " + message, i0.i(new Pair[]{new Pair("renderType", IGlobalHouyiService.Constant.TYPE_AHE), new Pair("scenario", "category")}));
            }
            g();
        }
    }

    public final void i() {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660683549")) {
            iSurgeon.surgeon$dispatch("1660683549", new Object[]{this});
            return;
        }
        this.h = false;
        this.g = null;
        try {
            Dialog dialog = this.f;
            if (dialog != null) {
                dialog.dismiss();
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        this.f = null;
    }

    public final void j(@NotNull d dVar) {
        AHETemplateItem aHETemplateItem;
        int i;
        Dialog dialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352641769")) {
            iSurgeon.surgeon$dispatch("-1352641769", new Object[]{this, dVar, "Page_Category_MainPage", InitSecurityBridge.BLANK_STRING});
            return;
        }
        i.f(dVar, "event");
        if (this.d.c()) {
            x0 x0Var = this.b;
            if (x0Var == null) {
                g();
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "162940039")) {
                aHETemplateItem = (AHETemplateItem) iSurgeon2.surgeon$dispatch("162940039", new Object[]{this, dVar});
            } else {
                Long lI = s.i(dVar.e());
                long jLongValue = lI != null ? lI.longValue() : 0L;
                if (dVar.c().length() == 0 || dVar.d().length() == 0 || jLongValue == 0) {
                    aHETemplateItem = null;
                } else {
                    aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = dVar.c();
                    aHETemplateItem.templateUrl = dVar.d();
                    aHETemplateItem.version = jLongValue;
                }
            }
            if (aHETemplateItem == null) {
                g();
                return;
            }
            Context context = this.a;
            FrameLayout frameLayout = new FrameLayout(context);
            PopGravity popGravityB = dVar.b();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "959199844")) {
                dialog = (Dialog) iSurgeon3.surgeon$dispatch("959199844", new Object[]{this, frameLayout, popGravityB});
            } else {
                Dialog dialog2 = new Dialog(context);
                dialog2.requestWindowFeature(1);
                dialog2.setContentView(frameLayout);
                dialog2.setCanceledOnTouchOutside(true);
                dialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dx.a
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        c.b(this.a, dialogInterface);
                    }
                });
                Window window = dialog2.getWindow();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-916191473")) {
                    iSurgeon4.surgeon$dispatch("-916191473", new Object[]{this, window, popGravityB});
                } else if (window != null) {
                    window.setDimAmount(0.5f);
                    int i2 = b.a[popGravityB.ordinal()];
                    if (i2 == 1) {
                        i = 17;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = 80;
                    }
                    window.setGravity(i);
                    window.setLayout(-1, -2);
                }
                dialog = dialog2;
            }
            this.f = dialog;
            dialog.show();
            a aVar = new a(frameLayout, x0Var, dVar, aHETemplateItem);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-335760449")) {
                iSurgeon5.surgeon$dispatch("-335760449", new Object[]{this, aVar});
                return;
            }
            this.h = false;
            AHETemplateItem aHETemplateItemF = f(aVar.e(), aVar.f());
            if (aHETemplateItemF != null) {
                h(aVar, aHETemplateItemF);
                return;
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "870422906")) {
                iSurgeon6.surgeon$dispatch("870422906", new Object[]{this, aVar});
            } else {
                this.h = true;
                e.b().b(new bu0.f(this, aVar));
            }
        }
    }
}
