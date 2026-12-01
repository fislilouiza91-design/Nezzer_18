package qy;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqy/c;", "Lwx/a;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject f;
    public float h;

    @Nullable
    public JSONObject i;

    @NotNull
    public final String e = "recommendFallbackPager";

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;
    public final boolean j = true;

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357635521")) {
            iSurgeon.surgeon$dispatch("-357635521", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject3 == null || (jSONArray = jSONObject3.getJSONArray(AHEWrapperView.DATA)) == null) {
            jSONObject2 = null;
        } else {
            if (jSONArray.size() <= 0) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                jSONObject2 = jSONArray.getJSONObject(0);
            } else {
                jSONObject2 = null;
            }
        }
        this.f = jSONObject2;
        String string = jSONObject.getString("snapshotDataTag");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.g = string;
        this.h = jSONObject3 != null ? jSONObject3.getFloatValue("cardHeightRatio") : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-528251818")) {
            jSONObject3 = (JSONObject) iSurgeon2.surgeon$dispatch("-528251818", new Object[]{this, jSONObject3});
        } else {
            String string2 = jSONObject3 != null ? jSONObject3.getString("templateName") : null;
            if (string2 == null || string2.length() == 0 || !t.t(string2, IGlobalHouyiService.Constant.TYPE_AHE, false)) {
                jSONObject3 = null;
            }
        }
        this.i = jSONObject3;
    }

    @Nullable
    public final JSONObject T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-591929307") ? (JSONObject) iSurgeon.surgeon$dispatch("-591929307", new Object[]{this}) : this.i;
    }

    public final float U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-397616826") ? ((Float) iSurgeon.surgeon$dispatch("-397616826", new Object[]{this})).floatValue() : this.h;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020005896") ? (JSONObject) iSurgeon.surgeon$dispatch("1020005896", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313156539") ? (String) iSurgeon.surgeon$dispatch("1313156539", new Object[]{this}) : this.g;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929381759") ? (String) iSurgeon.surgeon$dispatch("-929381759", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1294058322") ? ((Boolean) iSurgeon.surgeon$dispatch("-1294058322", new Object[]{this})).booleanValue() : this.j;
    }
}
