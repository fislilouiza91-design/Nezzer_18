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
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e g;

    @NotNull
    public final e0<SelectedShippingInfo> h;

    @NotNull
    public final e0<List<SelectedShippingInfo>> i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final String n;
    public final long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    public f(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        String string;
        String string2;
        Long lI;
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        this.g = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.ShippingFloorViewModel$shippingService$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IShippingService m751invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1322316281") ? (IShippingService) iSurgeon.surgeon$dispatch("-1322316281", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
            }
        });
        this.h = new e0<>();
        this.i = new e0<>();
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
        this.j = string;
        JSONObject fields4 = galaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString("title");
        }
        JSONObject fields5 = galaxyComponent.getFields();
        this.k = fields5 != null ? fields5.getString("deliveryExt") : null;
        JSONObject fields6 = galaxyComponent.getFields();
        this.l = fields6 != null ? fields6.getString("bgColor") : null;
        JSONObject fields7 = galaxyComponent.getFields();
        this.m = fields7 != null ? fields7.getString("aheName") : null;
        JSONObject fields8 = galaxyComponent.getFields();
        this.n = fields8 != null ? fields8.getString("aheUrl") : null;
        JSONObject fields9 = galaxyComponent.getFields();
        this.o = (fields9 == null || (string2 = fields9.getString("aheVersion")) == null || (lI = s.i(string2)) == null) ? 0L : lI.longValue();
        Y0();
    }

    public final long T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2092363793") ? ((Long) iSurgeon.surgeon$dispatch("2092363793", new Object[]{this})).longValue() : this.o;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2018847275") ? (String) iSurgeon.surgeon$dispatch("2018847275", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1224120090") ? (String) iSurgeon.surgeon$dispatch("1224120090", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1986064834") ? (String) iSurgeon.surgeon$dispatch("1986064834", new Object[]{this}) : this.j;
    }

    @NotNull
    public final e0<SelectedShippingInfo> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "270306982") ? (e0) iSurgeon.surgeon$dispatch("270306982", new Object[]{this}) : this.h;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573034325")) {
            iSurgeon.surgeon$dispatch("573034325", new Object[]{this});
            return;
        }
        JSONObject fields = getData().getFields();
        SelectedShippingInfo selectedShippingInfo = null;
        Object obj = null;
        JSONObject jSONObject = fields != null ? fields.getJSONObject("freightInfo") : null;
        if (jSONObject == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        IShippingService iShippingService = InstrumentAPI.support(iSurgeon2, "-1275713809") ? (IShippingService) iSurgeon2.surgeon$dispatch("-1275713809", new Object[]{this}) : (IShippingService) this.g.getValue();
        if (iShippingService == null) {
            return;
        }
        List<SelectedShippingInfo> shippingDataList = iShippingService.parseShippingDataList(jSONObject);
        this.i.m(shippingDataList);
        N0().m4(shippingDataList);
        JSONObject fields2 = getData().getFields();
        String string = fields2 != null ? fields2.getString("selectedDeliveryOptionCode") : null;
        if (shippingDataList.size() > 1) {
            for (Object obj2 : shippingDataList) {
                SelectedShippingInfo selectedShippingInfo2 = (SelectedShippingInfo) obj2;
                if (i.a(selectedShippingInfo2 != null ? selectedShippingInfo2.getSelectedShippingCode() : null, string)) {
                    obj = obj2;
                    break;
                }
            }
            selectedShippingInfo = (SelectedShippingInfo) obj;
        } else if (shippingDataList.size() == 1) {
            selectedShippingInfo = shippingDataList.get(0);
        }
        this.h.m(selectedShippingInfo);
        if (N0().j2() != null || selectedShippingInfo == null) {
            return;
        }
        N0().d4(selectedShippingInfo);
    }

    @Nullable
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1914878294") ? (String) iSurgeon.surgeon$dispatch("1914878294", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1061365446") ? (String) iSurgeon.surgeon$dispatch("-1061365446", new Object[]{this}) : this.n;
    }
}
