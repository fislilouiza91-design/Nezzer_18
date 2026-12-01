package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.types.headerimage.HeaderTabType;
import com.aliexpress.android.moduleaidetail.ui.bottombar.EmptyHolderDelegate;
import com.aliexpress.android.moduleaidetail.ui.description.DescImageProvider;
import com.aliexpress.android.moduleaidetail.ui.description.DescMediaProvider;
import com.aliexpress.android.moduleaidetail.ui.description.DescTextProvider;
import com.aliexpress.android.moduleaidetail.ui.description.DescViewMoreProvider;
import com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.business.LittleBusinessTabProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.errorpage.EmptyImageProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.errorpage.SoldOutBannerProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.price.MinPrice30DProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.recommend.BrandRecommendProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.recommend.StoreRecommendProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.service.BuyerProtectProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.service.ServiceBlockProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.SizeReviewProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.VehicleProvider;
import com.aliexpress.android.moduleaidetail.ui.floor.text.BaseTextProvider;
import com.aliexpress.android.moduleaidetail.ui.foldabletitle.FoldableTitleProvider;
import com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider;
import com.aliexpress.android.moduleaidetail.ui.price.AIPriceProvider;
import com.aliexpress.android.moduleaidetail.ui.recommend.RecommendPlaceholderProvider;
import com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider;
import com.aliexpress.android.moduleaidetail.ui.shipping.AIMiniShippingProvider;
import com.aliexpress.android.moduleaidetail.ui.shipping.AIShippingProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNonSelectableProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.KRSkuProvider;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final j1 b;

        @NotNull
        public final kv1.a<st.a<?>> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String str, @NotNull j1 j1Var, @NotNull kv1.a<? extends st.a<?>> aVar) {
            kotlin.jvm.internal.i.f(str, "compName");
            kotlin.jvm.internal.i.f(aVar, "delegateProvider");
            this.a = str;
            this.b = j1Var;
            this.c = aVar;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-86538346") ? (String) iSurgeon.surgeon$dispatch("-86538346", new Object[]{this}) : this.a;
        }

        @NotNull
        public final kv1.a<st.a<?>> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "748930831") ? (kv1.a) iSurgeon.surgeon$dispatch("748930831", new Object[]{this}) : this.c;
        }

        @NotNull
        public final j1 c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "755921911") ? (j1) iSurgeon.surgeon$dispatch("755921911", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1082805585")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1082805585", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "89457416") ? ((Integer) iSurgeon.surgeon$dispatch("89457416", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "318910972")) {
                return (String) iSurgeon.surgeon$dispatch("318910972", new Object[]{this});
            }
            return "ComponentRegistration(compName=" + this.a + ", factory=" + this.b + ", delegateProvider=" + this.c + ')';
        }
    }

    public static final void B(ArrayList arrayList, a0 a0Var, String str, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356899500")) {
            iSurgeon.surgeon$dispatch("-356899500", new Object[]{arrayList, a0Var, str, aVar});
        } else {
            arrayList.add(str);
            a0Var.y(str, new k(), aVar);
        }
    }

    public static jt.b a(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052981272")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1052981272", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new com.aliexpress.android.moduleaidetail.ui.shipping.f(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b b(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754859461")) {
            return (jt.b) iSurgeon.surgeon$dispatch("754859461", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b c(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898900568")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1898900568", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new z60.b(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b d(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714436878")) {
            return (jt.b) iSurgeon.surgeon$dispatch("1714436878", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b e(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441048561")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1441048561", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new m60.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b f(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146628361")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-2146628361", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b g(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795604374")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1795604374", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new a70.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b h(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444272284")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1444272284", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b i(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196934983")) {
            return (jt.b) iSurgeon.surgeon$dispatch("196934983", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new z60.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b j(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861379378")) {
            return (jt.b) iSurgeon.surgeon$dispatch("861379378", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        com.aliexpress.android.moduleaidetail.ui.headerimage.b bVar = new com.aliexpress.android.moduleaidetail.ui.headerimage.b(aIProductDetailViewModel, galaxyComponent, renderDataType);
        EmptyList emptyList = EmptyList.INSTANCE;
        bVar.g = emptyList;
        bVar.m = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        bVar.v = HeaderTabType.Items;
        bVar.y = emptyList;
        bVar.B = true;
        bVar.A1(galaxyComponent.getFields());
        return bVar;
    }

    public static jt.b k(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394764659")) {
            return (jt.b) iSurgeon.surgeon$dispatch("1394764659", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new a70.b(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b l(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146150473")) {
            return (jt.b) iSurgeon.surgeon$dispatch("1146150473", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new com.aliexpress.android.moduleaidetail.ui.shipping.e(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b m(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403527371")) {
            return (jt.b) iSurgeon.surgeon$dispatch("403527371", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new x60.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b n(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408698060")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1408698060", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b o(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52503384")) {
            return (jt.b) iSurgeon.surgeon$dispatch("52503384", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b p(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758083184")) {
            return (jt.b) iSurgeon.surgeon$dispatch("758083184", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        com.aliexpress.android.moduleaidetail.ui.foldabletitle.a aVar = new com.aliexpress.android.moduleaidetail.ui.foldabletitle.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
        aVar.g = InitSecurityBridge.BLANK_STRING;
        aVar.h = 2;
        aVar.j = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        aVar.k = EmptyList.INSTANCE;
        aVar.Z0(galaxyComponent.getFields());
        return aVar;
    }

    public static jt.b q(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804367086")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-804367086", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new y60.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b r(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002196762")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-2002196762", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new n60.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b s(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300231177")) {
            return (jt.b) iSurgeon.surgeon$dispatch("300231177", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b t(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484694867")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-484694867", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new com.aliexpress.android.moduleaidetail.ui.description.l(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b u(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105492956")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-2105492956", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d(aIProductDetailViewModel, galaxyComponent, renderDataType);
        aIProductDetailViewModel.c4(dVar);
        return dVar;
    }

    public static jt.b v(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949685078")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-949685078", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new com.aliexpress.android.moduleaidetail.ui.shipping.f(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static jt.b w(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291468465")) {
            return (jt.b) iSurgeon.surgeon$dispatch("1291468465", new Object[]{aIProductDetailViewModel, galaxyComponent, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        return new b70.a(aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    public static final Map x(a0 a0Var, AIProductDetailViewModel aIProductDetailViewModel) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224098028") ? (Map) iSurgeon.surgeon$dispatch("-224098028", new Object[]{a0Var, aIProductDetailViewModel}) : j50.a.g.a(aIProductDetailViewModel);
    }

    public final void A(@NotNull ANCContainerView aNCContainerView, @NotNull AIDetailPageSource aIDetailPageSource) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059442004")) {
            iSurgeon.surgeon$dispatch("-1059442004", new Object[]{this, aNCContainerView, aIDetailPageSource});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailPageSource, "pageSource");
        aIDetailPageSource.d0(this);
        ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
        for (a aVar : this.a) {
            aIDetailPageSource.U(aVar.a(), aVar.c());
            adapterHelper.n((com.aliexpress.anc.adapter.multitype.c) aVar.b().invoke(), c.d.a(aVar.a()));
        }
    }

    public final void y(@NotNull String str, @NotNull j1 j1Var, @NotNull kv1.a<? extends st.a<?>> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444568339")) {
            iSurgeon.surgeon$dispatch("-444568339", new Object[]{this, str, j1Var, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "compName");
        kotlin.jvm.internal.i.f(aVar, "delegateProvider");
        this.a.add(new a(str, j1Var, aVar));
    }

    /* JADX WARN: Type inference failed for: r5v15, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$1] */
    public final void z(@NotNull final AIProductDetailViewModel aIProductDetailViewModel, @NotNull final com.ahe.android.hybridengine.x0 x0Var, @NotNull final AIDetailPageSource aIDetailPageSource, @Nullable final AIProductDetailFragment$initAncContainer$4 aIProductDetailFragment$initAncContainer$4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-160995039")) {
            iSurgeon.surgeon$dispatch("-160995039", new Object[]{this, aIProductDetailViewModel, x0Var, aIDetailPageSource, aIProductDetailFragment$initAncContainer$4});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailViewModel");
        kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
        kotlin.jvm.internal.i.f(aIDetailPageSource, "pageSource");
        final j50.a aVar = new j50.a(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerAllProviders$commonParamsProvider$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-612991852") ? (Map) iSurgeon2.surgeon$dispatch("-612991852", new Object[]{this}) : a0.x(this.this$0, aIProductDetailViewModel);
            }
        });
        y("galaxy_main_header_pic", new d(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerAllProviders$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-1617070483") ? (st.a) iSurgeon2.surgeon$dispatch("-1617070483", new Object[]{this}) : new HeaderImageProvider(aVar, aIProductDetailFragment$initAncContainer$4);
            }
        });
        y("galaxy_main_title", new o(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerAllProviders$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1461743087") ? (st.a) iSurgeon2.surgeon$dispatch("1461743087", new Object[]{this}) : new FoldableTitleProvider(aVar);
            }
        });
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "454579077")) {
            iSurgeon2.surgeon$dispatch("454579077", new Object[]{this, aIProductDetailViewModel, aVar});
        } else {
            ArrayList arrayList = new ArrayList();
            B(arrayList, this, "galaxy_main_sku_pic", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "953950384")) {
                        return (st.a) iSurgeon3.surgeon$dispatch("953950384", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailViewModel;
                    j50.a aVar2 = aVar;
                    kotlin.jvm.internal.i.f(aIProductDetailViewModel2, "detailViewModel");
                    return new EUUSSkuProvider(aIProductDetailViewModel2, aVar2);
                }
            });
            B(arrayList, this, "galaxy_main_sku_tile", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "345873521") ? (st.a) iSurgeon3.surgeon$dispatch("345873521", new Object[]{this}) : new EUUSNSSkuProvider(aIProductDetailViewModel, aVar);
                }
            });
            B(arrayList, this, "galaxy_main_sku_nonselectable", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-262203342")) {
                        return (st.a) iSurgeon3.surgeon$dispatch("-262203342", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailViewModel;
                    j50.a aVar2 = aVar;
                    kotlin.jvm.internal.i.f(aIProductDetailViewModel2, "detailViewModel");
                    return new EUUSNonSelectableProvider(aIProductDetailViewModel2, aVar2);
                }
            });
            B(arrayList, this, "galaxy_sku_kr_revision_new", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-870280205")) {
                        return (st.a) iSurgeon3.surgeon$dispatch("-870280205", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailViewModel;
                    j50.a aVar2 = aVar;
                    kotlin.jvm.internal.i.f(aIProductDetailViewModel2, "detailViewModel");
                    return new KRSkuProvider(aIProductDetailViewModel2, aVar2);
                }
            });
            B(arrayList, this, "galaxy_sku_clothes_kr", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-1478357068") ? (st.a) iSurgeon3.surgeon$dispatch("-1478357068", new Object[]{this}) : new KRNSSkuProvider(aIProductDetailViewModel, aVar);
                }
            });
            B(arrayList, this, "galaxy_sku_vehicle", new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerSkuProviders$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-2086433931") ? (st.a) iSurgeon3.surgeon$dispatch("-2086433931", new Object[]{this}) : new VehicleProvider();
                }
            });
            aIProductDetailViewModel.o4(arrayList);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1349485508")) {
            iSurgeon3.surgeon$dispatch("1349485508", new Object[]{this, aIDetailPageSource, x0Var, aVar});
        } else {
            y("galaxy_item_desc", new com.aliexpress.android.moduleaidetail.ui.description.m(new kv1.a<JSONObject>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final JSONObject m628invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-373866348") ? (JSONObject) iSurgeon4.surgeon$dispatch("-373866348", new Object[]{this}) : aIDetailPageSource.N();
                }
            }), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-1814283534") ? (st.a) iSurgeon4.surgeon$dispatch("-1814283534", new Object[]{this}) : new DescriptionTitleProvider(aVar);
                }
            });
            y("descImage", new l(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1264530036") ? (st.a) iSurgeon4.surgeon$dispatch("1264530036", new Object[]{this}) : new DescImageProvider();
                }
            });
            y("itemDescriptionText", new m(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "48376310") ? (st.a) iSurgeon4.surgeon$dispatch("48376310", new Object[]{this}) : new DescTextProvider(x0Var);
                }
            });
            y("descMedia", new n(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-1167777416") ? (st.a) iSurgeon4.surgeon$dispatch("-1167777416", new Object[]{this}) : new DescMediaProvider();
                }
            });
            y("descViewMore", new p(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "2109080689") ? (st.a) iSurgeon4.surgeon$dispatch("2109080689", new Object[]{this}) : new DescViewMoreProvider();
                }
            });
        }
        List listG = kotlin.collections.r.g(new String[]{"galaxy_main_price_banner", "galaxy_price_banner_kr_v2"});
        s sVar = new s();
        kv1.a<st.a<?>> aVar2 = new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerAllProviders$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon4, "245589361") ? (st.a) iSurgeon4.surgeon$dispatch("245589361", new Object[]{this}) : new AIPriceProvider(aIProductDetailViewModel, x0Var);
            }
        };
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1561847852")) {
            iSurgeon4.surgeon$dispatch("-1561847852", new Object[]{this, listG, sVar, aVar2});
        } else {
            kotlin.jvm.internal.i.f(listG, "compNames");
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                y((String) it.next(), sVar, aVar2);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-527793531")) {
            iSurgeon5.surgeon$dispatch("-527793531", new Object[]{this, aVar});
        } else {
            y("galaxy_main_expression", new h(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerShippingProviders$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon6, "24605526") ? (st.a) iSurgeon6.surgeon$dispatch("24605526", new Object[]{this}) : new AIShippingProvider(aVar);
                }
            });
            y("galaxy_main_expression_card", new i(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerShippingProviders$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon6, "-1191548200") ? (st.a) iSurgeon6.surgeon$dispatch("-1191548200", new Object[]{this}) : new AICardShippingProvider(aVar);
                }
            });
            y("galaxy_detail_mind_shipping", new j(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerShippingProviders$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon6, "1887265370") ? (st.a) iSurgeon6.surgeon$dispatch("1887265370", new Object[]{this}) : new AIMiniShippingProvider(aVar);
                }
            });
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1138843340")) {
            iSurgeon6.surgeon$dispatch("-1138843340", new Object[]{this});
        } else {
            y("main_403_tips_europe", new q(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerErrorPageProviders$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon7, "-1284055209") ? (st.a) iSurgeon7.surgeon$dispatch("-1284055209", new Object[]{this}) : new SoldOutBannerProvider();
                }
            });
            y("pdp_404", new r(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerErrorPageProviders$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final st.a<?> invoke() {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon7, "1794758361") ? (st.a) iSurgeon7.surgeon$dispatch("1794758361", new Object[]{this}) : new EmptyImageProvider();
                }
            });
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1394490515")) {
            iSurgeon7.surgeon$dispatch("1394490515", new Object[]{this, aIProductDetailViewModel, x0Var, aVar});
            return;
        }
        y("galaxy_delivery_guarantee", new t(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "1256528564") ? (st.a) iSurgeon8.surgeon$dispatch("1256528564", new Object[]{this}) : new ServiceBlockProvider(x0Var);
            }
        });
        y("galaxy_main_monthly_lowest_price", new u(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "40374838") ? (st.a) iSurgeon8.surgeon$dispatch("40374838", new Object[]{this}) : new MinPrice30DProvider();
            }
        });
        y("galaxy_size_review", new v(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "-1175778888") ? (st.a) iSurgeon8.surgeon$dispatch("-1175778888", new Object[]{this}) : new SizeReviewProvider();
            }
        });
        y("galaxy_main_change_tab", new w(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "1903034682") ? (st.a) iSurgeon8.surgeon$dispatch("1903034682", new Object[]{this}) : new LittleBusinessTabProvider(aIProductDetailViewModel);
            }
        });
        y("buyerProtectInfo", new x(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "-1479992081") ? (st.a) iSurgeon8.surgeon$dispatch("-1479992081", new Object[]{this}) : new BuyerProtectProvider();
            }
        });
        y(AEDetailRichTextBannerItem.TYPE_TEXT, new y(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$12
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "1598821489") ? (st.a) iSurgeon8.surgeon$dispatch("1598821489", new Object[]{this}) : new BaseTextProvider();
            }
        });
        y("galaxy_store_recommend", new z(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "382667763") ? (st.a) iSurgeon8.surgeon$dispatch("382667763", new Object[]{this}) : new StoreRecommendProvider(aIProductDetailViewModel.c3(), aVar);
            }
        });
        y("galaxy_brand_recommend", new e(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$16
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "-833485963") ? (st.a) iSurgeon8.surgeon$dispatch("-833485963", new Object[]{this}) : new BrandRecommendProvider(aIProductDetailViewModel.c3(), aVar);
            }
        });
        y("galaxy_platform_recommend", new f(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$18
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "-2049639689") ? (st.a) iSurgeon8.surgeon$dispatch("-2049639689", new Object[]{this}) : new RecommendPlaceholderProvider(aIProductDetailViewModel, aVar);
            }
        });
        y("galaxy_bottom_bar", new g(), new kv1.a<st.a<?>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerServiceAndRecommendProviders$20
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final st.a<?> invoke() {
                ISurgeon iSurgeon8 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon8, "1144461646") ? (st.a) iSurgeon8.surgeon$dispatch("1144461646", new Object[]{this}) : new EmptyHolderDelegate();
            }
        });
    }
}
