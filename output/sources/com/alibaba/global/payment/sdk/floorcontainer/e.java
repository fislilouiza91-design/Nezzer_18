package com.alibaba.global.payment.sdk.floorcontainer;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronData.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1#2:47\n1#2:58\n1603#3,9:48\n1855#3:57\n1856#3:59\n1612#3:60\n*S KotlinDebug\n*F\n+ 1 UltronData.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronData\n*L\n40#1:58\n40#1:48,9\n40#1:57\n40#1:59\n40#1:60\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<hk.a> f13182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final List<DynamicTemplate> f13183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final IDMComponent f13184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final ArrayList f13185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final JSONObject f13186m;

    public /* synthetic */ e(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, IDMComponent iDMComponent) {
        this(list, list2, list3, list4, list5, list6, list7, list8, list9, list10, iDMComponent, null, null);
    }

    @NotNull
    public final List<hk.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797970236") ? (List) iSurgeon.surgeon$dispatch("797970236", new Object[]{this}) : this.f13178e;
    }

    @Nullable
    public final List<AHETemplateItem> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924206802")) {
            return (List) iSurgeon.surgeon$dispatch("1924206802", new Object[]{this});
        }
        List<DynamicTemplate> list = this.f13183j;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicTemplate dynamicTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(dynamicTemplate.containerType, "ahe") ? lt.b.f61359a.a(dynamicTemplate) : null;
            if (aHETemplateItemA != null) {
                arrayList.add(aHETemplateItemA);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<hk.a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638327813")) {
            return (List) iSurgeon.surgeon$dispatch("-638327813", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f13174a);
        arrayList.addAll(this.f13175b);
        arrayList.addAll(this.f13176c);
        arrayList.addAll(this.f13177d);
        arrayList.addAll(this.f13178e);
        arrayList.addAll(this.f13179f);
        arrayList.addAll(this.f13180g);
        arrayList.addAll(this.f13181h);
        arrayList.addAll(this.f13182i);
        ArrayList arrayList2 = this.f13185l;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    @NotNull
    public final List<hk.a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833241304") ? (List) iSurgeon.surgeon$dispatch("-833241304", new Object[]{this}) : this.f13175b;
    }

    @NotNull
    public final List<hk.a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "952095941") ? (List) iSurgeon.surgeon$dispatch("952095941", new Object[]{this}) : this.f13180g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008134314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2008134314", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (i.a(this.f13174a, eVar.f13174a) && i.a(this.f13175b, eVar.f13175b) && i.a(this.f13176c, eVar.f13176c) && i.a(this.f13177d, eVar.f13177d) && i.a(this.f13178e, eVar.f13178e) && i.a(this.f13179f, eVar.f13179f) && i.a(this.f13180g, eVar.f13180g) && i.a(this.f13181h, eVar.f13181h) && i.a(this.f13182i, eVar.f13182i) && i.a(this.f13183j, eVar.f13183j) && i.a(this.f13184k, eVar.f13184k) && i.a(this.f13185l, eVar.f13185l) && i.a(this.f13186m, eVar.f13186m)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final List<hk.a> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426523354") ? (List) iSurgeon.surgeon$dispatch("426523354", new Object[]{this}) : this.f13185l;
    }

    @NotNull
    public final List<hk.a> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1996653343") ? (List) iSurgeon.surgeon$dispatch("-1996653343", new Object[]{this}) : this.f13176c;
    }

    @NotNull
    public final List<hk.a> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-796030893") ? (List) iSurgeon.surgeon$dispatch("-796030893", new Object[]{this}) : this.f13174a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201951475")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1201951475", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.f13174a.hashCode() * 31, 31, this.f13175b), 31, this.f13176c), 31, this.f13177d), 31, this.f13178e), 31, this.f13179f), 31, this.f13180g), 31, this.f13181h), 31, this.f13182i);
        List<DynamicTemplate> list = this.f13183j;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        IDMComponent iDMComponent = this.f13184k;
        int iHashCode2 = (iHashCode + (iDMComponent == null ? 0 : iDMComponent.hashCode())) * 31;
        ArrayList arrayList = this.f13185l;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        JSONObject jSONObject = this.f13186m;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final List<hk.a> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046199969") ? (List) iSurgeon.surgeon$dispatch("-2046199969", new Object[]{this}) : this.f13179f;
    }

    @Nullable
    public final JSONObject j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443493749") ? (JSONObject) iSurgeon.surgeon$dispatch("-1443493749", new Object[]{this}) : this.f13186m;
    }

    @NotNull
    public final List<hk.a> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "320375039") ? (List) iSurgeon.surgeon$dispatch("320375039", new Object[]{this}) : this.f13177d;
    }

    @Nullable
    public final IDMComponent l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1232972172") ? (IDMComponent) iSurgeon.surgeon$dispatch("-1232972172", new Object[]{this}) : this.f13184k;
    }

    @NotNull
    public final List<hk.a> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82100780") ? (List) iSurgeon.surgeon$dispatch("-82100780", new Object[]{this}) : this.f13182i;
    }

    @Nullable
    public final List<DynamicTemplate> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-524393216") ? (List) iSurgeon.surgeon$dispatch("-524393216", new Object[]{this}) : this.f13183j;
    }

    @NotNull
    public final List<hk.a> o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1408953188") ? (List) iSurgeon.surgeon$dispatch("-1408953188", new Object[]{this}) : this.f13181h;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010945385")) {
            return (String) iSurgeon.surgeon$dispatch("-1010945385", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("UltronData(headerList=");
        sb2.append(this.f13174a);
        sb2.append(", bodyList=");
        sb2.append(this.f13175b);
        sb2.append(", footerList=");
        sb2.append(this.f13176c);
        sb2.append(", popoverList=");
        sb2.append(this.f13177d);
        sb2.append(", actionList=");
        sb2.append(this.f13178e);
        sb2.append(", inlineList=");
        sb2.append(this.f13179f);
        sb2.append(", childrenList=");
        sb2.append(this.f13180g);
        sb2.append(", validateList=");
        sb2.append(this.f13181h);
        sb2.append(", sdkList=");
        sb2.append(this.f13182i);
        sb2.append(", templateList=");
        sb2.append(this.f13183j);
        sb2.append(", rootComponent=");
        sb2.append(this.f13184k);
        sb2.append(", confirmList=");
        sb2.append(this.f13185l);
        sb2.append(", pageBg=");
        return android.taobao.windvane.webview.c.b(sb2, this.f13186m, ')');
    }

    public e(@NotNull List headerList, @NotNull List bodyList, @NotNull List footerList, @NotNull List popoverList, @NotNull List actionList, @NotNull List inlineList, @NotNull List childrenList, @NotNull List validateList, @NotNull List sdkList, @Nullable List list, @Nullable IDMComponent iDMComponent, @Nullable ArrayList arrayList, @Nullable JSONObject jSONObject) {
        i.f(headerList, "headerList");
        i.f(bodyList, "bodyList");
        i.f(footerList, "footerList");
        i.f(popoverList, "popoverList");
        i.f(actionList, "actionList");
        i.f(inlineList, "inlineList");
        i.f(childrenList, "childrenList");
        i.f(validateList, "validateList");
        i.f(sdkList, "sdkList");
        this.f13174a = headerList;
        this.f13175b = bodyList;
        this.f13176c = footerList;
        this.f13177d = popoverList;
        this.f13178e = actionList;
        this.f13179f = inlineList;
        this.f13180g = childrenList;
        this.f13181h = validateList;
        this.f13182i = sdkList;
        this.f13183j = list;
        this.f13184k = iDMComponent;
        this.f13185l = arrayList;
        this.f13186m = jSONObject;
    }
}
