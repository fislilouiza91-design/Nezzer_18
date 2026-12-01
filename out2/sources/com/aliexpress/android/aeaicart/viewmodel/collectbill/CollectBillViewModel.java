package com.aliexpress.android.aeaicart.viewmodel.collectbill;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillItem;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillState;
import com.aliexpress.android.aeaicart.ui.collectbill.CollectBillView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import iu.c;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CollectBillViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final q<Map<String, String>, p<? super JSONObject, ? super Map<String, ? extends Object>, l>, kv1.l<? super Exception, l>, l> a;

    @NotNull
    public final kv1.l<CollectBillState, l> b;

    @NotNull
    public final LinkedHashSet<Long> c;

    @NotNull
    public final LinkedHashMap<Long, CollectBillItem> d;

    @NotNull
    public String e;
    public boolean f;

    @NotNull
    public String g;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.viewmodel.collectbill.CollectBillViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;", "it", "Lkotlin/l;", "invoke", "(Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass2 extends Lambda implements kv1.l<CollectBillState, l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        public final void invoke(@NotNull CollectBillState collectBillState) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "691127703")) {
                iSurgeon.surgeon$dispatch("691127703", new Object[]{this, collectBillState});
            } else {
                i.f(collectBillState, "it");
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CollectBillState) obj);
            return l.a;
        }
    }

    public CollectBillViewModel(CollectBillView.AnonymousClass1 anonymousClass1) {
        AnonymousClass1 anonymousClass2 = new q<Map<String, ? extends String>, p<? super JSONObject, ? super Map<String, ? extends Object>, ? extends l>, kv1.l<? super Exception, ? extends l>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.collectbill.CollectBillViewModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((Map<String, String>) obj, (p<? super JSONObject, ? super Map<String, ? extends Object>, l>) obj2, (kv1.l<? super Exception, l>) obj3);
                return l.a;
            }

            public final void invoke(@NotNull Map<String, String> map, @NotNull p<? super JSONObject, ? super Map<String, ? extends Object>, l> pVar, @NotNull kv1.l<? super Exception, l> lVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1180560575")) {
                    iSurgeon.surgeon$dispatch("1180560575", new Object[]{this, map, pVar, lVar});
                    return;
                }
                i.f(map, "params");
                i.f(pVar, "success");
                i.f(lVar, "failure");
                c.a.f(map, pVar, lVar);
            }
        };
        i.f(anonymousClass2, "requestExecutor");
        this.a = anonymousClass2;
        this.b = anonymousClass1;
        this.c = new LinkedHashSet<>();
        this.d = new LinkedHashMap<>();
        this.e = InitSecurityBridge.BLANK_STRING;
        this.g = InitSecurityBridge.BLANK_STRING;
    }

    public static final void a(CollectBillViewModel collectBillViewModel, JSONObject jSONObject) {
        kv1.l<CollectBillState, l> lVar = collectBillViewModel.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196910072")) {
            iSurgeon.surgeon$dispatch("1196910072", new Object[]{collectBillViewModel, jSONObject});
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("result");
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("cartResult") : null;
            if (jSONObject3 == null) {
                return;
            }
            collectBillViewModel.j(jSONObject3);
            String strG = collectBillViewModel.g(jSONObject3);
            String strE = collectBillViewModel.e(jSONObject3);
            collectBillViewModel.f(jSONObject3);
            String strD = collectBillViewModel.d(jSONObject3);
            collectBillViewModel.f = true;
            Collection<CollectBillItem> collectionValues = collectBillViewModel.d.values();
            i.e(collectionValues, "cartIdAndItemMap.values");
            lVar.invoke(new CollectBillState.Success(y.i0(collectionValues), strG, strE, collectBillViewModel.g, strD));
        } catch (Exception unused) {
            lVar.invoke(new CollectBillState.Error(!collectBillViewModel.f, "parse_error"));
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573608188")) {
            iSurgeon.surgeon$dispatch("1573608188", new Object[]{this, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-417952613")) {
            iSurgeon2.surgeon$dispatch("-417952613", new Object[]{this, str});
        } else if (!w.E(str)) {
            Iterator it = w.M(str, new String[]{","}, 0, 6).iterator();
            while (it.hasNext()) {
                String string = w.X((String) it.next()).toString();
                if (string.length() > 0) {
                    try {
                        this.c.add(Long.valueOf(Long.parseLong(string)));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        c();
    }

    public final void c() {
        Map linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564341916")) {
            iSurgeon.surgeon$dispatch("564341916", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-367948828")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-367948828", new Object[]{this});
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("selectedCartItemIds", y.N(this.c, ",", (String) null, (String) null, (kv1.l) null, 62));
            if (this.e.length() > 0) {
                linkedHashMap.put("activityId", this.e);
            }
        }
        this.a.invoke(linkedHashMap, new p<JSONObject, Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.collectbill.CollectBillViewModel$executeRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (Map<String, ? extends Object>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1921988484")) {
                    iSurgeon3.surgeon$dispatch("1921988484", new Object[]{this, jSONObject, map});
                    return;
                }
                i.f(jSONObject, "result");
                i.f(map, "<anonymous parameter 1>");
                CollectBillViewModel.a(this.this$0, jSONObject);
            }
        }, new kv1.l<Exception, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.collectbill.CollectBillViewModel$executeRequest$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Exception) obj);
                return l.a;
            }

            public final void invoke(@NotNull Exception exc) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1209046776")) {
                    iSurgeon3.surgeon$dispatch("1209046776", new Object[]{this, exc});
                    return;
                }
                i.f(exc, "<anonymous parameter 0>");
                CollectBillViewModel collectBillViewModel = this.this$0;
                collectBillViewModel.b.invoke(new CollectBillState.Error(true ^ collectBillViewModel.f, "network_error"));
            }
        });
    }

    public final String d(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359958779")) {
            return (String) iSurgeon.surgeon$dispatch("1359958779", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("headerBlock");
        return (jSONObject2 == null || (string = jSONObject2.getString("activityErrorMsg")) == null) ? InitSecurityBridge.BLANK_STRING : string;
    }

    public final String e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531297967")) {
            return (String) iSurgeon.surgeon$dispatch("-531297967", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("headerBlock");
        return (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("cartPromotions")) == null || (jSONObject3 = jSONObject2.getJSONObject("ACTIVITY_PAGE")) == null || (string = jSONObject3.getString("description")) == null) ? InitSecurityBridge.BLANK_STRING : string;
    }

    public final void f(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string;
        String query;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218758644")) {
            iSurgeon.surgeon$dispatch("218758644", new Object[]{this, jSONObject});
            return;
        }
        try {
            JSONObject jSONObject4 = jSONObject.getJSONObject("headerBlock");
            if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("cartPromotions")) != null && (jSONObject3 = jSONObject2.getJSONObject("ACTIVITY_PAGE")) != null && (string = jSONObject3.getString("action")) != null && (query = new URI(string).getQuery()) != null) {
                List listM = w.M(query, new String[]{"&"}, 0, 6);
                ArrayList arrayList = new ArrayList(s.m(listM));
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    arrayList.add(w.M((String) it.next(), new String[]{"="}, 2, 2));
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    List list = (List) next;
                    if (list.size() == 2 && i.a(list.get(0), "marginPrice")) {
                        break;
                    }
                }
                List list2 = (List) next;
                String str = list2 != null ? (String) list2.get(1) : null;
                if (str != null && str.length() != 0) {
                    this.g = str;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final String g(JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79947330")) {
            return (String) iSurgeon.surgeon$dispatch("-79947330", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("priceBlock");
        if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("subTotal")) == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        String string = jSONObject2.getString("formattedLocal");
        if (string == null) {
            string = jSONObject2.getString("formatted");
        }
        return string == null ? InitSecurityBridge.BLANK_STRING : string;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1857650438") ? (String) iSurgeon.surgeon$dispatch("1857650438", new Object[]{this}) : y.N(this.c, ",", (String) null, (String) null, (kv1.l) null, 62);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762329519") ? (String) iSurgeon.surgeon$dispatch("762329519", new Object[]{this}) : this.g;
    }

    public final void j(JSONObject jSONObject) {
        JSONArray jSONArray;
        Long l;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605324473")) {
            iSurgeon.surgeon$dispatch("-605324473", new Object[]{this, jSONObject});
            return;
        }
        LinkedHashMap<Long, CollectBillItem> linkedHashMap = this.d;
        linkedHashMap.clear();
        JSONArray jSONArray2 = jSONObject.getJSONArray("storeItemsList");
        if (jSONArray2 == null) {
            return;
        }
        int size = jSONArray2.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            if (jSONObject2 != null && (jSONArray = jSONObject2.getJSONArray("itemsLists")) != null) {
                int size2 = jSONArray.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                    if (jSONObject3 != null && (l = jSONObject3.getLong("cartId")) != null) {
                        long jLongValue = l.longValue();
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("quantityInfo");
                        int intValue = jSONObject4 != null ? jSONObject4.getIntValue("amount") : 1;
                        String string = jSONObject3.getString("imageUrl");
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        String string2 = jSONObject3.getString("title");
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string3 = jSONObject3.getString("price");
                        linkedHashMap.put(l, new CollectBillItem(jLongValue, string, string2, string3 == null ? InitSecurityBridge.BLANK_STRING : string3, intValue));
                        this.c.add(l);
                    }
                }
            }
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014396135")) {
            iSurgeon.surgeon$dispatch("-2014396135", new Object[]{this});
        } else {
            if (this.c.isEmpty()) {
                return;
            }
            c();
        }
    }

    public final void l(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525501522")) {
            iSurgeon.surgeon$dispatch("525501522", new Object[]{this, str});
        } else {
            this.e = str;
        }
    }
}
