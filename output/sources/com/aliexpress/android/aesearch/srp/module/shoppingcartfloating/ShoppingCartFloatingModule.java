package com.aliexpress.android.aesearch.srp.module.shoppingcartfloating;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.aehome.page.repo.w;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.etao.feimagesearch.model.ModelConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShoppingCartFloatingModule extends j00.c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f19960k = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public n10.a f19962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ShoppingCartFloatingButtonView f19963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public FrameLayout f19964f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public vm.b f19968j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f19961c = "shoppingCartFloating";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final m10.a f19965g = new m10.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a(@NotNull l10.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1140842977")) {
                return (Map) iSurgeon.surgeon$dispatch("1140842977", new Object[]{this, aVar});
            }
            LinkedHashMap linkedHashMapC = d1.c(ModelConstant.SPM, "a1z65.productlist.cart.sticky");
            String strA = aVar.a();
            if (strA != null) {
                linkedHashMapC.put("cartCount", strA);
            }
            return linkedHashMapC;
        }
    }

    public static EventStatus p(ShoppingCartFloatingModule this$0, xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222619357")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1222619357", new Object[]{this$0, aVar});
        }
        i.f(this$0, "this$0");
        this$0.u();
        return EventStatus.SUCCESS;
    }

    public static final boolean q(ShoppingCartFloatingModule shoppingCartFloatingModule) {
        shoppingCartFloatingModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998381174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-998381174", new Object[]{shoppingCartFloatingModule})).booleanValue();
        }
        try {
            return y51.c.b().a().isDebug();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final void r(ShoppingCartFloatingModule shoppingCartFloatingModule) {
        l10.a aVarB;
        shoppingCartFloatingModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232380039")) {
            iSurgeon.surgeon$dispatch("-232380039", new Object[]{shoppingCartFloatingModule});
            return;
        }
        FrameLayout frameLayout = shoppingCartFloatingModule.f19964f;
        if (frameLayout == null) {
            return;
        }
        Context context = frameLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1312193733")) {
            iSurgeon2.surgeon$dispatch("-1312193733", new Object[]{shoppingCartFloatingModule});
        } else {
            n10.a aVar = shoppingCartFloatingModule.f19962d;
            if (aVar != null && (aVarB = aVar.b()) != null) {
                try {
                    ke.i.E("Page_ProductList", "Cart_Sticky_Click", "a1z65.productlist.cart.sticky", f19960k.a(aVarB));
                } catch (Throwable unused) {
                }
            }
        }
        try {
            Nav.d(activity).z("https://m.aliexpress.com/p/shoppingcart/index.html");
        } catch (Throwable unused2) {
        }
    }

    public static final void s(ShoppingCartFloatingModule shoppingCartFloatingModule, boolean z12) {
        shoppingCartFloatingModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625272733")) {
            iSurgeon.surgeon$dispatch("-1625272733", new Object[]{shoppingCartFloatingModule, Boolean.valueOf(z12)});
        } else {
            shoppingCartFloatingModule.f19966h = z12;
            shoppingCartFloatingModule.v();
        }
    }

    public static final void t(ShoppingCartFloatingModule shoppingCartFloatingModule, boolean z12) {
        shoppingCartFloatingModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936629368")) {
            iSurgeon.surgeon$dispatch("-936629368", new Object[]{shoppingCartFloatingModule, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            ShoppingCartFloatingButtonView shoppingCartFloatingButtonView = shoppingCartFloatingModule.f19963e;
            if (shoppingCartFloatingButtonView != null) {
                shoppingCartFloatingButtonView.startCollapseAnimation();
                return;
            }
            return;
        }
        ShoppingCartFloatingButtonView shoppingCartFloatingButtonView2 = shoppingCartFloatingModule.f19963e;
        if (shoppingCartFloatingButtonView2 != null) {
            shoppingCartFloatingButtonView2.scheduleRestoreAnimation();
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "687775617") ? (String) iSurgeon.surgeon$dispatch("687775617", new Object[]{this}) : this.f19961c;
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$gabReader$1] */
    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989505099")) {
            iSurgeon.surgeon$dispatch("989505099", new Object[]{this, dVar});
            return;
        }
        this.f19964f = (FrameLayout) new iy.a(dVar.d()).b(2131363506);
        o("event_feedback_floating_visibility_changed", new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                invoke2(bool);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-581294812")) {
                    iSurgeon2.surgeon$dispatch("-581294812", new Object[]{this, bool});
                } else {
                    ShoppingCartFloatingModule.s(this.this$0, bool != null ? bool.booleanValue() : false);
                }
            }
        });
        o("event_list_scroll_state_changed", new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                invoke2(bool);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-230494875")) {
                    iSurgeon2.surgeon$dispatch("-230494875", new Object[]{this, bool});
                } else {
                    ShoppingCartFloatingModule.t(this.this$0, bool != null ? bool.booleanValue() : false);
                }
            }
        });
        this.f19962d = new n10.a(new m10.b(), new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$gabReader$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Override // kv1.a
            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1513703298")) {
                    return (String) iSurgeon2.surgeon$dispatch("-1513703298", new Object[]{this});
                }
                if (ShoppingCartFloatingModule.q(this.this$0)) {
                    return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                }
                try {
                    return AEGlobalExperimentSDK.f20324a.A("srp_show_floatingcart");
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1905590253")) {
            iSurgeon2.surgeon$dispatch("1905590253", new Object[]{this});
        } else {
            try {
                EventCenter.b().e(this, EventType.build("ChangeShoppingCartCount", 0, EventType.ThreadMode.MainThread));
            } catch (Throwable unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-476921700")) {
            iSurgeon3.surgeon$dispatch("-476921700", new Object[]{this});
            return;
        }
        vm.b bVar = new vm.b("AEDefaultCartDataDidUpdate", new w(this));
        this.f19968j = bVar;
        e.a().b(bVar);
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438954508")) {
            iSurgeon.surgeon$dispatch("-1438954508", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1713096180")) {
            iSurgeon2.surgeon$dispatch("1713096180", new Object[]{this});
        } else {
            try {
                EventCenter.b().f(this);
            } catch (Throwable unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-281145355")) {
            iSurgeon3.surgeon$dispatch("-281145355", new Object[]{this});
        } else {
            e.a().g(this.f19968j);
            this.f19968j = null;
        }
        ShoppingCartFloatingButtonView shoppingCartFloatingButtonView = this.f19963e;
        if (shoppingCartFloatingButtonView != null) {
            shoppingCartFloatingButtonView.cancelAnimations();
        }
        this.f19963e = null;
        FrameLayout frameLayout = this.f19964f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        this.f19964f = null;
        this.f19962d = null;
        this.f19966h = false;
        this.f19967i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        n10.a aVar;
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903586946")) {
            iSurgeon.surgeon$dispatch("1903586946", new Object[]{this, bVar});
            return;
        }
        FrameLayout frameLayout = this.f19964f;
        if (frameLayout == null) {
            return;
        }
        Context context = frameLayout.getContext();
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (aVar = this.f19962d) == null) {
            return;
        }
        aVar.a(new k10.a());
        aVar.c();
        l10.a aVarB = aVar.b();
        if (!aVarB.c()) {
            frameLayout.setVisibility(8);
            return;
        }
        if (this.f19963e == null) {
            ShoppingCartFloatingButtonView shoppingCartFloatingButtonView = new ShoppingCartFloatingButtonView(activity, attributeSet, i12, objArr == true ? 1 : 0);
            int i13 = (int) (8 * frameLayout.getResources().getDisplayMetrics().density);
            shoppingCartFloatingButtonView.setOnCartClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$setData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1015580210")) {
                        iSurgeon2.surgeon$dispatch("-1015580210", new Object[]{this});
                    } else {
                        ShoppingCartFloatingModule.r(this.this$0);
                    }
                }
            });
            shoppingCartFloatingButtonView.setExpandedEdgeMarginPx(i13);
            this.f19963e = shoppingCartFloatingButtonView;
            frameLayout.removeAllViews();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388629);
            layoutParams.setMarginEnd(i13);
            kotlin.l lVar = kotlin.l.f58020a;
            frameLayout.addView(shoppingCartFloatingButtonView, layoutParams);
        }
        ShoppingCartFloatingButtonView shoppingCartFloatingButtonView2 = this.f19963e;
        if (shoppingCartFloatingButtonView2 != null) {
            shoppingCartFloatingButtonView2.render(aVarB);
        }
        frameLayout.setVisibility(0);
        v();
        if (this.f19967i) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1719230500")) {
            iSurgeon2.surgeon$dispatch("1719230500", new Object[]{this, aVarB});
        } else {
            try {
                ke.i.e("Page_ProductList", "Page_ProductList_Cart_Sticky_Exposure", "a1z65.productlist.cart.sticky", f19960k.a(aVarB));
            } catch (Throwable unused) {
            }
        }
        this.f19967i = true;
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611242106")) {
            iSurgeon.surgeon$dispatch("1611242106", new Object[]{this, eventBean});
        } else {
            u();
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672648773")) {
            iSurgeon.surgeon$dispatch("672648773", new Object[]{this});
            return;
        }
        n10.a aVar = this.f19962d;
        if (aVar == null) {
            return;
        }
        aVar.c();
        l10.a aVarB = aVar.b();
        ShoppingCartFloatingButtonView shoppingCartFloatingButtonView = this.f19963e;
        if (shoppingCartFloatingButtonView != null) {
            shoppingCartFloatingButtonView.render(aVarB);
        }
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888033321")) {
            iSurgeon.surgeon$dispatch("888033321", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.f19964f;
        if (frameLayout == null) {
            return;
        }
        int iA = (int) (this.f19965g.a(this.f19966h) * frameLayout.getResources().getDisplayMetrics().density);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.bottomMargin = iA;
        frameLayout.setLayoutParams(layoutParams2);
    }
}
