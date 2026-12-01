package com.aliexpress.android.aesearch.recommend.module.tabbar;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/tabbar/h;", "Lwx/a;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class h extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "recommendTab";

    @NotNull
    public List<kz.b> f = EmptyList.INSTANCE;

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;
    public boolean h;
    public boolean i;

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        EmptyList arrayList;
        boolean z;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080469457")) {
            iSurgeon.surgeon$dispatch("-1080469457", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        JSONObject jSONObject4 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        JSONObject jSONObject5 = (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject(AHEWrapperView.DATA)) == null) ? null : jSONObject3.getJSONObject("firstCategoryThemeTabs");
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject5 == null) {
            this.f = EmptyList.INSTANCE;
            this.g = InitSecurityBridge.BLANK_STRING;
            return;
        }
        JSONArray jSONArray = jSONObject5.getJSONArray("items");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-635523039")) {
            arrayList = (List) iSurgeon2.surgeon$dispatch("-635523039", new Object[]{this, jSONArray});
        } else if (jSONArray == null || jSONArray.isEmpty()) {
            arrayList = EmptyList.INSTANCE;
        } else {
            arrayList = new ArrayList(jSONArray.size());
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                try {
                    JSONObject jSONObject6 = jSONArray.getJSONObject(i);
                    if (jSONObject6 != null) {
                        Object obj = jSONObject6.get("complianceFlag");
                        if (!i.a(obj, Boolean.TRUE)) {
                            z = i.a(obj != null ? obj.toString() : null, "true");
                        }
                        String string = jSONObject6.getString("id");
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        String string2 = jSONObject6.getString("title");
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string3 = jSONObject6.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string4 = jSONObject6.getString("selectedIcon");
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string5 = jSONObject6.getString("titleType");
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        try {
                            JSONObject jSONObject7 = jSONObject6.getJSONObject("appUrlParams");
                            JSONObject jSONObject8 = jSONObject6.getJSONObject("trace");
                            String jSONString = (jSONObject8 == null || (jSONObject2 = jSONObject8.getJSONObject("utLogMap")) == null) ? null : jSONObject2.toJSONString();
                            arrayList.add(new kz.b(string, string2, i, string3, string4, string5, jSONObject7, z, jSONString == null ? InitSecurityBridge.BLANK_STRING : jSONString));
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        String string6 = jSONObject5.getString("selectedTab");
        if (string6 != null) {
            str = string6;
        }
        this.g = str;
        if (arrayList.isEmpty()) {
            arrayList = EmptyList.INSTANCE;
        } else if (this.g.length() > 0) {
            Iterable iterable = (Iterable) arrayList;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                arrayList = EmptyList.INSTANCE;
            } else {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (i.a(((kz.b) it.next()).d(), this.g)) {
                    }
                }
                arrayList = EmptyList.INSTANCE;
            }
        }
        this.f = arrayList;
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927928020") ? (String) iSurgeon.surgeon$dispatch("1927928020", new Object[]{this}) : this.g;
    }

    @NotNull
    public final List<kz.b> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583953116") ? (List) iSurgeon.surgeon$dispatch("1583953116", new Object[]{this}) : this.f;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-563566837") ? ((Boolean) iSurgeon.surgeon$dispatch("-563566837", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399192009") ? ((Boolean) iSurgeon.surgeon$dispatch("-399192009", new Object[]{this})).booleanValue() : this.i;
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584687415")) {
            iSurgeon.surgeon$dispatch("-1584687415", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97196187")) {
            iSurgeon.surgeon$dispatch("-97196187", new Object[]{this, Boolean.TRUE});
        } else {
            this.i = true;
        }
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185109105") ? (String) iSurgeon.surgeon$dispatch("1185109105", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193572114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1193572114", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof h) && aVar.equals(this);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622151948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-622151948", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof h) && ((h) aVar).f.size() == this.f.size();
    }
}
