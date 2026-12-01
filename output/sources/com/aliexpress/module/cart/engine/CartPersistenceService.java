package com.aliexpress.module.cart.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.MainThread;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.TabBeanV2;
import com.alibaba.aliexpresshd.home.ui.g0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.cart.biz.components.beans.Checkbox;
import com.aliexpress.module.cart.biz.components.beans.NewDialogBean;
import com.aliexpress.module.cart.biz.components.beans.Sku;
import com.aliexpress.module.cart.biz.components.beans.product_v2.PriceView;
import com.aliexpress.module.cart.biz.components.beans.product_v2.ProductBaseView;
import com.aliexpress.module.cart.biz.components.beans.product_v2.ProductV2;
import com.aliexpress.module.cart.biz.components.beans.product_v2.QuantityView;
import com.aliexpress.module.cart.biz.components.uni_productitem.AEWVCartCouponPrice;
import com.aliexpress.module.cart.biz.data.CartRepositoryImpl;
import com.aliexpress.module.cart.boost.PreInflateManager;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;
import com.aliexpress.module.cart.dynamic_island.data.IslandBean;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.cart.engine.data.bean.CartReducePriceItem;
import com.aliexpress.module.cart.engine.data.bean.Template;
import com.aliexpress.module.cart.service.NSAddToShopCart;
import com.aliexpress.module.cart.service.NSAddToShopCartKt;
import com.aliexpress.module.cart.us.cart_summary.UniSummaryViewModel;
import com.aliexpress.module.cart.widget.DXCartOutOfLimitDialogFragment;
import com.aliexpress.module.cart.widget.r;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.navigation.ShortCutDispatcherActivity;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.module.windvane.plugin.AEPop;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.track.TrackHelper;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.analysis.v3.FalcoSpanLayer;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.tao.log.TLog;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.zcache.global.ZCacheGlobal;
import dh0.u;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nCartPersistenceService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartPersistenceService.kt\ncom/aliexpress/module/cart/engine/CartPersistenceService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n1#2:1619\n215#3,2:1620\n766#4:1622\n857#4,2:1623\n1855#4,2:1625\n1855#4:1627\n766#4:1628\n857#4,2:1629\n1855#4,2:1631\n1856#4:1633\n800#4,11:1634\n1855#4,2:1645\n288#4,2:1647\n288#4,2:1649\n288#4,2:1651\n288#4,2:1653\n288#4,2:1655\n1864#4,3:1657\n*S KotlinDebug\n*F\n+ 1 CartPersistenceService.kt\ncom/aliexpress/module/cart/engine/CartPersistenceService\n*L\n535#1:1620,2\n770#1:1622\n770#1:1623,2\n771#1:1625,2\n778#1:1627\n780#1:1628\n780#1:1629,2\n781#1:1631,2\n778#1:1633\n797#1:1634,11\n826#1:1645,2\n833#1:1647,2\n850#1:1649,2\n860#1:1651,2\n932#1:1653,2\n943#1:1655,2\n1262#1:1657,3\n*E\n"})
public final class CartPersistenceService extends hc.a implements com.aliexpress.service.eventcenter.a, z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final CartPersistenceService f29308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final k f29309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Handler f29310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f29311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, com.aliexpress.module.cart.engine.data.a> f29312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f29313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f29314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final g0 f29315h;

    public interface a {
        @NotNull
        Map<String, String> y();
    }

    public static final class b implements r.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f29316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NewDialogBean f29317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f29318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r f29319d;

        public b(LinkedHashMap linkedHashMap, NewDialogBean newDialogBean, Activity activity, r rVar) {
            this.f29316a = linkedHashMap;
            this.f29317b = newDialogBean;
            this.f29318c = activity;
            this.f29319d = rVar;
        }

        @Override // com.aliexpress.module.cart.widget.r.b
        public final void a(int i12, @NotNull r.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "239911348")) {
                iSurgeon.surgeon$dispatch("239911348", new Object[]{this, Integer.valueOf(i12), aVar});
                return;
            }
            ke.i.E("Page_Cart", "capacityExceeded_Enter", "a1z65.cart.Page_Cart_capacityExceeded_Enter", this.f29316a);
            NewDialogBean newDialogBean = this.f29317b;
            if (!TextUtils.isEmpty(newDialogBean.actionUrl)) {
                Nav.d(this.f29318c).z(newDialogBean.actionUrl);
            }
            this.f29319d.c();
        }
    }

    static {
        CartPersistenceService cartPersistenceService = new CartPersistenceService();
        f29308a = cartPersistenceService;
        f29309b = new k();
        f29310c = new Handler(Looper.getMainLooper());
        f29311d = new LinkedHashMap();
        f29312e = new HashMap<>();
        f29313f = kotlin.f.b(new kv1.a<CartPersistenceService$initializeTaskLifecycleCallbacks$2.a>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$initializeTaskLifecycleCallbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a extends com.aliexpress.module.cart.engine.a {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1951302267")) {
                        iSurgeon.surgeon$dispatch("-1951302267", new Object[]{this, activity, bundle});
                        return;
                    }
                    kotlin.jvm.internal.i.f(activity, "activity");
                    AEApp aEApp = com.aidc.immortal.a.f8351a;
                    if (androidx.fragment.app.g0.b(aEApp)) {
                        aEApp.unregisterActivityLifecycleCallbacks(this);
                    }
                    CartPersistenceService.f29308a.E();
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final a invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1951913321") ? (a) iSurgeon.surgeon$dispatch("1951913321", new Object[]{this}) : new a();
            }
        });
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644071466")) {
            iSurgeon.surgeon$dispatch("-1644071466", new Object[]{cartPersistenceService});
        } else {
            EventCenter.b().e(cartPersistenceService, EventType.build("AccountEvent", 100));
            EventCenter.b().e(cartPersistenceService, EventType.build("AccountEvent", 102));
            EventCenter.b().e(cartPersistenceService, EventType.build("ShopCartEvent", 100));
            EventCenter.b().e(cartPersistenceService, EventType.build("ShopCartEvent", 101));
            EventCenter.b().e(cartPersistenceService, EventType.build("ShopCartEvent", 105));
            EventCenter.b().e(cartPersistenceService, EventType.build("ShopCartEvent", 106));
            EventCenter.b().e(cartPersistenceService, EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1001));
            EventCenter.b().e(cartPersistenceService, EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1002));
            EventCenter.b().e(cartPersistenceService, EventType.build("shipToEvent", 100));
            EventCenter.b().e(cartPersistenceService, EventType.build("ShopCartEvent", CartEventConstants.ShopCart.REFRESH_ALL_CART_DATA));
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            kotlin.jvm.internal.i.e(aEApp, "getContext()");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-988231837")) {
                iSurgeon2.surgeon$dispatch("-988231837", new Object[]{cartPersistenceService, aEApp});
            } else {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("language_changed_broadcast_event");
                intentFilter.addAction("country_changed_broadcast_event");
                intentFilter.addAction("currency_changed_broadcast_event");
                l2.a.b(aEApp).c(new BroadcastReceiver() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$bindSettingsChangedListener$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1784757877")) {
                            iSurgeon3.surgeon$dispatch("-1784757877", new Object[]{this, context, intent});
                            return;
                        }
                        kotlin.jvm.internal.i.f(context, "context");
                        kotlin.jvm.internal.i.f(intent, "intent");
                        Handler handler = CartPersistenceService.f29310c;
                        g0 g0Var = CartPersistenceService.f29315h;
                        handler.removeCallbacks(g0Var);
                        handler.postDelayed(g0Var, 100L);
                        System.currentTimeMillis();
                    }
                }, intentFilter);
            }
        }
        f29315h = new g0(1);
    }

    public static /* synthetic */ void I(CartPersistenceService cartPersistenceService, JSONObject jSONObject, int i12) {
        if ((i12 & 1) != 0) {
            jSONObject = null;
        }
        cartPersistenceService.H(jSONObject, false, false);
    }

    public static void a(JSONObject jSONObject, Map map, boolean z12, b61.b bVar, BusinessResult businessResult) {
        JSONArray jSONArray;
        char c12;
        IShoppingCartDIService iShoppingCartDIService;
        BusinessResult businessResult2 = businessResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573128598")) {
            iSurgeon.surgeon$dispatch("-1573128598", new Object[]{jSONObject, map, Boolean.valueOf(z12), bVar, businessResult2});
            return;
        }
        String str = (String) map.get(AEPop.POP_BROADCAST_EVENT_ID);
        String str2 = (String) map.get("siteType");
        String str3 = (String) map.get(FalcoSpanLayer.BUSINESS);
        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get("addCartMutely"));
        CartPersistenceService cartPersistenceService = f29308a;
        cartPersistenceService.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1058598318")) {
            AEApp application = com.aidc.immortal.a.f8351a;
            Integer numValueOf = businessResult2 != null ? Integer.valueOf(businessResult2.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                Object data = businessResult2.getData();
                AddToShopcartResult addToCartResult = (AddToShopcartResult) JSON.toJavaObject(data instanceof JSONObject ? (JSONObject) data : null, AddToShopcartResult.class);
                if (addToCartResult == null || !addToCartResult.isSuccess) {
                    if (TextUtils.isEmpty(addToCartResult != null ? addToCartResult.cartId : null)) {
                        businessResult2.mResultCode = 1;
                        kotlin.jvm.internal.i.e(application, "application");
                        jSONArray = null;
                        cartPersistenceService.C(jSONObject, bVar, businessResult2, str, str2, str3, application);
                        businessResult2 = businessResult;
                    }
                }
                Object data2 = businessResult2.getData();
                cartPersistenceService.P(data2 instanceof JSONObject ? (JSONObject) data2 : null);
                kotlin.jvm.internal.i.e(addToCartResult, "addToCartResult");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1293754116")) {
                    iSurgeon3.surgeon$dispatch("-1293754116", new Object[]{cartPersistenceService, addToCartResult, str2, str3, bVar, businessResult2, str, Boolean.valueOf(zEquals), Boolean.valueOf(z12), jSONObject});
                } else {
                    if (!z12) {
                        cartPersistenceService.L(str3, addToCartResult);
                    }
                    if (bVar != null) {
                        bVar.onBusinessResult(businessResult);
                    }
                    ke.i.v("AddToCart_Success", "Cart", i0.k(new Pair("siteType", str2), new Pair(FalcoSpanLayer.BUSINESS, str3)));
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-808478376")) {
                        iSurgeon4.surgeon$dispatch("-808478376", new Object[]{cartPersistenceService});
                        c12 = 1;
                    } else {
                        EventCenter eventCenterB = EventCenter.b();
                        EventType eventTypeBuild = EventType.build(CartEventConstants.ShopCart.CART_EVENT, CartEventConstants.ShopCart.CART_FILTER_REFRESH_EVENT_ID);
                        JSONObject jSONObject2 = new JSONObject();
                        c12 = 1;
                        jSONObject2.put("pageId", (Object) null);
                        jSONObject2.put("fromRepoType", (Object) com.aliexpress.module.cart.engine.data.c.b.f29343b);
                        kotlin.l lVar = kotlin.l.f58020a;
                        eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject2));
                    }
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "395238519")) {
                        Object[] objArr = new Object[2];
                        objArr[0] = cartPersistenceService;
                        objArr[c12] = addToCartResult;
                        iSurgeon5.surgeon$dispatch("395238519", objArr);
                    } else if ((addToCartResult.count > 0 || addToCartResult.cartNum > 0) && (iShoppingCartDIService = (IShoppingCartDIService) com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class)) != null) {
                        int i12 = addToCartResult.count;
                        if (i12 <= 0) {
                            i12 = addToCartResult.cartNum;
                        }
                        iShoppingCartDIService.setShopCartCache(i12);
                    }
                    if (!zEquals) {
                        String string = businessResult2.getData().toString();
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-1272577156")) {
                            Object[] objArr2 = new Object[6];
                            objArr2[0] = cartPersistenceService;
                            objArr2[c12] = str;
                            objArr2[2] = str2;
                            objArr2[3] = str3;
                            objArr2[4] = string;
                            objArr2[5] = jSONObject;
                            iSurgeon6.surgeon$dispatch("-1272577156", objArr2);
                        } else {
                            com.aliexpress.service.utils.l.a("CartRefreshEvent", " sendRefreshShopCartEvent ", new Object[0]);
                            EventCenter eventCenterB2 = EventCenter.b();
                            EventBean eventBeanBuild = EventBean.build(EventType.build("ShopCartEvent", 101));
                            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b(AEPop.POP_BROADCAST_EVENT_ID, str, "siteType", str2);
                            jSONObjectB.put(FalcoSpanLayer.BUSINESS, (Object) str3);
                            jSONObjectB.put("fromMergeOrder", (Object) (jSONObject != null ? jSONObject.getString("fromMergeOrder") : null));
                            eventBeanBuild.object = jSONObjectB;
                            eventCenterB2.d(eventBeanBuild);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("siteType", str2);
                            linkedHashMap.put(FalcoSpanLayer.BUSINESS, str3);
                            linkedHashMap.put("data", string);
                            ol0.j.f64903a.a(linkedHashMap, "AELegoCartDidRefresh");
                            com.aliexpress.service.utils.l.a("CartRefreshEvent", " PHARMessageCenter", new Object[0]);
                        }
                    }
                }
            } else {
                jSONArray = null;
                kotlin.jvm.internal.i.e(application, "application");
                businessResult2 = businessResult;
                cartPersistenceService.C(jSONObject, bVar, businessResult2, str, str2, str3, application);
            }
            cartPersistenceService.Q(businessResult2, jSONArray);
        }
        iSurgeon2.surgeon$dispatch("1058598318", new Object[]{cartPersistenceService, jSONObject, businessResult2, str, str2, str3, Boolean.valueOf(zEquals), Boolean.valueOf(z12), bVar});
        jSONArray = null;
        cartPersistenceService.Q(businessResult2, jSONArray);
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153884605")) {
            iSurgeon.surgeon$dispatch("-153884605", new Object[0]);
        } else {
            I(f29308a, null, 7);
        }
    }

    public static void c(CartPersistenceService$asyncCart$1$3 cartPersistenceService$asyncCart$1$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780465592")) {
            iSurgeon.surgeon$dispatch("-1780465592", new Object[]{cartPersistenceService$asyncCart$1$3, obj});
        } else {
            cartPersistenceService$asyncCart$1$3.invoke(obj);
        }
    }

    public static void d(CartPersistenceService$asyncCartForIsland$1$1$2 cartPersistenceService$asyncCartForIsland$1$1$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328712372")) {
            iSurgeon.surgeon$dispatch("-328712372", new Object[]{cartPersistenceService$asyncCartForIsland$1$1$2, obj});
        } else {
            cartPersistenceService$asyncCartForIsland$1$1$2.invoke(obj);
        }
    }

    public static void e(CartPersistenceService$refreshAll$disposable$1 cartPersistenceService$refreshAll$disposable$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723879012")) {
            iSurgeon.surgeon$dispatch("723879012", new Object[]{cartPersistenceService$refreshAll$disposable$1, obj});
        } else {
            cartPersistenceService$refreshAll$disposable$1.invoke(obj);
        }
    }

    public static void f(CartPersistenceService this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076103243")) {
            iSurgeon.surgeon$dispatch("2076103243", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("siteType", "launch");
        if (f29309b.a("launch").j()) {
            return;
        }
        try {
            f29308a.H(jSONObject, true, ol0.i.f64900a.c());
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        ol0.i iVar = ol0.i.f64900a;
        if (!kotlin.jvm.internal.i.a(iVar.d(), Boolean.TRUE)) {
            PreInflateManager.f29210a.b(new FrameLayout(com.aidc.immortal.a.f8351a), 2131560252, 4);
        }
        if (iVar.o()) {
            PreInflateManager.f29210a.b(new FrameLayout(com.aidc.immortal.a.f8351a), 2131560726, 4);
        }
        z0.d.c().a(this$0);
        WVPluginManager.registerPlugin("AEWVCartCouponPrice", (Class<? extends WVApiPlugin>) AEWVCartCouponPrice.class, true);
        com.aliexpress.service.utils.l.a("CartPersistenceService", "CartPersistenceService initialized", new Object[0]);
    }

    public static void g(CartPersistenceService$asyncCartForIsland$1$1$1 cartPersistenceService$asyncCartForIsland$1$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766721875")) {
            iSurgeon.surgeon$dispatch("-766721875", new Object[]{cartPersistenceService$asyncCartForIsland$1$1$1, obj});
        } else {
            cartPersistenceService$asyncCartForIsland$1$1$1.invoke(obj);
        }
    }

    public static void h(LinkedHashMap linkedHashMap, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849207961")) {
            iSurgeon.surgeon$dispatch("1849207961", new Object[]{linkedHashMap, view});
        } else {
            ke.i.E("Page_Cart", "capacityExceeded_Close", "a1z65.cart.Page_Cart_capacityExceeded_Close", linkedHashMap);
        }
    }

    public static boolean i(Context context, Intent intent) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022758502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1022758502", new Object[]{context, intent})).booleanValue();
        }
        Uri data = intent != null ? intent.getData() : null;
        Objects.toString(data);
        String string = data != null ? data.toString() : null;
        CartPersistenceService cartPersistenceService = f29308a;
        cartPersistenceService.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1246482479")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1246482479", new Object[]{cartPersistenceService, string})).booleanValue();
        } else if (kotlin.jvm.internal.i.a(string, ShortCutDispatcherActivity.CART_URL) || kotlin.jvm.internal.i.a(string, "https://m.aliexpress.com/shopcart/detail/newpage.htm")) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            intent.putExtra("unify_override_pending_transition", true);
            intent.addFlags(ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
        }
        return true;
    }

    public static void j(CartPersistenceService$asyncCart$1$2 cartPersistenceService$asyncCart$1$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468227230")) {
            iSurgeon.surgeon$dispatch("1468227230", new Object[]{cartPersistenceService$asyncCart$1$2, obj});
        } else {
            cartPersistenceService$asyncCart$1$2.invoke(obj);
        }
    }

    public static void k(CartPersistenceService$refreshAll$disposable$2 cartPersistenceService$refreshAll$disposable$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161888515")) {
            iSurgeon.surgeon$dispatch("1161888515", new Object[]{cartPersistenceService$refreshAll$disposable$2, obj});
        } else {
            cartPersistenceService$refreshAll$disposable$2.invoke(obj);
        }
    }

    public static final void l(CartPersistenceService cartPersistenceService, IDMComponent iDMComponent, Throwable th2, b61.b bVar, JSONObject jSONObject, Map map) {
        cartPersistenceService.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567281228")) {
            iSurgeon.surgeon$dispatch("-1567281228", new Object[]{cartPersistenceService, iDMComponent, th2, bVar, jSONObject, map});
            return;
        }
        iDMComponent.rollBack();
        cartPersistenceService.O(th2);
        BusinessResult businessResult = new BusinessResult(1);
        businessResult.mResultCode = 1;
        businessResult.setData(cartPersistenceService.t(th2));
        if (bVar != null) {
            bVar.onBusinessResult(businessResult);
        }
        cartPersistenceService.q(jSONObject, "ReAddCart".equals(jSONObject.getString("ReAddCart")));
        ke.i.H("CartPersistenceService", "asyncCartFailure", "Cart", map);
    }

    public static final void m(CartPersistenceService cartPersistenceService, JSONObject jSONObject, NewDialogBean newDialogBean, String str, String str2, boolean z12) {
        AddToShopcartResult addToShopcartResult;
        Object objM197constructorimpl;
        cartPersistenceService.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067352591")) {
            iSurgeon.surgeon$dispatch("1067352591", new Object[]{cartPersistenceService, jSONObject, newDialogBean, str, str2, Boolean.valueOf(z12)});
            return;
        }
        if (newDialogBean != null) {
            cartPersistenceService.M(newDialogBean);
            return;
        }
        if (z12) {
            return;
        }
        if (jSONObject != null) {
            try {
                addToShopcartResult = (AddToShopcartResult) jSONObject.toJavaObject(AddToShopcartResult.class);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        } else {
            addToShopcartResult = null;
        }
        objM197constructorimpl = Result.m197constructorimpl(addToShopcartResult);
        cartPersistenceService.L(str2, (AddToShopcartResult) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    @Nullable
    public final JSONObject A(@NotNull String hostPage) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        List<IDMComponent> components;
        Object next;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442904116")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("442904116", new Object[]{this, hostPage});
        }
        kotlin.jvm.internal.i.f(hostPage, "hostPage");
        IDMContext iDMContextH = f29309b.a("default").h();
        if (iDMContextH == null || (components = iDMContextH.getComponents()) == null) {
            jSONObject = null;
        } else {
            Iterator<T> it = components.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IDMComponent) next).getType(), "cart_island"));
            IDMComponent iDMComponent = (IDMComponent) next;
            if (iDMComponent == null || (fields = iDMComponent.getFields()) == null) {
                jSONObject = null;
            } else {
                jSONObject = fields.getJSONObject("fusionGuideAtmos");
            }
        }
        JSONArray jSONArray = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("actionEnrich")) == null) ? null : jSONObject2.getJSONArray("showScene");
        if (jSONArray == null || jSONArray.isEmpty() || !jSONArray.contains(hostPage)) {
            return null;
        }
        return jSONObject;
    }

    @Nullable
    public final JSONObject B(@Nullable String str, @NotNull List<String> cartIds) {
        RenderData renderDataN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082207351")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2082207351", new Object[]{this, str, cartIds});
        }
        kotlin.jvm.internal.i.f(cartIds, "cartIds");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        k kVar = f29309b;
        RenderData renderDataN2 = kVar.a("default").n();
        if (renderDataN2 != null) {
            List<lt.d> listC = renderDataN2.b().c();
            ArrayList<lt.d> arrayList = new ArrayList();
            for (Object obj : listC) {
                lt.d dVar = (lt.d) obj;
                if ((dVar instanceof com.aliexpress.module.cart.biz.components.uni_productitem.a) && cartIds.contains(((com.aliexpress.module.cart.biz.components.uni_productitem.a) dVar).z1())) {
                    arrayList.add(obj);
                }
            }
            for (lt.d dVar2 : arrayList) {
                kotlin.jvm.internal.i.d(dVar2, "null cannot be cast to non-null type com.aliexpress.module.cart.biz.components.uni_productitem.UniProductItemVM");
                com.aliexpress.module.cart.biz.components.uni_productitem.a aVar = (com.aliexpress.module.cart.biz.components.uni_productitem.a) dVar2;
                jSONObject2.put(aVar.z1(), aVar.getData().getFields());
            }
        }
        HashMap<String, com.aliexpress.module.cart.engine.data.a> map = f29312e;
        Collection<com.aliexpress.module.cart.engine.data.a> collectionValues = map.values();
        kotlin.jvm.internal.i.e(collectionValues, "filterCartRepo.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            RenderData renderDataN3 = ((com.aliexpress.module.cart.engine.data.a) it.next()).n();
            if (renderDataN3 != null) {
                List<lt.d> listC2 = renderDataN3.b().c();
                ArrayList<lt.d> arrayList2 = new ArrayList();
                for (Object obj2 : listC2) {
                    lt.d dVar3 = (lt.d) obj2;
                    if ((dVar3 instanceof com.aliexpress.module.cart.biz.components.uni_productitem.a) && cartIds.contains(((com.aliexpress.module.cart.biz.components.uni_productitem.a) dVar3).z1())) {
                        arrayList2.add(obj2);
                    }
                }
                for (lt.d dVar4 : arrayList2) {
                    kotlin.jvm.internal.i.d(dVar4, "null cannot be cast to non-null type com.aliexpress.module.cart.biz.components.uni_productitem.UniProductItemVM");
                    com.aliexpress.module.cart.biz.components.uni_productitem.a aVar2 = (com.aliexpress.module.cart.biz.components.uni_productitem.a) dVar4;
                    jSONObject2.put(aVar2.z1(), aVar2.getData().getFields());
                }
            }
        }
        jSONObject.put("itemInfos", jSONObject2);
        com.aliexpress.module.cart.engine.data.a aVarA = (str == null || w.E(str)) ? kVar.a("default") : map.get(str);
        if (aVarA != null && (renderDataN = aVarA.n()) != null) {
            List<lt.d> listD = renderDataN.b().d();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listD) {
                if (obj3 instanceof UniSummaryViewModel) {
                    arrayList3.add(obj3);
                }
            }
            UniSummaryViewModel uniSummaryViewModel = (UniSummaryViewModel) y.I(arrayList3);
            if (uniSummaryViewModel != null) {
                jSONObject.put("summary", uniSummaryViewModel.getData().getFields());
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void C(JSONObject jSONObject, b61.b bVar, BusinessResult businessResult, String str, String str2, String str3, AEApp aEApp) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075741279")) {
            iSurgeon.surgeon$dispatch("2075741279", new Object[]{this, jSONObject, bVar, businessResult, str, str2, str3, aEApp});
            return;
        }
        Object data = businessResult != null ? businessResult.getData() : null;
        NewDialogBean newDialogBeanF = F(data instanceof JSONObject ? (JSONObject) data : null);
        if (newDialogBeanF == null) {
            Object data2 = businessResult != null ? businessResult.getData() : null;
            Throwable th2 = data2 instanceof Throwable ? (Throwable) data2 : null;
            if (th2 != null) {
                businessResult.setData(t(th2));
            }
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
            if (kotlin.jvm.internal.i.a(str3, "mart")) {
                return;
            }
            if (businessResult == null || (string = businessResult.getResultMsg()) == null) {
                string = aEApp.getString(2131890823);
            }
            ToastUtil.b(aEApp, 0, string);
            return;
        }
        if (!newDialogBeanF.isShowErrorDialogV2()) {
            Object data3 = businessResult != null ? businessResult.getData() : null;
            Throwable th3 = data3 instanceof Throwable ? (Throwable) data3 : null;
            if (th3 != null) {
                businessResult.setData(t(th3));
            }
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b(AEPop.POP_BROADCAST_EVENT_ID, str, "siteType", str2);
            jSONObjectB.put(FalcoSpanLayer.BUSINESS, (Object) str3);
            kotlin.l lVar = kotlin.l.f58020a;
            q(jSONObjectB, false);
        }
        Object data4 = businessResult != null ? businessResult.getData() : null;
        N(jSONObject, data4 instanceof JSONObject ? (JSONObject) data4 : null, newDialogBeanF, bVar);
    }

    @NotNull
    public final com.aliexpress.module.cart.engine.data.a D(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1070771178") ? (com.aliexpress.module.cart.engine.data.a) iSurgeon.surgeon$dispatch("-1070771178", new Object[]{this, aVar}) : f29309b.a(com.aliexpress.module.cart.biz.data.w.f29170a.a(aVar.y()));
    }

    public final void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788637843")) {
            iSurgeon.surgeon$dispatch("-1788637843", new Object[]{this});
            return;
        }
        if (!BaseApplication.hasOpenActivity()) {
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            if (androidx.fragment.app.g0.b(aEApp)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon2, "-787720289");
                kotlin.e eVar = f29313f;
                aEApp.unregisterActivityLifecycleCallbacks(zSupport ? (CartPersistenceService$initializeTaskLifecycleCallbacks$2.a) iSurgeon2.surgeon$dispatch("-787720289", new Object[]{this}) : (CartPersistenceService$initializeTaskLifecycleCallbacks$2.a) eVar.getValue());
                ISurgeon iSurgeon3 = $surgeonFlag;
                aEApp.registerActivityLifecycleCallbacks(InstrumentAPI.support(iSurgeon3, "-787720289") ? (CartPersistenceService$initializeTaskLifecycleCallbacks$2.a) iSurgeon3.surgeon$dispatch("-787720289", new Object[]{this}) : (CartPersistenceService$initializeTaskLifecycleCallbacks$2.a) eVar.getValue());
                return;
            }
            return;
        }
        f29314g = System.currentTimeMillis();
        Handler handler = f29310c;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new h(this, 0), 5L);
        if (ol0.i.f64900a.n()) {
            rk0.a aVar = rk0.a.f67474a;
            AEApp aEApp2 = com.aidc.immortal.a.f8351a;
            kotlin.jvm.internal.i.e(aEApp2, "getContext()");
            aVar.d(aEApp2);
        }
        Nav.n(new i());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:8:0x0023, B:10:0x0029, B:14:0x0032, B:16:0x003c, B:18:0x0042, B:20:0x004b, B:22:0x0052, B:24:0x005b, B:26:0x005f, B:28:0x0069, B:30:0x006d, B:32:0x0076, B:34:0x007a, B:36:0x0083, B:38:0x0087, B:40:0x008d, B:42:0x0093, B:44:0x0099, B:46:0x009f, B:48:0x00a8), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:8:0x0023, B:10:0x0029, B:14:0x0032, B:16:0x003c, B:18:0x0042, B:20:0x004b, B:22:0x0052, B:24:0x005b, B:26:0x005f, B:28:0x0069, B:30:0x006d, B:32:0x0076, B:34:0x007a, B:36:0x0083, B:38:0x0087, B:40:0x008d, B:42:0x0093, B:44:0x0099, B:46:0x009f, B:48:0x00a8), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:8:0x0023, B:10:0x0029, B:14:0x0032, B:16:0x003c, B:18:0x0042, B:20:0x004b, B:22:0x0052, B:24:0x005b, B:26:0x005f, B:28:0x0069, B:30:0x006d, B:32:0x0076, B:34:0x007a, B:36:0x0083, B:38:0x0087, B:40:0x008d, B:42:0x0093, B:44:0x0099, B:46:0x009f, B:48:0x00a8), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:8:0x0023, B:10:0x0029, B:14:0x0032, B:16:0x003c, B:18:0x0042, B:20:0x004b, B:22:0x0052, B:24:0x005b, B:26:0x005f, B:28:0x0069, B:30:0x006d, B:32:0x0076, B:34:0x007a, B:36:0x0083, B:38:0x0087, B:40:0x008d, B:42:0x0093, B:44:0x0099, B:46:0x009f, B:48:0x00a8), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    public final NewDialogBean F(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object objM197constructorimpl;
        JSONObject jSONObject3;
        String string;
        long longValue;
        String string2;
        String string3;
        JSONObject jSONObject4;
        String string4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353188895")) {
            return (NewDialogBean) iSurgeon.surgeon$dispatch("-353188895", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject8 = jSONObject.getJSONObject("cartAddFailedOperationResp");
                if (jSONObject8 != null) {
                    jSONObject2 = jSONObject8.getJSONObject("commentaryPopupDTO");
                } else {
                    jSONObject2 = null;
                }
                NewDialogBean newDialogBean = (NewDialogBean) JSON.toJavaObject(jSONObject2, NewDialogBean.class);
                if (jSONObject != null || (jSONObject7 = jSONObject.getJSONObject("cartAddFailedOperationResp")) == null) {
                    jSONObject3 = null;
                } else {
                    jSONObject3 = jSONObject7.getJSONObject("dxTemplateDTO");
                }
                Template template = new Template();
                if (jSONObject3 != null) {
                    string = jSONObject3.getString("templateUrl");
                } else {
                    string = null;
                }
                template.templateUrl = string;
                if (jSONObject3 != null) {
                    longValue = jSONObject3.getLongValue("templateVersion");
                } else {
                    longValue = 0;
                }
                template.version = longValue;
                if (jSONObject3 != null) {
                    string2 = jSONObject3.getString("templateName");
                } else {
                    string2 = null;
                }
                template.name = string2;
                if (jSONObject3 != null) {
                    string3 = jSONObject3.getString("templateType");
                } else {
                    string3 = null;
                }
                template.type = string3;
                if (jSONObject != null || (jSONObject6 = jSONObject.getJSONObject("cartAddFailedOperationResp")) == null) {
                    jSONObject4 = null;
                } else {
                    jSONObject4 = jSONObject6.getJSONObject("commentaryPopupDTO");
                }
                newDialogBean.commentaryPopupDTO = jSONObject4;
                newDialogBean.dxTemplateItem = template;
                if (jSONObject != null || (jSONObject5 = jSONObject.getJSONObject("cartAddFailedOperationResp")) == null) {
                    string4 = null;
                } else {
                    string4 = jSONObject5.getString("reasonType");
                }
                newDialogBean.reasonType = string4;
                objM197constructorimpl = Result.m197constructorimpl(newDialogBean);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        } else {
            jSONObject2 = null;
            NewDialogBean newDialogBean2 = (NewDialogBean) JSON.toJavaObject(jSONObject2, NewDialogBean.class);
            if (jSONObject != null) {
                jSONObject3 = null;
            } else {
                jSONObject3 = null;
            }
            Template template2 = new Template();
            if (jSONObject3 != null) {
                string = jSONObject3.getString("templateUrl");
            } else {
                string = null;
            }
            template2.templateUrl = string;
            if (jSONObject3 != null) {
                longValue = jSONObject3.getLongValue("templateVersion");
            } else {
                longValue = 0;
            }
            template2.version = longValue;
            if (jSONObject3 != null) {
                string2 = jSONObject3.getString("templateName");
            } else {
                string2 = null;
            }
            template2.name = string2;
            if (jSONObject3 != null) {
                string3 = jSONObject3.getString("templateType");
            } else {
                string3 = null;
            }
            template2.type = string3;
            if (jSONObject != null) {
                jSONObject4 = null;
            } else {
                jSONObject4 = null;
            }
            newDialogBean2.commentaryPopupDTO = jSONObject4;
            newDialogBean2.dxTemplateItem = template2;
            if (jSONObject != null) {
                string4 = null;
            } else {
                string4 = null;
            }
            newDialogBean2.reasonType = string4;
            objM197constructorimpl = Result.m197constructorimpl(newDialogBean2);
        }
        return (NewDialogBean) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (r3.equals("cartAddOnItem") != false) goto L31;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.alibaba.fastjson.JSONObject G(@org.jetbrains.annotations.NotNull com.alibaba.fastjson.JSONObject r12) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.cart.engine.CartPersistenceService.G(com.alibaba.fastjson.JSONObject):com.alibaba.fastjson.JSONObject");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void H(final JSONObject jSONObject, boolean z12, final boolean z13) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565331353")) {
            iSurgeon.surgeon$dispatch("565331353", new Object[]{this, jSONObject, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        if (!u.b(com.aidc.immortal.a.f8351a)) {
            Objects.toString(jSONObject);
            return;
        }
        String strA = com.aliexpress.module.cart.biz.data.w.f29170a.a(jSONObject);
        com.aliexpress.module.cart.engine.data.a aVarA = f29309b.a(strA);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("repository", aVarA.getClass().getSimpleName());
        linkedHashMap.put("params", String.valueOf(jSONObject));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        switch (strA.hashCode()) {
            case -1179387371:
                if (strA.equals("island")) {
                    linkedHashMap2.put("siteType", strA);
                }
                break;
            case -1109843021:
                if (strA.equals("launch")) {
                    linkedHashMap2.put("siteType", strA);
                }
                break;
            case 848554907:
                if (strA.equals("choicePdp")) {
                    linkedHashMap2.put("siteType", strA);
                }
                break;
            case 1998359207:
                if (strA.equals("islandPdp")) {
                    linkedHashMap2.put("siteType", strA);
                }
                break;
        }
        uu1.l lVarR = aVarA.r(linkedHashMap2, z12);
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        lVarR.g(rVar).i(new g(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$refreshAll$disposable$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(RenderData renderData) {
                invoke2(renderData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RenderData renderData) {
                AHETemplateItem aHETemplateItem;
                Object next;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "977507888")) {
                    iSurgeon2.surgeon$dispatch("977507888", new Object[]{this, renderData});
                    return;
                }
                if (z13) {
                    List<AHETemplateItem> listA = renderData.b().a();
                    List<lt.d> listB = renderData.b().b();
                    ArrayList<lt.d> arrayList = new ArrayList();
                    for (Object obj : listB) {
                        if (kotlin.jvm.internal.i.a(((lt.d) obj).getFloorType(), "ahe")) {
                            arrayList.add(obj);
                        }
                    }
                    for (lt.d dVar : arrayList) {
                        if (listA != null) {
                            Iterator<T> it = listA.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!kotlin.jvm.internal.i.a(((AHETemplateItem) next).name, dVar.getFloorName()));
                            aHETemplateItem = (AHETemplateItem) next;
                        } else {
                            aHETemplateItem = null;
                        }
                        if (aHETemplateItem != null) {
                            b bVar = b.f29320a;
                            AEApp aEApp = com.aidc.immortal.a.f8351a;
                            kotlin.jvm.internal.i.e(aEApp, "getContext()");
                            bVar.a(aEApp, aHETemplateItem, dVar.getData().getFields());
                        }
                    }
                }
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONObject jSONObject3 = jSONObject;
                jSONObject2.put("needToSwitchMainRepo", Boolean.valueOf(!TextUtils.equals(jSONObject3 != null ? jSONObject3.getString("fromMergeOrder") : null, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
                if (!renderData.f29332c) {
                    CartPersistenceService.f29311d.clear();
                }
                CartPersistenceService.f29308a.q(jSONObject2, true);
            }
        }), new com.aliexpress.app.init.tasks.y(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$refreshAll$disposable$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                invoke2(th2);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1362719992")) {
                    iSurgeon2.surgeon$dispatch("1362719992", new Object[]{this, th2});
                } else {
                    CartPersistenceService.f29308a.q(jSONObject, false);
                    ke.i.H("CartPersistenceService", "refreshCartFailure", "Cart", linkedHashMap);
                }
            }
        }, i12), Functions.f56072c);
    }

    @MainThread
    public final void J(@NotNull CartReducePriceItem item) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320196820")) {
            iSurgeon.surgeon$dispatch("-320196820", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        LinkedHashMap linkedHashMap = f29311d;
        Iterator it = linkedHashMap.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.i.a(((Map.Entry) next).getValue(), item));
        Map.Entry entry = (Map.Entry) next;
        String str = entry != null ? (String) entry.getKey() : null;
        if (str == null || str.length() == 0) {
            return;
        }
        linkedHashMap.remove(str);
    }

    public final void K(@NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745851987")) {
            iSurgeon.surgeon$dispatch("-745851987", new Object[]{this, key});
        } else {
            kotlin.jvm.internal.i.f(key, "key");
            f29312e.remove(key);
        }
    }

    public final void L(String str, AddToShopcartResult addToShopcartResult) {
        String str2;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458908849")) {
            iSurgeon.surgeon$dispatch("-458908849", new Object[]{this, str, addToShopcartResult});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String string = null;
        textView = null;
        TextView textView = null;
        if (!(InstrumentAPI.support(iSurgeon2, "-1148955204") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1148955204", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "mart"))) {
            String str3 = addToShopcartResult != null ? addToShopcartResult.describe : null;
            if (str3 == null || str3.length() == 0) {
                string = com.aidc.immortal.a.f8351a.getString(2131890824);
            } else if (addToShopcartResult != null) {
                string = addToShopcartResult.describe;
            }
            ToastUtil.b(com.aidc.immortal.a.f8351a, 0, string);
            return;
        }
        Toast toastA = new com.aliexpress.module.cart.widget.i.a().b(com.aidc.immortal.a.f8351a).d().c().a();
        if (toastA != null && (view = toastA.getView()) != null) {
            textView = (TextView) view.findViewById(2131368077);
        }
        if (textView != null) {
            if (addToShopcartResult == null || (str2 = addToShopcartResult.describe) == null) {
                str2 = "Added to A Mart";
            }
            textView.setText(str2);
        }
        if (toastA != null) {
            toastA.setGravity(80, 0, ol0.e.a(100));
        }
        if (toastA != null) {
            toastA.show();
        }
    }

    public final void M(NewDialogBean newDialogBean) {
        int i12 = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963605818")) {
            iSurgeon.surgeon$dispatch("-1963605818", new Object[]{this, newDialogBean});
            return;
        }
        try {
            Activity activityF = kb0.a.c().f();
            if (newDialogBean != null && activityF != null && !activityF.isDestroyed() && !activityF.isFinishing()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(BodyFields.OPERATION_TYPE, "GO_TO_CART");
                ke.i.e("Page_Cart", "Page_Cart_capacityExceeded", "a1z65.cart.Page_Cart_capacityExceeded", linkedHashMap);
                r rVarK = r.k(new r(activityF).o(newDialogBean.title), newDialogBean.contentText);
                r rVarI = rVarK.i(true);
                String string = newDialogBean.buttonText;
                if (string == null) {
                    string = activityF.getString(R.string.f30454ok);
                }
                rVarI.l(q.b(new r.a(string, newDialogBean.buttonColor, 4)), new b(linkedHashMap, newDialogBean, activityF, rVarK)).j(new be1.i(linkedHashMap, i12)).p();
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void N(final JSONObject jSONObject, JSONObject jSONObject2, NewDialogBean newDialogBean, final b61.b bVar) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492518666")) {
            iSurgeon.surgeon$dispatch("-1492518666", new Object[]{this, jSONObject, jSONObject2, newDialogBean, bVar});
            return;
        }
        String str = newDialogBean != null ? newDialogBean.reasonType : null;
        if (str == null || str.hashCode() != -1336111195 || !str.equals("CAPACITY_LIMIT_V2")) {
            M(newDialogBean);
            BusinessResult businessResult = new BusinessResult(1);
            businessResult.mResultCode = 1;
            businessResult.setData(new AeResultException("ADD-CART-ERROR-BUSINESS-ERROR", null, null));
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
                return;
            }
            return;
        }
        Activity activityF = kb0.a.c().f();
        AppCompatActivity appCompatActivity = activityF instanceof AppCompatActivity ? (AppCompatActivity) activityF : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        final DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragmentA = DXCartOutOfLimitDialogFragment.f29620r.a(newDialogBean.commentaryPopupDTO, newDialogBean.dxTemplateItem);
        dXCartOutOfLimitDialogFragmentA.K2(jSONObject2);
        dXCartOutOfLimitDialogFragmentA.L2(bVar);
        dXCartOutOfLimitDialogFragmentA.N2(jSONObject);
        dXCartOutOfLimitDialogFragmentA.M2(new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$showErrorDialog$1$dialog$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (InstrumentAPI.support(iSurgeon2, "-1692420791")) {
                    iSurgeon2.surgeon$dispatch("-1692420791", new Object[]{this});
                    return;
                }
                if (dXCartOutOfLimitDialogFragmentA.J2()) {
                    return;
                }
                BusinessResult businessResult2 = new BusinessResult(1);
                businessResult2.mResultCode = 1;
                String strI2 = dXCartOutOfLimitDialogFragmentA.I2();
                AeResultException aeResultException = null;
                if (strI2 != null && (!w.E(strI2))) {
                    aeResultException = new AeResultException(dXCartOutOfLimitDialogFragmentA.I2(), null, null);
                }
                CartPersistenceService cartPersistenceService = CartPersistenceService.f29308a;
                businessResult2.setData(cartPersistenceService.t(aeResultException));
                b61.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onBusinessResult(businessResult2);
                }
                cartPersistenceService.q(jSONObject, false);
            }
        });
        dXCartOutOfLimitDialogFragmentA.show(supportFragmentManager, "DXCartOutOfLimitDialogFragment");
    }

    public final void O(Throwable th2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533091896")) {
            iSurgeon.surgeon$dispatch("533091896", new Object[]{this, th2});
            return;
        }
        try {
            Activity topActivity = BaseApplication.getTopActivity();
            boolean zC = ug0.i.c((Exception) th2, topActivity);
            if (!zC && (th2 instanceof AeResultException)) {
                zC = ug0.i.b((AeResultException) th2, topActivity, ((Exception) th2).getMessage());
            }
            if (!zC) {
                if (th2 == null || (string = th2.getMessage()) == null) {
                    string = com.aidc.immortal.a.f8351a.getString(R.string.crash_tip);
                }
                ej.a.b(topActivity, string);
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
    }

    public final void P(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087622794")) {
            iSurgeon.surgeon$dispatch("-2087622794", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("addPriceInfo") : null;
        if (jSONObject2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                kotlin.jvm.internal.i.e(key, "key");
                linkedHashMap.put(key, value.toString());
            }
            ke.i.w("Page_Extend", "addPriceInfo", linkedHashMap);
        }
    }

    public final void Q(BusinessResult businessResult, JSONArray jSONArray) {
        String strValueOf;
        String strU;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931863398")) {
            iSurgeon.surgeon$dispatch("1931863398", new Object[]{this, businessResult, jSONArray});
            return;
        }
        if (businessResult != null) {
            try {
                if (businessResult.isSuccessful()) {
                    ArrayList arrayList = new ArrayList();
                    if (businessResult.getRequestParams() != null) {
                        Object json = JSON.toJSON(businessResult.getRequestParams());
                        JSONObject jSONObject = json instanceof JSONObject ? (JSONObject) json : null;
                        strValueOf = String.valueOf(jSONObject != null ? jSONObject.getString("_currency") : null);
                        String string = jSONObject != null ? jSONObject.getString("addItems") : null;
                        if (!TextUtils.isEmpty(string)) {
                            org.json.JSONArray jSONArray2 = new org.json.JSONArray(string);
                            if (jSONArray2.length() > 0) {
                                int length = jSONArray2.length();
                                while (i12 < length) {
                                    org.json.JSONObject jSONObject2 = jSONArray2.getJSONObject(i12);
                                    String string2 = jSONObject2.getString("itemId");
                                    String quantity = jSONObject2.getString("quantity");
                                    String string3 = jSONObject2.getString(kg0.a.PARA_FROM_SKUAID);
                                    String string4 = jSONObject2.getString("skuAttr");
                                    kotlin.jvm.internal.i.e(quantity, "quantity");
                                    arrayList.add(new TrackHelper.FirebaseItem(string2, "", strValueOf, 0.0d, Long.parseLong(quantity), string3, string4));
                                    i12++;
                                }
                            }
                        }
                    } else {
                        strValueOf = "";
                        if (jSONArray != null) {
                            Object data = businessResult.getData();
                            JSONObject jSONObject3 = data instanceof JSONObject ? (JSONObject) data : null;
                            if (jSONObject3 != null) {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("addPriceInfo");
                                if (jSONObject4 != null && (strU = f29308a.u(jSONObject4.getString("curPriceInfo"))) != null) {
                                    strValueOf = strU;
                                }
                                String str = strValueOf;
                                for (Object obj : jSONArray) {
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        kotlin.collections.r.l();
                                        throw null;
                                    }
                                    JSONObject jSONObject5 = obj instanceof JSONObject ? (JSONObject) obj : null;
                                    String string5 = jSONObject5 != null ? jSONObject5.getString("quantity") : null;
                                    Long lI = string5 != null ? s.i(string5) : null;
                                    arrayList.add(new TrackHelper.FirebaseItem(jSONObject5 != null ? jSONObject5.getString("itemId") : null, "", str, 0.0d, lI != null ? lI.longValue() : 0L, jSONObject5 != null ? jSONObject5.getString(kg0.a.PARA_FROM_SKUAID) : null, jSONObject5 != null ? jSONObject5.getString("skuAttr") : null));
                                    i12 = i13;
                                }
                                strValueOf = str;
                            }
                        }
                    }
                    TrackHelper.n(strValueOf, 0.0d, arrayList);
                }
            } catch (Exception e12) {
                TLog.loge("TrackHelper", "trackFirebaseAddToCartEvent error:" + e12);
                HashMap map = new HashMap();
                map.put("errorMsg", e12.getMessage());
                ke.i.t("Page_Cart", "trackFirebaseAddToCartEvent_Error", map);
            }
        }
    }

    @MainThread
    public final void R(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975101749")) {
            iSurgeon.surgeon$dispatch("975101749", new Object[]{this, linkedHashMap});
            return;
        }
        LinkedHashMap linkedHashMap2 = f29311d;
        linkedHashMap2.clear();
        linkedHashMap2.putAll(linkedHashMap);
    }

    public final void addToShopCart(@NotNull Map<String, String> map, @Nullable b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488634743")) {
            iSurgeon.surgeon$dispatch("-1488634743", new Object[]{this, map, bVar});
            return;
        }
        String str = map.get("siteType");
        String str2 = map.get("addSourceChannel");
        if (!kotlin.jvm.internal.i.a(str, "island") && !kotlin.jvm.internal.i.a(str, "islandPdp")) {
            o(map, bVar, str2);
            return;
        }
        try {
            JSONObject paramsJo = JSON.parseObject(JSON.toJSONString(map));
            CartPersistenceService cartPersistenceService = f29308a;
            kotlin.jvm.internal.i.e(paramsJo, "paramsJo");
            cartPersistenceService.p(map, paramsJo, bVar, str2);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.module.cart.engine.CartPersistenceService$asyncCart$1$3] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.module.cart.engine.CartPersistenceService$asyncCart$1$2, java.io.Serializable] */
    public final void asyncCart(@NotNull final JSONObject jSONObject, @Nullable final b61.b bVar) {
        Object objM197constructorimpl;
        QuantityView quantityView;
        Integer min;
        QuantityView quantityView2;
        Integer max;
        QuantityView quantityView3;
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3270188")) {
            iSurgeon.surgeon$dispatch("-3270188", new Object[]{this, jSONObject, bVar});
            return;
        }
        com.aliexpress.module.cart.engine.data.a aVarA = f29309b.a(com.aliexpress.module.cart.biz.data.w.f29170a.a(jSONObject));
        IDMContext iDMContextH = aVarA.h();
        JSONObject jSONObjectA = gt.b.a(iDMContextH);
        CartPersistenceService cartPersistenceService = f29308a;
        if (jSONObjectA == null) {
            try {
                if (!aVarA.j()) {
                    I(cartPersistenceService, jSONObject, 6);
                    return;
                }
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("itemInfo");
        final IDMComponent iDMComponentW = cartPersistenceService.w(iDMContextH, jSONObject2);
        if (iDMComponentW == null) {
            return;
        }
        iDMComponentW.record();
        int intValue = jSONObject2.getIntValue("quantity");
        ProductV2 productV2A = ProductV2.INSTANCE.a(iDMComponentW.getFields());
        Integer current = null;
        if (intValue == 0) {
            iDMComponentW.writeFields(BodyFields.OPERATION_TYPE, "DELETE");
        } else {
            int iMin = Math.min(Math.max(intValue, (productV2A == null || (quantityView = productV2A.getQuantityView()) == null || (min = quantityView.getMin()) == null) ? 1 : min.intValue()), (productV2A == null || (quantityView2 = productV2A.getQuantityView()) == null || (max = quantityView2.getMax()) == null) ? 1 : max.intValue());
            QuantityView quantityView4 = productV2A != null ? productV2A.getQuantityView() : null;
            if (quantityView4 != null) {
                quantityView4.setCurrent(Integer.valueOf(iMin));
            }
            iDMComponentW.writeFields(BodyFields.OPERATION_TYPE, "UPDATE_QUANTITY_CHOSEN");
            iDMComponentW.writeFields("quantityView", JSON.toJSON(productV2A != null ? productV2A.getQuantityView() : null));
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("repository", aVarA.getClass().getSimpleName());
        String string = jSONObject.toString();
        kotlin.jvm.internal.i.e(string, "params.toString()");
        linkedHashMap.put("params", string);
        linkedHashMap.put("quantity", String.valueOf(intValue));
        if (productV2A != null && (quantityView3 = productV2A.getQuantityView()) != null) {
            current = quantityView3.getCurrent();
        }
        linkedHashMap.put("changedQuantity", String.valueOf(current));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("siteType", jSONObject.get("siteType"));
        kotlin.l lVar = kotlin.l.f58020a;
        uu1.l lVarB = com.aliexpress.module.cart.engine.data.a.b(aVarA, iDMComponentW, linkedHashMap2, false, 4);
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        ObservableObserveOn observableObserveOnG = lVarB.g(rVar);
        com.aliexpress.module.cart.anc.biz.h hVar = new com.aliexpress.module.cart.anc.biz.h(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$asyncCart$1$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(RenderData renderData) {
                invoke2(renderData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RenderData renderData) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1921666940")) {
                    iSurgeon2.surgeon$dispatch("1921666940", new Object[]{this, renderData});
                    return;
                }
                BusinessResult businessResult = new BusinessResult(0);
                businessResult.mResultCode = 0;
                b61.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onBusinessResult(businessResult);
                }
                jSONObject.put("needToSwitchMainRepo", Boolean.TRUE);
                CartPersistenceService.f29308a.q(jSONObject, true);
            }
        }, i12);
        final ?? r1 = new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$asyncCart$1$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th3) {
                invoke2(th3);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1086112956")) {
                    iSurgeon2.surgeon$dispatch("-1086112956", new Object[]{this, th3});
                    return;
                }
                iDMComponentW.rollBack();
                CartPersistenceService cartPersistenceService2 = CartPersistenceService.f29308a;
                cartPersistenceService2.O(th3);
                BusinessResult businessResult = new BusinessResult(0);
                businessResult.mResultCode = 1;
                b61.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onBusinessResult(businessResult);
                }
                cartPersistenceService2.q(jSONObject, false);
                ke.i.H("CartPersistenceService", "asyncCartFailure", "Cart", linkedHashMap);
            }
        };
        objM197constructorimpl = Result.m197constructorimpl(observableObserveOnG.i(hVar, new yu1.g() { // from class: com.aliexpress.module.cart.engine.j
            @Override // yu1.g
            public final void accept(Object obj) {
                CartPersistenceService.c(r1, obj);
            }
        }, Functions.f56072c));
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            com.aliexpress.service.utils.l.d("CartPersistenceService", thM200exceptionOrNullimpl, new Object[0]);
        }
    }

    @Nullable
    public final IslandBean getIslandData(@NotNull JSONObject jSONObject) {
        List<IDMComponent> components;
        Object next;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922484034")) {
            return (IslandBean) iSurgeon.surgeon$dispatch("-1922484034", new Object[]{this, jSONObject});
        }
        IDMContext iDMContextH = f29309b.a(com.aliexpress.module.cart.biz.data.w.f29170a.a(jSONObject)).h();
        if (iDMContextH != null && (components = iDMContextH.getComponents()) != null) {
            Iterator<T> it = components.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IDMComponent) next).getType(), "cart_island"));
            IDMComponent iDMComponent = (IDMComponent) next;
            if (iDMComponent != null && (fields = iDMComponent.getFields()) != null) {
                return (IslandBean) fields.toJavaObject(IslandBean.class);
            }
        }
        return null;
    }

    public final void n(@NotNull String key, @NotNull com.aliexpress.module.cart.biz.data.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1306393302")) {
            iSurgeon.surgeon$dispatch("-1306393302", new Object[]{this, key, cVar});
        } else {
            kotlin.jvm.internal.i.f(key, "key");
            f29312e.put(key, cVar);
        }
    }

    public final void o(final Map<String, String> map, final b61.b bVar, String str) {
        String strA;
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        String strA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042172397")) {
            iSurgeon.surgeon$dispatch("-1042172397", new Object[]{this, map, bVar, str});
            return;
        }
        NSAddToShopCart nSAddToShopCart = new NSAddToShopCart(NSAddToShopCartKt.getShopcart_addToShopcartForChoice());
        HashMap map2 = new HashMap(map);
        String str2 = map.get("addItems");
        CODPaymentMethodDialog.a aVar = CODPaymentMethodDialog.f29237l;
        if (str2 != null) {
            HashMap map3 = new HashMap();
            map3.put("addItems", map.get("addItems"));
            map3.put("siteType", map.get("siteType"));
            map3.put(FalcoSpanLayer.BUSINESS, map.get(FalcoSpanLayer.BUSINESS));
            map3.put("shipToCountry", map.get("shipToCountry"));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("addSourceChannel", (Object) str);
                if (aVar.b(map.get("siteType")) && (strA2 = aVar.a(com.aidc.immortal.a.f8351a)) != null) {
                    jSONObject.put("businessKey", (Object) strA2);
                }
                map3.put("bizParams", jSONObject.toJSONString());
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
            map2.putAll(map3);
            nSAddToShopCart.putParams(map3);
        } else {
            HashMap map4 = new HashMap();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("itemId", map.get("productId"));
            jSONObject2.put(kg0.a.PARA_FROM_SKUAID, map.get(kg0.a.PARA_FROM_SKUAID));
            jSONObject2.put("quantity", map.get("productCount"));
            jSONObject2.put("skuAttr", map.get("skuAttr"));
            jSONObject2.put("fulfillmentservice", map.get("logisticsCompany"));
            jSONObject2.put("carAdditionalInfo", map.get("carAdditionalInfo"));
            JSONArray jSONArray = new JSONArray();
            jSONArray.add(jSONObject2);
            map4.put("addItems", jSONArray.toJSONString());
            map4.put("shipToCountry", tg0.e.q().g());
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("addSourceChannel", (Object) str);
                if (aVar.b(map.get("siteType")) && (strA = aVar.a(com.aidc.immortal.a.f8351a)) != null) {
                    jSONObject3.put("businessKey", (Object) strA);
                }
                map4.put("bizParams", jSONObject3.toJSONString());
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th3) {
                Result.m197constructorimpl(kotlin.g.a(th3));
            }
            map2.putAll(map4);
            nSAddToShopCart.putParams(map4);
        }
        try {
            String str3 = map.get("detailDealToast");
            objM197constructorimpl = Result.m197constructorimpl(str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null);
        } catch (Throwable th4) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th4));
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        Boolean bool = (Boolean) objM197constructorimpl;
        final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        try {
            objM197constructorimpl2 = Result.m197constructorimpl(JSON.parseObject(JSON.toJSONString(map2)));
        } catch (Throwable th5) {
            objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th5));
        }
        final JSONObject jSONObject4 = (JSONObject) (Result.m203isFailureimpl(objM197constructorimpl2) ? null : objM197constructorimpl2);
        nSAddToShopCart.asyncRequest(new b61.b() { // from class: com.aliexpress.module.cart.engine.f
            @Override // b61.b
            public final void onBusinessResult(BusinessResult businessResult) {
                CartPersistenceService.a(jSONObject4, map, zBooleanValue, bVar, businessResult);
            }
        });
    }

    @Override // z0.b
    @Nullable
    public final z0.c onEvent(int i12, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449505338")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1449505338", new Object[]{this, Integer.valueOf(i12), aVar, objArr});
        }
        if (i12 == 3005) {
            try {
                Object obj = objArr[0];
                objM197constructorimpl = Result.m197constructorimpl(JSON.parseObject(obj != null ? obj.toString() : null));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            JSONObject jSONObject = (JSONObject) objM197constructorimpl;
            if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("event") : null, "AELegoCartDidRefresh")) {
                I(this, null, 7);
            }
        }
        return null;
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107375684")) {
            iSurgeon.surgeon$dispatch("-1107375684", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null || f29314g == 0) {
            return;
        }
        String eventName = eventBean.getEventName();
        if (kotlin.jvm.internal.i.a(eventName, "ShopCartEvent")) {
            int eventId = eventBean.getEventId();
            if (eventId != 100) {
                if (eventId == 101) {
                    Object obj = eventBean.object;
                    I(this, obj instanceof JSONObject ? (JSONObject) obj : null, 6);
                    return;
                } else if (eventId != 105 && eventId != 106 && eventId != 22203) {
                    return;
                }
            }
            I(this, null, 7);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, CartEventConstants.ShopCart.CART_EVENT)) {
            int eventId2 = eventBean.getEventId();
            if (eventId2 == 1001) {
                I(this, null, 7);
                return;
            } else {
                if (eventId2 != 1002) {
                    return;
                }
                I(this, null, 7);
                return;
            }
        }
        if (kotlin.jvm.internal.i.a(eventName, "AccountEvent")) {
            int eventId3 = eventBean.getEventId();
            if (eventId3 == 100 || eventId3 == 102) {
                com.aliexpress.module.cart.biz.data.e.f29125a.h();
            }
            I(this, null, 7);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "shipToEvent") && eventBean.getEventId() == 100 && (eventBean.getObject() instanceof Intent)) {
            I(this, null, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x015b  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.aliexpress.module.cart.engine.CartPersistenceService$asyncCartForIsland$1$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.aliexpress.module.cart.engine.CartPersistenceService$asyncCartForIsland$1$1$2, kotlin.jvm.internal.Lambda] */
    @SuppressLint({"CheckResult"})
    public final void p(Map<String, String> map, final JSONObject jSONObject, final b61.b bVar, String str) {
        Object objM197constructorimpl;
        Throwable thM200exceptionOrNullimpl;
        BusinessResult businessResult;
        final IDMComponent iDMComponent;
        String strA;
        final b61.b bVar2 = bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620971913")) {
            iSurgeon.surgeon$dispatch("-620971913", new Object[]{this, map, jSONObject, bVar2, str});
            return;
        }
        String strA2 = com.aliexpress.module.cart.biz.data.w.f29170a.a(jSONObject);
        final String string = jSONObject.getString("siteType");
        final String string2 = jSONObject.getString(FalcoSpanLayer.BUSINESS);
        final com.aliexpress.module.cart.engine.data.a aVarA = f29309b.a(strA2);
        final IDMContext iDMContextH = aVarA.h();
        JSONObject jSONObjectA = gt.b.a(iDMContextH);
        CartPersistenceService cartPersistenceService = f29308a;
        if (jSONObjectA == null) {
            try {
                if (!aVarA.j()) {
                    cartPersistenceService.o(map, bVar2, str);
                    I(cartPersistenceService, jSONObject, 6);
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th));
                thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
                if (thM200exceptionOrNullimpl != null) {
                    com.aliexpress.service.utils.l.d("streamCart", thM200exceptionOrNullimpl, new Object[0]);
                    businessResult = new BusinessResult(1);
                    businessResult.mResultCode = 1;
                    businessResult.setData(cartPersistenceService.t(thM200exceptionOrNullimpl));
                    if (bVar2 != null) {
                        bVar2.onBusinessResult(businessResult);
                    }
                }
            }
        }
        IDMComponent iDMComponentV = cartPersistenceService.v(iDMContextH);
        if (iDMComponentV == null) {
            cartPersistenceService.o(map, bVar2, str);
            return;
        }
        String string3 = jSONObject.getString("addItems");
        if (TextUtils.isEmpty(string3)) {
            iDMComponent = iDMComponentV;
        } else {
            iDMComponentV.record();
            String string4 = TextUtils.isEmpty(jSONObject.getString(BodyFields.OPERATION_TYPE)) ? "ISLAND_ASYNC_ADD" : jSONObject.getString(BodyFields.OPERATION_TYPE);
            JSONArray array = JSON.parseArray(jSONObject.getString("deleteItemVOS"));
            JSONArray array2 = JSON.parseArray(string3);
            iDMComponentV.writeFields(BodyFields.OPERATION_TYPE, string4);
            iDMComponentV.writeFields("addItemVOS", array2);
            iDMComponentV.writeFields("deleteItemVOS", array);
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("repository", aVarA.getClass().getSimpleName());
            String string5 = jSONObject.toString();
            kotlin.jvm.internal.i.e(string5, "params.toString()");
            linkedHashMap.put("params", string5);
            jSONObject.put(BodyFields.OPERATION_TYPE, string4);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("siteType", jSONObject.get("siteType"));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("addSourceChannel", (Object) str);
                CODPaymentMethodDialog.a aVar = CODPaymentMethodDialog.f29237l;
                if (aVar.b(jSONObject.getString("siteType")) && (strA = aVar.a(com.aidc.immortal.a.f8351a)) != null) {
                    jSONObject2.put("businessKey", (Object) strA);
                }
                kotlin.l lVar = kotlin.l.f58020a;
                Result.m197constructorimpl(linkedHashMap2.put("bizParams", jSONObject2.toJSONString()));
            } catch (Throwable th3) {
                Result.m197constructorimpl(kotlin.g.a(th3));
            }
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            uu1.l lVarC = aVarA.c(iDMComponentV, linkedHashMap2);
            if (lVarC != null) {
                uu1.r rVar = wu1.a.f72510a;
                ar1.e.b(rVar);
                ObservableObserveOn observableObserveOnG = lVarC.g(rVar);
                try {
                    int i12 = 1;
                    com.aliexpress.module.cart.anc.biz.j jVar = new com.aliexpress.module.cart.anc.biz.j(new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$asyncCartForIsland$1$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ kotlin.l invoke(JSONObject jSONObject3) {
                            invoke2(jSONObject3);
                            return kotlin.l.f58020a;
                        }

                        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
                        /* JADX WARN: Code duplicated, block: B:43:0x009e  */
                        /* JADX WARN: Code duplicated, block: B:77:0x0144  */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@Nullable JSONObject jSONObject3) {
                            boolean z12;
                            JSONObject jSONObject4;
                            int i13;
                            boolean z13;
                            Object objM197constructorimpl2;
                            JSONObject jSONObject5;
                            JSONObject jSONObject6;
                            JSONObject jSONObject7;
                            JSONObject jSONObject8;
                            JSONObject jSONObject9;
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1330432310")) {
                                iSurgeon2.surgeon$dispatch("-1330432310", new Object[]{this, jSONObject3});
                                return;
                            }
                            if ((jSONObject3 != null ? jSONObject3.getJSONObject(ProtocolConst.KEY_ENDPOINT) : null) != null) {
                                z12 = true;
                            } else {
                                if (((jSONObject3 == null || (jSONObject9 = jSONObject3.getJSONObject(ManifestProperty.FetchType.CONFIG)) == null) ? null : jSONObject9.getString(ProtocolConst.KEY_PROTOCOL_VERSION)) != null) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            }
                            BusinessResult businessResult2 = new BusinessResult(0);
                            if (z12) {
                                jSONObject4 = (jSONObject3 == null || (jSONObject5 = jSONObject3.getJSONObject("data")) == null || (jSONObject6 = jSONObject5.getJSONObject("cart_island_island_component")) == null || (jSONObject7 = jSONObject6.getJSONObject("fields")) == null || (jSONObject8 = jSONObject7.getJSONObject("addItemNotice")) == null) ? null : jSONObject8.getJSONObject("addItemResult");
                            } else {
                                jSONObject4 = jSONObject3;
                            }
                            if (jSONObject4 != null) {
                                jSONObject4.put("asyncAddStreamMode", (Object) Boolean.TRUE);
                            }
                            businessResult2.setData(jSONObject4);
                            CartPersistenceService cartPersistenceService2 = CartPersistenceService.f29308a;
                            NewDialogBean newDialogBeanF = cartPersistenceService2.F(jSONObject4);
                            if (newDialogBeanF != null) {
                                i13 = 1;
                            } else {
                                if (TextUtils.isEmpty(jSONObject4 != null ? jSONObject4.getString("cartId") : null)) {
                                    i13 = 1;
                                } else {
                                    i13 = 0;
                                }
                            }
                            businessResult2.mResultCode = i13;
                            if (i13 == 1) {
                                jSONObject.put("needToSwitchMainRepo", Boolean.TRUE);
                                cartPersistenceService2.q(jSONObject, "ReAddCart".equals(jSONObject.getString("ReAddCart")));
                            }
                            if (newDialogBeanF != null && newDialogBeanF.isShowErrorDialogV2()) {
                                cartPersistenceService2.N(jSONObject, jSONObject4, newDialogBeanF, bVar2);
                                return;
                            }
                            if (!ref$BooleanRef.element) {
                                b61.b bVar3 = bVar2;
                                if (bVar3 != null) {
                                    bVar3.onBusinessResult(businessResult2);
                                }
                                cartPersistenceService2.P(jSONObject4);
                                cartPersistenceService2.Q(businessResult2, jSONObject.getJSONArray("addItems"));
                                String str2 = string;
                                String str3 = string2;
                                try {
                                    objM197constructorimpl2 = Result.m197constructorimpl(Boolean.valueOf(jSONObject.getBooleanValue("detailDealToast")));
                                } catch (Throwable th4) {
                                    objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th4));
                                }
                                Boolean bool = Boolean.FALSE;
                                if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                                    objM197constructorimpl2 = bool;
                                }
                                CartPersistenceService.m(cartPersistenceService2, jSONObject4, newDialogBeanF, str2, str3, ((Boolean) objM197constructorimpl2).booleanValue());
                                ref$BooleanRef.element = true;
                            }
                            if (z12) {
                                if ((aVarA instanceof CartRepositoryImpl) && jSONObject3 != null) {
                                    if (!jSONObject3.containsKey(ProtocolConst.KEY_ENDPOINT)) {
                                        JSONObject jSONObject10 = jSONObject3.getJSONObject(ProtocolConst.KEY_GLOBAL);
                                        z13 = jSONObject10 != null ? jSONObject10.getBooleanValue("needReload") : true;
                                    }
                                    if (z13) {
                                        gt.b.c(iDMContextH);
                                        ((CartRepositoryImpl) aVarA).W(jSONObject3);
                                    }
                                }
                                jSONObject.put("needToSwitchMainRepo", Boolean.TRUE);
                                CartPersistenceService.f29311d.clear();
                                CartPersistenceService.f29308a.q(jSONObject, true);
                            }
                        }
                    }, i12);
                    iDMComponent = iDMComponentV;
                    try {
                        bVar2 = bVar;
                        observableObserveOnG.i(jVar, new com.aliexpress.module.cart.anc.biz.k(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.engine.CartPersistenceService$asyncCartForIsland$1$1$2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th4) {
                                invoke2(th4);
                                return kotlin.l.f58020a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable it) {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1373381328")) {
                                    iSurgeon2.surgeon$dispatch("1373381328", new Object[]{this, it});
                                    return;
                                }
                                if (ref$BooleanRef.element) {
                                    CartPersistenceService.I(CartPersistenceService.f29308a, jSONObject, 6);
                                    return;
                                }
                                CartPersistenceService cartPersistenceService2 = CartPersistenceService.f29308a;
                                IDMComponent iDMComponent2 = iDMComponent;
                                kotlin.jvm.internal.i.e(it, "it");
                                CartPersistenceService.l(cartPersistenceService2, iDMComponent2, it, bVar, jSONObject, linkedHashMap);
                                ref$BooleanRef.element = true;
                            }
                        }, i12), Functions.f56072c);
                    } catch (Throwable th4) {
                        th = th4;
                        bVar2 = bVar;
                        objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bVar2 = bVar;
                }
            } else {
                iDMComponent = iDMComponentV;
            }
        }
        objM197constructorimpl = Result.m197constructorimpl(iDMComponent);
        thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            com.aliexpress.service.utils.l.d("streamCart", thM200exceptionOrNullimpl, new Object[0]);
            businessResult = new BusinessResult(1);
            businessResult.mResultCode = 1;
            businessResult.setData(cartPersistenceService.t(thM200exceptionOrNullimpl));
            if (bVar2 != null) {
                bVar2.onBusinessResult(businessResult);
            }
        }
    }

    public final void q(JSONObject jSONObject, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386397640")) {
            iSurgeon.surgeon$dispatch("-1386397640", new Object[]{this, Boolean.valueOf(z12), jSONObject});
            return;
        }
        if (z12) {
            if ((jSONObject != null ? jSONObject.getString("needToSwitchMainRepo") : null) == null) {
                boolean z13 = !TextUtils.equals(jSONObject != null ? jSONObject.getString("fromMergeOrder") : null, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                if (jSONObject != null) {
                    jSONObject.put("needToSwitchMainRepo", (Object) Boolean.valueOf(z13));
                }
            }
            EventCenter.b().d(EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, 3001), jSONObject));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2083068074")) {
            iSurgeon2.surgeon$dispatch("-2083068074", new Object[]{this, Boolean.valueOf(z12), jSONObject});
            return;
        }
        com.aliexpress.module.cart.biz.data.w.f29170a.a(jSONObject);
        String string = jSONObject != null ? jSONObject.getString(AEPop.POP_BROADCAST_EVENT_ID) : null;
        String string2 = jSONObject != null ? jSONObject.getString(BodyFields.OPERATION_TYPE) : null;
        xm.a aVar = new xm.a();
        aVar.f73227a = "AEDefaultCartDataDidUpdate";
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a(AEPop.POP_BROADCAST_EVENT_ID, string);
        jSONObjectA.put("result", (Object) Boolean.valueOf(z12));
        if ("ISLAND_ASYNC_ADD".equals(string2) || (string2 != null && t.t(string2, "ISLAND_ASYNC_ADD", false))) {
            jSONObjectA.put("trigger", (Object) "ADD");
        }
        aVar.f73228b = jSONObjectA;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("result", Boolean.valueOf(z12));
        if ("ISLAND_ASYNC_ADD".equals(string2) || (string2 != null && t.t(string2, "ISLAND_ASYNC_ADD", false))) {
            linkedHashMap.put("trigger", "ADD");
        }
        ol0.j.f64903a.a(linkedHashMap, "AEDefaultCartDataDidUpdate");
    }

    public final Pair<JSONObject, String> r(JSONObject jSONObject, IDMContext iDMContext, com.aliexpress.module.cart.engine.data.a aVar) {
        JSONObject jSONObject2;
        Sku sku;
        List<IDMComponent> components;
        Object next;
        JSONObject fields;
        JSONObject fields2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065703926")) {
            return (Pair) iSurgeon.surgeon$dispatch("2065703926", new Object[]{this, jSONObject, iDMContext, aVar});
        }
        IDMComponent iDMComponentW = w(iDMContext, jSONObject.getJSONObject("itemInfo"));
        String string = null;
        ProductV2 productV2A = ProductV2.INSTANCE.a(iDMComponentW != null ? iDMComponentW.getFields() : null);
        JSONObject jSONObject3 = (iDMComponentW == null || (fields2 = iDMComponentW.getFields()) == null) ? null : fields2.getJSONObject("cart2PdpParams");
        if (productV2A == null) {
            jSONObject2 = null;
        } else {
            jSONObject2 = new JSONObject();
            ProductBaseView productBaseView = productV2A.getProductBaseView();
            jSONObject2.put("itemId", (Object) (productBaseView != null ? productBaseView.getItemId() : null));
            ProductBaseView productBaseView2 = productV2A.getProductBaseView();
            jSONObject2.put(kg0.a.PARA_FROM_SKUAID, (Object) (productBaseView2 != null ? productBaseView2.getSkuId() : null));
            ProductBaseView productBaseView3 = productV2A.getProductBaseView();
            jSONObject2.put("skuInfo", (Object) ((productBaseView3 == null || (sku = productBaseView3.getSku()) == null) ? null : sku.getSkuInfo()));
            ProductBaseView productBaseView4 = productV2A.getProductBaseView();
            jSONObject2.put("status", (Object) (productBaseView4 != null ? productBaseView4.getStatus() : null));
            ProductBaseView productBaseView5 = productV2A.getProductBaseView();
            jSONObject2.put(TabBeanV2.TYPE_IMAGE, (Object) (productBaseView5 != null ? productBaseView5.getImg() : null));
            Checkbox checkbox = productV2A.getCheckbox();
            jSONObject2.put(AHETabItemWidgetNode.TYPE_SELECTED, (Object) (checkbox != null ? Boolean.valueOf(checkbox.getSelected()) : null));
            QuantityView quantityView = productV2A.getQuantityView();
            jSONObject2.put("quantity", (Object) (quantityView != null ? quantityView.getCurrent() : null));
            jSONObject2.put("cart2PdpParams", (Object) jSONObject3);
            List<PriceView> priceViews = productV2A.getPriceViews();
            if (priceViews != null) {
                for (PriceView priceView : priceViews) {
                    if (kotlin.jvm.internal.i.a(priceView != null ? priceView.getPriceType() : null, "retailPrice")) {
                        jSONObject2.put("retailPrice", (Object) priceView);
                    }
                }
            }
        }
        if (iDMContext != null && (components = iDMContext.getComponents()) != null) {
            Iterator<T> it = components.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IDMComponent) next).getType(), "app_cart_promotion_component"));
            IDMComponent iDMComponent = (IDMComponent) next;
            if (iDMComponent != null && (fields = iDMComponent.getFields()) != null) {
                string = fields.getString("choicePdpPromotionViews");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("repository", aVar.getClass().getSimpleName());
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.i.e(string2, "params.toString()");
        linkedHashMap.put("params", string2);
        linkedHashMap.put("item", String.valueOf(jSONObject2));
        return new Pair<>(jSONObject2, string);
    }

    @MainThread
    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022051613")) {
            iSurgeon.surgeon$dispatch("2022051613", new Object[]{this});
        } else {
            f29311d.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a7 A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:27:0x009c, B:35:0x00b1, B:33:0x00a7), top: B:43:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    @NotNull
    public final AddToShopcartResult t(@Nullable Throwable th2) {
        String message;
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003226487")) {
            return (AddToShopcartResult) iSurgeon.surgeon$dispatch("1003226487", new Object[]{this, th2});
        }
        if (th2 instanceof CartRepositoryImpl.ResultException) {
            AddToShopcartResult addToShopcartResult = new AddToShopcartResult();
            CartRepositoryImpl.ResultException resultException = (CartRepositoryImpl.ResultException) th2;
            addToShopcartResult.exception = new AeResultException(String.valueOf(resultException.getResultCode()), resultException.getErrorMsg(), null);
            return addToShopcartResult;
        }
        if (th2 instanceof AkServerStatusException) {
            AddToShopcartResult addToShopcartResult2 = new AddToShopcartResult();
            AkServerStatusException akServerStatusException = (AkServerStatusException) th2;
            addToShopcartResult2.exception = new AeResultException(String.valueOf(akServerStatusException.code), akServerStatusException.getMessage(), akServerStatusException.apiName);
            return addToShopcartResult2;
        }
        if (th2 instanceof AkInvokeException) {
            AddToShopcartResult addToShopcartResult3 = new AddToShopcartResult();
            AkInvokeException akInvokeException = (AkInvokeException) th2;
            addToShopcartResult3.exception = new AeResultException(String.valueOf(akInvokeException.code), akInvokeException.getMessage(), akInvokeException.apiName);
            return addToShopcartResult3;
        }
        if (th2 instanceof AeResultException) {
            AddToShopcartResult addToShopcartResult4 = new AddToShopcartResult();
            AeResultException aeResultException = (AeResultException) th2;
            String str = aeResultException.serverErrorCode;
            if (str == null) {
                str = aeResultException.code;
            }
            addToShopcartResult4.exception = new AeResultException(str, aeResultException.getMessage(), null);
            return addToShopcartResult4;
        }
        AddToShopcartResult addToShopcartResult5 = new AddToShopcartResult();
        if (th2 != null) {
            try {
                message = th2.getMessage();
                if (message == null) {
                    if (th2 != null) {
                        message = th2.getClass().getCanonicalName();
                    } else {
                        message = null;
                    }
                }
                objM197constructorimpl = Result.m197constructorimpl(message);
            } catch (Throwable th3) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th3));
            }
        } else {
            if (th2 != null) {
                message = th2.getClass().getCanonicalName();
            } else {
                message = null;
            }
            objM197constructorimpl = Result.m197constructorimpl(message);
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        addToShopcartResult5.exception = new AeResultException("CART-ASYNC-ERROR-UNKNOWN", (String) objM197constructorimpl, null);
        return addToShopcartResult5;
    }

    public final String u(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785214011")) {
            return (String) iSurgeon.surgeon$dispatch("785214011", new Object[]{this, str});
        }
        if (str == null || w.E(str)) {
            return "";
        }
        try {
            String decoded = URLDecoder.decode(str, StandardCharsets.UTF_8.name());
            kotlin.jvm.internal.i.e(decoded, "decoded");
            List listM = w.M(decoded, new String[]{"!"}, 0, 6);
            return listM.size() >= 2 ? (String) listM.get(1) : "";
        } catch (Exception e12) {
            ke.i.t("Page_Cart", "extractCurrency_Error", i0.g(new Pair("errorMsg", e12.getMessage())));
            return "";
        }
    }

    public final IDMComponent v(IDMContext iDMContext) {
        List<IDMComponent> components;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071131164")) {
            return (IDMComponent) iSurgeon.surgeon$dispatch("1071131164", new Object[]{this, iDMContext});
        }
        Object obj = null;
        if (iDMContext == null || (components = iDMContext.getComponents()) == null) {
            return null;
        }
        for (Object obj2 : components) {
            if (kotlin.jvm.internal.i.a(((IDMComponent) obj2).getType(), "cart_island")) {
                obj = obj2;
                break;
            }
        }
        return (IDMComponent) obj;
    }

    public final IDMComponent w(IDMContext iDMContext, JSONObject jSONObject) {
        String string;
        List<IDMComponent> components;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475503368")) {
            return (IDMComponent) iSurgeon.surgeon$dispatch("-1475503368", new Object[]{this, jSONObject, iDMContext});
        }
        Object obj = null;
        String string2 = jSONObject != null ? jSONObject.getString(kg0.a.PARA_FROM_SKUAID) : null;
        if (string2 == null || (string = jSONObject.getString("itemId")) == null || iDMContext == null || (components = iDMContext.getComponents()) == null) {
            return null;
        }
        for (Object obj2 : components) {
            IDMComponent iDMComponent = (IDMComponent) obj2;
            JSONObject fields = iDMComponent.getFields();
            if (fields == null || (jSONObject2 = fields.getJSONObject("productBaseView")) == null) {
                JSONObject fields2 = iDMComponent.getFields();
                jSONObject2 = fields2 != null ? fields2.getJSONObject("itemView") : null;
            }
            if (kotlin.jvm.internal.i.a(iDMComponent.getType(), "app_cart_product_component_group") || kotlin.jvm.internal.i.a(iDMComponent.getType(), "app_cart_product_component_group_ahe")) {
                if (!kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString(kg0.a.PARA_FROM_SKUAID) : null, string2)) {
                    continue;
                } else if (kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("itemId") : null, string)) {
                    if (!"nn".equalsIgnoreCase(jSONObject2 != null ? jSONObject2.getString(kg0.a.PARA_FROM_PRODUCT_TYPE) : null)) {
                        obj = obj2;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (IDMComponent) obj;
    }

    @NotNull
    public final Map<String, CartReducePriceItem> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1888352226") ? (Map) iSurgeon.surgeon$dispatch("1888352226", new Object[]{this}) : f29311d;
    }

    public final long y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "759796968") ? ((Long) iSurgeon.surgeon$dispatch("759796968", new Object[]{this})).longValue() : f29314g;
    }

    @Nullable
    public final RenderData z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-174918967") ? (RenderData) iSurgeon.surgeon$dispatch("-174918967", new Object[]{this}) : f29309b.a("default").n();
    }
}
