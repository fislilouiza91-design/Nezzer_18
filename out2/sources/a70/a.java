package a70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        Object obj;
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        try {
            JSONObject fields = galaxyComponent.getFields();
            obj = Result.constructor-impl(fields != null ? fields.getString("title") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        this.g = (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1270236338") ? (String) iSurgeon.surgeon$dispatch("1270236338", new Object[]{this}) : this.g;
    }
}
