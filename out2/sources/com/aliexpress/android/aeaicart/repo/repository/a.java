package com.aliexpress.android.aeaicart.repo.repository;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestItemStatus;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestItemType;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager;
import com.aliexpress.android.aeaicart.repo.requestqueue.c;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$2;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$3;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$4;
import com.aliexpress.android.aeaicart.types.global.CartGlobalSharedData;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$1;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final hu.a b = new hu.a();

    @NotNull
    public static final gu.b c = gu.b.a;

    @NotNull
    public static final CartGlobalSharedData d = new CartGlobalSharedData();

    @NotNull
    public static final LinkedHashMap e = new LinkedHashMap();

    @NotNull
    public static final LinkedHashMap f = new LinkedHashMap();

    @Nullable
    public static String g;

    @Nullable
    public final Map<String, Object> a(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171448974")) {
            return (Map) iSurgeon.surgeon$dispatch("171448974", new Object[]{this, cartScene});
        }
        i.f(cartScene, "scene");
        return b.a(eu.b.a.b(cartScene));
    }

    @Nullable
    public final Map<String, Map<String, Object>> b(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043425949")) {
            return (Map) iSurgeon.surgeon$dispatch("-2043425949", new Object[]{this, cartScene});
        }
        i.f(cartScene, "scene");
        if (!cartScene.equals(CartScene.Default.INSTANCE)) {
            return null;
        }
        LinkedHashMap linkedHashMap = f;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), i0.q((Map) entry.getValue()));
        }
        return linkedHashMap2;
    }

    @Nullable
    public final Map<String, Object> c(@NotNull CartScene cartScene) {
        JSONObject jSONObjectD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338382049")) {
            return (Map) iSurgeon.surgeon$dispatch("338382049", new Object[]{this, cartScene});
        }
        i.f(cartScene, "scene");
        if (!cartScene.equals(CartScene.Default.INSTANCE) || (jSONObjectD = c.d()) == null) {
            return null;
        }
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
        new d(aVar).b(jSONObjectD);
        hu.a aVar2 = b;
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("scene", cartScene), new Pair("identityStr", aVar2.c()), new Pair("dataType", "disk_cache"), new Pair("originalData", jSONObjectD), new Pair("ultronContext", aVar), new Pair("timestamp", "disk_cache")});
        aVar2.e(linkedHashMapK, cartScene);
        return linkedHashMapK;
    }

    public final CartRequestQueueManager d(CartScene cartScene) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560290173")) {
            return (CartRequestQueueManager) iSurgeon.surgeon$dispatch("-1560290173", new Object[]{this, cartScene});
        }
        CartScene cartSceneB = eu.b.a.b(cartScene);
        LinkedHashMap linkedHashMap = e;
        Object obj2 = linkedHashMap.get(cartSceneB);
        if (obj2 == null) {
            obj = obj2;
            CartRequestQueueManager cartRequestQueueManager = new CartRequestQueueManager(cartSceneB);
            cartRequestQueueManager.q(this);
            linkedHashMap.put(cartSceneB, cartRequestQueueManager);
            obj = cartRequestQueueManager;
        }
        obj = obj2;
        return (CartRequestQueueManager) obj;
    }

    @NotNull
    public final List<CartScene> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "966078709") ? (List) iSurgeon.surgeon$dispatch("966078709", new Object[]{this}) : b.b();
    }

    public final void f(@NotNull CartScene cartScene, @Nullable IGalaxyComponent iGalaxyComponent, @Nullable LinkedHashMap linkedHashMap, @Nullable PageViewModel$handleAsync$1 pageViewModel$handleAsync$1, @NotNull l lVar, @NotNull l lVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546680762")) {
            iSurgeon.surgeon$dispatch("-1546680762", new Object[]{this, cartScene, iGalaxyComponent, linkedHashMap, pageViewModel$handleAsync$1, lVar, lVar2});
        } else {
            i.f(cartScene, "scene");
            d(cartScene).e(cartScene, iGalaxyComponent, linkedHashMap, pageViewModel$handleAsync$1, lVar, lVar2);
        }
    }

    public final void g(@NotNull CartScene.Island island, @Nullable IGalaxyComponent iGalaxyComponent, @Nullable LinkedHashMap linkedHashMap, @NotNull AiCartServiceImpl$addToCartForIsland$1$2 aiCartServiceImpl$addToCartForIsland$1$2, @NotNull AiCartServiceImpl$addToCartForIsland$1$3 aiCartServiceImpl$addToCartForIsland$1$3, @NotNull AiCartServiceImpl$addToCartForIsland$1$4 aiCartServiceImpl$addToCartForIsland$1$4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062225370")) {
            iSurgeon.surgeon$dispatch("-1062225370", new Object[]{this, island, iGalaxyComponent, linkedHashMap, aiCartServiceImpl$addToCartForIsland$1$2, aiCartServiceImpl$addToCartForIsland$1$3, aiCartServiceImpl$addToCartForIsland$1$4});
            return;
        }
        i.f(island, "scene");
        i.f(aiCartServiceImpl$addToCartForIsland$1$3, "finish");
        d(island).f(island, iGalaxyComponent, linkedHashMap, aiCartServiceImpl$addToCartForIsland$1$2, aiCartServiceImpl$addToCartForIsland$1$3, aiCartServiceImpl$addToCartForIsland$1$4);
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464610347") ? (String) iSurgeon.surgeon$dispatch("1464610347", new Object[]{this}) : b.c();
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842129360")) {
            iSurgeon.surgeon$dispatch("1842129360", new Object[]{this});
            return;
        }
        hu.a aVar = b;
        List<CartScene> listB = aVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (i.a(eu.b.a.a((CartScene) obj), CartScene.FilterItem.INSTANCE)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            aVar.d((CartScene) it.next());
        }
        Map<String, Object> mapA = aVar.a(CartScene.Default.INSTANCE);
        if (mapA != null) {
            EventCenter.b().d(EventBean.build(EventType.build("CartEvent", 3001), mapA));
        }
    }

    public final void j(@Nullable String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133176782")) {
            iSurgeon.surgeon$dispatch("-1133176782", new Object[]{this, "cartPageRecommendResultMap", str});
        } else {
            if (str == null || str.length() == 0 || (map = (Map) f.get("cartPageRecommendResultMap")) == null) {
                return;
            }
            map.remove(str);
        }
    }

    @NotNull
    public final CartGlobalSharedData k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1864570495") ? (CartGlobalSharedData) iSurgeon.surgeon$dispatch("-1864570495", new Object[]{this}) : d;
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-338455524") ? (String) iSurgeon.surgeon$dispatch("-338455524", new Object[]{this}) : g;
    }

    public final boolean m(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617788759")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1617788759", new Object[]{this, cartScene})).booleanValue();
        }
        i.f(cartScene, "scene");
        return d(cartScene).k();
    }

    @NotNull
    public final Map<String, Object> n(@NotNull CartScene cartScene, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-760922524") ? (Map) iSurgeon.surgeon$dispatch("-760922524", new Object[]{this, cartScene, str}) : d(cartScene).l(str);
    }

    public final void o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662515421")) {
            iSurgeon.surgeon$dispatch("662515421", new Object[]{this, str});
        } else {
            i.f(str, "keywords");
            g = str;
        }
    }

    public final void p(@NotNull CartScene cartScene, @Nullable Map<String, ? extends Object> map, @NotNull l<? super Map<String, ? extends Object>, kotlin.l> lVar, @NotNull l<? super Throwable, kotlin.l> lVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1396663127")) {
            iSurgeon.surgeon$dispatch("1396663127", new Object[]{this, cartScene, map, lVar, lVar2});
            return;
        }
        i.f(cartScene, "scene");
        i.f(lVar, "success");
        i.f(lVar2, "failure");
        d(cartScene).m(cartScene, map, lVar, lVar2);
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807094810")) {
            iSurgeon.surgeon$dispatch("1807094810", new Object[]{this});
        } else {
            g = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:269:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:327:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:329:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:330:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:334:0x05cb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.aliexpress.android.aeaicart.repo.repository.CartRepository$loadDifferenceProtocolDataIfNeeded$3] */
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
    public final void r(@NotNull c cVar) {
        char c2;
        char c3;
        Map mapE;
        boolean z;
        String str;
        String str2;
        JSONObject jSONObject;
        Map<String, Object> mapF;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        ArrayList arrayList;
        ArrayList arrayList2;
        IGalaxyComponent iGalaxyComponent;
        JSONObject fields;
        List<IGalaxyComponent> listC;
        Object next;
        com.aliexpress.android.galaxy.datamodel.imp.a aVar;
        char c4;
        IGalaxyComponent iGalaxyComponent2;
        Object next2;
        Map map;
        JSONObject fields2;
        Object next3;
        LinkedHashMap linkedHashMapK;
        Map<String, Object> mapA;
        List<com.aliexpress.android.aeaicart.repo.requestqueue.a> listB;
        Pair<Boolean, Integer> pair;
        Pair pair2;
        l<Throwable, kotlin.l> lVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100673272")) {
            iSurgeon.surgeon$dispatch("-100673272", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "item");
        if (cVar.k() == CartRequestItemStatus.Failed) {
            Throwable thB = cVar.b();
            if (thB != null && (lVarC = cVar.c()) != null) {
                lVarC.invoke(thB);
                kotlin.l lVar = kotlin.l.a;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CartScene cartSceneD = cVar.d();
            if (cartSceneD != null) {
                linkedHashMap.put("scene", cartSceneD);
                kotlin.l lVar2 = kotlin.l.a;
            }
            com.aliexpress.android.aeaicart.repo.requestqueue.b bVarH = cVar.h();
            if (bVarH != null && (listB = bVarH.b()) != null) {
                ArrayList<com.aliexpress.android.aeaicart.repo.requestqueue.a> arrayList3 = new ArrayList();
                for (Object obj5 : listB) {
                    String strA = ((com.aliexpress.android.aeaicart.repo.requestqueue.a) obj5).a();
                    if (strA == null || !t.t(strA, "selectAll", false)) {
                        arrayList3.add(obj5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    arrayList3 = null;
                }
                if (arrayList3 != null) {
                    CartRequestQueueManager cartRequestQueueManager = (CartRequestQueueManager) e.get(cVar.d());
                    int iA = h0.a(s.m(arrayList3));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                    for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar2 : arrayList3) {
                        String strA2 = aVar2.a();
                        if (strA2 == null) {
                            pair2 = new Pair(InitSecurityBridge.BLANK_STRING, new Pair(Boolean.FALSE, (Object) null));
                        } else {
                            if (cartRequestQueueManager == null || (pair = cartRequestQueueManager.j(strA2, aVar2)) == null) {
                                pair = new Pair<>(Boolean.valueOf(aVar2.d()), aVar2.e());
                            }
                            pair2 = new Pair(strA2, pair);
                        }
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        if (((CharSequence) entry.getKey()).length() > 0) {
                            linkedHashMap3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap3.isEmpty()) {
                        linkedHashMap.put("rollbackData", linkedHashMap3);
                    }
                    kotlin.l lVar3 = kotlin.l.a;
                }
            }
            EventCenter.b().d(EventBean.build(EventType.build("CartEvent", 2001), linkedHashMap));
            return;
        }
        CartScene cartSceneD2 = cVar.d();
        hu.a aVar3 = b;
        LinkedHashMap linkedHashMapS = (cartSceneD2 == null || (mapA = aVar3.a(cartSceneD2)) == null) ? null : i0.s(mapA);
        if (cVar.i() != (linkedHashMapS != null ? linkedHashMapS.get("originalData") : null)) {
            Map<String, Object> mapI = cVar.i();
            if (mapI == null) {
                mapI = i0.e();
            }
            JSONObject jSONObject2 = new JSONObject(mapI);
            Map<String, Object> mapI2 = cVar.i();
            Object obj6 = mapI2 != null ? mapI2.get("global") : null;
            Map map2 = obj6 instanceof Map ? (Map) obj6 : null;
            boolean zA = ju.b.a(map2 != null ? map2.get("needReload") : null);
            CartRequestItemType cartRequestItemTypeN = cVar.n();
            c2 = 0;
            CartRequestItemType cartRequestItemType = CartRequestItemType.Render;
            LinkedHashMap linkedHashMap4 = f;
            if (cartRequestItemTypeN == cartRequestItemType) {
                aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
                new d(aVar).b(jSONObject2);
                if (i.a(cVar.d(), CartScene.Default.INSTANCE)) {
                    linkedHashMap4.clear();
                }
            } else if (zA) {
                aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
                new d(aVar).b(jSONObject2);
                if (i.a(cVar.d(), CartScene.Default.INSTANCE)) {
                    linkedHashMap4.clear();
                }
            } else {
                Object obj7 = linkedHashMapS != null ? linkedHashMapS.get("ultronContext") : null;
                aVar = obj7 instanceof com.aliexpress.android.galaxy.datamodel.imp.a ? (com.aliexpress.android.galaxy.datamodel.imp.a) obj7 : null;
                if (aVar == null) {
                    return;
                } else {
                    new d(aVar).a(jSONObject2);
                }
            }
            CartScene cartSceneJ = cVar.j();
            if (cartSceneJ == null) {
                return;
            }
            if (cartSceneJ.equals(CartScene.Default.INSTANCE) || i.a(eu.b.a.a(cartSceneJ), CartScene.FilterItem.INSTANCE)) {
                List<IGalaxyComponent> listC2 = aVar.c();
                if (listC2 != null) {
                    Iterator<T> it = listC2.iterator();
                    do {
                        if (!it.hasNext()) {
                            c4 = 3;
                            c3 = 1;
                            next3 = null;
                            break;
                        } else {
                            next3 = it.next();
                            c3 = 1;
                            c4 = 3;
                        }
                    } while (!i.a(((IGalaxyComponent) next3).getType(), "app_cart_head_filter_tab_component_ahe"));
                    iGalaxyComponent2 = (IGalaxyComponent) next3;
                } else {
                    c4 = 3;
                    c3 = 1;
                    iGalaxyComponent2 = null;
                }
                Object obj8 = (iGalaxyComponent2 == null || (fields2 = iGalaxyComponent2.getFields()) == null) ? null : fields2.get("cartHeadFilterItemList");
                List list = obj8 instanceof List ? (List) obj8 : null;
                if (list == null) {
                    next2 = null;
                    break;
                }
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it2.next();
                        map = next2 instanceof Map ? (Map) next2 : null;
                    }
                } while (!ju.b.a(map != null ? map.get("selected") : null));
                Map map3 = next2 instanceof Map ? (Map) next2 : null;
                Object obj9 = map3 != null ? map3.get("filterItem") : null;
                String str3 = obj9 instanceof String ? (String) obj9 : null;
                cVar.y((str3 == null || str3.length() == 0) ? CartScene.Default.INSTANCE : CartScene.INSTANCE.a("filterItem_".concat(str3)));
                eu.b bVar = eu.b.a;
                CartScene cartSceneJ2 = cVar.j();
                i.c(cartSceneJ2);
                cVar.r(bVar.b(cartSceneJ2));
            } else {
                c4 = 3;
                c3 = 1;
            }
            Pair pair3 = new Pair("scene", cVar.d());
            Pair pair4 = new Pair("identityStr", cVar.e());
            CartRequestItemType cartRequestItemTypeN2 = cVar.n();
            CartRequestItemType cartRequestItemType2 = CartRequestItemType.Render;
            Pair pair5 = new Pair("dataType", cartRequestItemTypeN2 == cartRequestItemType2 ? "render" : zA ? "async_render" : "async");
            Pair pair6 = new Pair("originalData", cVar.i());
            Pair pair7 = new Pair("ultronContext", aVar);
            Pair pair8 = new Pair("timestamp", String.valueOf(System.currentTimeMillis() / 1000.0d));
            Pair[] pairArr = new Pair[6];
            pairArr[0] = pair3;
            pairArr[c3] = pair4;
            pairArr[2] = pair5;
            pairArr[c4] = pair6;
            pairArr[4] = pair7;
            pairArr[5] = pair8;
            linkedHashMapK = i0.k(pairArr);
            CartScene cartSceneD3 = cVar.d();
            if (cartSceneD3 != null) {
                aVar3.e(linkedHashMapK, cartSceneD3);
                kotlin.l lVar4 = kotlin.l.a;
            }
            mapE = linkedHashMapK;
            if (i.a(cVar.d(), CartScene.Default.INSTANCE) && cVar.n() == cartRequestItemType2) {
                mapE = linkedHashMapK;
                c.f(jSONObject2);
                mapE = linkedHashMapK;
            }
        } else {
            c2 = 0;
            c3 = 1;
            mapE = linkedHashMapS;
        }
        mapE = linkedHashMapK;
        if (cVar.k() == CartRequestItemStatus.HoldOn) {
            return;
        }
        if (i.a(cVar.d(), CartScene.Default.INSTANCE)) {
            Object obj10 = mapE != null ? mapE.get("ultronContext") : null;
            t20.a aVar4 = obj10 instanceof t20.a ? (t20.a) obj10 : null;
            if (aVar4 == null || (listC = aVar4.c()) == null) {
                iGalaxyComponent = null;
            } else {
                Iterator<T> it3 = listC.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!i.a(((IGalaxyComponent) next).getType(), "app_cart_head_component"));
                iGalaxyComponent = (IGalaxyComponent) next;
            }
            d.setDefaultCartItemCount(ju.b.b((iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.get("count")));
        }
        if (mapE == null) {
            mapE = i0.e();
        }
        if (cVar.l()) {
            l<Map<String, ? extends Object>, kotlin.l> lVarG = cVar.g();
            if (lVarG != null) {
                lVarG.invoke(mapE);
                kotlin.l lVar5 = kotlin.l.a;
            }
        } else {
            l<Map<String, ? extends Object>, kotlin.l> lVarM = cVar.m();
            if (lVarM != null) {
                lVarM.invoke(mapE);
                kotlin.l lVar6 = kotlin.l.a;
            }
        }
        Map map4 = mapE;
        if (i.a(cVar.j(), CartScene.Island.INSTANCE)) {
            i();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1092993574")) {
                Object[] objArr = new Object[3];
                objArr[c2] = this;
                objArr[c3] = cVar;
                objArr[2] = mapE;
                map4 = (Map) iSurgeon2.surgeon$dispatch("-1092993574", objArr);
            } else {
                String str4 = g;
                if (str4 != null && str4.length() != 0) {
                    Map<String, Object> mapF2 = cVar.f();
                    if (mapF2 != null) {
                        map4 = mapE;
                        map4 = mapE;
                        obj2 = mapF2.get("asyncParam");
                    } else {
                        map4 = mapE;
                        map4 = mapE;
                        obj2 = null;
                    }
                    Map map5 = obj2 instanceof Map ? (Map) obj2 : null;
                    Object obj11 = map5 != null ? map5.get("operationType") : null;
                    String str5 = obj11 instanceof String ? (String) obj11 : null;
                    LinkedHashMap linkedHashMapS2 = i0.s(mapE);
                    if (i.a(str5, "ISLAND_ASYNC_ADD")) {
                        if (map5 != null) {
                            try {
                                obj3 = map5.get("addItemVOS");
                            } catch (Throwable th) {
                                obj4 = Result.constructor-impl(g.a(th));
                            }
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof String) {
                            JSONArray array = JSON.parseArray((String) obj3);
                            if (array != null) {
                                arrayList = new ArrayList();
                                for (Object obj12 : array) {
                                    Map map6 = obj12 instanceof Map ? (Map) obj12 : null;
                                    if (map6 != null) {
                                        arrayList.add(map6);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } else if (obj3 instanceof List) {
                            arrayList = new ArrayList();
                            for (Object obj13 : (Iterable) obj3) {
                                Map map7 = obj13 instanceof Map ? (Map) obj13 : null;
                                if (map7 != null) {
                                    arrayList.add(map7);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            arrayList2 = new ArrayList();
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                Object obj14 = ((Map) it4.next()).get("itemId");
                                String str6 = obj14 instanceof String ? (String) obj14 : null;
                                if (str6 != null) {
                                    arrayList2.add(str6);
                                }
                            }
                        } else {
                            arrayList2 = null;
                        }
                        obj4 = Result.constructor-impl(arrayList2);
                        Result.exceptionOrNull-impl(obj4);
                        if (Result.isFailure-impl(obj4)) {
                            obj4 = null;
                        }
                        List list2 = (List) obj4;
                        List list3 = list2;
                        if (list3 != null && !list3.isEmpty()) {
                            linkedHashMapS2.put("itemIds", list2);
                        }
                    }
                    CartScene cartSceneJ3 = cVar.j();
                    map4 = linkedHashMapS2;
                    if (cartSceneJ3 != null) {
                        linkedHashMapS2.put("sourceScene", cartSceneJ3);
                        map4 = linkedHashMapS2;
                    }
                }
            }
        }
        map4 = mapE;
        map4 = mapE;
        map4 = mapE;
        EventCenter.b().d(EventBean.build(EventType.build("CartEvent", 3001), map4));
        CartScene cartSceneD4 = cVar.d();
        CartScene.Default r7 = CartScene.Default.INSTANCE;
        if (i.a(cartSceneD4, r7)) {
            boolean z2 = cVar.n() == CartRequestItemType.Render;
            if (cVar.n() != CartRequestItemType.Async) {
                z = false;
            } else {
                Map<String, Object> mapI3 = cVar.i();
                if (mapI3 != null) {
                    Object obj15 = mapI3.get("global");
                    Map map8 = obj15 instanceof Map ? (Map) obj15 : null;
                    if (!ju.b.a(map8 != null ? map8.get("needReload") : null)) {
                        mapF = cVar.f();
                        if (mapF != null) {
                            obj = mapF.get("nextPage");
                        } else {
                            obj = null;
                        }
                        if (i.a(obj, "true")) {
                            z = false;
                        }
                    }
                } else {
                    mapF = cVar.f();
                    if (mapF != null) {
                        obj = mapF.get("nextPage");
                    } else {
                        obj = null;
                    }
                    if (i.a(obj, "true")) {
                        z = false;
                    }
                }
                z = true;
            }
            if (z2 || z) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1625179367")) {
                    Object[] objArr2 = new Object[1];
                    objArr2[c2] = this;
                    iSurgeon3.surgeon$dispatch("1625179367", objArr2);
                } else {
                    final Map<String, Object> mapA2 = aVar3.a(r7);
                    if (mapA2 != null) {
                        Object obj16 = mapA2.get("ultronContext");
                        t20.a aVar5 = obj16 instanceof t20.a ? (t20.a) obj16 : null;
                        if (aVar5 != null) {
                            JSONObject global = aVar5.getGlobal();
                            String string = (global == null || (jSONObject = global.getJSONObject("differenceProtocolData")) == null) ? null : jSONObject.getString("cartDiffParams");
                            if (string != null && string.length() != 0) {
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                String strG = e.q().g();
                                i.e(strG, "getInstance().countryCode");
                                linkedHashMap5.put("shipToCountry", strG);
                                Province provinceB = k.a().b();
                                if (provinceB != null && (str2 = provinceB.code) != null) {
                                    linkedHashMap5.put("shipToProvince", str2);
                                }
                                City cityA = tg0.b.c().a();
                                if (cityA != null && (str = cityA.code) != null) {
                                    linkedHashMap5.put("shipToCity", str);
                                }
                                linkedHashMap5.put("cartDiffParams", string);
                                iu.c.a.g(linkedHashMap5, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.repository.CartRepository$loadDifferenceProtocolDataIfNeeded$3
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) {
                                        invoke((JSONObject) obj17, (Map<String, ? extends Object>) obj18);
                                        return kotlin.l.a;
                                    }

                                    public final void invoke(@NotNull JSONObject jSONObject3, @NotNull Map<String, ? extends Object> map9) {
                                        ISurgeon iSurgeon4 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon4, "1416398845")) {
                                            iSurgeon4.surgeon$dispatch("1416398845", new Object[]{this, jSONObject3, map9});
                                            return;
                                        }
                                        i.f(jSONObject3, "result");
                                        i.f(map9, "<anonymous parameter 1>");
                                        JSONObject jSONObject4 = jSONObject3.getJSONObject(AHEWrapperView.DATA);
                                        if (jSONObject4 != null) {
                                            for (Map.Entry entry2 : jSONObject4.entrySet()) {
                                                String str7 = (String) entry2.getKey();
                                                Object value = entry2.getValue();
                                                if (value instanceof Map) {
                                                    LinkedHashMap linkedHashMap6 = a.f;
                                                    i.e(str7, "key");
                                                    Object linkedHashMap7 = linkedHashMap6.get(str7);
                                                    if (linkedHashMap7 == null) {
                                                        linkedHashMap7 = new LinkedHashMap();
                                                        linkedHashMap6.put(str7, linkedHashMap7);
                                                    }
                                                    ((Map) linkedHashMap7).putAll((Map) value);
                                                }
                                            }
                                        }
                                        Pair pair9 = new Pair("scene", CartScene.Default.INSTANCE);
                                        Object obj17 = mapA2.get("timestamp");
                                        String str8 = obj17 instanceof String ? (String) obj17 : null;
                                        if (str8 == null) {
                                            str8 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        Pair pair10 = new Pair("timestamp", str8);
                                        LinkedHashMap linkedHashMap8 = a.f;
                                        LinkedHashMap linkedHashMap9 = new LinkedHashMap(h0.a(linkedHashMap8.size()));
                                        for (Map.Entry entry3 : linkedHashMap8.entrySet()) {
                                            linkedHashMap9.put(entry3.getKey(), i0.q((Map) entry3.getValue()));
                                        }
                                        EventCenter.b().d(EventBean.build(EventType.build("CartEvent", 3002), i0.k(new Pair[]{pair9, pair10, new Pair(AHEWrapperView.DATA, linkedHashMap9)})));
                                    }
                                }, CartRepository$loadDifferenceProtocolDataIfNeeded$4.INSTANCE);
                            }
                        }
                    }
                }
            }
        }
        if (!i.a(cVar.d(), r7)) {
            if (i.a(cVar.d(), CartScene.ChoiceTab.INSTANCE)) {
                LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{new Pair("dataType", map4.get("dataType"))});
                EventCenter eventCenterB = EventCenter.b();
                EventBean eventBeanBuild = EventBean.build(EventType.build("CartEvent", 1004));
                eventBeanBuild.object = linkedHashMapK2;
                kotlin.l lVar7 = kotlin.l.a;
                eventCenterB.d(eventBeanBuild);
                return;
            }
            return;
        }
        Map<String, Object> mapF3 = cVar.f();
        Object obj17 = mapF3 != null ? mapF3.get("asyncParam") : null;
        Map map9 = obj17 instanceof Map ? (Map) obj17 : null;
        Object obj18 = map9 != null ? map9.get("operationType") : null;
        String str7 = obj18 instanceof String ? (String) obj18 : null;
        xm.a aVar6 = new xm.a();
        aVar6.a = "AEDefaultCartDataDidUpdate";
        JSONObject jSONObject3 = new JSONObject();
        Boolean bool = Boolean.TRUE;
        jSONObject3.put("result", bool);
        if (str7 != null && t.t(str7, "ISLAND_ASYNC_ADD", false)) {
            jSONObject3.put("trigger", "ADD");
        }
        kotlin.l lVar8 = kotlin.l.a;
        aVar6.b = jSONObject3;
        vm.e.a().e(aVar6, EventMode.BROADCAST);
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("result", bool);
        if (str7 != null && t.t(str7, "ISLAND_ASYNC_ADD", false)) {
            linkedHashMap6.put("trigger", "ADD");
        }
        ju.a.a.a(linkedHashMap6, "AEDefaultCartDataDidUpdate");
    }
}
