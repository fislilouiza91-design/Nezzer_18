package com.aliexpress.android.moduleaidetail.ui.shipping;

import androidx.p004lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlin.e f21864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final e0<List<SelectedShippingInfo>> f21865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f21866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f21867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final JSONObject f21868k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    public e(@NotNull AIProductDetailViewModel detailVM, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        String string;
        super(detailVM, galaxyComponent, renderDataType);
        i.f(detailVM, "detailVM");
        i.f(renderDataType, "renderDataType");
        this.f21864g = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.CardShippingFloorViewModel$shippingService$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            public final IShippingService invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1992968009") ? (IShippingService) iSurgeon.surgeon$dispatch("-1992968009", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
            }
        });
        this.f21865h = new e0<>();
        if (dh0.f.d()) {
            JSONObject fields = galaxyComponent.getFields();
            if (fields == null || (string = fields.getString("darkModeIcon")) == null) {
                JSONObject fields2 = galaxyComponent.getFields();
                if (fields2 != null) {
                    string = fields2.getString("icon");
                } else {
                    string = null;
                }
            }
        } else {
            JSONObject fields3 = galaxyComponent.getFields();
            if (fields3 != null) {
                string = fields3.getString("icon");
            } else {
                string = null;
            }
        }
        this.f21866i = string;
        JSONObject fields4 = galaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString("title");
        }
        JSONObject fields5 = galaxyComponent.getFields();
        if (fields5 != null) {
            fields5.getString("titleFontColor");
        }
        JSONObject fields6 = galaxyComponent.getFields();
        this.f21867j = fields6 != null ? fields6.getString("deliveryExt") : null;
        JSONObject fields7 = galaxyComponent.getFields();
        this.f21868k = fields7 != null ? fields7.getJSONObject("freightInfo") : null;
        X0();
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1323262410") ? (String) iSurgeon.surgeon$dispatch("1323262410", new Object[]{this}) : this.f21867j;
    }

    @Nullable
    public final JSONObject U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909185230") ? (JSONObject) iSurgeon.surgeon$dispatch("-1909185230", new Object[]{this}) : this.f21868k;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522938606") ? (String) iSurgeon.surgeon$dispatch("-1522938606", new Object[]{this}) : this.f21866i;
    }

    @NotNull
    public final e0<List<SelectedShippingInfo>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2118802435") ? (e0) iSurgeon.surgeon$dispatch("2118802435", new Object[]{this}) : this.f21865h;
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570885467")) {
            iSurgeon.surgeon$dispatch("-570885467", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.f21868k;
        if (jSONObject == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        IShippingService iShippingService = InstrumentAPI.support(iSurgeon2, "373200287") ? (IShippingService) iSurgeon2.surgeon$dispatch("373200287", new Object[]{this}) : (IShippingService) this.f21864g.getValue();
        if (iShippingService == null) {
            return;
        }
        List<SelectedShippingInfo> shippingDataList = iShippingService.parseShippingDataList(jSONObject);
        this.f21865h.m(shippingDataList);
        N0().m4(shippingDataList);
    }
}
