package com.aliexpress.android.moduleaisku.util;

import android.content.Context;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.TLog;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public final x0 a;

    @Nullable
    public AHERootView b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final boolean a(a aVar) {
            Object obj;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423305377")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1423305377", new Object[]{aVar})).booleanValue();
            }
            try {
                String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuAheDinamicContextEnable", "true");
                obj = Result.constructor-impl(Boolean.valueOf(config != null ? Boolean.parseBoolean(config) : true));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            return ((Boolean) obj).booleanValue();
        }
    }

    public b(@NotNull x0 x0Var) {
        kotlin.jvm.internal.i.f(x0Var, "engineRouter");
        this.a = x0Var;
    }

    public final AHERenderOptions a(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637062712")) {
            return (AHERenderOptions) iSurgeon.surgeon$dispatch("637062712", new Object[]{this, iGalaxyComponent});
        }
        AHERenderOptions.a aVarC = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e());
        if (a.a(c)) {
            aVarC.f(new qe0.c(kotlin.collections.i0.g(new Pair[]{new Pair("DinamicXComponent", iGalaxyComponent)})));
        }
        AHERenderOptions aHERenderOptionsA = aVarC.a();
        kotlin.jvm.internal.i.e(aHERenderOptionsA, "builder.build()");
        return aHERenderOptionsA;
    }

    public final void b(@Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @Nullable ViewGroup viewGroup, @Nullable IGalaxyComponent iGalaxyComponent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1500656645")) {
            iSurgeon.surgeon$dispatch("-1500656645", new Object[]{this, aHETemplateItem, jSONObject, viewGroup, iGalaxyComponent});
            return;
        }
        if (viewGroup == null || jSONObject == null) {
            return;
        }
        try {
            AHERootView aHERootView = this.b;
            String str = null;
            x0 x0Var = this.a;
            if (aHERootView == null) {
                viewGroup.removeAllViews();
                AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                if (aHETemplateItemF == null) {
                    aHETemplateItemF = x0Var.h().l(aHETemplateItem);
                }
                if (aHETemplateItemF != null) {
                    if (aHETemplateItemF.version != aHETemplateItem.version) {
                        x0Var.h().k(kotlin.collections.q.b(aHETemplateItem));
                    }
                    com.ahe.android.hybridengine.f0 f0VarM = x0Var.h().M(viewGroup.getContext(), aHETemplateItemF);
                    AHERootView aHERootView2 = f0VarM != null ? (AHERootView) f0VarM.a : null;
                    this.b = aHERootView2;
                    if (aHERootView2 == null) {
                        com.ahe.android.hybridengine.f0 f0VarD = x0Var.d(viewGroup.getContext(), viewGroup, aHETemplateItemF);
                        this.b = f0VarD != null ? (AHERootView) f0VarD.a : null;
                    }
                    AHERootView aHERootView3 = this.b;
                    if (aHERootView3 != null) {
                        viewGroup.addView(aHERootView3);
                    }
                } else {
                    x0Var.h().k(kotlin.collections.q.b(aHETemplateItem));
                }
            }
            String str2 = this.b;
            if (str2 != null) {
                AHEngine aHEngineH = x0Var.h();
                Context context = viewGroup.getContext();
                AHERootView aHERootView4 = this.b;
                com.ahe.android.hybridengine.f0 f0VarX = aHEngineH.X(context, aHERootView4, aHERootView4 != null ? aHERootView4.getAHETemplateItem() : null, jSONObject, 0, a(iGalaxyComponent));
                if (f0VarX != null && f0VarX.c()) {
                    com.ahe.android.hybridengine.h hVarA = f0VarX.a();
                    TLog.loge("detail", "AheRenderHelper", hVarA != null ? hVarA.toString() : null);
                }
                str = str2;
            }
            obj = Result.constructor-impl(str);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            TLog.loge("detail", "AheRenderHelper", th2.toString());
        }
    }
}
