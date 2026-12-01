package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavDisplayType;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSelectMode;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/c;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public SmartNavSubType f19687g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f19689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f19690j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f19692l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public SmartNavAppBarDelegate.AnonymousClass2 f19696p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f19685e = "smartNav";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f19686f = "native";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public SmartNavDisplayType f19688h = SmartNavDisplayType.TEXT;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public SmartNavSelectMode f19691k = SmartNavSelectMode.SINGLE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public Map<String, String> f19693m = i0.e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public Map<String, String> f19694n = i0.e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public List<f00.a> f19695o = EmptyList.INSTANCE;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19697a;

        static {
            int[] iArr = new int[SmartNavSubType.values().length];
            iArr[SmartNavSubType.RESEARCH_NAV.ordinal()] = 1;
            iArr[SmartNavSubType.SMART_FILTER.ordinal()] = 2;
            f19697a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fc  */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        List list;
        f00.a aVar;
        JSONArray jSONArray;
        f00.a aVar2;
        JSONObject rawData = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373387725")) {
            iSurgeon.surgeon$dispatch("373387725", new Object[]{this, rawData});
            return;
        }
        i.f(rawData, "rawData");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1357168078")) {
            rawData = (JSONObject) iSurgeon2.surgeon$dispatch("1357168078", new Object[]{this, rawData});
        } else {
            JSONObject jSONObject2 = rawData.getJSONObject("data");
            if (jSONObject2 == null) {
                jSONObject2 = rawData.getJSONObject("content");
            }
            if (jSONObject2 != null) {
                rawData = jSONObject2;
            }
        }
        this.f19687g = SmartNavSubType.INSTANCE.a(rawData.getString("subType"));
        this.f19688h = SmartNavDisplayType.INSTANCE.a(rawData.getString("displayType"));
        this.f19689i = rawData.getString("filterType");
        this.f19690j = rawData.getString("paramName");
        this.f19691k = SmartNavSelectMode.INSTANCE.a(rawData.getString("selectMode"));
        this.f19692l = rawData.getString("multiValSep");
        this.f19693m = d1(rawData.getJSONObject("commonUrlParams"));
        Map<String, String> mapD1 = d1(rawData.getJSONObject("pageUtLogMap"));
        if (mapD1.isEmpty()) {
            mapD1 = d1(rawData.getJSONObject("blockUtLogMap"));
        }
        this.f19694n = mapD1;
        SmartNavSubType smartNavSubType = this.f19687g;
        int i12 = smartNavSubType == null ? -1 : a.f19697a[smartNavSubType.ordinal()];
        if (i12 == -1) {
            list = EmptyList.INSTANCE;
        } else if (i12 == 1) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-524958035")) {
                list = (List) iSurgeon3.surgeon$dispatch("-524958035", new Object[]{this, rawData});
            } else {
                JSONArray jSONArray2 = rawData.getJSONArray("terms");
                if (jSONArray2 == null) {
                    list = EmptyList.INSTANCE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int size = jSONArray2.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i13);
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "409657396")) {
                            aVar = (f00.a) iSurgeon4.surgeon$dispatch("409657396", new Object[]{this, jSONObject3});
                        } else if (jSONObject3 != null) {
                            String string = jSONObject3.getString("text");
                            String str = string == null ? "" : string;
                            if (w.E(str)) {
                                aVar = null;
                            } else {
                                Map<String, String> mapD2 = d1(jSONObject3.getJSONObject("actionPayload"));
                                SmartNavDisplayType.Companion companion = SmartNavDisplayType.INSTANCE;
                                String string2 = jSONObject3.getString("displayType");
                                if (string2 == null) {
                                    string2 = this.f19688h.getProtocolValue();
                                }
                                aVar = new f00.a(str, companion.a(string2), jSONObject3.getString("imageUrl"), mapD2, e1(jSONObject3), f1(jSONObject3), null, false);
                            }
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            arrayList.add(aVar);
                        }
                    }
                    list = arrayList;
                }
            }
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "696743110")) {
                list = (List) iSurgeon5.surgeon$dispatch("696743110", new Object[]{this, rawData});
            } else if (this.f19690j == null || (jSONArray = rawData.getJSONArray("terms")) == null) {
                list = EmptyList.INSTANCE;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int size2 = jSONArray.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    JSONObject jSONObject4 = jSONArray.getJSONObject(i14);
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1369180019")) {
                        aVar2 = (f00.a) iSurgeon6.surgeon$dispatch("-1369180019", new Object[]{this, jSONObject4});
                    } else if (jSONObject4 != null) {
                        String string3 = jSONObject4.getString("text");
                        String str2 = string3 == null ? "" : string3;
                        String string4 = jSONObject4.getString("selectedValue");
                        String str3 = string4 == null ? "" : string4;
                        if (w.E(str2) || w.E(str3)) {
                            aVar2 = null;
                        } else {
                            SmartNavDisplayType.Companion companion2 = SmartNavDisplayType.INSTANCE;
                            String string5 = jSONObject4.getString("displayType");
                            if (string5 == null) {
                                string5 = this.f19688h.getProtocolValue();
                            }
                            aVar2 = new f00.a(str2, companion2.a(string5), jSONObject4.getString("imageUrl"), d1(jSONObject4.getJSONObject("actionPayload")), e1(jSONObject4), f1(jSONObject4), str3, jSONObject4.getBooleanValue(AHETabItemWidgetNode.TYPE_SELECTED));
                        }
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        arrayList2.add(aVar2);
                    }
                }
                list = arrayList2;
            }
        }
        this.f19695o = list;
    }

    @NotNull
    public final Map<String, String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919098294") ? (Map) iSurgeon.surgeon$dispatch("-1919098294", new Object[]{this}) : this.f19693m;
    }

    @NotNull
    public final SmartNavDisplayType U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-786144097") ? (SmartNavDisplayType) iSurgeon.surgeon$dispatch("-786144097", new Object[]{this}) : this.f19688h;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393090969") ? (String) iSurgeon.surgeon$dispatch("-393090969", new Object[]{this}) : this.f19689i;
    }

    @NotNull
    public final List<f00.a> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-198146968") ? (List) iSurgeon.surgeon$dispatch("-198146968", new Object[]{this}) : this.f19695o;
    }

    @NotNull
    public final Map<String, String> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322455613") ? (Map) iSurgeon.surgeon$dispatch("1322455613", new Object[]{this}) : this.f19694n;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385322153") ? (String) iSurgeon.surgeon$dispatch("-385322153", new Object[]{this}) : this.f19692l;
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742187911") ? (String) iSurgeon.surgeon$dispatch("-742187911", new Object[]{this}) : this.f19690j;
    }

    @NotNull
    public final SmartNavSelectMode a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24061317") ? (SmartNavSelectMode) iSurgeon.surgeon$dispatch("24061317", new Object[]{this}) : this.f19691k;
    }

    @Nullable
    public final SmartNavSubType b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1637532767") ? (SmartNavSubType) iSurgeon.surgeon$dispatch("1637532767", new Object[]{this}) : this.f19687g;
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957357395")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("957357395", new Object[]{this})).booleanValue();
        }
        return (this.f19687g == null || this.f19695o.isEmpty()) ? false : true;
    }

    public final Map<String, String> d1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219846444")) {
            return (Map) iSurgeon.surgeon$dispatch("-1219846444", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            i.e(key, "key");
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        return linkedHashMap;
    }

    public final Map<String, String> e1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101378402")) {
            return (Map) iSurgeon.surgeon$dispatch("-1101378402", new Object[]{this, jSONObject});
        }
        Map<String, String> mapD1 = d1(jSONObject.getJSONObject("searchUrlParams"));
        return !mapD1.isEmpty() ? mapD1 : d1(jSONObject.getJSONObject("termUrlParams"));
    }

    public final Map<String, String> f1(JSONObject jSONObject) {
        Map<String, String> mapD1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734733358")) {
            return (Map) iSurgeon.surgeon$dispatch("1734733358", new Object[]{this, jSONObject});
        }
        Map<String, String> mapD2 = d1(jSONObject.getJSONObject("termUtLogMap"));
        if (!mapD2.isEmpty()) {
            return mapD2;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("utLogMap");
        return (jSONObject2 == null || (mapD1 = d1(jSONObject2)) == null) ? i0.e() : mapD1;
    }

    public final void g1(@Nullable l<? super List<f00.a>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898899170")) {
            iSurgeon.surgeon$dispatch("-1898899170", new Object[]{this, lVar});
        } else {
            this.f19696p = (SmartNavAppBarDelegate.AnonymousClass2) lVar;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1525394257") ? iSurgeon.surgeon$dispatch("1525394257", new Object[]{this}) : y0();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837081864") ? (String) iSurgeon.surgeon$dispatch("-1837081864", new Object[]{this}) : "smartNav";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "46219815") ? (String) iSurgeon.surgeon$dispatch("46219815", new Object[]{this}) : this.f19686f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-199347327") ? (String) iSurgeon.surgeon$dispatch("-199347327", new Object[]{this}) : "smartNav";
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1060144497") ? (String) iSurgeon.surgeon$dispatch("-1060144497", new Object[]{this}) : this.f19685e;
    }

    public final void h1(@NotNull List<f00.a> newItems) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627053765")) {
            iSurgeon.surgeon$dispatch("-1627053765", new Object[]{this, newItems});
            return;
        }
        i.f(newItems, "newItems");
        this.f19695o = newItems;
        SmartNavAppBarDelegate.AnonymousClass2 anonymousClass2 = this.f19696p;
        if (anonymousClass2 != null) {
            anonymousClass2.invoke(newItems);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983978642")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("983978642", new Object[]{this, other})).booleanValue();
        }
        i.f(other, "other");
        return other instanceof c;
    }
}
