package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuDescMediaCreator;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuDescViewMoreCreator;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescImageCreator;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuItemDescriptionTextCreator;
import com.aliexpress.android.moduleaisku.viewmodel.b3;
import com.aliexpress.android.moduleaisku.viewmodel.w2;
import com.aliexpress.android.moduleaisku.viewmodel.x2;
import com.aliexpress.android.moduleaisku.viewmodel.y2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 a;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w b;

    public j(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        this.a = x0Var;
        this.b = wVar;
    }

    public final void a(@NotNull String str, @NotNull b3 b3Var, @NotNull i70.j jVar, @NotNull ANCAdapterHelper aNCAdapterHelper, @NotNull st.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843934211")) {
            iSurgeon.surgeon$dispatch("843934211", new Object[]{this, str, b3Var, jVar, aNCAdapterHelper, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aNCAdapterHelper, "holderHelper");
        jVar.f(b3Var);
        aNCAdapterHelper.n(aVar, "native:".concat(str));
    }

    public final void b(@NotNull i70.g gVar, @NotNull ANCAdapterHelper aNCAdapterHelper) {
        ANCAdapterHelper aNCAdapterHelper2;
        j jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675079864")) {
            iSurgeon.surgeon$dispatch("-1675079864", new Object[]{this, gVar, aNCAdapterHelper});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "pageSource");
        kotlin.jvm.internal.i.f(aNCAdapterHelper, "holderHelper");
        i70.j jVarQ = gVar.Q();
        if (jVarQ == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1171240954");
        com.aliexpress.android.moduleaisku.util.w wVar = this.b;
        com.ahe.android.hybridengine.x0 x0Var = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1171240954", new Object[]{this, jVarQ, aNCAdapterHelper});
            jVar = this;
            aNCAdapterHelper2 = aNCAdapterHelper;
        } else {
            aNCAdapterHelper2 = aNCAdapterHelper;
            a("us_sku_sku", new com.aliexpress.android.moduleaisku.viewmodel.u2(), jVarQ, aNCAdapterHelper2, new AISkuUSPropertiesProvider(wVar));
            a("sku_nonstandard_sku", new com.aliexpress.android.moduleaisku.viewmodel.u2(), jVarQ, aNCAdapterHelper2, new AISkuNSPropertiesProvider(wVar));
            a("galaxy_sku_sku_info", new com.aliexpress.android.moduleaisku.viewmodel.u2(), jVarQ, aNCAdapterHelper2, new AISkuNPFlatStylePropertiesProvider(wVar));
            a("galaxy_traverse_opt", new com.aliexpress.android.moduleaisku.viewmodel.q2(), jVarQ, aNCAdapterHelper2, new AISkuNPSuperLinkPropertiesProvider(wVar));
            a("galaxy_main_price_banner", new com.aliexpress.android.moduleaisku.viewmodel.k(), jVarQ, aNCAdapterHelper2, new c1(x0Var, wVar));
            a("galaxy_price_banner_kr_v2", new com.aliexpress.android.moduleaisku.viewmodel.k(), jVarQ, aNCAdapterHelper2, new c1(x0Var, wVar));
            jVar = this;
            jVar.a("galaxy_main_title", new x2(), jVarQ, aNCAdapterHelper2, new AISkuNPUSTitleProvider(wVar));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1790382468")) {
            iSurgeon3.surgeon$dispatch("1790382468", new Object[]{jVar, jVarQ, aNCAdapterHelper2});
        } else {
            jVar.a("sku_quantity", new com.aliexpress.android.moduleaisku.viewmodel.e2(), jVarQ, aNCAdapterHelper2, new r2(wVar));
            a("galaxy_size_review", new com.aliexpress.android.moduleaisku.viewmodel.p0(), jVarQ, aNCAdapterHelper2, new AISkuNPNSSkuSizeFeedBackProvider(wVar));
            a("galaxy_sku_vehicle", new y2(), jVarQ, aNCAdapterHelper2, new AISkuUSVehicleProvider(wVar));
            a("galaxy_traverse", new com.aliexpress.android.moduleaisku.viewmodel.s2(), jVarQ, aNCAdapterHelper2, new AISkuNPSuperLinkProvider(wVar));
            a("galaxy_quantity", new w2(), jVarQ, aNCAdapterHelper2, new m1(wVar));
            a("galaxy_common_floating_strip", new com.aliexpress.android.moduleaisku.viewmodel.d(), jVarQ, aNCAdapterHelper2, new AISkuNPBottomTipsProvider(x0Var, wVar));
            jVar = this;
            jVar.a("galaxy_bottom_bar", new com.aliexpress.android.moduleaisku.viewmodel.l(), jVarQ, aNCAdapterHelper2, new k(wVar));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2095425642")) {
            iSurgeon4.surgeon$dispatch("2095425642", new Object[]{jVar, jVarQ, aNCAdapterHelper2});
        } else {
            jVarQ.f(new u70.j());
            jVarQ.f(new u70.g());
            jVarQ.f(new u70.d());
            jVarQ.f(new u70.i());
            jVarQ.f(new u70.f());
            jVarQ.f(new u70.e());
            aNCAdapterHelper2.n(new AISkuEUUSDescriptionTitleCreator(wVar), "native:galaxy_item_desc");
            aNCAdapterHelper2.n(new AISkuEUUSDescriptionTitleCreator(wVar), "native:main_properties_desc_europe");
            aNCAdapterHelper2.n(new AISkuItemDescriptionTextCreator(wVar), "native:itemDescriptionText");
            aNCAdapterHelper2.n(new l70.a(wVar), "native:text");
            aNCAdapterHelper2.n(new AISkuEUUSDescImageCreator(wVar), "native:descImage");
            aNCAdapterHelper2.n(new AISkuDescMediaCreator(wVar), "native:descMedia");
            aNCAdapterHelper2.n(new AISkuDescViewMoreCreator(wVar), "native:descViewMore");
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1104841829")) {
            iSurgeon5.surgeon$dispatch("-1104841829", new Object[]{jVar, jVarQ, aNCAdapterHelper2});
            return;
        }
        jVar.a("galaxy_main_expression", new com.aliexpress.android.moduleaisku.viewmodel.m0(), jVarQ, aNCAdapterHelper2, new i1(wVar));
        a("galaxy_main_expression_card", new com.aliexpress.android.moduleaisku.viewmodel.g(), jVarQ, aNCAdapterHelper2, new a1(wVar));
        a("galaxy_sku_delivery_guarantee", new com.aliexpress.android.moduleaisku.viewmodel.l0(), jVarQ, aNCAdapterHelper2, new h1(x0Var, wVar));
        a("galaxy_main_monthly_lowest_price", new com.aliexpress.android.moduleaisku.viewmodel.i(), jVarQ, aNCAdapterHelper2, new AISkuNPEUUSMinPriceTextProvider(wVar));
        a("galaxy_main_header_pic", new com.aliexpress.android.moduleaisku.viewmodel.i2(), jVarQ, aNCAdapterHelper2, new k1(wVar));
        a("galaxy_selling_point", new com.aliexpress.android.moduleaisku.viewmodel.k2(), jVarQ, aNCAdapterHelper2, new s2(wVar));
        a("sku_buy_together", new com.aliexpress.android.moduleaisku.viewmodel.e(), jVarQ, aNCAdapterHelper2, new AISkuBuyTogetherProvider(x0Var, wVar));
    }
}
