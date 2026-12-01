package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.DelayCompensationHolder;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nNativeJSI2QHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeJSI2QHolder.kt\ncom/alibaba/aliexpress/android/search/core/ahe/holder/NativeJSI2QHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ViewGroup f6915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AHEListBean f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ViewGroup f6917c;

    public static final class a implements d5.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f6919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ JSONObject f6920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ x0 f6921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f6922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AHEListBean f6923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ qb.a f6924g;

        public a(Context context, JSONObject jSONObject, x0 x0Var, ViewGroup viewGroup, AHEListBean aHEListBean, qb.a aVar) {
            this.f6919b = context;
            this.f6920c = jSONObject;
            this.f6921d = x0Var;
            this.f6922e = viewGroup;
            this.f6923f = aHEListBean;
            this.f6924g = aVar;
        }

        @Override // d5.g
        public final void onNotificationListener(@Nullable d5.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1643167769")) {
                iSurgeon.surgeon$dispatch("-1643167769", new Object[]{this, cVar});
                return;
            }
            ArrayList arrayList = cVar.f12778a;
            if (arrayList != null && arrayList.size() > 0) {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) cVar.f12778a.get(0);
                kotlin.jvm.internal.i.e(aHETemplateItem, "downloadTemplate");
                p.this.l(this.f6919b, this.f6920c, this.f6921d, this.f6922e, aHETemplateItem, this.f6923f, this.f6924g);
            }
        }
    }

    public static void a(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52969088")) {
            iSurgeon.surgeon$dispatch("-52969088", new Object[]{viewGroup});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "$rootView");
        viewGroup.setScaleX(1.0f);
        viewGroup.setRotationY(0.0f);
    }

    public static void b(final ViewGroup viewGroup, final boolean z10, RelativeLayout relativeLayout, AHERootView aHERootView, final p pVar, final AHEListBean aHEListBean, x0 x0Var, Context context, JSONObject jSONObject, qb.a aVar) {
        HashMap<String, Object> mExtraObj;
        HashMap<String, Object> mExtraObj2;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062320520")) {
            iSurgeon.surgeon$dispatch("-1062320520", new Object[]{viewGroup, Boolean.valueOf(z10), relativeLayout, aHERootView, pVar, aHEListBean, x0Var, context, jSONObject, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "$rootView");
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(x0Var, "$engine");
        kotlin.jvm.internal.i.f(context, "$context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, viewGroup.getMeasuredHeight());
        layoutParams.gravity = 80;
        if (z10) {
            relativeLayout.setBackgroundResource(2131231257);
        } else {
            relativeLayout.setBackgroundResource(2131231256);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        p.d((p) pVar, (ViewGroup) viewGroup, (AHEListBean) aHEListBean, view);
                        break;
                    case 1:
                        DelayCompensationHolder.T((DelayCompensationHolder) pVar, (com.aliexpress.android.order.viewmodel.d) viewGroup, (x70.a) aHEListBean, view);
                        break;
                    default:
                        HomeQuickDebugActivity.q((HomeQuickDebugActivity) pVar, (String) viewGroup, (com.aliexpress.module.home.debug.a) aHEListBean, view);
                        break;
                }
            }
        });
        aHERootView.setTag(2131365169, pVar);
        relativeLayout.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        aHERootView.setId(2131366701);
        relativeLayout.addView(aHERootView, layoutParams2);
        pVar.f6915a = viewGroup;
        pVar.f6916b = aHEListBean;
        viewGroup.addView(relativeLayout, layoutParams);
        f0<AHERootView> f0VarS = x0Var.s(context, jSONObject, aHERootView, -1, new AHERenderOptions.a().j(aVar).a());
        if (f0VarS == null || f0VarS.c()) {
            return;
        }
        if (((aHEListBean == null || (mExtraObj2 = aHEListBean.getMExtraObj()) == null) ? null : mExtraObj2.get("storage")) == null) {
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.F(aHERootView);
            }
            if (aHEListBean != null && (mExtraObj = aHEListBean.getMExtraObj()) != null) {
                mExtraObj.put("storage", Boolean.TRUE);
            }
        }
        aHERootView.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.n
            @Override // java.lang.Runnable
            public final void run() {
                p.f(this.f6911a, z10);
            }
        });
    }

    public static void c(p pVar, ViewGroup viewGroup, AHEListBean aHEListBean, View view) {
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595654951")) {
            iSurgeon.surgeon$dispatch("-1595654951", new Object[]{pVar, viewGroup, aHEListBean, view});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(viewGroup, "$rootView");
        pVar.j(viewGroup);
        if (aHEListBean == null || (mExtraObj = aHEListBean.getMExtraObj()) == null) {
            return;
        }
        mExtraObj.remove("i2qInfo");
        mExtraObj.remove("i2qAnimate");
        mExtraObj.remove("storage");
    }

    public static void d(p pVar, ViewGroup viewGroup, AHEListBean aHEListBean, View view) {
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746994897")) {
            iSurgeon.surgeon$dispatch("-746994897", new Object[]{pVar, viewGroup, aHEListBean, view});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(viewGroup, "$rootView");
        pVar.j(viewGroup);
        if (aHEListBean == null || (mExtraObj = aHEListBean.getMExtraObj()) == null) {
            return;
        }
        mExtraObj.remove("i2qInfo");
        mExtraObj.remove("i2qAnimate");
        mExtraObj.remove("storage");
    }

    public static void e(p pVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901637520")) {
            iSurgeon.surgeon$dispatch("1901637520", new Object[]{pVar, Boolean.valueOf(z10)});
        } else {
            kotlin.jvm.internal.i.f(pVar, "this$0");
            pVar.m(z10);
        }
    }

    public static void f(p pVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947712481")) {
            iSurgeon.surgeon$dispatch("-1947712481", new Object[]{pVar, Boolean.valueOf(z10)});
        } else {
            kotlin.jvm.internal.i.f(pVar, "this$0");
            pVar.m(z10);
        }
    }

    public static void g(ViewGroup viewGroup, View view) {
        ViewPropertyAnimator viewPropertyAnimatorRotationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586514089")) {
            iSurgeon.surgeon$dispatch("-586514089", new Object[]{viewGroup, view});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "$rootView");
        viewGroup.setScaleX(-1.0f);
        view.setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorRotationY = viewPropertyAnimatorAnimate.rotationY(180.0f)) == null || (duration = viewPropertyAnimatorRotationY.setDuration(300L)) == null || (interpolator = duration.setInterpolator(new LinearInterpolator())) == null) {
            return;
        }
        interpolator.withEndAction(new o(viewGroup, 0));
    }

    public final void h() {
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035730400")) {
            iSurgeon.surgeon$dispatch("-2035730400", new Object[]{this});
            return;
        }
        j(this.f6917c);
        AHEListBean aHEListBean = this.f6916b;
        if (aHEListBean == null || (mExtraObj = aHEListBean.getMExtraObj()) == null) {
            return;
        }
        mExtraObj.remove("i2qInfo");
        mExtraObj.remove("i2qAnimate");
        mExtraObj.remove("storage");
    }

    @Nullable
    public final ViewGroup i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1959296495") ? (ViewGroup) iSurgeon.surgeon$dispatch("-1959296495", new Object[]{this}) : this.f6915a;
    }

    public final void j(@Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608232701")) {
            iSurgeon.surgeon$dispatch("-608232701", new Object[]{this, viewGroup});
            return;
        }
        za.a.f17434a.i();
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(2131366700) : null;
        View view = viewFindViewById != null ? viewFindViewById : null;
        if (view == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public final void k(@NotNull Context context, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @NotNull x0 x0Var, @NotNull ViewGroup viewGroup, @Nullable AHEListBean aHEListBean, @Nullable qb.a aVar) {
        JSONArray jSONArray;
        JSONObject jSONObject3;
        Object obj;
        JSONObject data;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        Object next;
        JSONObject jSONObject6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-633473026")) {
            iSurgeon.surgeon$dispatch("-633473026", new Object[]{this, context, jSONObject, jSONObject2, x0Var, viewGroup, aHEListBean, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(jSONObject, AHEScrollableLayout.MSG_PROPERTY_data);
        kotlin.jvm.internal.i.f(x0Var, "engine");
        kotlin.jvm.internal.i.f(viewGroup, "rootView");
        String string = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data).getString("tItemType");
        if (string == null || (jSONArray = jSONObject.getJSONArray("templates")) == null || jSONArray.size() == 0) {
            return;
        }
        this.f6917c = viewGroup;
        JSONObject jSONObject7 = null;
        if (za.a.f17434a.i()) {
            Iterator<Object> it = jSONArray.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    jSONObject6 = next instanceof JSONObject ? (JSONObject) next : null;
                }
            } while (!kotlin.jvm.internal.i.a(jSONObject6 != null ? jSONObject6.getString("templateName") : null, string));
            jSONObject3 = next instanceof JSONObject ? (JSONObject) next : null;
        } else {
            jSONObject3 = jSONArray.getJSONObject(0);
        }
        String string2 = jSONObject3 != null ? jSONObject3.getString("url") : null;
        if (string2 == null) {
            return;
        }
        try {
            String string3 = jSONObject3.getString("version");
            obj = Result.constructor-impl(string3 != null ? Long.valueOf(Long.parseLong(string3)) : null);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Long l10 = (Long) obj;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            String string4 = jSONObject3.getString("templateName");
            if (string4 == null) {
                return;
            }
            JSONObject jSONObject8 = jSONObject2.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status);
            JSONObject jSONObject9 = jSONObject.getJSONObject("itemViewSize");
            int intValue = jSONObject9 != null ? jSONObject9.getIntValue("height") : 0;
            if (intValue > 0) {
                int iM = o6.d.m(intValue * 1.0f, context);
                if (jSONObject8 != null) {
                    jSONObject8.put("containerHeight", (Object) Integer.valueOf(iM));
                }
            }
            if (viewGroup.getChildCount() > 0) {
                View childAt = viewGroup.getChildAt(0);
                AHERootView aHERootView = childAt instanceof AHERootView ? (AHERootView) childAt : null;
                if (aHERootView != null && (data = aHERootView.getData()) != null && (jSONObject4 = data.getJSONObject("model")) != null && (jSONObject5 = jSONObject4.getJSONObject("trace")) != null) {
                    jSONObject7 = jSONObject5.getJSONObject("utLogMap");
                }
            }
            if (jSONObject8 != null) {
                jSONObject8.put("productUtLogMap", (Object) jSONObject7);
            }
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("model", jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data));
            jSONObject10.put(AHEScrollableLayout.MSG_PROPERTY_status, jSONObject8);
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = string4;
            aHETemplateItem.templateUrl = string2;
            aHETemplateItem.version = jLongValue;
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            if (aHETemplateItemF != null && aHETemplateItemF.version == aHETemplateItem.version) {
                l(context, jSONObject10, x0Var, viewGroup, aHETemplateItemF, aHEListBean, aVar);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(aHETemplateItem);
            x0Var.o(new a(context, jSONObject10, x0Var, viewGroup, aHEListBean, aVar));
            x0Var.e(arrayList);
        }
    }

    public final void l(final Context context, final JSONObject jSONObject, final x0 x0Var, final ViewGroup viewGroup, AHETemplateItem aHETemplateItem, final AHEListBean aHEListBean, final qb.a aVar) {
        HashMap<String, Object> mExtraObj;
        HashMap<String, Object> mExtraObj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108652493")) {
            iSurgeon.surgeon$dispatch("-1108652493", new Object[]{this, context, jSONObject, x0Var, viewGroup, aHETemplateItem, aHEListBean, aVar});
            return;
        }
        f0<AHERootView> f0VarD = x0Var.d(context, viewGroup, aHETemplateItem);
        final boolean zA = kotlin.jvm.internal.i.a(jSONObject.getJSONObject("model").getString("animate"), "true");
        final AHERootView aHERootView = f0VarD.f5124a;
        if (aHERootView == null || f0VarD.c()) {
            return;
        }
        final RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2131366700);
        if (za.a.f17434a.i()) {
            viewGroup.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.k
                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject2 = jSONObject;
                    p.b(viewGroup, zA, relativeLayout, aHERootView, this, aHEListBean, x0Var, context, jSONObject2, aVar);
                }
            });
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, viewGroup.getHeight());
        layoutParams.gravity = 80;
        if (zA) {
            relativeLayout.setBackgroundResource(2131231257);
        } else {
            relativeLayout.setBackgroundResource(2131231256);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p.c(this.f6889a, viewGroup, aHEListBean, view);
            }
        });
        aHERootView.setTag(2131365169, this);
        relativeLayout.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        aHERootView.setId(2131366701);
        relativeLayout.addView(aHERootView, layoutParams2);
        this.f6915a = viewGroup;
        this.f6916b = aHEListBean;
        viewGroup.addView(relativeLayout, layoutParams);
        f0<AHERootView> f0VarS = x0Var.s(context, jSONObject, aHERootView, -1, new AHERenderOptions.a().j(aVar).a());
        if (f0VarS == null || f0VarS.c()) {
            return;
        }
        if (((aHEListBean == null || (mExtraObj2 = aHEListBean.getMExtraObj()) == null) ? null : mExtraObj2.get("storage")) == null) {
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.F(aHERootView);
            }
            if (aHEListBean != null && (mExtraObj = aHEListBean.getMExtraObj()) != null) {
                mExtraObj.put("storage", Boolean.TRUE);
            }
        }
        aHERootView.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.j
            @Override // java.lang.Runnable
            public final void run() {
                p.e(this.f6892a, zA);
            }
        });
    }

    public final void m(boolean z10) {
        HashMap<String, Object> mExtraObj;
        ViewPropertyAnimator viewPropertyAnimatorRotationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        ViewPropertyAnimator interpolator;
        HashMap<String, Object> mExtraObj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39389633")) {
            iSurgeon.surgeon$dispatch("-39389633", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        ViewGroup viewGroup = this.f6915a;
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(2131366700) : null;
        if (viewFindViewById == null) {
            viewFindViewById = null;
        }
        if (viewFindViewById == null) {
            return;
        }
        AHEListBean aHEListBean = this.f6916b;
        if (((aHEListBean == null || (mExtraObj2 = aHEListBean.getMExtraObj()) == null) ? null : mExtraObj2.get("i2qAnimate")) != null) {
            viewFindViewById.setVisibility(0);
            return;
        }
        if (z10) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "275717306")) {
                iSurgeon2.surgeon$dispatch("275717306", new Object[]{this, viewFindViewById});
            } else {
                ViewGroup viewGroup2 = this.f6915a;
                if (viewGroup2 == null) {
                    viewFindViewById.setVisibility(0);
                } else {
                    try {
                        viewGroup2.setCameraDistance(12000 * viewGroup2.getResources().getDisplayMetrics().density);
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup2.animate();
                        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorRotationY = viewPropertyAnimatorAnimate.rotationY(90.0f)) != null && (duration = viewPropertyAnimatorRotationY.setDuration(300L)) != null && (startDelay = duration.setStartDelay(200L)) != null && (interpolator = startDelay.setInterpolator(new LinearInterpolator())) != null) {
                            interpolator.withEndAction(new l(viewGroup2, viewFindViewById, 0));
                        }
                    } catch (Exception e10) {
                        viewGroup2.setRotationY(0.0f);
                        viewGroup2.setScaleX(1.0f);
                        viewFindViewById.setVisibility(0);
                        com.aliexpress.service.utils.l.a("NativeJSI2QHolder", "Flip Animation Error", new Object[]{e10.toString()});
                    }
                }
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "810702773")) {
                iSurgeon3.surgeon$dispatch("810702773", new Object[]{this, viewFindViewById});
            } else {
                viewFindViewById.setVisibility(0);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(200L);
                viewFindViewById.startAnimation(alphaAnimation);
                View viewFindViewById2 = viewFindViewById.findViewById(2131366701);
                View view = viewFindViewById2 != null ? viewFindViewById2 : null;
                if (view != null) {
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 1000.0f, 0.0f);
                    translateAnimation.setDuration(300L);
                    translateAnimation.setStartOffset(200L);
                    translateAnimation.setFillBefore(true);
                    view.startAnimation(translateAnimation);
                }
            }
        }
        AHEListBean aHEListBean2 = this.f6916b;
        if (aHEListBean2 == null || (mExtraObj = aHEListBean2.getMExtraObj()) == null) {
            return;
        }
        mExtraObj.put("i2qAnimate", Boolean.TRUE);
    }
}
