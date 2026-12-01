package com.aliexpress.android.aeaicart.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.android.aeaicart.ui.floor.AddOnRecommendComponent;
import com.aliexpress.android.aeaicart.ui.floor.CartHeaderComponent;
import com.aliexpress.android.aeaicart.ui.floor.CartSummaryComponent;
import com.aliexpress.android.aeaicart.ui.floor.LoadingFooterComponent;
import com.aliexpress.android.aeaicart.ui.floor.PlaceholderComponent;
import com.aliexpress.android.aeaicart.ui.floor.PromotionComponent;
import com.aliexpress.android.aeaicart.ui.floor.RecommendFloorComponent;
import com.aliexpress.android.aeaicart.ui.floor.SearchRecommendFloorComponent;
import com.aliexpress.android.aeaicart.ui.floor.StickyGroupTitleComponent;
import com.aliexpress.android.aeaicart.ui.floor.SummaryTabComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wu.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartFloorRegistry {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CartFloorRegistry a = new CartFloorRegistry();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("app_cart_head_filter_tab_component_ahe", new a(CartFloorRegistry$floorMap$1.INSTANCE, "app_cart_head_filter_tab_component_ahe")), new Pair("app_cart_product_component_group_ahe", new a(CartFloorRegistry$floorMap$2.INSTANCE, "app_cart_product_component_group_ahe")), new Pair("app_cart_head_component", new a("app_cart_head_component", CartFloorRegistry$floorMap$3.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$4
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234636277")) {
                iSurgeon.surgeon$dispatch("-234636277", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_head_component", new CartHeaderComponent());
            }
        }
    })), new Pair("app_cart_group_title_component_ahe", new a(CartFloorRegistry$floorMap$5.INSTANCE, "app_cart_group_title_component_ahe")), new Pair("cart_group_shop_header_ahe", new a(CartFloorRegistry$floorMap$6.INSTANCE, "cart_group_shop_header_ahe")), new Pair("app_cart_expired_items_title_component_ahe", new a(CartFloorRegistry$floorMap$7.INSTANCE, "app_cart_expired_items_title_component_ahe")), new Pair("app_cart_expired_product_component_ahe", new a(CartFloorRegistry$floorMap$8.INSTANCE, "app_cart_expired_product_component_ahe")), new Pair("app_cart_expired_product_component_group_ahe", new a(CartFloorRegistry$floorMap$9.INSTANCE, "app_cart_expired_product_component_group_ahe")), new Pair("app_cart_empty_component_ahe", new a(CartFloorRegistry$floorMap$10.INSTANCE, "app_cart_empty_component_ahe")), new Pair("app_cart_line_divider_component_ahe", new a(CartFloorRegistry$floorMap$11.INSTANCE, "app_cart_line_divider_component_ahe")), new Pair("app_cart_line_divider_component_group_ahe", new a(CartFloorRegistry$floorMap$12.INSTANCE, "app_cart_line_divider_component_group_ahe")), new Pair("app_cart_expired_items_divider_component_ahe", new a(CartFloorRegistry$floorMap$13.INSTANCE, "app_cart_expired_items_divider_component_ahe")), new Pair("app_cart_recommend_component", new a("app_cart_recommend_component", CartFloorRegistry$floorMap$14.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$15
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1409756039")) {
                iSurgeon.surgeon$dispatch("-1409756039", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_recommend_component", new RecommendFloorComponent());
            }
        }
    })), new Pair("app_cart_search_recommend_component", new a("app_cart_search_recommend_component", CartFloorRegistry$floorMap$16.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$17
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1464148937")) {
                iSurgeon.surgeon$dispatch("-1464148937", new Object[]{this, aNCAdapterHelper});
                return;
            }
            i.f(aNCAdapterHelper, "it");
            SearchRecommendFloorComponent searchRecommendFloorComponent = new SearchRecommendFloorComponent();
            searchRecommendFloorComponent.setOpenPreInit(true);
            b.a(aNCAdapterHelper, "app_cart_search_recommend_component", searchRecommendFloorComponent);
        }
    })), new Pair("app_cart_filter_item_recommend_component", new a("app_cart_filter_item_recommend_component", CartFloorRegistry$floorMap$18.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$19
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1518541835")) {
                iSurgeon.surgeon$dispatch("-1518541835", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_filter_item_recommend_component", new AddOnRecommendComponent());
            }
        }
    })), new Pair("app_cart_promotion_component", new a("app_cart_promotion_component", CartFloorRegistry$floorMap$20.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$21
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "3423486")) {
                iSurgeon.surgeon$dispatch("3423486", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_promotion_component", new PromotionComponent());
            }
        }
    })), new Pair("app_cart_summary_component", new a("app_cart_summary_component", CartFloorRegistry$floorMap$22.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$23
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-50969412")) {
                iSurgeon.surgeon$dispatch("-50969412", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_summary_component", new CartSummaryComponent());
            }
        }
    })), new Pair("app_cart_total_component", new a(CartFloorRegistry$floorMap$24.INSTANCE, "app_cart_total_component")), new Pair("app_cart_summary_tab_component", new a("app_cart_summary_tab_component", CartFloorRegistry$floorMap$25.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$26
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2014924889")) {
                iSurgeon.surgeon$dispatch("2014924889", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_cart_summary_tab_component", new SummaryTabComponent());
            }
        }
    })), new Pair("app_local_placeholder_component", new a("app_local_placeholder_component", CartFloorRegistry$floorMap$27.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$28
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1960531991")) {
                iSurgeon.surgeon$dispatch("1960531991", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_local_placeholder_component", new PlaceholderComponent());
            }
        }
    })), new Pair("app_local_sticky_group_title_component", new a("app_local_sticky_group_title_component", CartFloorRegistry$floorMap$29.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$30
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-812469984")) {
                iSurgeon.surgeon$dispatch("-812469984", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "app_local_sticky_group_title_component", new StickyGroupTitleComponent());
            }
        }
    })), new Pair("loading_footer", new a("loading_footer", CartFloorRegistry$floorMap$31.INSTANCE, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$floorMap$32
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ANCAdapterHelper) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-866862882")) {
                iSurgeon.surgeon$dispatch("-866862882", new Object[]{this, aNCAdapterHelper});
            } else {
                i.f(aNCAdapterHelper, "it");
                b.a(aNCAdapterHelper, "loading_footer", new LoadingFooterComponent());
            }
        }
    }))});

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final com.aliexpress.android.aeaicart.viewmodel.a a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        p<IGalaxyComponent, lu.b, com.aliexpress.android.aeaicart.viewmodel.a> pVarA;
        com.aliexpress.android.aeaicart.viewmodel.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259043004")) {
            return (com.aliexpress.android.aeaicart.viewmodel.a) iSurgeon.surgeon$dispatch("-259043004", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "component");
        i.f(bVar, "sharedData");
        String compName = iGalaxyComponent.getCompName();
        i.e(compName, "component.compName");
        ISurgeon iSurgeon2 = $surgeonFlag;
        a aVar2 = InstrumentAPI.support(iSurgeon2, "1913328049") ? (a) iSurgeon2.surgeon$dispatch("1913328049", new Object[]{this, compName}) : (a) b.get(compName);
        return (aVar2 == null || (pVarA = aVar2.a()) == null || (aVar = (com.aliexpress.android.aeaicart.viewmodel.a) pVarA.invoke(iGalaxyComponent, bVar)) == null) ? new com.aliexpress.android.aeaicart.viewmodel.a(iGalaxyComponent, bVar) : aVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public final void b(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264340331")) {
            iSurgeon.surgeon$dispatch("1264340331", new Object[]{this, aNCAdapterHelper});
            return;
        }
        i.f(aNCAdapterHelper, "helper");
        Iterator it = b.values().iterator();
        while (it.hasNext()) {
            ((a) it.next()).b().invoke(aNCAdapterHelper);
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final p<IGalaxyComponent, lu.b, com.aliexpress.android.aeaicart.viewmodel.a> b;

        @NotNull
        public final l<ANCAdapterHelper, kotlin.l> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String str, @NotNull p<? super IGalaxyComponent, ? super lu.b, ? extends com.aliexpress.android.aeaicart.viewmodel.a> pVar, @NotNull l<? super ANCAdapterHelper, kotlin.l> lVar) {
            i.f(pVar, "factory");
            i.f(lVar, "register");
            this.a = str;
            this.b = pVar;
            this.c = lVar;
        }

        @NotNull
        public final p<IGalaxyComponent, lu.b, com.aliexpress.android.aeaicart.viewmodel.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1009759773") ? (p) iSurgeon.surgeon$dispatch("1009759773", new Object[]{this}) : this.b;
        }

        @NotNull
        public final l<ANCAdapterHelper, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "430541981") ? (l) iSurgeon.surgeon$dispatch("430541981", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1106657933")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1106657933", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1923938090") ? ((Integer) iSurgeon.surgeon$dispatch("1923938090", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1165018650")) {
                return (String) iSurgeon.surgeon$dispatch("1165018650", new Object[]{this});
            }
            return "FloorRegistration(compName=" + this.a + ", factory=" + this.b + ", register=" + this.c + ')';
        }

        public /* synthetic */ a(p pVar, String str) {
            this(str, pVar, new l<ANCAdapterHelper, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.config.CartFloorRegistry$FloorRegistration$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull ANCAdapterHelper aNCAdapterHelper) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1218288193")) {
                        iSurgeon.surgeon$dispatch("-1218288193", new Object[]{this, aNCAdapterHelper});
                    } else {
                        i.f(aNCAdapterHelper, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ANCAdapterHelper) obj);
                    return kotlin.l.a;
                }
            });
        }
    }
}
