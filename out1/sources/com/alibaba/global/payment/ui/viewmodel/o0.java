package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.pojo.GooglePayChannelData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentSdkTokenCollectViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentSdkTokenCollectViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentSdkTokenCollectViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1#2:216\n*E\n"})
public final class o0 extends hk.c implements hk.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f11792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f11793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public tj.j f11795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public com.alibaba.global.payment.paypal.g f11796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public uj.b f11797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.alibaba.global.payment.venmo.a f11798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final tj.k f11799k;

    public static final class a implements com.alibaba.global.payment.paypal.g.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BasePageViewModel$Companion$excuteCollect$1 f11801b;

        public a(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
            this.f11801b = basePageViewModel$Companion$excuteCollect$1;
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176217087")) {
                iSurgeon.surgeon$dispatch("1176217087", new Object[]{this});
            } else {
                o0.this.X0(this.f11801b, false, null);
            }
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onFail(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1663462171")) {
                iSurgeon.surgeon$dispatch("-1663462171", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "msg");
                o0.this.X0(this.f11801b, true, null);
            }
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onSuccess(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "192017962")) {
                iSurgeon.surgeon$dispatch("192017962", new Object[]{this, obj});
                return;
            }
            JSON.toJSONString(obj);
            o0 o0Var = o0.this;
            o0Var.getData().writeFields("submitData", obj);
            o0Var.Y0(this.f11801b);
        }
    }

    public static final class b implements com.alibaba.global.payment.venmo.a.InterfaceC0100a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BasePageViewModel$Companion$excuteCollect$1 f11803b;

        public b(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
            this.f11803b = basePageViewModel$Companion$excuteCollect$1;
        }

        @Override // com.alibaba.global.payment.venmo.a.InterfaceC0100a
        public final void a(@Nullable LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1991658965")) {
                iSurgeon.surgeon$dispatch("-1991658965", new Object[]{this, linkedHashMap});
                return;
            }
            JSON.toJSONString(linkedHashMap);
            o0 o0Var = o0.this;
            o0Var.getData().writeFields("submitData", linkedHashMap);
            o0Var.Y0(this.f11803b);
        }

        @Override // com.alibaba.global.payment.venmo.a.InterfaceC0100a
        public final void onCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "670658462")) {
                iSurgeon.surgeon$dispatch("670658462", new Object[]{this});
            } else {
                o0.this.X0(this.f11803b, false, null);
            }
        }

        @Override // com.alibaba.global.payment.venmo.a.InterfaceC0100a
        public final void onFail(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1652146044")) {
                iSurgeon.surgeon$dispatch("-1652146044", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "msg");
                o0.this.X0(this.f11803b, true, str);
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BasePageViewModel$Companion$excuteCollect$1 f11805b;

        public c(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
            this.f11805b = basePageViewModel$Companion$excuteCollect$1;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "165099837")) {
                iSurgeon.surgeon$dispatch("165099837", new Object[]{this});
            } else {
                o0.this.X0(this.f11805b, false, null);
            }
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1640829917")) {
                iSurgeon.surgeon$dispatch("-1640829917", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "msg");
                o0.this.X0(this.f11805b, true, null);
            }
        }

        public final void c(@Nullable Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "119631404")) {
                iSurgeon.surgeon$dispatch("119631404", new Object[]{this, map});
                return;
            }
            JSON.toJSONString(map);
            o0 o0Var = o0.this;
            o0Var.getData().writeFields("submitData", map);
            o0Var.Y0(this.f11805b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "sdkTokenCollect");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11791c = iDMComponent;
        JSONObject fields = iDMComponent.getFields();
        String string = fields != null ? fields.getString("sdkType") : null;
        this.f11792d = string == null ? "GOOGLE_PAY" : string;
        JSONObject fields2 = iDMComponent.getFields();
        this.f11793e = fields2 != null ? fields2.getString("methodCode") : null;
        this.f11794f = true;
        this.f11799k = new tj.k();
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        com.alibaba.global.payment.sdk.model.b bVarN0;
        com.alibaba.global.payment.sdk.model.d dVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279758406")) {
            iSurgeon.surgeon$dispatch("279758406", new Object[]{this, pVar});
            return;
        }
        boolean zZ0 = Z0();
        Map<String, Object> mapB = null;
        IDMComponent iDMComponent = this.f11791c;
        if (zZ0) {
            JSONObject fields = iDMComponent.getFields();
            Boolean bool = fields != null ? fields.getBoolean("autoFastPay") : null;
            if (bool == null ? false : bool.booleanValue()) {
                Y0((BasePageViewModel$Companion$excuteCollect$1) pVar);
                return;
            }
        }
        String strU = fk.a.f13387a.u();
        String str = this.f11792d;
        com.alibaba.global.payment.sdk.util.p.e(strU, kotlin.collections.h0.b(new Pair("sdkType", str)));
        if ("GOOGLE_PAY".equals(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1037884127")) {
                iSurgeon2.surgeon$dispatch("1037884127", new Object[]{this, pVar});
                return;
            }
            GooglePayChannelData fromJSONObject = GooglePayChannelData.parseFromJSONObject(iDMComponent.getFields());
            tj.j jVar = this.f11795g;
            if (jVar != null) {
                jVar.P0(fromJSONObject, fromJSONObject.buildExchangeTokenInfoV2(), this.f11799k, new p0(this, (BasePageViewModel$Companion$excuteCollect$1) pVar));
                return;
            }
            return;
        }
        if (Z0()) {
            com.alibaba.global.payment.paypal.g gVar = this.f11796h;
            if (gVar != null) {
                JSONObject fields2 = iDMComponent.getFields();
                kotlin.jvm.internal.i.e(fields2, "component.fields");
                gVar.N0(str, fields2, new a((BasePageViewModel$Companion$excuteCollect$1) pVar), false);
                return;
            }
            return;
        }
        if (!a1()) {
            if (!this.f11794f) {
                Y0((BasePageViewModel$Companion$excuteCollect$1) pVar);
                return;
            }
            uj.b bVar = this.f11797i;
            if (bVar != null) {
                JSONObject fields3 = iDMComponent.getFields();
                kotlin.jvm.internal.i.e(fields3, "component.fields");
                bVar.N0(str, fields3, new c((BasePageViewModel$Companion$excuteCollect$1) pVar));
                return;
            }
            return;
        }
        String str2 = this.f11793e;
        if (str2 != null && (bVarN0 = N0()) != null && (dVarA = bVarN0.a()) != null) {
            mapB = dVarA.b(str2);
        }
        boolean zEquals = mapB != null ? Boolean.TRUE.equals(mapB.get("bindPayment")) : false;
        com.alibaba.global.payment.venmo.a aVar = this.f11798j;
        if (aVar != null) {
            JSONObject fields4 = iDMComponent.getFields();
            kotlin.jvm.internal.i.e(fields4, "component.fields");
            aVar.N0(str, zEquals, fields4, new b((BasePageViewModel$Companion$excuteCollect$1) pVar));
        }
    }

    public final void X0(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1, boolean z10, String str) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313444265")) {
            iSurgeon.surgeon$dispatch("313444265", new Object[]{this, basePageViewModel$Companion$excuteCollect$1, Boolean.valueOf(z10), str});
            return;
        }
        com.alibaba.global.payment.sdk.util.p.e(fk.a.f13387a.w(), kotlin.collections.h0.b(new Pair("sdkType", this.f11792d)));
        if (z10 && (context = sj.f.f15910b) != null) {
            if (str == null) {
                str = context.getString(2131890293);
                kotlin.jvm.internal.i.e(str, "context.getString(R.string.pmt_ultron_basic_error)");
            }
            Toast.makeText(context, str, 0).show();
        }
        basePageViewModel$Companion$excuteCollect$1.invoke(Boolean.FALSE, (Object) null);
    }

    public final void Y0(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714685409")) {
            iSurgeon.surgeon$dispatch("-714685409", new Object[]{this, basePageViewModel$Companion$excuteCollect$1});
        } else {
            com.alibaba.global.payment.sdk.util.p.e(fk.a.f13387a.v(), kotlin.collections.h0.b(new Pair("sdkType", this.f11792d)));
            basePageViewModel$Companion$excuteCollect$1.invoke(Boolean.TRUE, (Object) null);
        }
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794879716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-794879716", new Object[]{this})).booleanValue();
        }
        String str = this.f11792d;
        return "DIRECTDEBIT_PAYPAL".equals(str) || "BILLING_PAYPAL".equals(str) || "WALLET_PAYPAL_CHECKOUT".equals(str) || "WALLET_PAYPAL_PAYLATER".equals(str);
    }

    public final boolean a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242424522")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-242424522", new Object[]{this})).booleanValue();
        }
        String str = this.f11792d;
        return "VENMO_SINGLE_PAY".equals(str) || "VENMO_BIND_PAY".equals(str);
    }

    public final void b1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218341174")) {
            iSurgeon.surgeon$dispatch("-218341174", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f11794f = z10;
        }
    }

    @Override // hk.g
    public final void t0(@Nullable FragmentActivity fragmentActivity, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248356071")) {
            iSurgeon.surgeon$dispatch("248356071", new Object[]{this, fragmentActivity, str});
            return;
        }
        if (fragmentActivity != null) {
            if ("GOOGLE_PAY".equals(this.f11792d)) {
                this.f11795g = (tj.j) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(tj.j.class);
                return;
            }
            if (Z0()) {
                this.f11796h = (com.alibaba.global.payment.paypal.g) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(com.alibaba.global.payment.paypal.g.class);
            } else if (a1()) {
                this.f11798j = (com.alibaba.global.payment.venmo.a) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(com.alibaba.global.payment.venmo.a.class);
            } else {
                this.f11797i = (uj.b) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(uj.b.class);
            }
        }
    }
}
