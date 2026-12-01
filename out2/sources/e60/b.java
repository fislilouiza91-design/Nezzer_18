package e60;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @Nullable
    public AHERootView b;

    @Nullable
    public AHETemplateItem c;

    public b(@NotNull x0 x0Var) {
        i.f(x0Var, "engineRouter");
        this.a = x0Var;
    }

    public final void a(@Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @Nullable ViewGroup viewGroup, @Nullable IGalaxyComponent iGalaxyComponent) {
        Object obj;
        f0 f0VarM;
        AHEngine aHEngineH;
        f0 f0VarX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033688488")) {
            iSurgeon.surgeon$dispatch("1033688488", new Object[]{this, aHETemplateItem, jSONObject, viewGroup, iGalaxyComponent});
            return;
        }
        if (viewGroup != null) {
            try {
                AHERootView aHERootView = this.b;
                AHERootView aHERootView2 = null;
                x0 x0Var = this.a;
                if (aHERootView == null || !aHETemplateItem.equals(this.c)) {
                    viewGroup.removeAllViews();
                    AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                    if (aHETemplateItemF == null) {
                        AHEngine aHEngineH2 = x0Var.h();
                        aHETemplateItemF = aHEngineH2 != null ? aHEngineH2.l(aHETemplateItem) : null;
                    }
                    if (aHETemplateItemF != null) {
                        if (aHETemplateItemF.version != aHETemplateItem.version && (aHEngineH = x0Var.h()) != null) {
                            aHEngineH.k(q.b(aHETemplateItem));
                        }
                        AHEngine aHEngineH3 = x0Var.h();
                        AHERootView aHERootView3 = (aHEngineH3 == null || (f0VarM = aHEngineH3.M(viewGroup.getContext(), aHETemplateItemF)) == null) ? null : (AHERootView) f0VarM.a;
                        this.b = aHERootView3;
                        if (aHERootView3 == null) {
                            f0 f0VarD = x0Var.d(viewGroup.getContext(), viewGroup, aHETemplateItemF);
                            this.b = f0VarD != null ? (AHERootView) f0VarD.a : null;
                        }
                        AHERootView aHERootView4 = this.b;
                        if (aHERootView4 != null) {
                            viewGroup.addView(aHERootView4);
                        }
                    } else {
                        AHEngine aHEngineH4 = x0Var.h();
                        if (aHEngineH4 != null) {
                            aHEngineH4.k(q.b(aHETemplateItem));
                        }
                    }
                    this.c = aHETemplateItem;
                }
                AHERootView aHERootView5 = this.b;
                if (aHERootView5 != null) {
                    HashMap map = new HashMap();
                    map.put("DinamicXComponent", iGalaxyComponent);
                    qe0.c cVar = new qe0.c(map);
                    AHEngine aHEngineH5 = x0Var.h();
                    if (aHEngineH5 != null && (f0VarX = aHEngineH5.X(viewGroup.getContext(), aHERootView5, aHERootView5.getAHETemplateItem(), jSONObject, 0, new AHERenderOptions.a().k(d.f()).c(d.e()).f(cVar).a())) != null && f0VarX.c()) {
                        Objects.toString(f0VarX.a());
                    }
                    aHERootView2 = aHERootView5;
                }
                obj = Result.constructor-impl(aHERootView2);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.toString();
            }
        }
    }
}
