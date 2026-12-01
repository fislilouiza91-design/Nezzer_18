package com.aliexpress.android.aesearch.common.addcartoverlay;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import d61.f;
import java.lang.ref.WeakReference;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @Nullable
    public WeakReference<View> b;

    @Nullable
    public WeakReference<ViewGroup> c;
    public volatile long d;

    public c(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    public static void a(long j, View view, ViewGroup viewGroup, x0 x0Var, AHETemplateItem aHETemplateItem, c cVar, e eVar, jx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084030063")) {
            iSurgeon.surgeon$dispatch("1084030063", new Object[]{cVar, Long.valueOf(j), x0Var, viewGroup, view, bVar, aHETemplateItem, eVar, null});
            return;
        }
        i.f(cVar, "this$0");
        i.f(x0Var, "$engine");
        if (cVar.d != j) {
            return;
        }
        cVar.g(x0Var, viewGroup, view, bVar, aHETemplateItem, eVar);
    }

    public static l b(final x0 x0Var, AHETemplateItem aHETemplateItem, final c cVar, final long j, final ViewGroup viewGroup, final View view, final jx.b bVar, final e eVar, f.e eVar2) {
        AHETemplateItem aHETemplateItemF = null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190527811")) {
            return (l) iSurgeon.surgeon$dispatch("-190527811", new Object[]{x0Var, aHETemplateItem, cVar, Long.valueOf(j), viewGroup, view, bVar, eVar, null, eVar2});
        }
        i.f(x0Var, "$engine");
        i.f(cVar, "this$0");
        try {
            x0Var.u(q.b(aHETemplateItem));
            aHETemplateItemF = x0Var.f(aHETemplateItem);
        } catch (Exception unused) {
        }
        if (aHETemplateItemF == null) {
            return l.a;
        }
        final AHETemplateItem aHETemplateItem2 = aHETemplateItemF;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.b
            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup2 = viewGroup;
                View view2 = view;
                jx.b bVar2 = bVar;
                c.a(j, view2, viewGroup2, x0Var, aHETemplateItem2, cVar, eVar, bVar2);
            }
        });
        return l.a;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951229004")) {
            return ((Long) iSurgeon.surgeon$dispatch("1951229004", new Object[]{this})).longValue();
        }
        this.d++;
        return this.d;
    }

    public final JSONObject d(jx.b bVar, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313336981")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1313336981", new Object[]{this, bVar, Float.valueOf(f), Float.valueOf(f2)});
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject(bVar.d());
        JSONObject jSONObjectA = bVar.a();
        Object objClone = jSONObjectA != null ? jSONObjectA.clone() : null;
        JSONObject jSONObject3 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("containerHeight", Float.valueOf(f));
        jSONObject3.put("containerWidth", Float.valueOf(f2));
        jSONObject.put("model", jSONObject2);
        jSONObject.put(INoCaptchaComponent.status, jSONObject3);
        jSONObject.put(StorageApi.NAME, new JSONObject());
        return jSONObject;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157513317")) {
            iSurgeon.surgeon$dispatch("-1157513317", new Object[]{this});
        } else {
            c();
            h();
        }
    }

    public final void f(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746999589")) {
            iSurgeon.surgeon$dispatch("-1746999589", new Object[]{this, viewGroup});
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AHENativeRecyclerView childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AHENativeRecyclerView) {
                childAt.setNestedScrollingEnabled(false);
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.aesearch.common.addcartoverlay.AddCartOverlayRenderer$buildUserContext$1$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final View g(x0 x0Var, ViewGroup viewGroup, View view, jx.b bVar, AHETemplateItem aHETemplateItem, e eVar) {
        int height;
        int width;
        Object obj;
        e eVar2;
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "356881753")) {
            return (View) iSurgeon.surgeon$dispatch("356881753", new Object[]{this, x0Var, viewGroup, view, bVar, aHETemplateItem, eVar});
        }
        try {
            Context context = viewGroup.getContext();
            if (view.getHeight() <= 0) {
                if (viewGroup.getHeight() > 0) {
                    height = viewGroup.getHeight();
                }
                return null;
            }
            height = view.getHeight();
            int i = height;
            if (view.getWidth() <= 0) {
                if (viewGroup.getWidth() > 0) {
                    width = viewGroup.getWidth();
                }
                return null;
            }
            width = view.getWidth();
            int i2 = width;
            float fM = d.m(i, context);
            if (fM > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                JSONObject jSONObjectD = d(bVar, fM, d.m(i2, context));
                f0 f0VarK = x0Var.k(context, aHETemplateItem);
                if (!f0VarK.c() && (obj = f0VarK.a) != null) {
                    AHERootView aHERootView = (AHERootView) obj;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "981654846")) {
                        eVar2 = (e) iSurgeon2.surgeon$dispatch("981654846", new Object[]{this, eVar});
                    } else {
                        e eVar3 = eVar == null ? new e(7, null) : eVar;
                        eVar3.L(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.AddCartOverlayRenderer$buildUserContext$1$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m364invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m364invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1952068410")) {
                                    iSurgeon3.surgeon$dispatch("1952068410", new Object[]{this});
                                } else {
                                    this.this$0.h();
                                }
                            }
                        });
                        eVar2 = eVar3;
                    }
                    if (!x0Var.s(context, jSONObjectD, aHERootView, 0, new AHERenderOptions.a().j(eVar2).a()).c()) {
                        f(aHERootView);
                        aHERootView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE));
                        i.e(context, "context");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "55430118")) {
                            frameLayout = (FrameLayout) iSurgeon3.surgeon$dispatch("55430118", new Object[]{this, context, Integer.valueOf(i2), Integer.valueOf(i)});
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(i2, i));
                            frameLayout.setBackgroundColor(-1);
                        }
                        frameLayout.setTag("addcart_overlay");
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        frameLayout.addView((View) aHERootView, (ViewGroup.LayoutParams) (InstrumentAPI.support(iSurgeon4, "-842536732") ? (FrameLayout.LayoutParams) iSurgeon4.surgeon$dispatch("-842536732", new Object[]{this}) : new FrameLayout.LayoutParams(-1, -1)));
                        viewGroup.addView(frameLayout);
                        this.b = new WeakReference<>(frameLayout);
                        this.c = new WeakReference<>(viewGroup);
                        frameLayout.bringToFront();
                        return frameLayout;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void h() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276915865")) {
            iSurgeon.surgeon$dispatch("-276915865", new Object[]{this});
            return;
        }
        WeakReference<View> weakReference = this.b;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return;
        }
        WeakReference<ViewGroup> weakReference2 = this.c;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null && i.a(view.getParent(), viewGroup)) {
            viewGroup.removeView(view);
        }
        this.b = null;
        this.c = null;
    }

    @Nullable
    public final void i(@NotNull final ViewGroup viewGroup, @NotNull final View view, @NotNull final jx.b bVar, @Nullable final e eVar) {
        char c;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733227249")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1416100108")) {
            return;
        }
        final x0 x0Var = this.a;
        if (x0Var == null) {
            return;
        }
        final long jC = c();
        h();
        jx.d dVarE = bVar.e();
        if (dVarE.a().length() == 0 || dVarE.b().length() == 0) {
            return;
        }
        final AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = dVarE.a();
        Long lI = s.i(dVarE.c());
        aHETemplateItem.version = lI != null ? lI.longValue() : 0L;
        aHETemplateItem.templateUrl = dVarE.b();
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF != null) {
            c = 3;
            c2 = 2;
            if (aHETemplateItemF.version == aHETemplateItem.version) {
                g(x0Var, viewGroup, view, bVar, aHETemplateItemF, eVar);
                return;
            }
        } else {
            c = 3;
            c2 = 2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-1621140925")) {
            d61.e.b().b(new f.a() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.a
                public final Object run(f.b bVar2) {
                    return c.b(x0Var, aHETemplateItem, this, jC, viewGroup, view, bVar, eVar, (f.e) bVar2);
                }
            });
            return;
        }
        Long lValueOf = Long.valueOf(jC);
        Object[] objArr = new Object[9];
        objArr[0] = this;
        objArr[1] = x0Var;
        objArr[c2] = viewGroup;
        objArr[c] = view;
        objArr[4] = bVar;
        objArr[5] = aHETemplateItem;
        objArr[6] = lValueOf;
        objArr[7] = eVar;
        objArr[8] = null;
        iSurgeon3.surgeon$dispatch("-1621140925", objArr);
    }
}
