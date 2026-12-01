package u70;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ArrayList<GalaxyProductDetail.GalaxySkuProperty> q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull GalaxyComponent galaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        super(galaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        try {
            JSONObject fields = galaxyComponent.getFields();
            obj = Result.constructor-impl((ArrayList) JSON.parseObject(fields != null ? fields.getString("skuPropertyList") : null, new TypeReference<ArrayList<GalaxyProductDetail.GalaxySkuProperty>>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.desc.AISkuUltronDescriptionTitleViewModel$skuPropertyList$1$1
            }, new Feature[0]));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.q = (ArrayList) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final ArrayList<GalaxyProductDetail.GalaxySkuProperty> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163436997") ? (ArrayList) iSurgeon.surgeon$dispatch("1163436997", new Object[]{this}) : this.q;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949410299")) {
            return (String) iSurgeon.surgeon$dispatch("-949410299", new Object[]{this});
        }
        String key = getComponent().getKey();
        return key == null ? InitSecurityBridge.BLANK_STRING : key;
    }
}
