package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.ui.component.AISkuPropertyValueItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @Nullable
    public final List<AISkuPropertyValueItem> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object obj;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        String string = fields != null ? fields.getString("propertyName") : null;
        String str = InitSecurityBridge.BLANK_STRING;
        this.e = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject fields2 = iGalaxyComponent.getFields();
        String string2 = fields2 != null ? fields2.getString("selectedSkuId") : null;
        this.f = string2 != null ? string2 : str;
        try {
            JSONObject fields3 = iGalaxyComponent.getFields();
            obj = Result.constructor-impl(JSON.parseArray(fields3 != null ? fields3.getString("propertyValues") : null, AISkuPropertyValueItem.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.g = (List) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void O0(@NotNull AISkuPropertyValueItem aISkuPropertyValueItem) {
        String productId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762225255")) {
            iSurgeon.surgeon$dispatch("-1762225255", new Object[]{this, aISkuPropertyValueItem});
            return;
        }
        AISkuLinkParamsStub linkParams = aISkuPropertyValueItem.getLinkParams();
        if (linkParams == null || (productId = linkParams.getProductId()) == null) {
            return;
        }
        N0().F3(productId, aISkuPropertyValueItem.getLinkParams());
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2000636764") ? (String) iSurgeon.surgeon$dispatch("2000636764", new Object[]{this}) : this.e;
    }

    @Nullable
    public final List<AISkuPropertyValueItem> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1771042470") ? (List) iSurgeon.surgeon$dispatch("-1771042470", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "661658903") ? (String) iSurgeon.surgeon$dispatch("661658903", new Object[]{this}) : this.f;
    }
}
