package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import androidx.p002lifecycle.C0250e0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.global.payment.ui.viewholder2.PaymentUpdateCreditCardViewHolder;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentUpdateCreditCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentUpdateCreditCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentUpdateCreditCardViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class s0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public PaymentUpdateCreditCardViewHolder f11826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final VerifyCardFieldData f11827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11829g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$updateCard");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11825c = iDMComponent;
        try {
            obj = Result.constructor-impl((VerifyCardFieldData) JSON.parseObject(iDMComponent.getFields().toString(), VerifyCardFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11827e = (VerifyCardFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11828f = a9.f.b("ae_payment_config", "update_cachecard_error", "true", "true");
        this.f11829g = new C0250e0<>();
    }

    public static void X0(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739317128")) {
            iSurgeon.surgeon$dispatch("1739317128", new Object[]{basePageViewModel$Companion$excuteCollect$1});
        } else {
            basePageViewModel$Companion$excuteCollect$1.invoke(Boolean.FALSE, (Object) null);
        }
    }

    public static void Y0(BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210983127")) {
            iSurgeon.surgeon$dispatch("-210983127", new Object[]{basePageViewModel$Companion$excuteCollect$1});
        } else {
            basePageViewModel$Companion$excuteCollect$1.invoke(Boolean.TRUE, (Object) null);
        }
    }

    public static final void Z0(s0 s0Var, Map map) {
        String string;
        s0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141070721")) {
            iSurgeon.surgeon$dispatch("-141070721", new Object[]{s0Var, map});
            return;
        }
        JSONObject fields = s0Var.getData().getFields();
        if (fields == null || (string = fields.getString("canIntelligentRepay")) == null || !Boolean.parseBoolean(string)) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        s0Var.getData().writeFields("intelligentRetryCacheKey", strValueOf);
        com.alibaba.global.payment.sdk.util.o.f11170a.b(strValueOf, map);
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725597545")) {
            iSurgeon.surgeon$dispatch("-725597545", new Object[]{this, pVar});
        } else {
            PaymentUpdateCreditCardViewHolder paymentUpdateCreditCardViewHolder = this.f11826d;
            pVar.invoke(Boolean.valueOf(paymentUpdateCreditCardViewHolder != null ? paymentUpdateCreditCardViewHolder.V() : true), (Object) null);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054214541")) {
            iSurgeon.surgeon$dispatch("-1054214541", new Object[]{this, pVar});
            return;
        }
        PaymentUpdateCreditCardViewHolder paymentUpdateCreditCardViewHolder = this.f11826d;
        CreditCardUserInputData creditCardUserInputDataU = paymentUpdateCreditCardViewHolder != null ? paymentUpdateCreditCardViewHolder.U() : null;
        if (creditCardUserInputDataU != null && (str = creditCardUserInputDataU.cpf) != null && str.length() > 0) {
            this.f11825c.writeFields("cpf", creditCardUserInputDataU.cpf);
        }
        if (creditCardUserInputDataU == null) {
            pVar.invoke(Boolean.FALSE, (Object) null);
            return;
        }
        VerifyCardFieldData verifyCardFieldData = this.f11827e;
        creditCardUserInputDataU.persistentCardToken = verifyCardFieldData != null ? verifyCardFieldData.permToken : null;
        BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1 = (BasePageViewModel$Companion$excuteCollect$1) pVar;
        final androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a aVar = new androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a(basePageViewModel$Companion$excuteCollect$1, 2);
        final com.alibaba.aliexpress.android.search.core.ahe.holder.o oVar = new com.alibaba.aliexpress.android.search.core.ahe.holder.o(basePageViewModel$Companion$excuteCollect$1, 2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1375673071")) {
            iSurgeon2.surgeon$dispatch("1375673071", new Object[]{this, creditCardUserInputDataU, aVar, oVar});
            return;
        }
        final IDMComponent data = getData();
        data.record();
        com.alibaba.global.payment.sdk.util.q.f(verifyCardFieldData != null ? verifyCardFieldData.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = creditCardUserInputDataU.cardNo;
        if (str2 != null) {
        }
        String str3 = creditCardUserInputDataU.persistentCardToken;
        if (str3 != null) {
        }
        String str4 = creditCardUserInputDataU.expiryMonth;
        if (str4 != null) {
        }
        String str5 = creditCardUserInputDataU.expiryYear;
        if (str5 != null) {
        }
        String str6 = creditCardUserInputDataU.cvv2;
        if (str6 != null) {
        }
        String str7 = creditCardUserInputDataU.cpf;
        if (str7 != null) {
            String jSONString = JSON.toJSONString(kotlin.collections.h0.b(new Pair("cardTIN", str7)));
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(mapOf(\"cardTIN\" to this))");
            linkedHashMap.put("paymentMethodDetailMetadata", jSONString);
        }
        kv1.p<Boolean, String, kotlin.l> pVar2 = new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentUpdateCreditCardViewModel$cacheCard$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Boolean) obj).booleanValue(), (String) obj2);
                return kotlin.l.a;
            }

            public final void invoke(boolean z10, @Nullable String str8) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-367903298")) {
                    iSurgeon3.surgeon$dispatch("-367903298", new Object[]{this, Boolean.valueOf(z10), str8});
                    return;
                }
                if (z10) {
                    VerifyCardFieldData verifyCardFieldDataB1 = this.this$0.b1();
                    com.alibaba.global.payment.sdk.util.q.f(verifyCardFieldDataB1 != null ? verifyCardFieldDataB1.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                } else {
                    VerifyCardFieldData verifyCardFieldDataB2 = this.this$0.b1();
                    com.alibaba.global.payment.sdk.util.q.e(verifyCardFieldDataB2 != null ? verifyCardFieldDataB2.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", str8 == null ? CodeInputView.EMPTY_TEXT : str8)}));
                }
                if (z10) {
                    s0.Z0(this.this$0, linkedHashMap);
                    data.writeFields("tempToken", str8);
                    aVar.run();
                    return;
                }
                data.rollBack();
                C0250e0<com.alibaba.arch.lifecycle.b<String>> c0250e0L = this.this$0.l();
                Context context = sj.f.f15910b;
                c0250e0L.j(new com.alibaba.arch.lifecycle.b<>(context != null ? context.getString(2131890093) : null));
                if (this.this$0.f11828f) {
                    oVar.run();
                }
            }
        };
        if (verifyCardFieldData != null && verifyCardFieldData.isAgh) {
            sj.c.f15901a.d(verifyCardFieldData.tokenServerUrl, verifyCardFieldData.clientId, verifyCardFieldData.rsaPublicKey, verifyCardFieldData.customerId, linkedHashMap, pVar2);
            return;
        }
        Context context = sj.f.f15910b;
        if (context == null) {
            return;
        }
        JSONObject fields = data.getFields();
        kotlin.jvm.internal.i.e(fields, "idmComponent.fields");
        sj.c.b(context, creditCardUserInputDataU, fields, pVar2);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.w
    @NotNull
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915040059") ? (C0250e0) iSurgeon.surgeon$dispatch("915040059", new Object[]{this}) : this.f11829g;
    }

    @Nullable
    public final VerifyCardFieldData b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "416449291") ? (VerifyCardFieldData) iSurgeon.surgeon$dispatch("416449291", new Object[]{this}) : this.f11827e;
    }

    public final void c1(@NotNull PaymentUpdateCreditCardViewHolder paymentUpdateCreditCardViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063827099")) {
            iSurgeon.surgeon$dispatch("2063827099", new Object[]{this, paymentUpdateCreditCardViewHolder});
        } else {
            this.f11826d = paymentUpdateCreditCardViewHolder;
        }
    }
}
