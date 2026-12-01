package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/categoryfilter/d;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String g;

    @Nullable
    public Map<String, String> i;

    @Nullable
    public CategoryFilterAppBarDelegate.AnonymousClass2 j;

    @NotNull
    public final String e = "fastCategory";

    @NotNull
    public final String f = "native";

    @NotNull
    public Object h = EmptyList.INSTANCE;

    /* JADX WARN: Code duplicated, block: B:57:0x0156  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[SYNTHETIC] */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ArrayList arrayList;
        String str;
        Map map;
        zz.a aVar;
        char c = 1;
        int i = 2;
        char c2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134507123")) {
            iSurgeon.surgeon$dispatch("-1134507123", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        jSONObject.getIntValue("versionCode");
        this.g = jSONObject.getString("attributeId");
        this.i = W0(jSONObject.getJSONObject("trace"));
        JSONArray jSONArray = jSONObject.getJSONArray("content");
        if (jSONArray == null || jSONArray.size() <= 0) {
            arrayList = EmptyList.INSTANCE;
        } else {
            IntRange intRangeE = h.e(0, jSONArray.size());
            arrayList = new ArrayList();
            d0 it = intRangeE.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(it.c());
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1759518544")) {
                    Object[] objArr = new Object[i];
                    objArr[c2] = this;
                    objArr[c] = jSONObject2;
                    aVar = (zz.a) iSurgeon2.surgeon$dispatch("-1759518544", objArr);
                } else {
                    if (jSONObject2 == null) {
                        aVar = null;
                    } else {
                        String string = jSONObject2.getString("categoryName");
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        String string2 = jSONObject2.getString("categoryImage");
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string3 = jSONObject2.getString("categoryLevel");
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string4 = jSONObject2.getString("selected");
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string5 = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("searchUrlParams");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1477573908")) {
                            jSONArray = jSONArray;
                            str = string5;
                            map = (Map) iSurgeon3.surgeon$dispatch("1477573908", new Object[]{this, jSONObject3});
                        } else {
                            jSONArray = jSONArray;
                            str = string5;
                            if (jSONObject3 == null) {
                                map = null;
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : jSONObject3.entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    Object value = entry.getValue();
                                    i.e(str2, "key");
                                    String string6 = value != null ? value.toString() : null;
                                    if (string6 == null) {
                                        string6 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    linkedHashMap.put(str2, string6);
                                }
                                map = linkedHashMap;
                            }
                        }
                        String string7 = jSONObject2.getString("displayQuery");
                        aVar = new zz.a(string, string2, string3, string4, str, map, string7 == null ? InitSecurityBridge.BLANK_STRING : string7, W0(jSONObject2.getJSONObject("trace")));
                    }
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    jSONArray = jSONArray;
                    c = 1;
                    i = 2;
                    c2 = 0;
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
                jSONArray = jSONArray;
                c = 1;
                i = 2;
                c2 = 0;
            }
        }
        this.h = arrayList;
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "187991000") ? (String) iSurgeon.surgeon$dispatch("187991000", new Object[]{this}) : this.g;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<zz.a>] */
    @NotNull
    public final List<zz.a> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-365653336") ? (List) iSurgeon.surgeon$dispatch("-365653336", new Object[]{this}) : this.h;
    }

    @Nullable
    public final Map<String, String> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804986755") ? (Map) iSurgeon.surgeon$dispatch("-804986755", new Object[]{this}) : this.i;
    }

    public final Map<String, String> W0(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098841582")) {
            return (Map) iSurgeon.surgeon$dispatch("2098841582", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        if (jSONObject2 == null) {
            return null;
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

    public final void X0(@Nullable l<? super List<zz.a>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803446434")) {
            iSurgeon.surgeon$dispatch("-1803446434", new Object[]{this, lVar});
        } else {
            this.j = (CategoryFilterAppBarDelegate.AnonymousClass2) lVar;
        }
    }

    public final void Y0(@NotNull List<zz.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143468165")) {
            iSurgeon.surgeon$dispatch("-1143468165", new Object[]{this, list});
            return;
        }
        this.h = list;
        CategoryFilterAppBarDelegate.AnonymousClass2 anonymousClass2 = this.j;
        if (anonymousClass2 != null) {
            anonymousClass2.invoke(list);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "627664145") ? iSurgeon.surgeon$dispatch("627664145", new Object[]{this}) : y0();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-967788232") ? (String) iSurgeon.surgeon$dispatch("-967788232", new Object[]{this}) : "fastCategory";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915513447") ? (String) iSurgeon.surgeon$dispatch("915513447", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "669946305") ? (String) iSurgeon.surgeon$dispatch("669946305", new Object[]{this}) : "fastCategory";
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "118154319") ? (String) iSurgeon.surgeon$dispatch("118154319", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336929362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1336929362", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof d;
    }
}
