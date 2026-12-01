package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEOptimizeConfig;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeflash.reach.TRTriggerController;
import com.taobao.tao.log.task.StartUpRequestTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public AHEListBean f6866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public FrameLayout f6867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ViewGroup f6868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public c f6869d;

    public static void a(FrameLayout frameLayout, JSONObject jSONObject, Context context, FrameLayout frameLayout2, AHERootView aHERootView, x0 x0Var, qb.a aVar, AHEListBean aHEListBean) {
        AHEngine aHEngineH;
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596654545")) {
            iSurgeon.surgeon$dispatch("-596654545", new Object[]{frameLayout, jSONObject, context, frameLayout2, aHERootView, x0Var, aVar, aHEListBean});
            return;
        }
        kotlin.jvm.internal.i.f(frameLayout, "$rootView");
        kotlin.jvm.internal.i.f(jSONObject, "$initData");
        kotlin.jvm.internal.i.f(context, "$context");
        kotlin.jvm.internal.i.f(x0Var, "$engine");
        kotlin.jvm.internal.i.f(aVar, "$mSearchUserContext");
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, frameLayout.getMeasuredHeight());
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status);
            if (jSONObject2 != null) {
                jSONObject2.put("containerHeight", (Object) Integer.valueOf(o6.d.m(layoutParams.height * 1.0f, context)));
            }
            frameLayout.addView(frameLayout2, layoutParams);
            frameLayout2.addView(aHERootView, layoutParams);
            f0<AHERootView> f0VarS = x0Var.s(context, jSONObject, aHERootView, -1, new AHERenderOptions.a().j(aVar).a());
            if (f0VarS != null && !f0VarS.c()) {
                if (((aHEListBean == null || (mExtraObj = aHEListBean.getMExtraObj()) == null) ? null : mExtraObj.get("storage")) == null && (aHEngineH = x0Var.h()) != null) {
                    aHEngineH.F(aHERootView);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void b(FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761773172")) {
            iSurgeon.surgeon$dispatch("761773172", new Object[]{frameLayout});
        } else {
            frameLayout.requestLayout();
        }
    }

    public final void c() {
        Map<String, String> mCardModalParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772176491")) {
            iSurgeon.surgeon$dispatch("-1772176491", new Object[]{this});
            return;
        }
        this.f6868c = null;
        AHEListBean aHEListBean = this.f6866a;
        if (aHEListBean != null && (mCardModalParams = aHEListBean.getMCardModalParams()) != null) {
            mCardModalParams.clear();
        }
        e(this.f6867b);
    }

    @Nullable
    public final ViewGroup d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1080906106") ? (ViewGroup) iSurgeon.surgeon$dispatch("1080906106", new Object[]{this}) : this.f6868c;
    }

    public final void e(@Nullable FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44918280")) {
            iSurgeon.surgeon$dispatch("44918280", new Object[]{this, frameLayout});
            return;
        }
        c cVar = this.f6869d;
        if (cVar != null && frameLayout != null) {
            frameLayout.removeCallbacks(cVar);
        }
        View viewFindViewById = frameLayout != null ? frameLayout.findViewById(2131366695) : null;
        if (viewFindViewById == null) {
            return;
        }
        frameLayout.removeView(viewFindViewById);
    }

    public final void f(@NotNull Context context, @Nullable JSONObject jSONObject, @NotNull x0 x0Var, @NotNull FrameLayout frameLayout, @Nullable ViewGroup viewGroup, @Nullable AHEListBean aHEListBean, @Nullable AHETemplateItem aHETemplateItem, @Nullable AHETemplateItem aHETemplateItem2, @Nullable qb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-16319480")) {
            iSurgeon.surgeon$dispatch("-16319480", new Object[]{this, context, jSONObject, x0Var, frameLayout, viewGroup, aHEListBean, aHETemplateItem, aHETemplateItem2, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(x0Var, "engine");
        kotlin.jvm.internal.i.f(frameLayout, "rootView");
        if (aHETemplateItem == null || jSONObject == null || aVar == null) {
            return;
        }
        this.f6867b = frameLayout;
        this.f6868c = viewGroup;
        if (aHETemplateItem2 != null && aHETemplateItem2.version == aHETemplateItem.version) {
            g(context, jSONObject, x0Var, frameLayout, aHETemplateItem2, aHEListBean, aVar);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        x0Var.o(new d(this, context, jSONObject, x0Var, frameLayout, aHEListBean, aVar));
        x0Var.e(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.alibaba.aliexpress.android.search.core.ahe.holder.c, java.lang.Runnable] */
    public final void g(final Context context, final JSONObject jSONObject, final x0 x0Var, final FrameLayout frameLayout, AHETemplateItem aHETemplateItem, final AHEListBean aHEListBean, final qb.a aVar) {
        int measuredHeight;
        AHEngine aHEngineH;
        HashMap<String, Object> mExtraObj;
        JSONObject jSONObject2;
        AHEOptimizeConfig aHEOptimizeConfigJ;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857840158")) {
            iSurgeon.surgeon$dispatch("857840158", new Object[]{this, context, jSONObject, x0Var, frameLayout, aHETemplateItem, aHEListBean, aVar});
            return;
        }
        f0<AHERootView> f0VarD = x0Var.d(context, frameLayout, aHETemplateItem);
        final AHERootView aHERootView = f0VarD.f5124a;
        if (aHERootView == null || f0VarD.c()) {
            return;
        }
        final FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(2131366695);
        aHERootView.setTag(2131365169, this);
        this.f6866a = aHEListBean;
        aHERootView.setId(2131366696);
        AHEEngineConfig aHEEngineConfigC = x0Var.c();
        int i11 = (aHEEngineConfigC == null || (aHEOptimizeConfigJ = aHEEngineConfigC.j()) == null) ? 0 : aHEOptimizeConfigJ.f4811a;
        if (i11 == 1 || i11 == 2) {
            ?? r1 = new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.c
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(frameLayout, jSONObject, context, frameLayout2, aHERootView, x0Var, aVar, aHEListBean);
                }
            };
            this.f6869d = r1;
            frameLayout.post(r1);
            return;
        }
        if (frameLayout.getChildAt(0).getLayoutParams().height > 0) {
            measuredHeight = frameLayout.getChildAt(0).getLayoutParams().height;
        } else if (frameLayout.getHeight() > 0) {
            measuredHeight = frameLayout.getHeight();
        } else {
            measuredHeight = frameLayout.getMeasuredHeight() > 0 ? frameLayout.getMeasuredHeight() : -1;
        }
        if (measuredHeight > 0 && (jSONObject2 = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) != null) {
            jSONObject2.put("containerHeight", (Object) Integer.valueOf(o6.d.m(measuredHeight * 1.0f, context)));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, measuredHeight);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, measuredHeight);
        frameLayout2.addView(aHERootView, layoutParams);
        frameLayout.addView(frameLayout2, layoutParams2);
        f0<AHERootView> f0VarS = x0Var.s(context, jSONObject, aHERootView, -1, new AHERenderOptions.a().j(aVar).a());
        if (f0VarS == null || f0VarS.c()) {
            return;
        }
        if (((aHEListBean == null || (mExtraObj = aHEListBean.getMExtraObj()) == null) ? null : mExtraObj.get("storage")) == null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.F(aHERootView);
        }
        frameLayout2.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.b
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        e.b((FrameLayout) frameLayout2);
                        break;
                    case 1:
                        CartPageFragment.L2((CartPageFragment) frameLayout2);
                        break;
                    case 2:
                        TRTriggerController.onAppScene.1.a((Ref.ObjectRef) frameLayout2);
                        break;
                    case 3:
                        StartUpRequestTask.a((Long) frameLayout2);
                        break;
                    default:
                        op.a.a((op.a) frameLayout2);
                        break;
                }
            }
        });
    }
}
