package com.aliexpress.module.smart.sku.anc.galaxy;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/module/smart/sku/anc/galaxy/v;", "Lcom/aliexpress/module/smart/sku/anc/galaxy/a;", "Lcom/aliexpress/module/smart/sku/anc/galaxy/GalaxySkuViewModel;", "skuVM", "Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;", "data", "<init>", "(Lcom/aliexpress/module/smart/sku/anc/galaxy/GalaxySkuViewModel;Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;)V", "Lcom/alibaba/fastjson/JSONObject;", "oldField", "newField", "", "isSameField", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)Z", "Ldt/a;", CyPrCtPickerV2ResultParams.TYPE_OTHER, "sameContent", "(Ldt/a;)Z", "dataRoot", "Lcom/alibaba/fastjson/JSONObject;", "getDataRoot", "()Lcom/alibaba/fastjson/JSONObject;", "setDataRoot", "(Lcom/alibaba/fastjson/JSONObject;)V", "", "getViewTypeId", "()Ljava/lang/String;", "viewTypeId", "Companion", "a", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
public class v extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private JSONObject dataRoot;

    /* JADX INFO: renamed from: com.aliexpress.module.smart.sku.anc.galaxy.v$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object objM197constructorimpl;
            String strSubstring;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1446301764")) {
                return (String) iSurgeon.surgeon$dispatch("1446301764", new Object[]{this, iGalaxyComponent});
            }
            String compName = iGalaxyComponent.getCompName();
            Integer numValueOf = compName != null ? Integer.valueOf(kotlin.text.w.C(compName, WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, 0, false, 6)) : null;
            if (numValueOf != null && numValueOf.intValue() == -1) {
                String compName2 = iGalaxyComponent.getCompName();
                return compName2 != null ? compName2 : "";
            }
            try {
                String compName3 = iGalaxyComponent.getCompName();
                if (compName3 != null) {
                    strSubstring = compName3.substring(0, kotlin.text.w.C(compName3, WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, 0, false, 6));
                    kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    strSubstring = "";
                }
                objM197constructorimpl = Result.m197constructorimpl(strSubstring);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            return (String) (Result.m203isFailureimpl(objM197constructorimpl) ? "" : objM197constructorimpl);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(@NotNull GalaxySkuViewModel skuVM, @NotNull IGalaxyComponent data) {
        kotlin.jvm.internal.i.f(skuVM, "skuVM");
        kotlin.jvm.internal.i.f(data, "data");
        String engineType = data.getEngineType();
        super(skuVM, data, engineType == null ? "" : engineType, INSTANCE.a(data));
    }

    private final boolean isSameField(JSONObject oldField, JSONObject newField) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338973409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1338973409", new Object[]{this, oldField, newField})).booleanValue();
        }
        if (oldField != null) {
            try {
                if (oldField.equals(newField)) {
                    return true;
                }
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final JSONObject getDataRoot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-132331261") ? (JSONObject) iSurgeon.surgeon$dispatch("-132331261", new Object[]{this}) : this.dataRoot;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170996203")) {
            return (String) iSurgeon.surgeon$dispatch("170996203", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName();
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673402188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1673402188", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        if (sameFloor((IAncItemModel) other) && !(other instanceof d21.a)) {
            jt.b bVar = (jt.b) other;
            if (isSameField(getData().getFields(), bVar.getData().getFields()) && getData().getStatus() == bVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    public final void setDataRoot(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330455943")) {
            iSurgeon.surgeon$dispatch("-330455943", new Object[]{this, jSONObject});
        } else {
            this.dataRoot = jSONObject;
        }
    }
}
