package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$reportGrowthFirstScreen$1;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;

    @NotNull
    public final LinkedHashSet c;

    public s(@NotNull lu.b bVar) {
        super(bVar);
        this.c = new LinkedHashSet();
    }

    public final String b(String str, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108375693")) {
            return (String) iSurgeon.surgeon$dispatch("-1108375693", new Object[]{this, arrayList, str});
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.add((String) it.next());
        }
        kotlin.l lVar = kotlin.l.a;
        jSONObject.put("cartList", jSONArray);
        jSONObject.put("triggerEventTag", str);
        return "aecmd://app/poplist/updaterequest?bizCode=appCart&positionSign=appCartPopxRealTime&positionExtKey=cartParam&cartExtParam=" + URLEncoder.encode(jSONObject.toJSONString(), "UTF-8");
    }

    public final List<Pair<String, String>> c(List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363532525")) {
            return (List) iSurgeon.surgeon$dispatch("1363532525", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ProductAHEFloorViewModel) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JSONObject fields = ((ProductAHEFloorViewModel) it.next()).getComponent().getFields();
            Pair pair = null;
            if (fields != null) {
                JSONObject jSONObject = fields.getJSONObject("productExtend");
                String string = jSONObject != null ? jSONObject.getString("productExtInfo") : null;
                if (string != null && string.length() != 0) {
                    JSONObject jSONObject2 = fields.getJSONObject("itemView");
                    String string2 = jSONObject2 != null ? jSONObject2.getString("cartId") : null;
                    if (string2 != null) {
                        pair = new Pair(string2, string);
                    }
                }
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    public final boolean d() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337373212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1337373212", new Object[]{this})).booleanValue();
        }
        lu.b bVarA = a();
        if (bVarA == null) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-652612548")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-652612548", new Object[]{this, bVarA})).booleanValue();
        } else if (kotlin.jvm.internal.i.a(bVarA.i().get("from"), "tab")) {
            zBooleanValue = true;
        } else {
            Object obj = bVarA.i().get("enterShopCartFromHomeTab");
            if (kotlin.jvm.internal.i.a(obj, Boolean.TRUE) || kotlin.jvm.internal.i.a(obj, "true")) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
        }
        return zBooleanValue && kotlin.jvm.internal.i.a(bVarA.l(), CartScene.Default.INSTANCE);
    }

    public final void e(@NotNull List list, @NotNull PageViewModel$handleAsync$2.AnonymousClass1 anonymousClass1) {
        LinkedHashSet linkedHashSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685189051")) {
            iSurgeon.surgeon$dispatch("685189051", new Object[]{this, list, anonymousClass1});
            return;
        }
        kotlin.jvm.internal.i.f(list, "floorList");
        if (d()) {
            List<Pair<String, String>> listC = c(list);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedHashSet = this.c;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (!linkedHashSet.contains(((Pair) next).getFirst())) {
                    arrayList.add(next);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Pair) it2.next()).getSecond());
            }
            anonymousClass1.invoke(b("cart_refresh", arrayList2));
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList3.add((String) ((Pair) it3.next()).getFirst());
            }
            linkedHashSet.addAll(arrayList3);
        }
    }

    public final void f(@NotNull List list, @NotNull PageViewModel$reportGrowthFirstScreen$1 pageViewModel$reportGrowthFirstScreen$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787737632")) {
            iSurgeon.surgeon$dispatch("1787737632", new Object[]{this, list, pageViewModel$reportGrowthFirstScreen$1});
            return;
        }
        kotlin.jvm.internal.i.f(list, "floorList");
        if (!this.b && d()) {
            List<Pair<String, String>> listC = c(list);
            if (listC.isEmpty()) {
                return;
            }
            this.b = true;
            List<Pair<String, String>> list2 = listC;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getSecond());
            }
            pageViewModel$reportGrowthFirstScreen$1.invoke(b("cart_review", arrayList));
            LinkedHashSet linkedHashSet = this.c;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Pair) it2.next()).getFirst());
            }
            linkedHashSet.addAll(arrayList2);
        }
    }
}
