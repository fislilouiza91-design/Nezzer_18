package com.aliexpress.module.cart.us.bottom_atmosphere;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.biz.components.bottom_atmosphere.data.PromotionBlockViewItemBean;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wl0.c;
import wl0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class UniBottomCarouselVM extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final IDMComponent f29437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final e f29438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f29439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final JSONObject f29440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public List<? extends PromotionBlockViewItemBean> f29441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f29442m;

    public static final class a extends d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // wl0.d
        @NotNull
        public final c d(@NotNull IDMComponent component) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1096430652")) {
                return (c) iSurgeon.surgeon$dispatch("-1096430652", new Object[]{this, component});
            }
            i.f(component, "component");
            UniBottomCarouselVM uniBottomCarouselVM = new UniBottomCarouselVM(component);
            try {
                uniBottomCarouselVM.j1(JSON.parseArray(component.getFields().getString("promotionBlockViews"), PromotionBlockViewItemBean.class));
                Result.m197constructorimpl(l.f58020a);
                return uniBottomCarouselVM;
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
                return uniBottomCarouselVM;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniBottomCarouselVM(@NotNull IDMComponent component) {
        super(component);
        boolean z12 = true;
        i.f(component, "component");
        this.f29437h = component;
        e eVarB = f.b(new kv1.a<JSONObject>() { // from class: com.aliexpress.module.cart.us.bottom_atmosphere.UniBottomCarouselVM$islandProgressData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @Nullable
            public final JSONObject invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1326565107")) {
                    return (JSONObject) iSurgeon.surgeon$dispatch("1326565107", new Object[]{this});
                }
                IShopCartService iShopCartService = (IShopCartService) com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                if (iShopCartService != null) {
                    return iShopCartService.getFloatingbarData(i0.k(new Pair("scene", "fusionBar"), new Pair("hostPage", "cart")));
                }
                return null;
            }
        });
        this.f29438i = eVarB;
        JSONObject fields = component.getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("filterItemPromotion") : null;
        JSONObject fields2 = component.getFields();
        boolean booleanValue = fields2 != null ? fields2.getBooleanValue("promotionByFusion") : false;
        boolean z13 = jSONObject != null;
        this.f29439j = z13;
        if (jSONObject == null) {
            ISurgeon iSurgeon = $surgeonFlag;
            jSONObject = InstrumentAPI.support(iSurgeon, "-308840279") ? (JSONObject) iSurgeon.surgeon$dispatch("-308840279", new Object[]{this}) : (JSONObject) eVarB.getValue();
        }
        this.f29440k = jSONObject;
        if (!z13 && !booleanValue) {
            z12 = false;
        }
        this.f29442m = z12;
    }

    public final String e1() {
        Map<String, Object> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777554909")) {
            return (String) iSurgeon.surgeon$dispatch("777554909", new Object[]{this});
        }
        wl0.i iVarS0 = S0();
        Object obj = (iVarS0 == null || (mapC = iVarS0.c()) == null) ? null : mapC.get("filter_type");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @Nullable
    public final JSONObject f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "209813054") ? (JSONObject) iSurgeon.surgeon$dispatch("209813054", new Object[]{this}) : this.f29440k;
    }

    @NotNull
    public final AddonUniProgressBar.b g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253039865")) {
            return (AddonUniProgressBar.b) iSurgeon.surgeon$dispatch("-1253039865", new Object[]{this});
        }
        return this.f29439j ? new AddonUniProgressBar.b("Show_filter_atmosphere_bar", "Click_filter_atmosphere_bar", "a1z65.cart", i0.k(new Pair("filter_type", e1()))) : new AddonUniProgressBar.b("Show_fusion_bar", "Click_fusion_bar", "a1z65.cart", i0.k(new Pair("filter_type", e1())));
    }

    @Nullable
    public final List<PromotionBlockViewItemBean> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1344364586") ? (List) iSurgeon.surgeon$dispatch("-1344364586", new Object[]{this}) : this.f29441l;
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "830797203") ? ((Boolean) iSurgeon.surgeon$dispatch("830797203", new Object[]{this})).booleanValue() : this.f29442m;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isFloating() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830447501")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1830447501", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void j1(@Nullable List<? extends PromotionBlockViewItemBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104054962")) {
            iSurgeon.surgeon$dispatch("-1104054962", new Object[]{this, list});
        } else {
            this.f29441l = list;
        }
    }
}
