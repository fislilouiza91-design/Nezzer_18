package com.aliexpress.android.placeorder.ui.floors.collectorder;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends CollectOrderItemAdapter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @Nullable
    public final JSONObject b;

    @Nullable
    public final JSONObject c;

    @Nullable
    public final AHERootView d;

    @NotNull
    public final ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull g80.a aVar) {
        Object obj;
        super(frameLayout);
        i.f(aVar, "userContext");
        this.a = x0Var;
        this.b = jSONObject;
        this.c = jSONObject2;
        this.e = frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448261298")) {
            iSurgeon.surgeon$dispatch("448261298", new Object[]{this, aHETemplateItem});
        } else {
            AHETemplateItem aHETemplateItemF = x0Var != null ? x0Var.f(aHETemplateItem) : null;
            if (!i.a(aHETemplateItemF != null ? Long.valueOf(aHETemplateItemF.version) : null, aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null) && x0Var != null) {
                x0Var.e(q.b(aHETemplateItem));
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1716814138")) {
            iSurgeon2.surgeon$dispatch("1716814138", new Object[]{this, frameLayout, aHETemplateItem});
            return;
        }
        if (x0Var == null || aHETemplateItem == null) {
            return;
        }
        try {
            f0 f0VarD = x0Var.d(frameLayout.getContext(), frameLayout, aHETemplateItem);
            obj = Result.constructor-impl(!f0VarD.c() ? (AHERootView) f0VarD.a : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        AHERootView aHERootView = (AHERootView) (Result.isFailure-impl(obj) ? null : obj);
        if (aHERootView != null) {
            AHERootView aHERootView2 = this.d;
            if (aHERootView2 != null) {
                frameLayout.removeView(aHERootView2);
                AHEngine aHEngineH = x0Var.h();
                if (aHEngineH != null) {
                    aHEngineH.R(aHERootView2, (AHERootView.a) null);
                }
            }
            aHERootView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            frameLayout.addView(aHERootView);
            this.d = aHERootView;
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.floors.collectorder.CollectOrderItemAdapter.a
    public final void S(int i, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759248073")) {
            iSurgeon.surgeon$dispatch("-1759248073", new Object[]{this, jSONObject, Integer.valueOf(i)});
            return;
        }
        x0 x0Var = this.a;
        if (x0Var == null) {
            return;
        }
        AHERootView aHERootView = this.d;
        ViewGroup viewGroup = this.e;
        if (aHERootView == null) {
            viewGroup.setVisibility(8);
            return;
        }
        Context context = aHERootView.getContext();
        JSONObject jSONObject2 = new JSONObject(jSONObject);
        jSONObject2.put("recommendGlobalData", this.b);
        jSONObject2.put("pageTrace", this.c);
        jSONObject2.put("itemIndex", Integer.valueOf(i));
        l lVar = l.a;
        f0 f0VarR = x0Var.r(context, jSONObject2, this.d, d.f(), d.e(), (Object) null);
        if (f0VarR.c()) {
            viewGroup.setVisibility(8);
        } else {
            x0Var.h().F((AHERootView) f0VarR.a);
            viewGroup.setVisibility(0);
        }
    }
}
