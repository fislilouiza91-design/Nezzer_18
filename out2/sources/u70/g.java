package u70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.b3;
import com.aliexpress.android.moduleaisku.viewmodel.q0;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.List;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1726262038") ? (List) iSurgeon.surgeon$dispatch("1726262038", new Object[]{this}) : r.g(new String[]{"itemDescriptionText", AEDetailRichTextBannerItem.TYPE_TEXT});
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446055388")) {
            return (q0) iSurgeon.surgeon$dispatch("-1446055388", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        return new q0(iGalaxyComponent, aISkuPanelViewModel);
    }
}
