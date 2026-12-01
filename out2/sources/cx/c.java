package cx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$assembleFilterModule$panel$1;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import d61.e;
import d61.f;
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
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @Nullable
    public final x0 b;

    @Nullable
    public final yw.a c;

    @NotNull
    public final CategoryContentModule$assembleFilterModule$panel$1 d;

    @Nullable
    public View e;

    @Nullable
    public FrameLayout f;
    public boolean g;

    public c(@Nullable FragmentActivity fragmentActivity, @Nullable x0 x0Var, @Nullable yw.a aVar, @NotNull CategoryContentModule$assembleFilterModule$panel$1 categoryContentModule$assembleFilterModule$panel$1) {
        this.a = fragmentActivity;
        this.b = x0Var;
        this.c = aVar;
        this.d = categoryContentModule$assembleFilterModule$panel$1;
    }

    public static void a(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601928441")) {
            iSurgeon.surgeon$dispatch("601928441", new Object[]{cVar, view});
        } else {
            i.f(cVar, "this$0");
            cVar.f();
        }
    }

    public static Boolean b(final c cVar, final x0 x0Var, final AHETemplateItem aHETemplateItem, final FrameLayout frameLayout, final JSONObject jSONObject, f.e eVar) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782199723")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1782199723", new Object[]{cVar, x0Var, aHETemplateItem, frameLayout, jSONObject, eVar});
        }
        i.f(cVar, "this$0");
        i.f(x0Var, "$router");
        i.f(jSONObject, "$renderData");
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
        return Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cx.b
            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout2 = frameLayout;
                c.c(this.a, z, x0Var, aHETemplateItem, frameLayout2, jSONObject);
            }
        }));
    }

    public static void c(c cVar, boolean z, x0 x0Var, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64705680")) {
            iSurgeon.surgeon$dispatch("64705680", new Object[]{cVar, Boolean.valueOf(z), x0Var, aHETemplateItem, frameLayout, jSONObject});
            return;
        }
        i.f(cVar, "this$0");
        i.f(x0Var, "$router");
        i.f(jSONObject, "$renderData");
        if (cVar.g) {
            AHETemplateItem aHETemplateItemG = z ? cVar.g(x0Var, aHETemplateItem) : null;
            if (aHETemplateItemG == null) {
                return;
            }
            cVar.h(x0Var, frameLayout, aHETemplateItemG, jSONObject);
        }
    }

    public final FrameLayout d() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41113834")) {
            return (FrameLayout) iSurgeon.surgeon$dispatch("-41113834", new Object[]{this});
        }
        FragmentActivity fragmentActivity = this.a;
        View decorView = (fragmentActivity == null || (window = fragmentActivity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView instanceof FrameLayout) {
            return (FrameLayout) decorView;
        }
        return null;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424981101")) {
            iSurgeon.surgeon$dispatch("-424981101", new Object[]{this});
            return;
        }
        f();
        FrameLayout frameLayoutD = d();
        if (frameLayoutD != null) {
            frameLayoutD.removeView(this.e);
        }
        if (frameLayoutD != null) {
            frameLayoutD.removeView(this.f);
        }
        this.e = null;
        this.f = null;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236569853")) {
            iSurgeon.surgeon$dispatch("-1236569853", new Object[]{this});
            return;
        }
        this.g = false;
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            frameLayout.removeAllViews();
        }
        invoke();
    }

    public final AHETemplateItem g(x0 x0Var, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450738605")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("450738605", new Object[]{this, x0Var, aHETemplateItem});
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

    public final void h(x0 x0Var, FrameLayout frameLayout, AHETemplateItem aHETemplateItem, JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677432071")) {
            iSurgeon.surgeon$dispatch("1677432071", new Object[]{this, x0Var, frameLayout, aHETemplateItem, jSONObject});
            return;
        }
        try {
            Context context = frameLayout.getContext();
            f0 f0VarD = x0Var.d(context, frameLayout, aHETemplateItem);
            if (!f0VarD.c() && (obj = f0VarD.a) != null) {
                AHERootView aHERootView = (AHERootView) obj;
                AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().j(this.c).a();
                AHEngine aHEngineH = x0Var.h();
                f0 f0VarX = aHEngineH != null ? aHEngineH.X(context, aHERootView, aHERootView.getAHETemplateItem(), jSONObject, -1, aHERenderOptionsA) : null;
                if (f0VarX != null && !f0VarX.c()) {
                    frameLayout.removeAllViews();
                    frameLayout.addView(aHERootView);
                    AHEngine aHEngineH2 = x0Var.h();
                    if (aHEngineH2 != null) {
                        aHEngineH2.F(aHERootView);
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1327467196")) {
                        iSurgeon2.surgeon$dispatch("1327467196", new Object[]{this});
                        return;
                    }
                    View view = this.e;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    FrameLayout frameLayout2 = this.f;
                    if (frameLayout2 == null) {
                        return;
                    }
                    frameLayout2.setVisibility(0);
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-868100725")) {
                iSurgeon3.surgeon$dispatch("-868100725", new Object[]{this, null, "30002", message});
            } else {
                qx.a.a.a("Page_Category_MainPage", "30002", "filterPanel template=, ".concat(message), i0.i(new Pair[]{new Pair("renderType", IGlobalHouyiService.Constant.TYPE_AHE), new Pair("scenario", "category_filter")}));
            }
            f();
        }
    }

    public final void i(@Nullable JSONObject jSONObject) {
        final x0 x0Var;
        FrameLayout frameLayout;
        AHETemplateItem aHETemplateItem;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835947082")) {
            iSurgeon.surgeon$dispatch("1835947082", new Object[]{this, jSONObject});
            return;
        }
        this.g = false;
        if (jSONObject == null || (x0Var = this.b) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-809236120")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("-809236120", new Object[]{this});
        } else {
            FrameLayout frameLayoutD = d();
            if (frameLayoutD == null) {
                frameLayout = null;
            } else {
                Context context = frameLayoutD.getContext();
                if (this.e == null) {
                    View view = new View(context);
                    view.setBackgroundColor(Integer.MIN_VALUE);
                    view.setVisibility(8);
                    view.setOnClickListener(new ap0.a(this, 5));
                    this.e = view;
                    frameLayoutD.addView(view, new FrameLayout.LayoutParams(-1, -1));
                }
                if (this.f == null) {
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setVisibility(8);
                    frameLayout2.setClickable(true);
                    this.f = frameLayout2;
                    frameLayoutD.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -2, 48));
                }
                frameLayout = this.f;
            }
        }
        if (frameLayout == null) {
            return;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1365392512")) {
            aHETemplateItem = (AHETemplateItem) iSurgeon3.surgeon$dispatch("-1365392512", new Object[]{this, jSONObject3});
        } else {
            String string = jSONObject3 != null ? jSONObject3.getString("name") : null;
            String string2 = jSONObject3 != null ? jSONObject3.getString("templateUrl") : null;
            if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || jSONObject3.getLongValue("version") == 0) {
                aHETemplateItem = null;
            } else {
                AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                aHETemplateItem2.name = string;
                aHETemplateItem2.templateUrl = string2;
                aHETemplateItem2.version = jSONObject3.getLongValue("version");
                aHETemplateItem = aHETemplateItem2;
            }
        }
        if (aHETemplateItem == null) {
            return;
        }
        int intValue = jSONObject.getIntValue("startMargin");
        int intValue2 = jSONObject.getIntValue("topMargin");
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "424246889")) {
            iSurgeon4.surgeon$dispatch("424246889", new Object[]{this, Integer.valueOf(intValue), Integer.valueOf(intValue2)});
        } else {
            View view2 = this.e;
            ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = intValue2;
                View view3 = this.e;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams2);
                }
            }
            FrameLayout frameLayout3 = this.f;
            ViewGroup.LayoutParams layoutParams3 = frameLayout3 != null ? frameLayout3.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.topMargin = intValue2;
                layoutParams4.setMarginStart(intValue);
                FrameLayout frameLayout4 = this.f;
                if (frameLayout4 != null) {
                    frameLayout4.setLayoutParams(layoutParams4);
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1930247249")) {
            jSONObject2 = (JSONObject) iSurgeon5.surgeon$dispatch("1930247249", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject4 = jSONObject.getJSONObject("rawJson");
            Object objClone = jSONObject4 != null ? jSONObject4.clone() : null;
            JSONObject jSONObject5 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            JSONObject jSONObject6 = jSONObject5 == null ? new JSONObject() : jSONObject5;
            JSONObject jSONObject7 = jSONObject.getJSONObject("globalTrace");
            if (jSONObject7 != null) {
                jSONObject6.put("globalTrace", jSONObject7);
            }
            jSONObject2 = jSONObject6;
        }
        AHETemplateItem aHETemplateItemG = g(x0Var, aHETemplateItem);
        if (aHETemplateItemG != null) {
            h(x0Var, frameLayout, aHETemplateItemG, jSONObject2);
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1061959632")) {
            iSurgeon6.surgeon$dispatch("1061959632", new Object[]{this, x0Var, frameLayout, aHETemplateItem, jSONObject2});
            return;
        }
        this.g = true;
        final JSONObject jSONObject8 = jSONObject2;
        final FrameLayout frameLayout5 = frameLayout;
        final AHETemplateItem aHETemplateItem3 = aHETemplateItem;
        e.b().b(new f.a() { // from class: cx.a
            public final Object run(f.b bVar) {
                FrameLayout frameLayout6 = frameLayout5;
                return c.b(this.a, x0Var, aHETemplateItem3, frameLayout6, jSONObject8, (f.e) bVar);
            }
        });
    }
}
