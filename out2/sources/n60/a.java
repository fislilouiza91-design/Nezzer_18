package n60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String g;

    @Nullable
    public final JSONObject h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        JSONObject fields = galaxyComponent.getFields();
        this.g = fields != null ? fields.getString("scenario") : null;
        JSONObject fields2 = galaxyComponent.getFields();
        this.h = fields2 != null ? fields2.getJSONObject("recommendParams") : null;
    }

    @Nullable
    public final JSONObject T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975285163") ? (JSONObject) iSurgeon.surgeon$dispatch("-975285163", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2015708867") ? (String) iSurgeon.surgeon$dispatch("-2015708867", new Object[]{this}) : this.g;
    }
}
