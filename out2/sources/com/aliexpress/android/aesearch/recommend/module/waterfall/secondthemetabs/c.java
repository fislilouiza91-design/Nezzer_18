package com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$wireSecondThemeTabClick$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import dt.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/secondthemetabs/c;", "Lwx/a;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String g;

    @Nullable
    public RcmdTabPageFragment$wireSecondThemeTabClick$1 i;

    @NotNull
    public final String e = "sceondThemeTabs";

    @NotNull
    public List<cz.a> f = EmptyList.INSTANCE;
    public int h = -1;

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        EmptyList emptyList;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9190672")) {
            iSurgeon.surgeon$dispatch("-9190672", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        String string = jSONObject.getString("stickTopStatus");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.equals("stickTopHeader")) {
            setStickyInfo(new d(true, 14));
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.DATA);
        this.g = jSONObject3 != null ? jSONObject3.getString("rankIds") : null;
        JSONArray jSONArray = jSONObject3 != null ? jSONObject3.getJSONArray("items") : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-902461696")) {
            emptyList = (List) iSurgeon2.surgeon$dispatch("-902461696", new Object[]{this, jSONArray});
        } else if (jSONArray == null || jSONArray.isEmpty()) {
            emptyList = EmptyList.INSTANCE;
        } else {
            EmptyList arrayList = new ArrayList(jSONArray.size());
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                try {
                    JSONObject jSONObject4 = jSONArray.getJSONObject(i);
                    if (jSONObject4 != null) {
                        String string2 = jSONObject4.getString("id");
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string3 = jSONObject4.getString("title");
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string4 = jSONObject4.getString("titleType");
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string5 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("appUrlParams");
                        try {
                            boolean zA = i.a(jSONObject4.getString("selected"), "true");
                            JSONObject jSONObject6 = jSONObject4.getJSONObject("trace");
                            String jSONString = (jSONObject6 == null || (jSONObject2 = jSONObject6.getJSONObject("utLogMap")) == null) ? null : jSONObject2.toJSONString();
                            arrayList.add(new cz.a(string2, string3, string4, string5, jSONObject5, zA, jSONString == null ? InitSecurityBridge.BLANK_STRING : jSONString));
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            emptyList = arrayList;
        }
        this.f = emptyList;
    }

    @Nullable
    public final l<Integer, kotlin.l> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1722036698") ? (l) iSurgeon.surgeon$dispatch("-1722036698", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557361322") ? (String) iSurgeon.surgeon$dispatch("1557361322", new Object[]{this}) : this.g;
    }

    public final int V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692185342") ? ((Integer) iSurgeon.surgeon$dispatch("1692185342", new Object[]{this})).intValue() : this.h;
    }

    @NotNull
    public final List<cz.a> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1585456733") ? (List) iSurgeon.surgeon$dispatch("1585456733", new Object[]{this}) : this.f;
    }

    public final void X0(@Nullable RcmdTabPageFragment$wireSecondThemeTabClick$1 rcmdTabPageFragment$wireSecondThemeTabClick$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49861200")) {
            iSurgeon.surgeon$dispatch("-49861200", new Object[]{this, rcmdTabPageFragment$wireSecondThemeTabClick$1});
        } else {
            this.i = rcmdTabPageFragment$wireSecondThemeTabClick$1;
        }
    }

    public final void Y0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307244492")) {
            iSurgeon.surgeon$dispatch("307244492", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.h = i;
        }
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-206228238") ? (String) iSurgeon.surgeon$dispatch("-206228238", new Object[]{this}) : this.e;
    }
}
