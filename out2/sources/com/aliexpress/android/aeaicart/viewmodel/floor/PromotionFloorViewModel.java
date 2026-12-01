package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PromotionFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e f;
    public final boolean g;

    @Nullable
    public final JSONObject h;

    @NotNull
    public final AddonUniProgressBar.b i;

    public PromotionFloorViewModel(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        JSONObject jSONObject;
        super(iGalaxyComponent, bVar);
        kotlin.e eVarB = kotlin.f.b(new kv1.a<JSONObject>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.PromotionFloorViewModel$islandProgressData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final JSONObject m145invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1864862199")) {
                    return (JSONObject) iSurgeon.surgeon$dispatch("-1864862199", new Object[]{this});
                }
                IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                if (serviceInstance != null) {
                    return serviceInstance.getFloatingbarData(i0.k(new Pair[]{new Pair("scene", "fusionBar"), new Pair("hostPage", "cart")}));
                }
                return null;
            }
        });
        this.f = eVarB;
        JSONObject fields = iGalaxyComponent.getFields();
        JSONObject jSONObject2 = fields != null ? fields.getJSONObject("filterItemPromotion") : null;
        JSONObject fields2 = iGalaxyComponent.getFields();
        this.g = jSONObject2 != null || (fields2 != null ? fields2.getBooleanValue("promotionByFusion") : false);
        if (jSONObject2 == null) {
            ISurgeon iSurgeon = $surgeonFlag;
            jSONObject = InstrumentAPI.support(iSurgeon, "-109268929") ? (JSONObject) iSurgeon.surgeon$dispatch("-109268929", new Object[]{this}) : (JSONObject) eVarB.getValue();
        } else {
            jSONObject = jSONObject2;
        }
        this.h = jSONObject;
        Object obj = bVar.i().get("filter_type");
        String str = obj instanceof String ? (String) obj : null;
        str = str == null ? InitSecurityBridge.BLANK_STRING : str;
        this.i = jSONObject2 != null ? new AddonUniProgressBar.b("Show_filter_atmosphere_bar", "Click_filter_atmosphere_bar", "a1z65.cart", i0.k(new Pair[]{new Pair("filter_type", str)})) : new AddonUniProgressBar.b("Show_fusion_bar", "Click_fusion_bar", "a1z65.cart", i0.k(new Pair[]{new Pair("filter_type", str)}));
    }

    @Nullable
    public final JSONObject b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055088232") ? (JSONObject) iSurgeon.surgeon$dispatch("1055088232", new Object[]{this}) : this.h;
    }

    @NotNull
    public final AddonUniProgressBar.b c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1016953009") ? (AddonUniProgressBar.b) iSurgeon.surgeon$dispatch("1016953009", new Object[]{this}) : this.i;
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-68075479") ? ((Boolean) iSurgeon.surgeon$dispatch("-68075479", new Object[]{this})).booleanValue() : this.g;
    }
}
