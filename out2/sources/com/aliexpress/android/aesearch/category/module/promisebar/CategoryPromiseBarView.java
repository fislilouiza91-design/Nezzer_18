package com.aliexpress.android.aesearch.category.module.promisebar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.p0;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d61.e;
import d61.f;
import hx.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/promisebar/CategoryPromiseBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lhx/j;", "promise", "Lcom/ahe/android/hybridengine/x0;", "engine", InitSecurityBridge.BLANK_STRING, "dxPageName", "dxSpm", "Lkotlin/l;", "render", "(Lhx/j;Lcom/ahe/android/hybridengine/x0;Ljava/lang/String;Ljava/lang/String;)V", "release", "()V", "onDetachedFromWindow", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryPromiseBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final p0 a;

    @Nullable
    public AHERootView b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryPromiseBarView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.a = new p0();
        setClickable(true);
    }

    public static Boolean a(final CategoryPromiseBarView categoryPromiseBarView, final x0 x0Var, final AHETemplateItem aHETemplateItem, final j jVar, final String str, final String str2, f.e eVar) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369200406")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1369200406", new Object[]{categoryPromiseBarView, x0Var, aHETemplateItem, jVar, str, str2, eVar});
        }
        try {
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.k(q.b(aHETemplateItem));
                lVar = l.a;
            } else {
                lVar = null;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        final boolean z = Result.isSuccess-impl(obj);
        return Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.android.aesearch.category.module.promisebar.b
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                String str4 = str2;
                CategoryPromiseBarView.b(this.a, z, x0Var, aHETemplateItem, jVar, str3, str4);
            }
        }));
    }

    public static void b(CategoryPromiseBarView categoryPromiseBarView, boolean z, x0 x0Var, AHETemplateItem aHETemplateItem, j jVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040157704")) {
            iSurgeon.surgeon$dispatch("1040157704", new Object[]{categoryPromiseBarView, Boolean.valueOf(z), x0Var, aHETemplateItem, jVar, str, str2});
            return;
        }
        if (categoryPromiseBarView.c && categoryPromiseBarView.isAttachedToWindow()) {
            AHETemplateItem aHETemplateItemF = z ? categoryPromiseBarView.f(x0Var, aHETemplateItem) : null;
            if (aHETemplateItemF == null) {
                categoryPromiseBarView.g();
            } else {
                categoryPromiseBarView.i(jVar, x0Var, aHETemplateItemF, str, str2);
            }
        }
    }

    public final AHERenderOptions c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208632620")) {
            return (AHERenderOptions) iSurgeon.surgeon$dispatch("-1208632620", new Object[]{this});
        }
        AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth() > 0 ? getMeasuredWidth() : getResources().getDisplayMetrics().widthPixels, 1073741824)).a();
        i.e(aHERenderOptionsA, "Builder()\n            .w…LY))\n            .build()");
        return aHERenderOptionsA;
    }

    public final void d(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877289117")) {
            iSurgeon.surgeon$dispatch("1877289117", new Object[]{this, view});
            return;
        }
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).setNestedScrollingEnabled(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                i.e(childAt, "view.getChildAt(i)");
                d(childAt);
            }
        }
    }

    public final AHERootView e(x0 x0Var, AHETemplateItem aHETemplateItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458637089")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("458637089", new Object[]{this, x0Var, aHETemplateItem});
        }
        if (this.b == null) {
            f0 f0VarK = x0Var.k(getContext(), aHETemplateItem);
            if (f0VarK.c() || (obj = f0VarK.a) == null) {
                return null;
            }
            this.b = (AHERootView) obj;
            removeAllViews();
            addView((View) this.b, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -2));
        }
        return this.b;
    }

    public final AHETemplateItem f(x0 x0Var, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587335255")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-1587335255", new Object[]{this, x0Var, aHETemplateItem});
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
        if (InstrumentAPI.support(iSurgeon, "-2120468329")) {
            iSurgeon.surgeon$dispatch("-2120468329", new Object[]{this});
        } else {
            setVisibility(8);
        }
    }

    public final boolean h(j jVar, x0 x0Var, AHERootView aHERootView, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976958231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1976958231", new Object[]{this, jVar, x0Var, aHERootView, str, str2})).booleanValue();
        }
        try {
            if (!x0Var.s(getContext(), this.a.a(jVar.a(), str, str2), aHERootView, 0, c()).c()) {
                setVisibility(0);
                AHEngine aHEngineH = x0Var.h();
                if (aHEngineH != null) {
                    aHEngineH.F(aHERootView);
                }
                d(aHERootView);
                return true;
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            j(jVar, str, "renderDataOnly ".concat(message));
        }
        return false;
    }

    public final void i(j jVar, x0 x0Var, AHETemplateItem aHETemplateItem, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276724619")) {
            iSurgeon.surgeon$dispatch("-1276724619", new Object[]{this, jVar, x0Var, aHETemplateItem, str, str2});
            return;
        }
        try {
            AHERootView aHERootViewE = e(x0Var, aHETemplateItem);
            if (aHERootViewE == null) {
                g();
                return;
            }
            aHERootViewE.setAHETemplateItem(aHETemplateItem);
            if (x0Var.s(getContext(), this.a.a(jVar.a(), str, str2), aHERootViewE, 0, c()).c()) {
                setVisibility(0);
                return;
            }
            setVisibility(0);
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.F(aHERootViewE);
            }
            d(aHERootViewE);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            j(jVar, str, message);
            release();
        }
    }

    public final void j(j jVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294625676")) {
            iSurgeon.surgeon$dispatch("294625676", new Object[]{this, jVar, str, "30002", str2});
            return;
        }
        qx.a.a.a(str, "30002", "promiseBar template=" + jVar.b() + ", version=" + jVar.d() + ", " + str2, i0.i(new Pair[]{new Pair("renderType", IGlobalHouyiService.Constant.TYPE_AHE), new Pair("scenario", "category")}));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247013970")) {
            iSurgeon.surgeon$dispatch("-1247013970", new Object[]{this});
        } else {
            this.c = false;
            super.onDetachedFromWindow();
        }
    }

    public final void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059981846")) {
            iSurgeon.surgeon$dispatch("-1059981846", new Object[]{this});
            return;
        }
        this.c = false;
        this.b = null;
        removeAllViews();
        g();
    }

    public final void render(@NotNull final j promise, @Nullable final x0 engine, @NotNull final String dxPageName, @NotNull final String dxSpm) {
        x0 x0Var;
        char c;
        char c2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524637235")) {
            iSurgeon.surgeon$dispatch("1524637235", new Object[]{this, promise, engine, dxPageName, dxSpm});
            return;
        }
        i.f(promise, "promise");
        i.f(dxPageName, "dxPageName");
        i.f(dxSpm, "dxSpm");
        this.c = false;
        if (engine == null) {
            release();
            return;
        }
        if (!promise.e()) {
            release();
            return;
        }
        final AHETemplateItem aHETemplateItemB = this.a.b(promise);
        if (aHETemplateItemB == null) {
            release();
            return;
        }
        AHERootView aHERootView = this.b;
        AHETemplateItem aHETemplateItem = aHERootView != null ? aHERootView.getAHETemplateItem() : null;
        if (aHETemplateItem == null || !i.a(aHETemplateItem.name, aHETemplateItemB.name)) {
            x0Var = engine;
            c = 4;
            c2 = 3;
        } else {
            c = 4;
            c2 = 3;
            if (aHETemplateItem.version == aHETemplateItemB.version) {
                try {
                    AHERootView aHERootView2 = this.b;
                    i.c(aHERootView2);
                    x0Var = engine;
                    try {
                        obj = Result.constructor-impl(Boolean.valueOf(h(promise, x0Var, aHERootView2, dxPageName, dxSpm)));
                    } catch (Throwable th) {
                        th = th;
                        obj = Result.constructor-impl(g.a(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    x0Var = engine;
                }
                Boolean bool = Boolean.FALSE;
                if (Result.isFailure-impl(obj)) {
                    obj = bool;
                }
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
            } else {
                x0Var = engine;
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1252312509")) {
            iSurgeon2.surgeon$dispatch("1252312509", new Object[]{this});
        } else {
            this.b = null;
            removeAllViews();
        }
        AHETemplateItem aHETemplateItemF = f(x0Var, aHETemplateItemB);
        if (aHETemplateItemF != null) {
            i(promise, x0Var, aHETemplateItemF, dxPageName, dxSpm);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "2036289714")) {
            this.c = true;
            e.b().b(new f.a() { // from class: com.aliexpress.android.aesearch.category.module.promisebar.a
                public final Object run(f.b bVar) {
                    return CategoryPromiseBarView.a(this.a, engine, aHETemplateItemB, promise, dxPageName, dxSpm, (f.e) bVar);
                }
            });
            return;
        }
        Object[] objArr = new Object[6];
        objArr[0] = this;
        objArr[1] = promise;
        objArr[2] = engine;
        objArr[c2] = aHETemplateItemB;
        objArr[c] = dxPageName;
        objArr[5] = dxSpm;
        iSurgeon3.surgeon$dispatch("2036289714", objArr);
    }
}
