package com.aliexpress.android.aesearch.srp.module.appbar.suggestbar;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/suggestbar/b;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "searchTips";

    @Nullable
    public i00.a f;

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046845160")) {
            iSurgeon.surgeon$dispatch("-1046845160", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            if (jSONObject2 == null) {
                this.f = null;
                return;
            }
            String string2 = jSONObject2.getString("tipsMessage");
            JSONObject jSONObject3 = jSONObject2.getJSONObject("trace");
            if (jSONObject3 == null || (string = jSONObject3.getString("click")) == null) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
                string = jSONObject4 != null ? jSONObject4.getString("click") : null;
            }
            this.f = new i00.a(string2, string);
        } catch (Exception unused) {
            this.f = null;
        }
    }

    @Nullable
    public final i00.a T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484305846") ? (i00.a) iSurgeon.surgeon$dispatch("-1484305846", new Object[]{this}) : this.f;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606584550") ? (String) iSurgeon.surgeon$dispatch("-606584550", new Object[]{this}) : this.e;
    }
}
