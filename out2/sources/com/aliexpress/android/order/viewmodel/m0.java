package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m0 extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject e;

    @Nullable
    public OrderCheckBoxContext f;

    public static final class a extends s {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.order.viewmodel.s
        public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1944190529")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1944190529", new Object[]{this, iGalaxyComponent})).booleanValue();
            }
            return kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE) && kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_oml_order_status_std");
        }

        @Override // com.aliexpress.android.order.viewmodel.s
        @NotNull
        public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "351331540") ? (jt.b) iSurgeon.surgeon$dispatch("351331540", new Object[]{this, iGalaxyComponent}) : new m0(iGalaxyComponent);
        }
    }

    public m0(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        JSONObject fields = iGalaxyComponent.getFields();
        this.e = fields == null ? null : fields;
    }

    public final x70.k U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353597542")) {
            return (x70.k) iSurgeon.surgeon$dispatch("1353597542", new Object[]{this});
        }
        z70.d dVar = z70.d.a;
        JSONObject jSONObject = this.e;
        int iB = z70.d.b(dVar, jSONObject);
        int i = iB <= 0 ? 1 : iB;
        String string = jSONObject != null ? jSONObject.getString("orderId") : null;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject != null ? jSONObject.getString("paymentGroup") : null;
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject != null ? jSONObject.getString("quoteCurrency") : null;
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        return new x70.k(string, i, string2, string3, jSONObject != null ? jSONObject.getString("paymentDisableBoxReason") : null, jSONObject != null ? jSONObject.getBooleanValue("paymentDisableBox") : false);
    }

    public final void V0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479025873")) {
            iSurgeon.surgeon$dispatch("-1479025873", new Object[]{this});
            return;
        }
        g gVarN0 = N0();
        if (gVarN0 == null || (rVarB = gVarN0.b()) == null) {
            return;
        }
        rVarB.d(x70.e.a.a);
    }

    @Nullable
    public final OrderCheckBoxContext W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729501169") ? (OrderCheckBoxContext) iSurgeon.surgeon$dispatch("-729501169", new Object[]{this}) : this.f;
    }

    @NotNull
    public final x70.l X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414376882")) {
            return (x70.l) iSurgeon.surgeon$dispatch("-1414376882", new Object[]{this});
        }
        OrderCheckBoxContext orderCheckBoxContext = this.f;
        if (orderCheckBoxContext == null) {
            return x70.l.d.a;
        }
        x70.k kVarU0 = U0();
        orderCheckBoxContext.f(kVarU0);
        x70.l lVarD = orderCheckBoxContext.d(kVarU0);
        if (lVarD instanceof x70.l.d) {
            V0();
        }
        return lVarD;
    }

    @NotNull
    public final x70.l Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828823919")) {
            return (x70.l) iSurgeon.surgeon$dispatch("828823919", new Object[]{this});
        }
        OrderCheckBoxContext orderCheckBoxContext = this.f;
        if (orderCheckBoxContext == null) {
            return x70.l.d.a;
        }
        x70.l lVarG = orderCheckBoxContext.g();
        V0();
        return lVarG;
    }

    @NotNull
    public final x70.k Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "176769627") ? (x70.k) iSurgeon.surgeon$dispatch("176769627", new Object[]{this}) : U0();
    }

    public final void a1(@NotNull OrderCheckBoxContext orderCheckBoxContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216877259")) {
            iSurgeon.surgeon$dispatch("1216877259", new Object[]{this, orderCheckBoxContext});
        } else {
            kotlin.jvm.internal.i.f(orderCheckBoxContext, "ctx");
            this.f = orderCheckBoxContext;
        }
    }
}
