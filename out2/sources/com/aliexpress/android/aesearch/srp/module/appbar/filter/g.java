package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.types.RapidFilterDisplayType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/g;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class g extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "searchRapidFilters";

    @NotNull
    public final String f = "native";

    @NotNull
    public Object g = EmptyList.INSTANCE;

    @NotNull
    public Map<String, String> h = i0.e();
    public int i = -1;
    public boolean j;

    /* JADX WARN: Code duplicated, block: B:102:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        Map<String, String> mapE;
        String str;
        ArrayList arrayList;
        d00.a aVar;
        Iterator it;
        String str2;
        d00.b bVar;
        char c = 1;
        int i = 2;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30719225")) {
            iSurgeon.surgeon$dispatch("-30719225", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        String str3 = "content";
        JSONArray jSONArray = jSONObject.getJSONArray("content");
        if (jSONArray == null || (jSONObject2 = jSONObject.getJSONObject("style")) == null) {
            return;
        }
        jSONObject2.getString("tItemType");
        IntRange intRangeE = h.e(0, jSONArray.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = intRangeE.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            String str4 = InitSecurityBridge.BLANK_STRING;
            if (!zHasNext) {
                break;
            }
            JSONObject jSONObject3 = jSONArray.getJSONObject(((d0) it2).c());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1257933922")) {
                Object[] objArr = new Object[i];
                objArr[i2] = this;
                objArr[c] = jSONObject3;
                aVar = (d00.a) iSurgeon2.surgeon$dispatch("-1257933922", objArr);
            } else {
                if (jSONObject3 == null) {
                    aVar = null;
                } else {
                    JSONArray jSONArray2 = jSONObject3.getJSONArray(str3);
                    if (jSONArray2 != null) {
                        IntRange intRangeE2 = h.e(i2, jSONArray2.size());
                        arrayList = new ArrayList();
                        d0 it3 = intRangeE2.iterator();
                        while (it3.hasNext()) {
                            JSONObject jSONObject4 = jSONArray2.getJSONObject(it3.c());
                            String str5 = str3;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            JSONArray jSONArray3 = jSONArray;
                            if (InstrumentAPI.support(iSurgeon3, "166322052")) {
                                it = it2;
                                str2 = str4;
                                bVar = (d00.b) iSurgeon3.surgeon$dispatch("166322052", new Object[]{this, jSONObject4});
                            } else {
                                it = it2;
                                str2 = str4;
                                if (jSONObject4 == null) {
                                    bVar = null;
                                } else {
                                    RapidFilterDisplayType rapidFilterDisplayTypeA = RapidFilterDisplayType.INSTANCE.a(jSONObject4.getString("displayType"));
                                    String string = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                                    String str6 = string == null ? str2 : string;
                                    String string2 = jSONObject4.getString("selectedValue");
                                    String str7 = string2 == null ? str2 : string2;
                                    boolean zA = i.a(jSONObject4.getString("selected"), "true");
                                    String string3 = jSONObject4.getString("imageUrl");
                                    String str8 = string3 == null ? str2 : string3;
                                    String string4 = jSONObject4.getString("imageUrlSelected");
                                    String str9 = string4 == null ? str2 : string4;
                                    String string5 = jSONObject4.getString("imageHeight");
                                    String str10 = string5 == null ? str2 : string5;
                                    String string6 = jSONObject4.getString("imageWidth");
                                    bVar = new d00.b(rapidFilterDisplayTypeA, str6, str7, zA, str8, str9, str10, string6 == null ? str2 : string6, c1(jSONObject4.getJSONObject("trace")), b1(jSONObject4.getJSONObject("searchUrlParams")));
                                }
                            }
                            if (bVar != null) {
                                arrayList.add(bVar);
                            }
                            str4 = str2;
                            str3 = str5;
                            jSONArray = jSONArray3;
                            it2 = it;
                        }
                        str3 = str3;
                        jSONArray = jSONArray;
                        it2 = it2;
                        str = str4;
                    } else {
                        str3 = str3;
                        jSONArray = jSONArray;
                        it2 = it2;
                        str = InitSecurityBridge.BLANK_STRING;
                        arrayList = EmptyList.INSTANCE;
                    }
                    ArrayList arrayList3 = arrayList;
                    String string7 = jSONObject3.getString("type");
                    if (string7 == null) {
                        string7 = str;
                    }
                    String string8 = jSONObject3.getString("title");
                    if (string8 == null) {
                        string8 = str;
                    }
                    String string9 = jSONObject3.getString("paramName");
                    String str11 = string9 == null ? str : string9;
                    boolean zA2 = i.a(jSONObject3.getString("rapidTiling"), "true");
                    boolean zA3 = i.a(jSONObject3.getString("refineTiling"), "true");
                    boolean zA4 = i.a(jSONObject3.getString("existSelectedValue"), "true");
                    d00.c cVarC1 = c1(jSONObject3.getJSONObject("trace"));
                    String string10 = jSONObject3.getString("tItemType");
                    aVar = new d00.a(string7, string8, str11, zA2, zA3, zA4, arrayList3, cVarC1, string10 == null ? str : string10, jSONObject3, b1(jSONObject3.getJSONObject("searchUrlParams")));
                }
                if (aVar != null) {
                    arrayList2.add(aVar);
                }
                str3 = str3;
                jSONArray = jSONArray;
                it2 = it2;
                c = 1;
                i = 2;
                i2 = 0;
            }
            if (aVar != null) {
                arrayList2.add(aVar);
            }
            str3 = str3;
            jSONArray = jSONArray;
            it2 = it2;
            c = 1;
            i = 2;
            i2 = 0;
        }
        this.g = arrayList2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1293141688")) {
            mapE = (Map) iSurgeon4.surgeon$dispatch("1293141688", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject5 = jSONObject.getJSONObject("utLogMap");
            if (jSONObject5 == null) {
                mapE = i0.e();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : jSONObject5.entrySet()) {
                    String str12 = (String) entry.getKey();
                    Object value = entry.getValue();
                    i.e(str12, "key");
                    String string11 = value != null ? value.toString() : null;
                    if (string11 == null) {
                        string11 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put(str12, string11);
                }
                mapE = linkedHashMap;
            }
        }
        this.h = mapE;
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596475360")) {
            iSurgeon.surgeon$dispatch("-596475360", new Object[]{this});
        } else {
            this.j = false;
        }
    }

    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821592771")) {
            iSurgeon.surgeon$dispatch("-821592771", new Object[]{this});
        } else {
            this.i = -1;
        }
    }

    @NotNull
    public final Map<String, String> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1416093441") ? (Map) iSurgeon.surgeon$dispatch("-1416093441", new Object[]{this}) : this.h;
    }

    public final int W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1221142451") ? ((Integer) iSurgeon.surgeon$dispatch("1221142451", new Object[]{this})).intValue() : this.i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<d00.a>] */
    @NotNull
    public final List<d00.a> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-814868631") ? (List) iSurgeon.surgeon$dispatch("-814868631", new Object[]{this}) : this.g;
    }

    @NotNull
    public final Map<String, String> Y0() {
        JSONObject jSONObjectE;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911880448")) {
            return (Map) iSurgeon.surgeon$dispatch("1911880448", new Object[]{this});
        }
        fy.a aVarO0 = O0();
        JSONObject jSONObject2 = (aVarO0 == null || (jSONObjectE = aVarO0.e()) == null || (jSONObject = jSONObjectE.getJSONObject("trace")) == null) ? null : jSONObject.getJSONObject("utLogMap");
        if (jSONObject2 == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : jSONObject2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            i.e(str, "key");
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put(str, string);
        }
        return linkedHashMap;
    }

    public final int Z0() {
        JSONObject jSONObjectE;
        String string;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47644216")) {
            return ((Integer) iSurgeon.surgeon$dispatch("47644216", new Object[]{this})).intValue();
        }
        fy.a aVarO0 = O0();
        if (aVarO0 == null || (jSONObjectE = aVarO0.e()) == null || (string = jSONObjectE.getString("selectedFilterCount")) == null || (numH = s.h(string)) == null) {
            return 0;
        }
        return numH.intValue();
    }

    public final boolean a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-900415090") ? ((Boolean) iSurgeon.surgeon$dispatch("-900415090", new Object[]{this})).booleanValue() : this.j;
    }

    public final Map<String, String> b1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601778844")) {
            return (Map) iSurgeon.surgeon$dispatch("1601778844", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            i.e(str, "key");
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put(str, string);
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public final d00.c c1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111381702")) {
            return (d00.c) iSurgeon.surgeon$dispatch("-2111381702", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        if (jSONObject2 == null) {
            return new d00.c(0);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : jSONObject2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            i.e(str, "key");
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put(str, string);
        }
        return new d00.c(linkedHashMap);
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1273616285")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1273616285", new Object[]{this})).booleanValue();
        }
        boolean z = true ^ this.j;
        this.j = z;
        return z;
    }

    public final boolean e1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492041230")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1492041230", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (this.i == i) {
            U0();
            return false;
        }
        this.i = i;
        return true;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "96132491") ? iSurgeon.surgeon$dispatch("96132491", new Object[]{this}) : y0();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106527998") ? (String) iSurgeon.surgeon$dispatch("106527998", new Object[]{this}) : "searchRapidFilters";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1989829677") ? (String) iSurgeon.surgeon$dispatch("1989829677", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1744262535") ? (String) iSurgeon.surgeon$dispatch("1744262535", new Object[]{this}) : "searchRapidFilters";
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-937780919") ? (String) iSurgeon.surgeon$dispatch("-937780919", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615836724")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1615836724", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof g;
    }
}
