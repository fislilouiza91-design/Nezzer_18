package com.aliexpress.android.moduleaidetail.ui.shipping;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e g;

    @NotNull
    public final e0<List<SelectedShippingInfo>> h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final JSONObject k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    public e(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        String string;
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        this.g = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.CardShippingFloorViewModel$shippingService$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IShippingService m750invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1992968009") ? (IShippingService) iSurgeon.surgeon$dispatch("-1992968009", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
            }
        });
        this.h = new e0<>();
        if (dh0.f.d()) {
            JSONObject fields = galaxyComponent.getFields();
            if (fields == null || (string = fields.getString("darkModeIcon")) == null) {
                JSONObject fields2 = galaxyComponent.getFields();
                if (fields2 != null) {
                    string = fields2.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                } else {
                    string = null;
                }
            }
        } else {
            JSONObject fields3 = galaxyComponent.getFields();
            if (fields3 != null) {
                string = fields3.getString(AEDetailRichTextBannerItem.TYPE_ICON);
            } else {
                string = null;
            }
        }
        this.i = string;
        JSONObject fields4 = galaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString("title");
        }
        JSONObject fields5 = galaxyComponent.getFields();
        if (fields5 != null) {
            fields5.getString("titleFontColor");
        }
        JSONObject fields6 = galaxyComponent.getFields();
        this.j = fields6 != null ? fields6.getString("deliveryExt") : null;
        JSONObject fields7 = galaxyComponent.getFields();
        this.k = fields7 != null ? fields7.getJSONObject("freightInfo") : null;
        X0();
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1323262410") ? (String) iSurgeon.surgeon$dispatch("1323262410", new Object[]{this}) : this.j;
    }

    @Nullable
    public final JSONObject U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909185230") ? (JSONObject) iSurgeon.surgeon$dispatch("-1909185230", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522938606") ? (String) iSurgeon.surgeon$dispatch("-1522938606", new Object[]{this}) : this.i;
    }

    @NotNull
    public final e0<List<SelectedShippingInfo>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2118802435") ? (e0) iSurgeon.surgeon$dispatch("2118802435", new Object[]{this}) : this.h;
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570885467")) {
            iSurgeon.surgeon$dispatch("-570885467", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.k;
        if (jSONObject == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        IShippingService iShippingService = InstrumentAPI.support(iSurgeon2, "373200287") ? (IShippingService) iSurgeon2.surgeon$dispatch("373200287", new Object[]{this}) : (IShippingService) this.g.getValue();
        if (iShippingService == null) {
            return;
        }
        List<SelectedShippingInfo> shippingDataList = iShippingService.parseShippingDataList(jSONObject);
        this.h.m(shippingDataList);
        N0().m4(shippingDataList);
    }
}
