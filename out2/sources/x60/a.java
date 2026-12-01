package x60;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONArray g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        JSONObject fields = galaxyComponent.getFields();
        JSONArray jSONArray = fields != null ? fields.getJSONArray("tabList") : null;
        this.g = jSONArray;
        if (jSONArray != null) {
            jSONArray.size();
        }
    }

    @Nullable
    public final JSONArray T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-776723385") ? (JSONArray) iSurgeon.surgeon$dispatch("-776723385", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.c, jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598009829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1598009829", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return false;
    }
}
