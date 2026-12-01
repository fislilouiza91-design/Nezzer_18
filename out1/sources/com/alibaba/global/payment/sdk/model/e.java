package com.alibaba.global.payment.sdk.model;

import android.taobao.windvane.webview.c;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import hk.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import lt.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronData.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1#2:47\n1#2:58\n1603#3,9:48\n1855#3:57\n1856#3:59\n1612#3:60\n*S KotlinDebug\n*F\n+ 1 UltronData.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronData\n*L\n40#1:58\n40#1:48,9\n40#1:57\n40#1:59\n40#1:60\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a> f11065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<a> f11066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<a> f11067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<a> f11068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<a> f11069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<a> f11070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<a> f11071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final List<a> f11072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<a> f11073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final List<DynamicTemplate> f11074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final IDMComponent f11075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final ArrayList f11076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final JSONObject f11077m;

    public /* synthetic */ e(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, IDMComponent iDMComponent) {
        this(list, list2, list3, list4, list5, list6, list7, list8, list9, list10, iDMComponent, null, null);
    }

    @NotNull
    public final List<a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797970236") ? (List) iSurgeon.surgeon$dispatch("797970236", new Object[]{this}) : this.f11069e;
    }

    @Nullable
    public final List<AHETemplateItem> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924206802")) {
            return (List) iSurgeon.surgeon$dispatch("1924206802", new Object[]{this});
        }
        List<DynamicTemplate> list = this.f11074j;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicTemplate dynamicTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(dynamicTemplate.containerType, AHEJSConstants.MODULE_AHE) ? b.a.a(dynamicTemplate) : null;
            if (aHETemplateItemA != null) {
                arrayList.add(aHETemplateItemA);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638327813")) {
            return (List) iSurgeon.surgeon$dispatch("-638327813", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f11065a);
        arrayList.addAll(this.f11066b);
        arrayList.addAll(this.f11067c);
        arrayList.addAll(this.f11068d);
        arrayList.addAll(this.f11069e);
        arrayList.addAll(this.f11070f);
        arrayList.addAll(this.f11071g);
        arrayList.addAll(this.f11072h);
        arrayList.addAll(this.f11073i);
        ArrayList arrayList2 = this.f11076l;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    @NotNull
    public final List<a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833241304") ? (List) iSurgeon.surgeon$dispatch("-833241304", new Object[]{this}) : this.f11066b;
    }

    @NotNull
    public final List<a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "952095941") ? (List) iSurgeon.surgeon$dispatch("952095941", new Object[]{this}) : this.f11071g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008134314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2008134314", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (i.a(this.f11065a, eVar.f11065a) && i.a(this.f11066b, eVar.f11066b) && i.a(this.f11067c, eVar.f11067c) && i.a(this.f11068d, eVar.f11068d) && i.a(this.f11069e, eVar.f11069e) && i.a(this.f11070f, eVar.f11070f) && i.a(this.f11071g, eVar.f11071g) && i.a(this.f11072h, eVar.f11072h) && i.a(this.f11073i, eVar.f11073i) && i.a(this.f11074j, eVar.f11074j) && i.a(this.f11075k, eVar.f11075k) && i.a(this.f11076l, eVar.f11076l) && i.a(this.f11077m, eVar.f11077m)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final List<a> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426523354") ? (List) iSurgeon.surgeon$dispatch("426523354", new Object[]{this}) : this.f11076l;
    }

    @NotNull
    public final List<a> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1996653343") ? (List) iSurgeon.surgeon$dispatch("-1996653343", new Object[]{this}) : this.f11067c;
    }

    @NotNull
    public final List<a> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-796030893") ? (List) iSurgeon.surgeon$dispatch("-796030893", new Object[]{this}) : this.f11065a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201951475")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1201951475", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.f11065a.hashCode() * 31, 31, this.f11066b), 31, this.f11067c), 31, this.f11068d), 31, this.f11069e), 31, this.f11070f), 31, this.f11071g), 31, this.f11072h), 31, this.f11073i);
        List<DynamicTemplate> list = this.f11074j;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        IDMComponent iDMComponent = this.f11075k;
        int iHashCode2 = (iHashCode + (iDMComponent == null ? 0 : iDMComponent.hashCode())) * 31;
        ArrayList arrayList = this.f11076l;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        JSONObject jSONObject = this.f11077m;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final List<a> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046199969") ? (List) iSurgeon.surgeon$dispatch("-2046199969", new Object[]{this}) : this.f11070f;
    }

    @Nullable
    public final JSONObject j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443493749") ? (JSONObject) iSurgeon.surgeon$dispatch("-1443493749", new Object[]{this}) : this.f11077m;
    }

    @NotNull
    public final List<a> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "320375039") ? (List) iSurgeon.surgeon$dispatch("320375039", new Object[]{this}) : this.f11068d;
    }

    @Nullable
    public final IDMComponent l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1232972172") ? (IDMComponent) iSurgeon.surgeon$dispatch("-1232972172", new Object[]{this}) : this.f11075k;
    }

    @NotNull
    public final List<a> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82100780") ? (List) iSurgeon.surgeon$dispatch("-82100780", new Object[]{this}) : this.f11073i;
    }

    @Nullable
    public final List<DynamicTemplate> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-524393216") ? (List) iSurgeon.surgeon$dispatch("-524393216", new Object[]{this}) : this.f11074j;
    }

    @NotNull
    public final List<a> o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1408953188") ? (List) iSurgeon.surgeon$dispatch("-1408953188", new Object[]{this}) : this.f11072h;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010945385")) {
            return (String) iSurgeon.surgeon$dispatch("-1010945385", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("UltronData(headerList=");
        sb2.append(this.f11065a);
        sb2.append(", bodyList=");
        sb2.append(this.f11066b);
        sb2.append(", footerList=");
        sb2.append(this.f11067c);
        sb2.append(", popoverList=");
        sb2.append(this.f11068d);
        sb2.append(", actionList=");
        sb2.append(this.f11069e);
        sb2.append(", inlineList=");
        sb2.append(this.f11070f);
        sb2.append(", childrenList=");
        sb2.append(this.f11071g);
        sb2.append(", validateList=");
        sb2.append(this.f11072h);
        sb2.append(", sdkList=");
        sb2.append(this.f11073i);
        sb2.append(", templateList=");
        sb2.append(this.f11074j);
        sb2.append(", rootComponent=");
        sb2.append(this.f11075k);
        sb2.append(", confirmList=");
        sb2.append(this.f11076l);
        sb2.append(", pageBg=");
        return c.b(sb2, this.f11077m, ')');
    }

    public e(@NotNull List list, @NotNull List list2, @NotNull List list3, @NotNull List list4, @NotNull List list5, @NotNull List list6, @NotNull List list7, @NotNull List list8, @NotNull List list9, @Nullable List list10, @Nullable IDMComponent iDMComponent, @Nullable ArrayList arrayList, @Nullable JSONObject jSONObject) {
        i.f(list, "headerList");
        i.f(list2, "bodyList");
        i.f(list3, "footerList");
        i.f(list4, "popoverList");
        i.f(list5, "actionList");
        i.f(list6, "inlineList");
        i.f(list7, "childrenList");
        i.f(list8, "validateList");
        i.f(list9, "sdkList");
        this.f11065a = list;
        this.f11066b = list2;
        this.f11067c = list3;
        this.f11068d = list4;
        this.f11069e = list5;
        this.f11070f = list6;
        this.f11071g = list7;
        this.f11072h = list8;
        this.f11073i = list9;
        this.f11074j = list10;
        this.f11075k = iDMComponent;
        this.f11076l = arrayList;
        this.f11077m = jSONObject;
    }
}
