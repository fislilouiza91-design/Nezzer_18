package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$1;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$2;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void b(x xVar) {
        Object next;
        Object next2;
        Map map;
        JSONObject fields;
        xVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280299939")) {
            iSurgeon.surgeon$dispatch("-1280299939", new Object[]{xVar});
            return;
        }
        lu.b bVarA = xVar.a();
        if (bVarA == null) {
            return;
        }
        CartScene cartSceneL = bVarA.l();
        if (kotlin.jvm.internal.i.a(cartSceneL, CartScene.Default.INSTANCE) || kotlin.jvm.internal.i.a(eu.b.a.a(cartSceneL), CartScene.FilterItem.INSTANCE)) {
            t20.a aVarN = bVarA.n();
            List<IGalaxyComponent> listC = aVarN != null ? aVarN.c() : null;
            if (listC == null) {
                listC = EmptyList.INSTANCE;
            }
            Iterator<T> it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IGalaxyComponent) next).getType(), "app_cart_head_filter_tab_component_ahe"));
            IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) next;
            StringBuilder sb = new StringBuilder("[updateFilter] components.size=");
            sb.append(listC.size());
            sb.append(", filterComponent=");
            sb.append(iGalaxyComponent != null);
            sb.append(", type=");
            sb.append(iGalaxyComponent != null ? iGalaxyComponent.getType() : null);
            com.aliexpress.service.utils.l.a("AICART", sb.toString(), new Object[0]);
            Object obj = (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.get("cartHeadFilterItemList");
            List list = obj instanceof List ? (List) obj : null;
            StringBuilder sb2 = new StringBuilder("[updateFilter] filterItemList.size=");
            sb2.append(list != null ? Integer.valueOf(list.size()) : null);
            sb2.append(", currentFilterItem=");
            sb2.append(bVarA.d());
            com.aliexpress.service.utils.l.a("AICART", sb2.toString(), new Object[0]);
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
            } while (!String.valueOf(map != null ? map.get("selected") : null).equals("true"));
            Map map2 = next2 instanceof Map ? (Map) next2 : null;
            Object obj2 = map2 != null ? map2.get("filterItem") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            com.aliexpress.service.utils.l.a("AICART", "[updateFilter] selectedItem=" + map2 + ", newFilterItem=" + str, new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1507720100")) {
                iSurgeon2.surgeon$dispatch("-1507720100", new Object[]{xVar, bVarA, str});
            } else {
                bVarA.r(str);
                bVarA.A((str == null || str.length() == 0) ? CartScene.Default.INSTANCE : CartScene.INSTANCE.a("filterItem_".concat(str)));
            }
        }
    }

    public final void c(@Nullable Map map, @NotNull final PageViewModel$handleReload$1 pageViewModel$handleReload$1, @NotNull final PageViewModel$handleReload$2 pageViewModel$handleReload$2) {
        char c;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591218990")) {
            iSurgeon.surgeon$dispatch("-1591218990", new Object[]{this, map, pageViewModel$handleReload$1, pageViewModel$handleReload$2});
            return;
        }
        Object obj = map != null ? map.get("trigger") : null;
        String str = obj instanceof String ? (String) obj : null;
        StringBuilder sbA = androidx.appcompat.view.a.a("[RenderRequest] request trigger=", str, ", scene=");
        lu.b bVarA = a();
        sbA.append(bVarA != null ? bVarA.l() : null);
        com.aliexpress.service.utils.l.a("AICART", sbA.toString(), new Object[0]);
        Object obj2 = map != null ? map.get("choosenFilterItem") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        lu.b bVarA2 = a();
        if (bVarA2 == null) {
            return;
        }
        CartScene cartSceneL = bVarA2.l();
        CartScene.Search search = CartScene.Search.INSTANCE;
        if (kotlin.jvm.internal.i.a(cartSceneL, search)) {
            Object obj3 = bVarA2.i().get("searchKeywords");
            c = 3;
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            if (str3 == null || str3.length() == 0) {
                com.aliexpress.service.utils.l.a("AICART", "[RenderRequest] search scene with empty keywords, call onFailure", new Object[0]);
                pageViewModel$handleReload$2.invoke(new IllegalStateException("Search scene requires non-empty searchKeywords"));
                return;
            }
        } else {
            c = 3;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj4 = bVarA2.i().get("siteType");
        if (obj4 != null) {
            linkedHashMap.put("siteType", obj4);
        }
        if (kotlin.jvm.internal.i.a(bVarA2.l(), CartScene.ChoiceTab.INSTANCE)) {
            linkedHashMap.put("firstLoading", kotlin.jvm.internal.i.a(str, "firstRender") ? "true" : "false");
        }
        CartScene cartSceneA = eu.b.a.a(bVarA2.l());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-47406644")) {
            Object[] objArr = new Object[5];
            objArr[0] = this;
            objArr[1] = bVarA2;
            objArr[2] = cartSceneA;
            objArr[c] = str;
            objArr[4] = str2;
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-47406644", objArr);
        } else {
            kotlin.jvm.internal.i.f(cartSceneA, "abstractScene");
            JSONObject jSONObject2 = new JSONObject();
            CartScene cartSceneL2 = bVarA2.l();
            CartScene.Default r13 = CartScene.Default.INSTANCE;
            if (kotlin.jvm.internal.i.a(cartSceneL2, r13) || cartSceneA.equals(CartScene.FilterItem.INSTANCE) || kotlin.jvm.internal.i.a(bVarA2.l(), search)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                jSONObject2.put("deviceScore", Integer.valueOf(InstrumentAPI.support(iSurgeon3, "1865710897") ? ((Integer) iSurgeon3.surgeon$dispatch("1865710897", new Object[]{this})).intValue() : dh0.v.a.b()));
                jSONObject2.put("aheExperiment", Boolean.TRUE);
            }
            if (kotlin.jvm.internal.i.a(bVarA2.l(), r13)) {
                if (kotlin.jvm.internal.i.a(str, "filter")) {
                    jSONObject2.put("filterItem", str2);
                }
            } else if (cartSceneA.equals(CartScene.FilterItem.INSTANCE)) {
                if (kotlin.jvm.internal.i.a(str, "refreshCart")) {
                    jSONObject2.put("filterItem", bVarA2.d());
                } else if (kotlin.jvm.internal.i.a(str, "filter")) {
                    jSONObject2.put("filterItem", str2);
                }
            } else if (kotlin.jvm.internal.i.a(bVarA2.l(), search)) {
                Object obj5 = bVarA2.i().get("searchKeywords");
                String str4 = obj5 instanceof String ? (String) obj5 : null;
                if (str4 != null && str4.length() != 0) {
                    jSONObject2.put("keywords", str4);
                    jSONObject2.put("source", OrderSearchActivity.CLICK_CONTROL_SPM);
                }
            }
            jSONObject = jSONObject2;
        }
        if (!jSONObject.isEmpty()) {
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "bizParams.toJSONString()");
            linkedHashMap.put("bizParams", jSONString);
        }
        com.aliexpress.android.aeaicart.repo.repository.a.a.p(bVarA2.l(), linkedHashMap, new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.RenderRequestUseCase$request$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                invoke((Map<String, ? extends Object>) obj6);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1702144261")) {
                    iSurgeon4.surgeon$dispatch("-1702144261", new Object[]{this, map2});
                    return;
                }
                kotlin.jvm.internal.i.f(map2, "result");
                com.aliexpress.service.utils.l.a("AICART", "[RenderRequest] success, result keys=" + map2.keySet(), new Object[0]);
                lu.b bVarA3 = this.this$0.a();
                if (bVarA3 == null) {
                    return;
                }
                Object obj6 = map2.get("ultronContext");
                bVarA3.C(obj6 instanceof t20.a ? (t20.a) obj6 : null);
                Object obj7 = map2.get("timestamp");
                bVarA3.D(obj7 instanceof String ? (String) obj7 : null);
                bVarA3.s(false);
                bVarA3.t(false);
                bVarA3.q(com.aliexpress.android.aeaicart.repo.repository.a.a.b(bVarA3.l()));
                x.b(this.this$0);
                pageViewModel$handleReload$1.invoke();
            }
        }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.RenderRequestUseCase$request$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                invoke((Throwable) obj6);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1503642900")) {
                    iSurgeon4.surgeon$dispatch("-1503642900", new Object[]{this, th});
                    return;
                }
                kotlin.jvm.internal.i.f(th, "throwable");
                com.aliexpress.service.utils.l.c("AICART", i.a.a(th, new StringBuilder("[RenderRequest] failure: ")), new Object[0]);
                pageViewModel$handleReload$2.invoke(th);
            }
        });
    }
}
