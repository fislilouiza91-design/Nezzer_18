package com.aliexpress.android.aesearch.srp.module.appbar.ahe;

import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sz.b;
import tz.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/ahe/AppBarAHEFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lsz/b;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AppBarAHEFloorHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public final x0 b;

    @Nullable
    public final l<String, kotlin.l> c;

    @Nullable
    public final l<JSONObject, kotlin.l> d;

    @NotNull
    public final a e;

    @Nullable
    public AHERootView f;

    /* JADX WARN: Multi-variable type inference failed */
    public AppBarAHEFloorHolder(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable l<? super String, kotlin.l> lVar, @Nullable l<? super JSONObject, kotlin.l> lVar2) {
        super(frameLayout);
        this.a = frameLayout;
        this.b = x0Var;
        this.c = lVar;
        this.d = lVar2;
        this.e = new a();
    }

    public final AHERootView S(x0 x0Var, AHETemplateItem aHETemplateItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565633875")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("1565633875", new Object[]{this, x0Var, aHETemplateItem});
        }
        if (this.f == null) {
            FrameLayout frameLayout = this.a;
            f0 f0VarK = x0Var.k(frameLayout.getContext(), aHETemplateItem);
            if (f0VarK.c() || (obj = f0VarK.a) == null) {
                return null;
            }
            this.f = (AHERootView) obj;
            frameLayout.removeAllViews();
            frameLayout.addView(this.f);
        }
        return this.f;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void onBind(@Nullable b bVar) {
        Map<String, AHETemplateItem> mapA;
        a aVar = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665528231")) {
            iSurgeon.surgeon$dispatch("-1665528231", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        boolean zIsShow = bVar.isShow();
        FrameLayout frameLayout = this.a;
        if (!zIsShow) {
            frameLayout.setVisibility(8);
            return;
        }
        x0 x0Var = this.b;
        if (x0Var == null) {
            frameLayout.setVisibility(8);
            return;
        }
        AHETemplateItem aHETemplateItemT0 = bVar.T0();
        Set<String> setKeySet = null;
        if (aHETemplateItemT0 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(bVar.U0().a());
            sb.append(", aheTemplateMap=");
            fy.a aVarO0 = bVar.O0();
            if (aVarO0 != null && (mapA = aVarO0.a()) != null) {
                setKeySet = mapA.keySet();
            }
            sb.append(setKeySet);
            qx.a.a.a("ProductList", "10006", sb.toString(), null);
            frameLayout.setVisibility(8);
            return;
        }
        try {
            AHETemplateItem aHETemplateItemB = aVar.b(x0Var, aHETemplateItemT0);
            if (aHETemplateItemB == null) {
                frameLayout.setVisibility(8);
                return;
            }
            frameLayout.setVisibility(0);
            AHERootView aHERootViewS = S(x0Var, aHETemplateItemB);
            if (aHERootViewS == null) {
                frameLayout.setVisibility(8);
                return;
            }
            aHERootViewS.setAHETemplateItem(aHETemplateItemB);
            JSONObject jSONObjectY0 = bVar.y0();
            fy.a aVarO1 = bVar.O0();
            JSONObject jSONObjectA = aVar.a(jSONObjectY0, aVarO1 != null ? aVarO1.e() : null);
            e eVar = new e(7, null);
            eVar.J(this.c);
            eVar.D(this.d);
            if (x0Var.s(frameLayout.getContext(), jSONObjectA, aHERootViewS, getBindingAdapterPosition(), new AHERenderOptions.a().j(eVar).a()).c()) {
                bVar.U0().a();
                frameLayout.setVisibility(8);
            } else {
                AHEngine aHEngineH = x0Var.h();
                if (aHEngineH != null) {
                    aHEngineH.F(aHERootViewS);
                }
            }
        } catch (Exception unused) {
            bVar.U0().a();
            frameLayout.setVisibility(8);
        }
    }
}
