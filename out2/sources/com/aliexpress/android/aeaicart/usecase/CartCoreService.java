package com.aliexpress.android.aeaicart.usecase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.service.AEWVCartCouponPrice;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.types.scene.FilterItemSubScene;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartCoreService implements com.aliexpress.service.eventcenter.a, z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CartCoreService a = new CartCoreService();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public static final m c = new m(0);

    @NotNull
    public static final LinkedHashSet d = new LinkedHashSet();

    @NotNull
    public static final n e = new n();

    @NotNull
    public static final CartCoreService$settingsReceiver$1 f = new BroadcastReceiver() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$settingsReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2120278613")) {
                iSurgeon.surgeon$dispatch("-2120278613", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, "intent");
            CartCoreService.a.h();
        }
    };

    public static void a(EventBean eventBean) {
        com.aliexpress.android.aeaicart.repo.repository.a aVar;
        String strL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047379349")) {
            iSurgeon.surgeon$dispatch("2047379349", new Object[]{eventBean});
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean != null ? eventBean.getEventName() : null, "CartEvent") && eventBean.getEventId() == 3001) {
            Object object = eventBean.getObject();
            Map map = object instanceof Map ? (Map) object : null;
            Object obj = map != null ? map.get("scene") : null;
            CartScene cartScene = obj instanceof CartScene ? (CartScene) obj : null;
            CartCoreService cartCoreService = a;
            cartCoreService.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1663127760")) {
                iSurgeon2.surgeon$dispatch("-1663127760", new Object[]{cartCoreService, cartScene});
            } else if (cartScene != null) {
                CartScene cartSceneA = eu.b.a.a(cartScene);
                for (CartScene cartScene2 : com.aliexpress.android.aeaicart.repo.repository.a.a.e()) {
                    eu.b bVar = eu.b.a;
                    if (bVar.c(bVar.a(cartScene2)).contains(cartSceneA) && !kotlin.jvm.internal.i.a(cartScene2, cartScene)) {
                        d.add(cartScene2);
                    }
                }
            }
            Object obj2 = map != null ? map.get("sourceScene") : null;
            if (!kotlin.jvm.internal.i.a(obj2 instanceof CartScene ? (CartScene) obj2 : null, CartScene.Island.INSTANCE) || (strL = (aVar = com.aliexpress.android.aeaicart.repo.repository.a.a).l()) == null || strL.length() == 0) {
                return;
            }
            Object obj3 = map != null ? map.get("itemIds") : null;
            List<String> list = obj3 instanceof List ? (List) obj3 : null;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "956407500")) {
                iSurgeon3.surgeon$dispatch("956407500", new Object[]{cartCoreService, list});
                return;
            }
            String strL2 = aVar.l();
            if (strL2 == null || strL2.length() == 0) {
                return;
            }
            CartScene.Search search = CartScene.Search.INSTANCE;
            aVar.p(search, cartCoreService.f(search, search, list), new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$refreshSearchSceneWithItemIds$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "902655587")) {
                        iSurgeon4.surgeon$dispatch("902655587", new Object[]{this, map2});
                    } else {
                        kotlin.jvm.internal.i.f(map2, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                    invoke((Map<String, ? extends Object>) obj4);
                    return kotlin.l.a;
                }
            }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$refreshSearchSceneWithItemIds$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1962746964")) {
                        iSurgeon4.surgeon$dispatch("1962746964", new Object[]{this, th});
                    } else {
                        kotlin.jvm.internal.i.f(th, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                    invoke((Throwable) obj4);
                    return kotlin.l.a;
                }
            });
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957352707")) {
            iSurgeon.surgeon$dispatch("1957352707", new Object[0]);
        } else {
            a.l(null, true);
        }
    }

    public static boolean c(Context context, Intent intent) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835697541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1835697541", new Object[]{context, intent})).booleanValue();
        }
        Uri data = intent != null ? intent.getData() : null;
        String string = data != null ? data.toString() : null;
        CartCoreService cartCoreService = a;
        cartCoreService.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-791818957")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-791818957", new Object[]{cartCoreService, string})).booleanValue();
        } else if (kotlin.jvm.internal.i.a(string, "https://m.aliexpress.com/shopcart/detail.htm") || kotlin.jvm.internal.i.a(string, "https://m.aliexpress.com/shopcart/detail/newpage.htm")) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            intent.putExtra("unify_override_pending_transition", true);
            intent.addFlags(131072);
        }
        return true;
    }

    public static void d(AEApp aEApp, CartCoreService cartCoreService) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809831358")) {
            iSurgeon.surgeon$dispatch("1809831358", new Object[]{aEApp, cartCoreService});
            return;
        }
        kotlin.jvm.internal.i.f(aEApp, "$context");
        kotlin.jvm.internal.i.f(cartCoreService, "this$0");
        CartCoreService cartCoreService2 = a;
        cartCoreService2.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-782040642")) {
            iSurgeon2.surgeon$dispatch("-782040642", new Object[]{cartCoreService2});
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceScore", Integer.valueOf(dh0.v.a.b()));
            jSONObject.put("aheExperiment", Boolean.TRUE);
            com.aliexpress.android.aeaicart.repo.repository.a.a.p(CartScene.Default.INSTANCE, i0.k(new Pair[]{new Pair("siteType", "launch"), new Pair("bizParams", jSONObject.toJSONString())}), new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$preloadData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map<String, ? extends Object>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1125547168")) {
                        iSurgeon3.surgeon$dispatch("1125547168", new Object[]{this, map});
                    } else {
                        kotlin.jvm.internal.i.f(map, "result");
                        CartCoreService.e(CartCoreService.a, map);
                    }
                }
            }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$preloadData$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-643837743")) {
                        iSurgeon3.surgeon$dispatch("-643837743", new Object[]{this, th});
                    } else {
                        kotlin.jvm.internal.i.f(th, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.l.a;
                }
            });
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "247847892")) {
            iSurgeon3.surgeon$dispatch("247847892", new Object[]{cartCoreService2, aEApp});
        } else if (fu.a.a.b()) {
            nu.a.a.c(aEApp);
        }
        z0.d.c().a(cartCoreService);
        WVPluginManager.registerPlugin("AEWVCartCouponPrice", AEWVCartCouponPrice.class, true);
        if (fu.a.a.a()) {
            z.a.a(aEApp);
        }
        com.aliexpress.service.utils.l.a("CartCoreService", "CartCoreService initialized", new Object[0]);
    }

    public static final void e(CartCoreService cartCoreService, Map map) {
        ArrayList arrayList;
        cartCoreService.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261973599")) {
            iSurgeon.surgeon$dispatch("261973599", new Object[]{cartCoreService, map});
            return;
        }
        if (fu.a.a.b()) {
            Object obj = map.get("ultronContext");
            CartSummaryModel cartSummaryModel = null;
            t20.a aVar = obj instanceof t20.a ? (t20.a) obj : null;
            if (aVar == null) {
                return;
            }
            lu.b bVar = new lu.b();
            bVar.x(h0.b(new Pair("scene", ManifestProperty.FetchType.DEFAULT)));
            bVar.C(aVar);
            yu.b bVarB = yu.a.a.b(aVar, bVar);
            List<IAncItemModel> listB = bVarB.b();
            if (listB != null) {
                arrayList = new ArrayList();
                for (Object obj2 : listB) {
                    if (obj2 instanceof com.aliexpress.android.aeaicart.viewmodel.a) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            List<IAncItemModel> listC = bVarB.c();
            if (listC != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listC) {
                    if (obj3 instanceof CartSummaryModel) {
                        arrayList2.add(obj3);
                    }
                }
                cartSummaryModel = (CartSummaryModel) kotlin.collections.y.I(arrayList2);
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            su.b.a.d(arrayList, cartSummaryModel);
        }
    }

    public final Map<String, Object> f(CartScene cartScene, CartScene cartScene2, List<String> list) {
        String strL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398044950")) {
            return (Map) iSurgeon.surgeon$dispatch("-1398044950", new Object[]{this, cartScene, cartScene2, list});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zA = kotlin.jvm.internal.i.a(cartScene, CartScene.Default.INSTANCE);
        dh0.v.a aVar = dh0.v.a;
        if (zA) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceScore", Integer.valueOf(aVar.b()));
            jSONObject.put("aheExperiment", Boolean.TRUE);
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "bizParams.toJSONString()");
            linkedHashMap.put("bizParams", jSONString);
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(cartScene, CartScene.FilterItem.INSTANCE)) {
            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("filterItem", cartScene2 instanceof FilterItemSubScene ? kotlin.text.w.I(cartScene2.getRawValue(), "filterItem_") : InitSecurityBridge.BLANK_STRING);
            jSONObjectA.put("deviceScore", Integer.valueOf(aVar.b()));
            jSONObjectA.put("aheExperiment", Boolean.TRUE);
            String jSONString2 = jSONObjectA.toJSONString();
            kotlin.jvm.internal.i.e(jSONString2, "bizParams.toJSONString()");
            linkedHashMap.put("bizParams", jSONString2);
            return linkedHashMap;
        }
        CartScene.ChoiceTab choiceTab = CartScene.ChoiceTab.INSTANCE;
        if (kotlin.jvm.internal.i.a(cartScene, choiceTab)) {
            linkedHashMap.put("siteType", choiceTab.getRawValue());
            linkedHashMap.put("firstLoading", Boolean.FALSE);
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(cartScene, CartScene.Search.INSTANCE) && (strL = com.aliexpress.android.aeaicart.repo.repository.a.a.l()) != null && strL.length() != 0) {
            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("keywords", strL, "source", OrderSearchActivity.CLICK_CONTROL_SPM);
            jSONObjectB.put("deviceScore", Integer.valueOf(aVar.b()));
            jSONObjectB.put("aheExperiment", Boolean.TRUE);
            List<String> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                jSONObjectB.put("itemIds", list);
            }
            String jSONString3 = jSONObjectB.toJSONString();
            kotlin.jvm.internal.i.e(jSONString3, "bizParams.toJSONString()");
            linkedHashMap.put("bizParams", jSONString3);
        }
        return linkedHashMap;
    }

    public final void g(List list, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003064557")) {
            iSurgeon.surgeon$dispatch("1003064557", new Object[]{this, Boolean.valueOf(z), list, Boolean.valueOf(z2)});
            return;
        }
        if (!z) {
            com.aliexpress.android.aeaicart.repo.repository.a.a.i();
        }
        l(list, z2);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739464301")) {
            iSurgeon.surgeon$dispatch("739464301", new Object[]{this});
            return;
        }
        com.aliexpress.android.aeaicart.repo.repository.a.a.i();
        su.b.a.a();
        Handler handler = b;
        m mVar = c;
        handler.removeCallbacks(mVar);
        handler.postDelayed(mVar, 100L);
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
    public final void i(@NotNull final AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054151679")) {
            iSurgeon.surgeon$dispatch("2054151679", new Object[]{this, aEApp});
            return;
        }
        kotlin.jvm.internal.i.f(aEApp, "context");
        if (BaseApplication.hasOpenActivity()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-431667233")) {
                iSurgeon2.surgeon$dispatch("-431667233", new Object[]{this, aEApp});
            } else {
                EventCenter.b().e(this, new EventType[]{EventType.build("CartEvent", 1001), EventType.build("CartEvent", SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH), EventType.build("ShopCartEvent", 22203), EventType.build("ShopCartEvent", 101), EventType.build("ShopCartEvent", 100), EventType.build("ShopCartEvent", 105), EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_SO_NOT_EXIST), EventType.build("shipToEvent", 100), EventType.build("AccountEvent", 100), EventType.build("AccountEvent", 102)});
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("language_changed_broadcast_event");
                intentFilter.addAction("country_changed_broadcast_event");
                intentFilter.addAction("currency_changed_broadcast_event");
                l2.a.b(aEApp).c(f, intentFilter);
                EventCenter.b().e(e, new EventType[]{EventType.build("CartEvent", 3001)});
            }
            Handler handler = b;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new Runnable() { // from class: com.aliexpress.android.aeaicart.usecase.k
                @Override // java.lang.Runnable
                public final void run() {
                    CartCoreService.d(aEApp, this);
                }
            }, 5L);
            Nav.n(new l());
        }
    }

    public final boolean j(@NotNull CartScene.ChoiceTab choiceTab) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045034515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2045034515", new Object[]{this, choiceTab})).booleanValue();
        }
        kotlin.jvm.internal.i.f(choiceTab, "scene");
        return d.remove(choiceTab);
    }

    public final void k(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589005310")) {
            iSurgeon.surgeon$dispatch("-589005310", new Object[]{this, cartScene});
            return;
        }
        kotlin.jvm.internal.i.f(cartScene, "disappearScene");
        CartScene cartSceneA = eu.b.a.a(cartScene);
        for (CartScene cartScene2 : com.aliexpress.android.aeaicart.repo.repository.a.a.e()) {
            eu.b bVar = eu.b.a;
            CartScene cartSceneA2 = bVar.a(cartScene2);
            if (bVar.d(cartSceneA2) && bVar.c(cartSceneA2).contains(cartSceneA) && !kotlin.jvm.internal.i.a(cartScene2, cartScene)) {
                com.aliexpress.android.aeaicart.repo.repository.a.a.p(cartScene2, a.f(cartSceneA2, cartScene2, null), new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$refreshInfluencedScenes$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public final void invoke(@NotNull Map<String, ? extends Object> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1939831851")) {
                            iSurgeon2.surgeon$dispatch("1939831851", new Object[]{this, map});
                        } else {
                            kotlin.jvm.internal.i.f(map, "it");
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, ? extends Object>) obj);
                        return kotlin.l.a;
                    }
                }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$refreshInfluencedScenes$1$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public final void invoke(@NotNull Throwable th) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1842365412")) {
                            iSurgeon2.surgeon$dispatch("-1842365412", new Object[]{this, th});
                        } else {
                            kotlin.jvm.internal.i.f(th, "it");
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return kotlin.l.a;
                    }
                });
                d.remove(cartScene2);
            }
        }
    }

    public final void l(List<String> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448374140")) {
            iSurgeon.surgeon$dispatch("-448374140", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        List<CartScene> listE = com.aliexpress.android.aeaicart.repo.repository.a.a.e();
        if (listE.isEmpty()) {
            listE = kotlin.collections.q.b(CartScene.Default.INSTANCE);
        }
        for (CartScene cartScene : listE) {
            eu.b bVar = eu.b.a;
            CartScene cartSceneA = bVar.a(cartScene);
            if (bVar.d(cartSceneA)) {
                com.aliexpress.android.aeaicart.repo.repository.a.a.p(cartScene, f(cartSceneA, cartScene, null), new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$reloadPersistentData$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public final void invoke(@NotNull Map<String, ? extends Object> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1035845191")) {
                            iSurgeon2.surgeon$dispatch("-1035845191", new Object[]{this, map});
                        } else {
                            kotlin.jvm.internal.i.f(map, "it");
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, ? extends Object>) obj);
                        return kotlin.l.a;
                    }
                }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$reloadPersistentData$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public final void invoke(@NotNull Throwable th) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1654628138")) {
                            iSurgeon2.surgeon$dispatch("1654628138", new Object[]{this, th});
                        } else {
                            kotlin.jvm.internal.i.f(th, "it");
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return kotlin.l.a;
                    }
                });
            }
        }
        com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
        String strL = aVar.l();
        if (!z || strL == null || strL.length() == 0) {
            return;
        }
        CartScene.Search search = CartScene.Search.INSTANCE;
        aVar.p(search, f(search, search, list), new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$reloadPersistentData$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "887382843")) {
                    iSurgeon2.surgeon$dispatch("887382843", new Object[]{this, map});
                } else {
                    kotlin.jvm.internal.i.f(map, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return kotlin.l.a;
            }
        }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CartCoreService$reloadPersistentData$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1582241580")) {
                    iSurgeon2.surgeon$dispatch("1582241580", new Object[]{this, th});
                } else {
                    kotlin.jvm.internal.i.f(th, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }
        });
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735889470")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1735889470", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object objN = kotlin.collections.o.n(objArr);
                obj = Result.constructor-impl(JSON.parseObject(objN != null ? objN.toString() : null));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("event") : null, "AELegoCartDidRefresh")) {
                l(null, true);
            }
        }
        return null;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj;
        Iterable jSONArray;
        Object obj2;
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460102456")) {
            iSurgeon.surgeon$dispatch("460102456", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null) {
            return;
        }
        String eventName = eventBean.getEventName();
        if (kotlin.jvm.internal.i.a(eventName, "CartEvent")) {
            g(null, true, true);
            return;
        }
        if (!kotlin.jvm.internal.i.a(eventName, "ShopCartEvent")) {
            if (kotlin.jvm.internal.i.a(eventName, "shipToEvent")) {
                h();
                return;
            } else {
                if (kotlin.jvm.internal.i.a(eventName, "AccountEvent")) {
                    gu.b.a.c();
                    h();
                    return;
                }
                return;
            }
        }
        try {
            Object obj3 = eventBean.object;
            obj = Result.constructor-impl(obj3 instanceof JSONObject ? (JSONObject) obj3 : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("itemIds");
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            arrayList = new ArrayList();
            for (Object obj4 : jSONArray) {
                String str = obj4 instanceof String ? (String) obj4 : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
        } else {
            arrayList = null;
        }
        obj2 = Result.constructor-impl(arrayList);
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        List list = (List) obj2;
        String string = jSONObject != null ? jSONObject.getString("siteType") : null;
        g(list, false, !(kotlin.jvm.internal.i.a(string, "island") || kotlin.jvm.internal.i.a(string, "islandPdp")));
    }
}
