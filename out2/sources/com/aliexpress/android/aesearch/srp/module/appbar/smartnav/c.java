package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavDisplayType;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSelectMode;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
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

    @Nullable
    public SmartNavSubType g;

    @Nullable
    public String i;

    @Nullable
    public String j;

    @Nullable
    public String l;

    @Nullable
    public SmartNavAppBarDelegate.AnonymousClass2 p;

    @NotNull
    public final String e = "smartNav";

    @NotNull
    public final String f = "native";

    @NotNull
    public SmartNavDisplayType h = SmartNavDisplayType.TEXT;

    @NotNull
    public SmartNavSelectMode k = SmartNavSelectMode.SINGLE;

    @NotNull
    public Map<String, String> m = i0.e();

    @NotNull
    public Map<String, String> n = i0.e();

    @NotNull
    public List<f00.a> o = EmptyList.INSTANCE;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartNavSubType.values().length];
            iArr[SmartNavSubType.RESEARCH_NAV.ordinal()] = 1;
            iArr[SmartNavSubType.SMART_FILTER.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fc  */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) throws NoWhenBranchMatchedException {
        EmptyList emptyList;
        f00.a aVar;
        JSONArray jSONArray;
        f00.a aVar2;
        JSONObject jSONObject2 = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373387725")) {
            iSurgeon.surgeon$dispatch("373387725", new Object[]{this, jSONObject2});
            return;
        }
        i.f(jSONObject2, "rawData");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1357168078")) {
            jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("1357168078", new Object[]{this, jSONObject2});
        } else {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject3 == null) {
                jSONObject3 = jSONObject2.getJSONObject("content");
            }
            if (jSONObject3 != null) {
                jSONObject2 = jSONObject3;
            }
        }
        this.g = SmartNavSubType.INSTANCE.a(jSONObject2.getString("subType"));
        this.h = SmartNavDisplayType.INSTANCE.a(jSONObject2.getString("displayType"));
        this.i = jSONObject2.getString("filterType");
        this.j = jSONObject2.getString("paramName");
        this.k = SmartNavSelectMode.INSTANCE.a(jSONObject2.getString("selectMode"));
        this.l = jSONObject2.getString("multiValSep");
        this.m = d1(jSONObject2.getJSONObject("commonUrlParams"));
        Map<String, String> mapD1 = d1(jSONObject2.getJSONObject("pageUtLogMap"));
        if (mapD1.isEmpty()) {
            mapD1 = d1(jSONObject2.getJSONObject("blockUtLogMap"));
        }
        this.n = mapD1;
        SmartNavSubType smartNavSubType = this.g;
        int i = smartNavSubType == null ? -1 : a.a[smartNavSubType.ordinal()];
        if (i == -1) {
            emptyList = EmptyList.INSTANCE;
        } else if (i == 1) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-524958035")) {
                emptyList = (List) iSurgeon3.surgeon$dispatch("-524958035", new Object[]{this, jSONObject2});
            } else {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("terms");
                if (jSONArray2 == null) {
                    emptyList = EmptyList.INSTANCE;
                } else {
                    EmptyList arrayList = new ArrayList();
                    int size = jSONArray2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "409657396")) {
                            aVar = (f00.a) iSurgeon4.surgeon$dispatch("409657396", new Object[]{this, jSONObject4});
                        } else if (jSONObject4 != null) {
                            String string = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                            String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
                            if (w.E(str)) {
                                aVar = null;
                            } else {
                                Map<String, String> mapD2 = d1(jSONObject4.getJSONObject("actionPayload"));
                                SmartNavDisplayType.Companion companion = SmartNavDisplayType.INSTANCE;
                                String string2 = jSONObject4.getString("displayType");
                                if (string2 == null) {
                                    string2 = this.h.getProtocolValue();
                                }
                                aVar = new f00.a(str, companion.a(string2), jSONObject4.getString("imageUrl"), mapD2, e1(jSONObject4), f1(jSONObject4), null, false);
                            }
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            arrayList.add(aVar);
                        }
                    }
                    emptyList = arrayList;
                }
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "696743110")) {
                emptyList = (List) iSurgeon5.surgeon$dispatch("696743110", new Object[]{this, jSONObject2});
            } else if (this.j == null || (jSONArray = jSONObject2.getJSONArray("terms")) == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                EmptyList arrayList2 = new ArrayList();
                int size2 = jSONArray.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1369180019")) {
                        aVar2 = (f00.a) iSurgeon6.surgeon$dispatch("-1369180019", new Object[]{this, jSONObject5});
                    } else if (jSONObject5 != null) {
                        String string3 = jSONObject5.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                        String str2 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
                        String string4 = jSONObject5.getString("selectedValue");
                        String str3 = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
                        if (w.E(str2) || w.E(str3)) {
                            aVar2 = null;
                        } else {
                            SmartNavDisplayType.Companion companion2 = SmartNavDisplayType.INSTANCE;
                            String string5 = jSONObject5.getString("displayType");
                            if (string5 == null) {
                                string5 = this.h.getProtocolValue();
                            }
                            aVar2 = new f00.a(str2, companion2.a(string5), jSONObject5.getString("imageUrl"), d1(jSONObject5.getJSONObject("actionPayload")), e1(jSONObject5), f1(jSONObject5), str3, jSONObject5.getBooleanValue("selected"));
                        }
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        arrayList2.add(aVar2);
                    }
                }
                emptyList = arrayList2;
            }
        }
        this.o = emptyList;
    }

    @NotNull
    public final Map<String, String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919098294") ? (Map) iSurgeon.surgeon$dispatch("-1919098294", new Object[]{this}) : this.m;
    }

    @NotNull
    public final SmartNavDisplayType U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-786144097") ? (SmartNavDisplayType) iSurgeon.surgeon$dispatch("-786144097", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393090969") ? (String) iSurgeon.surgeon$dispatch("-393090969", new Object[]{this}) : this.i;
    }

    @NotNull
    public final List<f00.a> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-198146968") ? (List) iSurgeon.surgeon$dispatch("-198146968", new Object[]{this}) : this.o;
    }

    @NotNull
    public final Map<String, String> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322455613") ? (Map) iSurgeon.surgeon$dispatch("1322455613", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385322153") ? (String) iSurgeon.surgeon$dispatch("-385322153", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742187911") ? (String) iSurgeon.surgeon$dispatch("-742187911", new Object[]{this}) : this.j;
    }

    @NotNull
    public final SmartNavSelectMode a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24061317") ? (SmartNavSelectMode) iSurgeon.surgeon$dispatch("24061317", new Object[]{this}) : this.k;
    }

    @Nullable
    public final SmartNavSubType b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1637532767") ? (SmartNavSubType) iSurgeon.surgeon$dispatch("1637532767", new Object[]{this}) : this.g;
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957357395")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("957357395", new Object[]{this})).booleanValue();
        }
        return (this.g == null || this.o.isEmpty()) ? false : true;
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
            this.p = (SmartNavAppBarDelegate.AnonymousClass2) lVar;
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
        return InstrumentAPI.support(iSurgeon, "46219815") ? (String) iSurgeon.surgeon$dispatch("46219815", new Object[]{this}) : this.f;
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
        return InstrumentAPI.support(iSurgeon, "-1060144497") ? (String) iSurgeon.surgeon$dispatch("-1060144497", new Object[]{this}) : this.e;
    }

    public final void h1(@NotNull List<f00.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627053765")) {
            iSurgeon.surgeon$dispatch("-1627053765", new Object[]{this, list});
            return;
        }
        i.f(list, "newItems");
        this.o = list;
        SmartNavAppBarDelegate.AnonymousClass2 anonymousClass2 = this.p;
        if (anonymousClass2 != null) {
            anonymousClass2.invoke(list);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983978642")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("983978642", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof c;
    }
}
