package b70;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.product.service.pojo.ClothInfo;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject g;

    @NotNull
    public final ClothInfo h;

    @Nullable
    public final JSONObject i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @NotNull
    public final String l;

    @NotNull
    public final String m;

    @NotNull
    public final String n;

    @NotNull
    public final String o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        String jSONString;
        Object obj;
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        JSONObject fields = galaxyComponent.getFields();
        this.g = fields;
        if (fields != null) {
            try {
                jSONString = fields.toJSONString();
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            jSONString = null;
        }
        obj = Result.constructor-impl((ClothInfo.SizeChartReview) JSON.parseObject(jSONString, ClothInfo.SizeChartReview.class));
        obj = Result.isFailure-impl(obj) ? null : obj;
        ClothInfo clothInfo = new ClothInfo();
        clothInfo.sizeChartReview = (ClothInfo.SizeChartReview) obj;
        this.h = clothInfo;
        JSONObject jSONObject = this.g;
        this.i = jSONObject;
        String string = jSONObject != null ? jSONObject.getString("dxName") : null;
        String str = InitSecurityBridge.BLANK_STRING;
        this.j = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject jSONObject2 = this.g;
        String string2 = jSONObject2 != null ? jSONObject2.getString("dxUrl") : null;
        this.k = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        JSONObject jSONObject3 = this.g;
        String string3 = jSONObject3 != null ? jSONObject3.getString("dxVersion") : null;
        this.l = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        JSONObject jSONObject4 = this.g;
        String string4 = jSONObject4 != null ? jSONObject4.getString("aheName") : null;
        this.m = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
        JSONObject jSONObject5 = this.g;
        String string5 = jSONObject5 != null ? jSONObject5.getString("aheUrl") : null;
        this.n = string5 == null ? InitSecurityBridge.BLANK_STRING : string5;
        JSONObject jSONObject6 = this.g;
        String string6 = jSONObject6 != null ? jSONObject6.getString("aheVersion") : null;
        this.o = string6 != null ? string6 : str;
    }

    @NotNull
    public final ClothInfo T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "534918129") ? (ClothInfo) iSurgeon.surgeon$dispatch("534918129", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1647550406") ? (String) iSurgeon.surgeon$dispatch("1647550406", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-792894262") ? (String) iSurgeon.surgeon$dispatch("-792894262", new Object[]{this}) : this.k;
    }

    @NotNull
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-696785485") ? (String) iSurgeon.surgeon$dispatch("-696785485", new Object[]{this}) : this.l;
    }

    @Nullable
    public final JSONObject X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1909308589") ? (JSONObject) iSurgeon.surgeon$dispatch("1909308589", new Object[]{this}) : this.i;
    }

    @NotNull
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1726001496") ? (String) iSurgeon.surgeon$dispatch("1726001496", new Object[]{this}) : this.m;
    }

    @NotNull
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1010751736") ? (String) iSurgeon.surgeon$dispatch("1010751736", new Object[]{this}) : this.n;
    }

    @NotNull
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-22572319") ? (String) iSurgeon.surgeon$dispatch("-22572319", new Object[]{this}) : this.o;
    }
}
