package com.aliexpress.android.aeaicart.usecase;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.types.choicebar.ProgressInfo;
import com.aliexpress.android.aeaicart.types.choicebar.PromotionChoiceCart;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$prepareReloadState$1;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$repackageAndReload$5$1;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHEAddOnProgressBarWidgetNode;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartAddOnTrackEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartContextGetDataParser;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartGlobalEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.module.shopcart.service.intf.ICartChoiceBar;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aeaicart/usecase/CartChoiceBarManager;", InitSecurityBridge.BLANK_STRING, "Landroidx/lifecycle/v;", "Lcom/aliexpress/android/aeaicart/viewmodel/g;", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartChoiceBarManager implements ICartChoiceBar, androidx.lifecycle.v, com.aliexpress.android.aeaicart.viewmodel.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a v = new a();

    @NotNull
    public static final ArrayList<com.aliexpress.service.eventcenter.a> w = new ArrayList<>();

    @NotNull
    public static final h x = new h(0);

    @NotNull
    public final Context a;

    @NotNull
    public final Map<String, String> b;

    @NotNull
    public final tu.f c;

    @Nullable
    public ChoiceBarBaseView d;

    @NotNull
    public final FrameLayout e;

    @NotNull
    public final Handler f = new Handler(Looper.getMainLooper());
    public final PageViewModel g;
    public boolean h;

    @NotNull
    public final ke.f i;
    public boolean j;

    @Nullable
    public tu.g k;

    @NotNull
    public final kotlin.e l;
    public final boolean m;

    @NotNull
    public String n;

    @NotNull
    public String o;

    @Nullable
    public com.aliexpress.android.aeaicart.ui.dialog.c p;
    public boolean q;

    @NotNull
    public final f r;
    public boolean s;
    public boolean t;
    public boolean u;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final boolean a(@Nullable tu.g gVar, boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1161229819")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1161229819", new Object[]{this, gVar, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
            }
            return z || gVar == null || !z2;
        }

        @JvmStatic
        public final boolean b(boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1856033604")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1856033604", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
            }
            return !z && z2;
        }
    }

    public static final class b implements tu.l {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // tu.l
        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-267833929")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-267833929", new Object[]{this})).booleanValue();
            }
            tu.g gVar = CartChoiceBarManager.this.k;
            return gVar != null && gVar.e();
        }

        @Override // tu.l
        public final void b() {
            tu.g gVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-685195559")) {
                iSurgeon.surgeon$dispatch("-685195559", new Object[]{this});
                return;
            }
            CartChoiceBarManager cartChoiceBarManager = CartChoiceBarManager.this;
            tu.g gVar2 = cartChoiceBarManager.k;
            if (gVar2 == null || !gVar2.e() || (gVar = cartChoiceBarManager.k) == null) {
                return;
            }
            gVar.c();
        }
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [com.aliexpress.android.aeaicart.usecase.f, java.lang.Object] */
    public CartChoiceBarManager(@NotNull Context context, @NotNull Map<String, String> map) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        this.a = context;
        this.b = map;
        this.c = new tu.f(context, map);
        this.e = new FrameLayout(context);
        ISurgeon iSurgeon = $surgeonFlag;
        this.i = InstrumentAPI.support(iSurgeon, "-1513357187") ? (ke.f) iSurgeon.surgeon$dispatch("-1513357187", new Object[]{this}) : new j(this);
        this.l = kotlin.f.b(new kv1.a<x0>() { // from class: com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager$choiceAheEngineRouter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x0 m130invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1112831967")) {
                    return (x0) iSurgeon2.surgeon$dispatch("-1112831967", new Object[]{this});
                }
                x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("carts_choice", true));
                CartChoiceBarManager cartChoiceBarManager = this.this$0;
                x0Var.n(AHECartAddOnTrackEventHandler.AHE_EVENT_CART_ADDON_TRACK, new AHECartAddOnTrackEventHandler());
                x0Var.n(AHECartGlobalEventHandler.DX_EVENT_CART_GLOBAL_EVENT, new AHECartGlobalEventHandler());
                x0Var.q(AHEAddOnProgressBarWidgetNode.AHE_ADDON_WIDGET_NODE_ID, new AHEAddOnProgressBarWidgetNode.Builder());
                PageViewModel pageViewModel = cartChoiceBarManager.g;
                if (pageViewModel != null) {
                    x0Var.m(AHECartContextGetDataParser.DX_EVENT_CART_CONTEXT_GET, new AHECartContextGetDataParser(new WeakReference(pageViewModel)));
                    return x0Var;
                }
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        });
        this.m = true;
        this.n = InitSecurityBridge.BLANK_STRING;
        this.o = InitSecurityBridge.BLANK_STRING;
        ?? r2 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.usecase.f
            public final void onEventHandler(EventBean eventBean) {
                CartChoiceBarManager.e(this.a, eventBean);
            }
        };
        this.r = r2;
        Objects.toString(map);
        o oVar = o.a;
        oVar.d(oVar.b() + 1);
        w.add((com.aliexpress.service.eventcenter.a) r2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1895445777")) {
            iSurgeon2.surgeon$dispatch("1895445777", new Object[]{this});
        } else {
            EventCenter eventCenterB = EventCenter.b();
            h hVar = x;
            eventCenterB.f(hVar);
            EventCenter.b().e(hVar, new EventType[]{EventType.build("AccountEvent", 100)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("AccountEvent", 102)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("UpdateShippingMethodEvent", 100)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("ShopCartEvent", 100)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("ShopCartEvent", 101)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("ShopCartEvent", 105)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_SO_NOT_EXIST)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1001)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build(CartEventConstants.ShopCart.CART_EVENT, SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build("shipToEvent", 100)});
            EventCenter.b().e(hVar, new EventType[]{EventType.build(CartEventConstants.ShopCart.CART_EVENT, AkInvokeException.CODE_IO_EXCEPTION)});
        }
        boolean z = context instanceof AppCompatActivity;
        AppCompatActivity appCompatActivity = z ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (lifecycle2 = appCompatActivity.getLifecycle()) != null) {
            lifecycle2.a(this);
        }
        PageViewModel pageViewModel = new PageViewModel(this, i0.i(new Pair[]{new Pair("scene", "choiceTab"), new Pair("siteType", CartScene.ChoiceTab.INSTANCE.getRawValue())}));
        this.g = pageViewModel;
        Objects.toString(pageViewModel.B().l());
        AppCompatActivity appCompatActivity2 = z ? (AppCompatActivity) context : null;
        if (appCompatActivity2 != null && (lifecycle = appCompatActivity2.getLifecycle()) != null) {
            lifecycle.a(pageViewModel);
        }
        pageViewModel.B().c().a("reload", h0.b(new Pair("trigger", "firstRender")));
    }

    public static void a(CartChoiceBarManager cartChoiceBarManager, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892001943")) {
            iSurgeon.surgeon$dispatch("-892001943", new Object[]{cartChoiceBarManager, view});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        EventCenter eventCenterB = EventCenter.b();
        EventType eventTypeBuild = EventType.build("choice_bar_add_to_cart", SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_DATA_FILE);
        Map<String, String> map = cartChoiceBarManager.b;
        eventCenterB.d(EventBean.build(eventTypeBuild, i0.k(new Pair[]{new Pair("uniHostId", map.get("uniHostId"))})));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap2.put(entry.getKey(), (String) entry.getValue());
        }
        linkedHashMap.putAll(linkedHashMap2);
        wu.d.j(wu.d.a, cartChoiceBarManager.i, aq0.a0.b(new StringBuilder(), cartChoiceBarManager.n, "Choice_Bar_AddToCart"), linkedHashMap, null, 24);
    }

    public static void b(CartChoiceBarManager cartChoiceBarManager, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331053071")) {
            iSurgeon.surgeon$dispatch("-1331053071", new Object[]{cartChoiceBarManager, view});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        cartChoiceBarManager.m();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = cartChoiceBarManager.b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap2.put(entry.getKey(), (String) entry.getValue());
        }
        linkedHashMap.putAll(linkedHashMap2);
        wu.d.j(wu.d.a, cartChoiceBarManager.i, aq0.a0.b(new StringBuilder(), cartChoiceBarManager.n, "Choice_Bar_Cart_click"), linkedHashMap, null, 24);
    }

    public static void c(CartChoiceBarManager cartChoiceBarManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784446329")) {
            iSurgeon.surgeon$dispatch("1784446329", new Object[]{cartChoiceBarManager});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        ChoiceBarBaseView choiceBarBaseView = cartChoiceBarManager.d;
        if (choiceBarBaseView != null) {
            choiceBarBaseView.notifyPopUpWindowDismiss(true);
        }
        cartChoiceBarManager.i();
    }

    public static void d(CartChoiceBarManager cartChoiceBarManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2651808")) {
            iSurgeon.surgeon$dispatch("2651808", new Object[]{cartChoiceBarManager});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        cartChoiceBarManager.q = false;
        tu.g gVar = cartChoiceBarManager.k;
        if (gVar != null) {
            gVar.l();
        }
        ChoiceBarBaseView choiceBarBaseView = cartChoiceBarManager.d;
        if (choiceBarBaseView != null) {
            choiceBarBaseView.changeWhiteViewBg(true);
        }
        cartChoiceBarManager.f.postDelayed(new i(cartChoiceBarManager, 0), 500L);
    }

    public static void e(CartChoiceBarManager cartChoiceBarManager, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110617256")) {
            iSurgeon.surgeon$dispatch("1110617256", new Object[]{cartChoiceBarManager, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1447261219")) {
            iSurgeon2.surgeon$dispatch("-1447261219", new Object[]{cartChoiceBarManager, eventBean});
            return;
        }
        if (eventBean == null || cartChoiceBarManager.g == null) {
            return;
        }
        String eventName = eventBean.getEventName();
        if (kotlin.jvm.internal.i.a(eventName, "UpdateShippingMethodEvent")) {
            eventBean.getEventId();
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "ShopCartEvent")) {
            if (eventBean.getEventId() == 101) {
                cartChoiceBarManager.h = true;
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, CartEventConstants.ShopCart.CART_EVENT)) {
            if (eventBean.getEventId() == 1005) {
                cartChoiceBarManager.h = true;
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.i.a(eventName, "AccountEvent")) {
            if (kotlin.jvm.internal.i.a(eventName, "shipToEvent")) {
                return;
            }
            com.aliexpress.service.utils.l.a("CartChoiceBar", "onEventHandler: " + eventBean.getEventName(), new Object[0]);
            return;
        }
        int eventId = eventBean.getEventId();
        if (eventId == 100) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "532077347")) {
                iSurgeon3.surgeon$dispatch("532077347", new Object[]{cartChoiceBarManager});
                return;
            } else {
                o.a.c();
                cartChoiceBarManager.l(false);
                return;
            }
        }
        if (eventId != 102) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "532077347")) {
            iSurgeon4.surgeon$dispatch("532077347", new Object[]{cartChoiceBarManager});
        } else {
            o.a.c();
            cartChoiceBarManager.l(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView] */
    public static void f(final CartChoiceBarManager cartChoiceBarManager, JSONObject jSONObject) {
        Object obj;
        ChoiceBarBean choiceBarBean;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539018905")) {
            iSurgeon.surgeon$dispatch("-539018905", new Object[]{cartChoiceBarManager, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "760271563")) {
            iSurgeon2.surgeon$dispatch("760271563", new Object[]{cartChoiceBarManager, jSONObject});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-129811785")) {
                choiceBarBean = (ChoiceBarBean) iSurgeon3.surgeon$dispatch("-129811785", new Object[]{cartChoiceBarManager, jSONObject});
            } else {
                try {
                    obj = Result.constructor-impl((ChoiceBarBean) JSON.parseObject(jSONObject.toString(), ChoiceBarBean.class));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                choiceBarBean = (ChoiceBarBean) obj;
            }
            final ChoiceBarBean choiceBarBean2 = choiceBarBean;
            if (choiceBarBean2 != null) {
                String str = choiceBarBean2.customType;
                String str2 = choiceBarBean2.styleVersion;
                if (cartChoiceBarManager.d == null) {
                    ?? A = cartChoiceBarManager.c.a(str, str2);
                    cartChoiceBarManager.d = A;
                    cartChoiceBarManager.e.addView(A);
                    ConstraintLayout constraintLayout = cartChoiceBarManager.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    String str3 = choiceBarBean2.customType;
                    if (str3 == null) {
                        str3 = InitSecurityBridge.BLANK_STRING;
                    }
                    cartChoiceBarManager.o = str3;
                    if (str3.equals("kr") || kotlin.jvm.internal.i.a(cartChoiceBarManager.o, "jp")) {
                        String upperCase = cartChoiceBarManager.o.toUpperCase(Locale.ROOT);
                        kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        cartChoiceBarManager.n = upperCase;
                    }
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1580666871")) {
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1580666871", new Object[]{cartChoiceBarManager})).booleanValue();
                } else {
                    zBooleanValue = cartChoiceBarManager.k == null && !cartChoiceBarManager.q && (cartChoiceBarManager.m || !cartChoiceBarManager.u);
                }
                if (zBooleanValue) {
                    cartChoiceBarManager.j(choiceBarBean2);
                }
                ChoiceBarBaseView choiceBarBaseView = cartChoiceBarManager.d;
                if (choiceBarBaseView != null) {
                    choiceBarBaseView.setPageTrack(cartChoiceBarManager.i);
                }
                ChoiceBarBaseView choiceBarBaseView2 = cartChoiceBarManager.d;
                if (choiceBarBaseView2 != null) {
                    choiceBarBaseView2.setOnDetachWindow(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager$initChoiceBarView$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m131invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m131invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-896456714")) {
                                iSurgeon5.surgeon$dispatch("-896456714", new Object[]{this});
                            } else {
                                this.this$0.k();
                            }
                        }
                    });
                }
                ChoiceBarBaseView choiceBarBaseView3 = cartChoiceBarManager.d;
                if (choiceBarBaseView3 != null) {
                    choiceBarBaseView3.setCheckOutAction(new kv1.p<Boolean, String, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager$initChoiceBarView$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public static final class a implements bg0.c {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            public final /* synthetic */ CartChoiceBarManager a;

                            public a(CartChoiceBarManager cartChoiceBarManager) {
                                this.a = cartChoiceBarManager;
                            }

                            public final void onLoginCancel() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-373924332")) {
                                    iSurgeon.surgeon$dispatch("-373924332", new Object[]{this});
                                }
                            }

                            public final void onLoginSuccess() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1327699879")) {
                                    iSurgeon.surgeon$dispatch("-1327699879", new Object[]{this});
                                } else {
                                    CartChoiceBarManager.a aVar = CartChoiceBarManager.v;
                                    this.a.l(false);
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            invoke(((Boolean) obj2).booleanValue(), (String) obj3);
                            return kotlin.l.a;
                        }

                        public final void invoke(boolean z, @NotNull String str4) {
                            final String strN;
                            Object obj2;
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-4550615")) {
                                iSurgeon5.surgeon$dispatch("-4550615", new Object[]{this, Boolean.valueOf(z), str4});
                                return;
                            }
                            kotlin.jvm.internal.i.f(str4, "tip");
                            if (!z) {
                                try {
                                    ToastUtil.b(cartChoiceBarManager.a, 0, str4);
                                    Result.constructor-impl(kotlin.l.a);
                                    return;
                                } catch (Throwable th2) {
                                    Result.constructor-impl(kotlin.g.a(th2));
                                    return;
                                }
                            }
                            Objects.toString(choiceBarBean2.splitOrderItemsIds);
                            ChoiceBarBean choiceBarBean3 = choiceBarBean2;
                            String str5 = choiceBarBean3.couponInfo;
                            List<String> list = choiceBarBean3.splitOrderItemsIds;
                            if (list == null || (strN = kotlin.collections.y.N(list, ",", (String) null, (String) null, (kv1.l) null, 62)) == null) {
                                strN = InitSecurityBridge.BLANK_STRING;
                            }
                            try {
                                obj2 = Result.constructor-impl(Boolean.valueOf(j61.a.b().k()));
                            } catch (Throwable th3) {
                                obj2 = Result.constructor-impl(kotlin.g.a(th3));
                            }
                            Boolean bool = Boolean.FALSE;
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = bool;
                            }
                            if (((Boolean) obj2).booleanValue()) {
                                String str6 = choiceBarBean2.couponInfo;
                                if (str6 == null || str6.length() == 0) {
                                    CartChoiceBarManager.h(cartChoiceBarManager, strN);
                                } else {
                                    String str7 = choiceBarBean2.couponInfo;
                                    CartChoiceBarManager cartChoiceBarManager2 = cartChoiceBarManager;
                                    kotlin.jvm.internal.i.c(str7);
                                    final CartChoiceBarManager cartChoiceBarManager3 = cartChoiceBarManager;
                                    cartChoiceBarManager2.R(str7, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager$initChoiceBarView$2.3
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m132invoke();
                                            return kotlin.l.a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m132invoke() {
                                            ISurgeon iSurgeon6 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon6, "1301107494")) {
                                                iSurgeon6.surgeon$dispatch("1301107494", new Object[]{this});
                                                return;
                                            }
                                            try {
                                                EventCenter.b().d(EventBean.build(EventType.build("AECouponDidAcquire", 2184)));
                                                Result.constructor-impl(kotlin.l.a);
                                            } catch (Throwable th4) {
                                                Result.constructor-impl(kotlin.g.a(th4));
                                            }
                                            CartChoiceBarManager.h(cartChoiceBarManager3, strN);
                                        }
                                    });
                                }
                            } else {
                                CartChoiceBarManager cartChoiceBarManager4 = cartChoiceBarManager;
                                try {
                                    HashMap map = new HashMap();
                                    map.put("scene", "cart_buy_now");
                                    map.put("source", "Cart");
                                    map.put(PhotoPickerActivity.BIZ_CODE, "order");
                                    Context context = cartChoiceBarManager4.a;
                                    bg0.a.c(context instanceof Activity ? (Activity) context : null, map, new a(cartChoiceBarManager4));
                                    Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th4) {
                                    Result.constructor-impl(kotlin.g.a(th4));
                                }
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, String> map2 = cartChoiceBarManager.b;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map2.size()));
                            Iterator<T> it = map2.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                linkedHashMap2.put(entry.getKey(), (String) entry.getValue());
                            }
                            linkedHashMap.putAll(linkedHashMap2);
                            wu.d.j(wu.d.a, cartChoiceBarManager.i, aq0.a0.b(new StringBuilder(), cartChoiceBarManager.n, "Choice_Bar_Checkout"), linkedHashMap, null, 24);
                        }
                    });
                }
                ChoiceBarBaseView choiceBarBaseView4 = cartChoiceBarManager.d;
                if (choiceBarBaseView4 != null) {
                    choiceBarBaseView4.setAddToCartAction(new be1.f(cartChoiceBarManager, 1));
                }
                ChoiceBarBaseView choiceBarBaseView5 = cartChoiceBarManager.d;
                if (choiceBarBaseView5 != null) {
                    choiceBarBaseView5.setData(choiceBarBean2, jSONObject, cartChoiceBarManager.s, Boolean.valueOf(cartChoiceBarManager.t), new CartChoiceBarManager$initChoiceBarView$4(cartChoiceBarManager));
                }
                cartChoiceBarManager.i();
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("isEmptyCart", String.valueOf(choiceBarBean2.totalCount == 0))});
                Map<String, String> map = cartChoiceBarManager.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), (String) entry.getValue());
                }
                linkedHashMapK.putAll(linkedHashMap);
                wu.d.h(wu.d.a, cartChoiceBarManager.i, aq0.a0.b(new StringBuilder(), cartChoiceBarManager.n, "Choice_Bar"), linkedHashMapK, null, 24);
            }
        }
        if (cartChoiceBarManager.h) {
            cartChoiceBarManager.h = false;
            ChoiceBarBaseView choiceBarBaseView6 = cartChoiceBarManager.d;
            if (choiceBarBaseView6 != null) {
                choiceBarBaseView6.activeIconAnimation();
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2040520251")) {
            iSurgeon5.surgeon$dispatch("2040520251", new Object[]{cartChoiceBarManager});
            return;
        }
        EventCenter eventCenterB = EventCenter.b();
        EventBean eventBeanBuild = EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1004));
        eventBeanBuild.object = i0.k(new Pair[]{new Pair("dataType", "render")});
        eventCenterB.d(eventBeanBuild);
    }

    public static void g(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093271655")) {
            iSurgeon.surgeon$dispatch("-1093271655", new Object[]{eventBean});
            return;
        }
        com.aliexpress.service.eventcenter.a aVar = (com.aliexpress.service.eventcenter.a) kotlin.collections.y.Q(w);
        if (aVar != null) {
            aVar.onEventHandler(eventBean);
        }
        if (kotlin.jvm.internal.i.a(eventBean != null ? eventBean.getEventName() : null, "AccountEvent") && eventBean.getEventId() == 100) {
            o.a.c();
        }
    }

    public static final void h(CartChoiceBarManager cartChoiceBarManager, String str) {
        PageConfig.PriceLogInfo priceLogInfo;
        JSONObject cartPriceInfo;
        cartChoiceBarManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580994411")) {
            iSurgeon.surgeon$dispatch("580994411", new Object[]{cartChoiceBarManager, str});
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("shopcartIds", str);
            bundle.putBoolean("hasSplitOrder", false);
            bundle.putString("pageFrom", "choiceTab");
            bundle.putString("cartUniqueId", CartScene.ChoiceTab.INSTANCE.getRawValue());
            bundle.putString("enablePreloadFromCart", "false");
            PageViewModel pageViewModel = cartChoiceBarManager.g;
            if (pageViewModel == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            PageConfig pageConfigG = pageViewModel.B().g();
            if (pageConfigG != null && (priceLogInfo = pageConfigG.getPriceLogInfo()) != null && (cartPriceInfo = priceLogInfo.getCartPriceInfo()) != null) {
                bundle.putString("lastPagePriceInfo", cartPriceInfo.toJSONString());
            }
            bundle.putString("lastPageLogisticsInfo", "{\"fromPage\":\"choiceTab\"}");
            Result.constructor-impl(Boolean.valueOf(Nav.d(cartChoiceBarManager.a).C(bundle).z(PlaceOrderActivity.GLOBAL_URL)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353572810")) {
            iSurgeon.surgeon$dispatch("353572810", new Object[]{this});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.l(this);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void I0(@NotNull IAncItemModel iAncItemModel, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487811632")) {
            iSurgeon.surgeon$dispatch("-1487811632", new Object[]{this, iAncItemModel, Boolean.valueOf(z)});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.f(this, iAncItemModel, z);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void K1(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781830385")) {
            iSurgeon.surgeon$dispatch("-781830385", new Object[]{this, bundle});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.m(this, bundle);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void L1() {
        Object next;
        JSONObject rawGlobal;
        JSONObject rawGlobal2;
        JSONObject rawGlobal3;
        String string;
        JSONObject rawGlobal4;
        String string2;
        com.aliexpress.android.aeaicart.viewmodel.a aVar;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403219683")) {
            iSurgeon.surgeon$dispatch("403219683", new Object[]{this});
            return;
        }
        ListBuilder listBuilderA = kotlin.collections.q.a();
        PageViewModel pageViewModel = this.g;
        String string3 = null;
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        List list = (List) pageViewModel.L().d();
        if (list != null) {
            listBuilderA.addAll(list);
        }
        List list2 = (List) pageViewModel.H().d();
        if (list2 != null) {
            listBuilderA.addAll(list2);
        }
        List list3 = (List) pageViewModel.n().d();
        if (list3 != null) {
            listBuilderA.addAll(list3);
        }
        List listBuild = listBuilderA.build();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBuild) {
            if (obj instanceof com.aliexpress.android.aeaicart.viewmodel.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            aVar = (com.aliexpress.android.aeaicart.viewmodel.a) next;
            if (kotlin.jvm.internal.i.a(aVar.getData().getCompName(), "app_cart_total_component")) {
                break;
            }
        } while (!kotlin.jvm.internal.i.a(aVar.getData().getType(), "app_cart_total_component"));
        com.aliexpress.android.aeaicart.viewmodel.a aVar2 = (com.aliexpress.android.aeaicart.viewmodel.a) next;
        if (aVar2 == null) {
            listBuild.size();
            return;
        }
        JSONObject fields = aVar2.getData().getFields();
        if (fields == null) {
            fields = null;
        }
        if (fields == null) {
            return;
        }
        Set setKeySet = fields.keySet();
        kotlin.jvm.internal.i.e(setKeySet, "fields.keys");
        Objects.toString(kotlin.collections.y.f0(setKeySet, 5));
        PageConfig pageConfigG = pageViewModel.B().g();
        if (pageConfigG != null && (rawGlobal4 = pageConfigG.getRawGlobal()) != null && (string2 = rawGlobal4.getString("customType")) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                fields.put("customType", string2);
            }
        }
        if (pageConfigG != null && (rawGlobal3 = pageConfigG.getRawGlobal()) != null && (string = rawGlobal3.getString("cartLinesInfo")) != null) {
            fields.put("cartLinesInfo", string);
        }
        this.s = (pageConfigG == null || (rawGlobal2 = pageConfigG.getRawGlobal()) == null) ? false : kotlin.jvm.internal.i.a(rawGlobal2.getBoolean("notBreath"), Boolean.TRUE);
        this.t = pageViewModel.B().e();
        if (pageConfigG != null && (rawGlobal = pageConfigG.getRawGlobal()) != null) {
            string3 = rawGlobal.getString("dropletVersion");
        }
        this.u = kotlin.jvm.internal.i.a(string3, "1");
        this.f.post(new g(this, fields, i));
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void N(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310601657")) {
            iSurgeon.surgeon$dispatch("310601657", new Object[]{this, str});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.b(this, str);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void R(@NotNull String str, @NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425353065")) {
            iSurgeon.surgeon$dispatch("425353065", new Object[]{this, str, 1000L, aVar});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.a(this, str, aVar);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void V1(@NotNull JSONObject jSONObject, @NotNull PageViewModel$repackageAndReload$5$1 pageViewModel$repackageAndReload$5$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976617183")) {
            iSurgeon.surgeon$dispatch("-1976617183", new Object[]{this, jSONObject, pageViewModel$repackageAndReload$5$1});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.h(this, jSONObject, pageViewModel$repackageAndReload$5$1);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void d0(boolean z) {
        AppCompatActivity appCompatActivity;
        ri.a aVar;
        com.aliexpress.android.aeaicart.ui.dialog.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685580905")) {
            iSurgeon.surgeon$dispatch("1685580905", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.q) {
            AppCompatActivity appCompatActivity2 = this.a;
            if (!z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1849643684")) {
                    iSurgeon2.surgeon$dispatch("1849643684", new Object[]{this});
                    return;
                }
                appCompatActivity = appCompatActivity2 instanceof AppCompatActivity ? appCompatActivity2 : null;
                if (appCompatActivity == null || appCompatActivity.isDestroyed() || (aVar = this.p) == null || !aVar.isShowing() || (cVar = this.p) == null) {
                    return;
                }
                cVar.dismiss();
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2110360475")) {
                iSurgeon3.surgeon$dispatch("-2110360475", new Object[]{this});
                return;
            }
            appCompatActivity = appCompatActivity2 instanceof AppCompatActivity ? appCompatActivity2 : null;
            if (appCompatActivity == null || appCompatActivity.isDestroyed()) {
                return;
            }
            ChoiceBarBaseView choiceBarBaseView = this.d;
            if (choiceBarBaseView == null || !choiceBarBaseView.getMIsPopupWindowDismiss()) {
                if (this.p == null) {
                    this.p = new com.aliexpress.android.aeaicart.ui.dialog.c(appCompatActivity2, "Loading");
                }
                com.aliexpress.android.aeaicart.ui.dialog.c cVar2 = this.p;
                if (cVar2 != null) {
                    cVar2.show();
                }
            }
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void g2(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500319845")) {
            iSurgeon.surgeon$dispatch("1500319845", new Object[]{this, jSONArray});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.j(this, jSONArray);
        }
    }

    public final int getCurProgress() {
        ChoiceBarBean curData;
        PromotionChoiceCart promotionChoiceCart;
        ProgressInfo progressInfo;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146628582")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-146628582", new Object[]{this})).intValue();
        }
        ChoiceBarBaseView choiceBarBaseView = this.d;
        if (choiceBarBaseView == null || (curData = choiceBarBaseView.getCurData()) == null || (promotionChoiceCart = curData.promotionCardVO) == null || (progressInfo = promotionChoiceCart.progressInfo) == null || (jSONObject = progressInfo.currentMoney) == null) {
            return 0;
        }
        return jSONObject.getIntValue("cent");
    }

    public final int getMaxProgress() {
        ChoiceBarBean curData;
        PromotionChoiceCart promotionChoiceCart;
        ProgressInfo progressInfo;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440341622")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1440341622", new Object[]{this})).intValue();
        }
        ChoiceBarBaseView choiceBarBaseView = this.d;
        if (choiceBarBaseView == null || (curData = choiceBarBaseView.getCurData()) == null || (promotionChoiceCart = curData.promotionCardVO) == null || (progressInfo = promotionChoiceCart.progressInfo) == null || (jSONObject = progressInfo.totalMoney) == null) {
            return 0;
        }
        return jSONObject.getIntValue("cent");
    }

    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "479852851") ? (View) iSurgeon.surgeon$dispatch("479852851", new Object[]{this}) : this.e;
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308091004")) {
            iSurgeon.surgeon$dispatch("308091004", new Object[]{this});
            return;
        }
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new be1.g(this, 2));
        }
        ChoiceBarBaseView choiceBarBaseView = this.d;
        if (choiceBarBaseView != null) {
            choiceBarBaseView.setOnPopupListener(new b());
        }
    }

    public final void j(ChoiceBarBean choiceBarBean) {
        tu.g gVar;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797381146")) {
            iSurgeon.surgeon$dispatch("-1797381146", new Object[]{this, choiceBarBean});
            return;
        }
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout == null) {
            return;
        }
        tu.g gVar2 = this.k;
        if (gVar2 != null) {
            gVar2.m();
        }
        tu.g gVar3 = new tu.g(this.a, constraintLayout);
        this.k = gVar3;
        PageViewModel pageViewModel = this.g;
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        gVar3.k(pageViewModel, InstrumentAPI.support(iSurgeon2, "-1182213383") ? (x0) iSurgeon2.surgeon$dispatch("-1182213383", new Object[]{this}) : (x0) this.l.getValue());
        tu.g gVar4 = this.k;
        if (gVar4 != null) {
            gVar4.g(new PopupWindow.OnDismissListener() { // from class: com.aliexpress.android.aeaicart.usecase.e
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    CartChoiceBarManager.d(this.a);
                }
            });
        }
        String str = choiceBarBean.cartTitle;
        if (str == null || (gVar = this.k) == null) {
            return;
        }
        ChoiceBarBaseView choiceBarBaseView = this.d;
        if (!(choiceBarBaseView instanceof CartChoiceBarView) && !(choiceBarBaseView instanceof UniCartChoiceBarView)) {
            z = false;
        }
        gVar.n(str, z);
    }

    public final void k() {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247629636")) {
            iSurgeon.surgeon$dispatch("-1247629636", new Object[]{this});
            return;
        }
        o oVar = o.a;
        oVar.d(oVar.b() - 1);
        w.remove(this.r);
        this.f.removeCallbacksAndMessages(null);
        AppCompatActivity appCompatActivity = this.a;
        boolean z = appCompatActivity instanceof AppCompatActivity;
        AppCompatActivity appCompatActivity2 = z ? appCompatActivity : null;
        if (appCompatActivity2 != null && (lifecycle2 = appCompatActivity2.getLifecycle()) != null) {
            lifecycle2.c(this);
        }
        AppCompatActivity appCompatActivity3 = z ? appCompatActivity : null;
        PageViewModel pageViewModel = this.g;
        if (appCompatActivity3 != null && (lifecycle = appCompatActivity3.getLifecycle()) != null) {
            if (pageViewModel == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lifecycle.c(pageViewModel);
        }
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel.P();
        CartCoreService.a.k(CartScene.ChoiceTab.INSTANCE);
        tu.g gVar = this.k;
        if (gVar != null) {
            gVar.m();
        }
        this.k = null;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void k0(@NotNull CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729039847")) {
            iSurgeon.surgeon$dispatch("1729039847", new Object[]{this, checkoutUseCase$handleCheckout$1});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.k(this, checkoutUseCase$handleCheckout$1);
        }
    }

    public final void l(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-504446835")) {
            iSurgeon.surgeon$dispatch("-504446835", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        PageViewModel pageViewModel = this.g;
        if (pageViewModel != null) {
            pageViewModel.B().c().a("reload", h0.b(new Pair("trigger", "refresh")));
        } else {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
    }

    public final void m() {
        Object obj;
        ChoiceBarBean curData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40646733")) {
            iSurgeon.surgeon$dispatch("40646733", new Object[]{this});
            return;
        }
        try {
            ChoiceBarBaseView choiceBarBaseView = this.d;
            if (choiceBarBaseView != null && (curData = choiceBarBaseView.getCurData()) != null) {
                a aVar = v;
                if (!aVar.b(this.j, curData.canPopUp)) {
                    return;
                }
                if (aVar.a(this.k, this.u, this.m)) {
                    j(curData);
                }
                if (CartCoreService.a.j(CartScene.ChoiceTab.INSTANCE)) {
                    l(true);
                }
                tu.g gVar = this.k;
                if (gVar != null) {
                    gVar.h();
                }
                this.q = true;
                ConstraintLayout constraintLayout = this.d;
                if (constraintLayout != null) {
                    constraintLayout.setFocusable(true);
                }
                ConstraintLayout constraintLayout2 = this.d;
                if (constraintLayout2 != null) {
                    constraintLayout2.setFocusableInTouchMode(true);
                }
                ConstraintLayout constraintLayout3 = this.d;
                if (constraintLayout3 != null) {
                    constraintLayout3.requestFocus();
                }
                ChoiceBarBaseView choiceBarBaseView2 = this.d;
                if (choiceBarBaseView2 != null) {
                    choiceBarBaseView2.notifyPopUpWindowDismiss(false);
                }
                ChoiceBarBaseView choiceBarBaseView3 = this.d;
                if (choiceBarBaseView3 != null) {
                    choiceBarBaseView3.changeWhiteViewBg(false);
                }
                ConstraintLayout constraintLayout4 = this.d;
                if (constraintLayout4 != null) {
                    constraintLayout4.setOnClickListener(null);
                }
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("isEmptyCart", String.valueOf(curData.totalCount == 0))});
                Map<String, String> map = this.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(map.size()));
                for (Object obj2 : map.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj2).getKey(), (String) ((Map.Entry) obj2).getValue());
                }
                linkedHashMapK.putAll(linkedHashMap);
                wu.d.h(wu.d.a, this.i, this.n + "Choice_Bar_Cart_exposure", linkedHashMapK, null, 24);
                obj = Result.constructor-impl(kotlin.l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    com.aliexpress.service.utils.l.b("CartChoiceBar", "showPopupWindow failed", th, new Object[0]);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void onFragmentHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025107267")) {
            iSurgeon.surgeon$dispatch("1025107267", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.j = z;
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903875967")) {
            iSurgeon.surgeon$dispatch("1903875967", new Object[]{this});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.g(this);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void p0(int i, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1365742970")) {
            iSurgeon.surgeon$dispatch("1365742970", new Object[]{this, str, str2, Integer.valueOf(i)});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.n(this, str, str2, i);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final boolean q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2127206824") ? ((Boolean) iSurgeon.surgeon$dispatch("-2127206824", new Object[]{this})).booleanValue() : com.aliexpress.android.aeaicart.viewmodel.g.a.d(this);
    }

    public final void r(@NotNull androidx.lifecycle.x xVar, @NotNull Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690012853")) {
            iSurgeon.surgeon$dispatch("-1690012853", new Object[]{this, xVar, event});
        } else if (event == Lifecycle.Event.ON_RESUME && CartCoreService.a.j(CartScene.ChoiceTab.INSTANCE)) {
            l(true);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void t(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050276137")) {
            iSurgeon.surgeon$dispatch("2050276137", new Object[]{this, bundle});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.c(this, bundle);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void w(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822633780")) {
            iSurgeon.surgeon$dispatch("-822633780", new Object[]{this, str});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.i(this, str);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void x1(long j, @NotNull PageViewModel$prepareReloadState$1 pageViewModel$prepareReloadState$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175102954")) {
            iSurgeon.surgeon$dispatch("1175102954", new Object[]{this, Long.valueOf(j), pageViewModel$prepareReloadState$1});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.e(this, j, pageViewModel$prepareReloadState$1);
        }
    }
}
