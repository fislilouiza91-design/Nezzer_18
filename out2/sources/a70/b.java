package a70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final GalaxyComponent g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final Boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        this.g = galaxyComponent;
        JSONObject fields = galaxyComponent.getFields();
        this.h = fields != null ? fields.getString("aheName") : null;
        JSONObject fields2 = galaxyComponent.getFields();
        this.i = fields2 != null ? fields2.getString("aheUrl") : null;
        JSONObject fields3 = galaxyComponent.getFields();
        this.j = fields3 != null ? fields3.getString("aheVersion") : null;
        JSONObject fields4 = galaxyComponent.getFields();
        this.k = fields4 != null ? fields4.getBoolean("degrade") : null;
    }

    @Nullable
    public final Boolean getAheDegrade() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1499598661") ? (Boolean) iSurgeon.surgeon$dispatch("1499598661", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-576077537") ? (String) iSurgeon.surgeon$dispatch("-576077537", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-171887535") ? (String) iSurgeon.surgeon$dispatch("-171887535", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "778738106") ? (String) iSurgeon.surgeon$dispatch("778738106", new Object[]{this}) : this.j;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1742374112") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1742374112", new Object[]{this}) : this.g;
    }
}
