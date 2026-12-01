package m60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final GalaxyComponent g;

    @NotNull
    public final String h;

    @NotNull
    public final String i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @Nullable
    public final JSONObject l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        this.g = galaxyComponent;
        JSONObject fields = galaxyComponent.getFields();
        String string = fields != null ? fields.getString("aheName") : null;
        String str = InitSecurityBridge.BLANK_STRING;
        this.h = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject fields2 = galaxyComponent.getFields();
        String string2 = fields2 != null ? fields2.getString("aheUrl") : null;
        this.i = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        JSONObject fields3 = galaxyComponent.getFields();
        String string3 = fields3 != null ? fields3.getString("aheVersion") : null;
        this.j = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        JSONObject fields4 = galaxyComponent.getFields();
        String string4 = fields4 != null ? fields4.getString("degrade") : null;
        this.k = string4 != null ? string4 : str;
        this.l = galaxyComponent.getFields();
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323826095") ? (String) iSurgeon.surgeon$dispatch("-1323826095", new Object[]{this}) : this.k;
    }

    @Nullable
    public final JSONObject U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132208187") ? (JSONObject) iSurgeon.surgeon$dispatch("-2132208187", new Object[]{this}) : this.l;
    }

    @NotNull
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1288415652") ? (String) iSurgeon.surgeon$dispatch("1288415652", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1412278060") ? (String) iSurgeon.surgeon$dispatch("1412278060", new Object[]{this}) : this.i;
    }

    @NotNull
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-916707563") ? (String) iSurgeon.surgeon$dispatch("-916707563", new Object[]{this}) : this.j;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1305358459") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1305358459", new Object[]{this}) : this.g;
    }
}
