package com.aliexpress.android.aesearch.srp.module.buildin;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final FrameLayout b;

    @Nullable
    public final x0 c;

    @Nullable
    public final j d;

    @NotNull
    public final BuildInFilterPanelView$ensurePanelInflated$1 e;

    @NotNull
    public final BuildInFilterPanelView$ensurePanelInflated$2 f;

    @Nullable
    public AHERootView g;

    public a(@NotNull Context context, @NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable j jVar, @NotNull BuildInFilterPanelView$ensurePanelInflated$1 buildInFilterPanelView$ensurePanelInflated$1, @NotNull BuildInFilterPanelView$ensurePanelInflated$2 buildInFilterPanelView$ensurePanelInflated$2) {
        this.a = context;
        this.b = frameLayout;
        this.c = x0Var;
        this.d = jVar;
        this.e = buildInFilterPanelView$ensurePanelInflated$1;
        this.f = buildInFilterPanelView$ensurePanelInflated$2;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121793709")) {
            iSurgeon.surgeon$dispatch("-1121793709", new Object[]{this});
        } else {
            this.g = null;
            this.b.removeAllViews();
        }
    }

    public final void b(@NotNull AHETemplateItem aHETemplateItem, @NotNull JSONObject jSONObject) {
        Object obj;
        FrameLayout frameLayout = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288548716")) {
            iSurgeon.surgeon$dispatch("-1288548716", new Object[]{this, aHETemplateItem, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "initData");
        BuildInFilterPanelView$ensurePanelInflated$1 buildInFilterPanelView$ensurePanelInflated$1 = this.e;
        x0 x0Var = this.c;
        if (x0Var == null) {
            buildInFilterPanelView$ensurePanelInflated$1.invoke();
            return;
        }
        try {
            AHERootView aHERootView = this.g;
            Context context = this.a;
            if (aHERootView == null) {
                f0 f0VarK = x0Var.k(context, aHETemplateItem);
                if (!f0VarK.c() && (obj = f0VarK.a) != null) {
                    this.g = (AHERootView) obj;
                }
                buildInFilterPanelView$ensurePanelInflated$1.invoke();
                return;
            }
            AHERootView aHERootView2 = this.g;
            if (aHERootView2 == null) {
                return;
            }
            aHERootView2.setAHETemplateItem(aHETemplateItem);
            if (x0Var.s(context, jSONObject, aHERootView2, 0, new AHERenderOptions.a().j(this.d).a()).c()) {
                buildInFilterPanelView$ensurePanelInflated$1.invoke();
                return;
            }
            invoke();
            frameLayout.removeAllViews();
            frameLayout.addView((View) aHERootView2, -1, -1);
        } catch (Exception unused) {
            buildInFilterPanelView$ensurePanelInflated$1.invoke();
        }
    }
}
