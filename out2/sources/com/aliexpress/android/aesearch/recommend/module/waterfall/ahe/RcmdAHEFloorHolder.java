package com.aliexpress.android.aesearch.recommend.module.waterfall.ahe;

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
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import dt.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wy.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/ahe/RcmdAHEFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lwy/b;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RcmdAHEFloorHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public final x0 b;

    @Nullable
    public AHERootView c;

    public RcmdAHEFloorHolder(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var) {
        super(frameLayout);
        this.a = frameLayout;
        this.b = x0Var;
    }

    public final JSONObject S(JSONObject jSONObject, JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86691544")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-86691544", new Object[]{this, jSONObject, jSONObject2});
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("__nxType__", IGlobalHouyiService.Constant.TYPE_AHE);
        Object objClone = jSONObject != null ? jSONObject.clone() : null;
        JSONObject jSONObject4 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        if (jSONObject2 != null) {
            jSONObject4.put("pageInfo", jSONObject2);
        }
        jSONObject3.put("model", jSONObject4);
        JSONObject jSONObject5 = jSONObject != null ? jSONObject.getJSONObject(INoCaptchaComponent.status) : null;
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        jSONObject5.put("pageInfo", jSONObject2);
        jSONObject3.put(INoCaptchaComponent.status, jSONObject5);
        return jSONObject3;
    }

    public final AHERootView T(x0 x0Var, AHETemplateItem aHETemplateItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061773110")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("1061773110", new Object[]{this, x0Var, aHETemplateItem});
        }
        if (this.c == null) {
            FrameLayout frameLayout = this.a;
            f0 f0VarK = x0Var.k(frameLayout.getContext(), aHETemplateItem);
            if (f0VarK.c() || (obj = f0VarK.a) == null) {
                return null;
            }
            this.c = (AHERootView) obj;
            frameLayout.removeAllViews();
            frameLayout.addView(this.c);
        }
        return this.c;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        AHETemplateItem aHETemplateItemF;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261465143")) {
            iSurgeon.surgeon$dispatch("-261465143", new Object[]{this, bVar});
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
        if (aHETemplateItemT0 == null) {
            bVar.getTItemType();
            frameLayout.setVisibility(8);
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-664195350")) {
                aHETemplateItemF = (AHETemplateItem) iSurgeon2.surgeon$dispatch("-664195350", new Object[]{this, x0Var, aHETemplateItemT0});
            } else {
                aHETemplateItemF = x0Var.f(aHETemplateItemT0);
                if (aHETemplateItemF == null) {
                    AHEngine aHEngineH = x0Var.h();
                    aHETemplateItemF = aHEngineH != null ? aHEngineH.l(aHETemplateItemT0) : null;
                }
            }
            if (aHETemplateItemF == null) {
                bVar.getTItemType();
                frameLayout.setVisibility(8);
                return;
            }
            frameLayout.setVisibility(0);
            AHERootView aHERootViewT = T(x0Var, aHETemplateItemF);
            if (aHERootViewT == null) {
                frameLayout.setVisibility(8);
                return;
            }
            aHERootViewT.setAHETemplateItem(aHETemplateItemF);
            JSONObject jSONObjectY0 = bVar.y0();
            fy.a aVarO0 = bVar.O0();
            if (x0Var.s(frameLayout.getContext(), S(jSONObjectY0, aVarO0 != null ? aVarO0.e() : null), aHERootViewT, getBindingAdapterPosition(), new AHERenderOptions.a().j(new e(7, null)).a()).c()) {
                bVar.getTItemType();
                frameLayout.setVisibility(8);
            } else {
                AHEngine aHEngineH2 = x0Var.h();
                if (aHEngineH2 != null) {
                    aHEngineH2.F(aHERootViewT);
                }
            }
        } catch (Exception unused) {
            bVar.getTItemType();
            frameLayout.setVisibility(8);
        }
    }
}
