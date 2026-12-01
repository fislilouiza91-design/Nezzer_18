package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$1;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$3;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void b(b bVar) {
        Object next;
        Object next2;
        Map map;
        JSONObject fields;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957856666")) {
            iSurgeon.surgeon$dispatch("1957856666", new Object[]{bVar});
            return;
        }
        lu.b bVarA = bVar.a();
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
            Iterator it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IGalaxyComponent) next).getType(), "app_cart_head_filter_tab_component_ahe"));
            IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) next;
            Object obj = (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.get("cartHeadFilterItemList");
            List list = obj instanceof List ? (List) obj : null;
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
            Map map2 = next2 instanceof Map ? (Map) next2 : null;
            Object obj2 = map2 != null ? map2.get("filterItem") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1669627649")) {
                iSurgeon2.surgeon$dispatch("-1669627649", new Object[]{bVar, bVarA, str});
            } else {
                bVarA.r(str);
                bVarA.A((str == null || str.length() == 0) ? CartScene.Default.INSTANCE : CartScene.INSTANCE.a("filterItem_".concat(str)));
            }
        }
    }

    public final void c(@Nullable Map map, @Nullable PageViewModel$handleAsync$1 pageViewModel$handleAsync$1, @NotNull final PageViewModel$handleAsync$2 pageViewModel$handleAsync$2, @NotNull final PageViewModel$handleAsync$3 pageViewModel$handleAsync$3) {
        lu.b bVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242075034")) {
            iSurgeon.surgeon$dispatch("242075034", new Object[]{this, map, pageViewModel$handleAsync$1, pageViewModel$handleAsync$2, pageViewModel$handleAsync$3});
            return;
        }
        if (map == null || (bVarA = a()) == null) {
            return;
        }
        Object obj = map.get("asyncObject");
        IGalaxyComponent iGalaxyComponent = obj instanceof IGalaxyComponent ? (IGalaxyComponent) obj : null;
        Object objE = map.get("asyncParam");
        if (objE == null) {
            objE = i0.e();
        }
        Object obj2 = map.get("trigger");
        String str = obj2 instanceof String ? (String) obj2 : null;
        StringBuilder sb = new StringBuilder("[AsyncUseCase] component=");
        com.lazada.msg.ui.component.translationpanel.i.b(sb, iGalaxyComponent != null ? iGalaxyComponent.getCompName() : null, ", trigger=", str, ", asyncParam=");
        sb.append(objE);
        sb.append(", scene=");
        sb.append(bVarA.l());
        com.aliexpress.service.utils.l.a("AICART", sb.toString(), new Object[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("asyncParam", objE);
        Object obj3 = bVarA.i().get("siteType");
        if (obj3 != null) {
            linkedHashMap.put("siteType", obj3);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aheExperiment", Boolean.TRUE);
        jSONObject.put("deviceScore", Integer.valueOf(dh0.v.a.b()));
        Object obj4 = map.get("addSourceChannel");
        if (obj4 != null) {
            jSONObject.put("addSourceChannel", obj4);
        }
        String jSONString = jSONObject.toJSONString();
        kotlin.jvm.internal.i.e(jSONString, "bizParams.toJSONString()");
        linkedHashMap.put("bizParams", jSONString);
        if (kotlin.jvm.internal.i.a(str, "loadMore")) {
            linkedHashMap.put("nextPage", "true");
        }
        com.aliexpress.android.aeaicart.repo.repository.a.a.f(bVarA.l(), iGalaxyComponent, linkedHashMap, pageViewModel$handleAsync$1, new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.AsyncUseCase$request$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                invoke((Map<String, ? extends Object>) obj5);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "714404985")) {
                    iSurgeon2.surgeon$dispatch("714404985", new Object[]{this, map2});
                    return;
                }
                kotlin.jvm.internal.i.f(map2, "result");
                lu.b bVarA2 = this.this$0.a();
                if (bVarA2 == null) {
                    return;
                }
                Object obj5 = map2.get("ultronContext");
                bVarA2.C(obj5 instanceof t20.a ? (t20.a) obj5 : null);
                Object obj6 = map2.get("timestamp");
                bVarA2.D(obj6 instanceof String ? (String) obj6 : null);
                bVarA2.s(false);
                b.b(this.this$0);
                pageViewModel$handleAsync$2.invoke(map2);
            }
        }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.AsyncUseCase$request$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                invoke((Throwable) obj5);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2024717846")) {
                    iSurgeon2.surgeon$dispatch("-2024717846", new Object[]{this, th});
                    return;
                }
                kotlin.jvm.internal.i.f(th, "throwable");
                com.aliexpress.service.utils.l.b("AICART", i.a.a(th, new StringBuilder("[AsyncUseCase] failure: ")), th, new Object[0]);
                pageViewModel$handleAsync$3.invoke(th);
            }
        });
    }
}
