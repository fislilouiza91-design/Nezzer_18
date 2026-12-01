package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.global.payment.ui.viewholder2.PaymentVerifyCardViewHolder;
import com.alibaba.global.payment.ui.widgets.CardCvvLayout;
import com.alibaba.global.payment.ui.widgets.CardDateLayout;
import com.alibaba.global.payment.ui.widgets.CardNumberLayout;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentVerifyCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentVerifyCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentVerifyCardViewModel\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n107#2:176\n79#2,22:177\n1#3:199\n*S KotlinDebug\n*F\n+ 1 PaymentVerifyCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentVerifyCardViewModel\n*L\n72#1:176\n72#1:177,22\n*E\n"})
public class PaymentVerifyCardViewModel extends hk.o implements com.alibaba.global.payment.sdk.viewmodel.b, com.alibaba.global.payment.sdk.viewmodel.w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public PaymentVerifyCardViewHolder f11720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final VerifyCardFieldData f11721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11723i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentVerifyCardViewModel(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        Object obj;
        super(iDMComponent, str);
        kotlin.jvm.internal.i.f(iDMComponent, "idmComponent");
        this.f11719e = iDMComponent;
        try {
            obj = Result.constructor-impl((VerifyCardFieldData) JSON.parseObject(iDMComponent.getFields().toString(), VerifyCardFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11721g = (VerifyCardFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11722h = new C0250e0<>();
        this.f11723i = new C0250e0<>();
    }

    @Override // hk.c
    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53452548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-53452548", new Object[]{this})).booleanValue();
        }
        i1();
        return true;
    }

    @NotNull
    public Map<String, Object> c1(@NotNull CreditCardUserInputData creditCardUserInputData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789777483")) {
            return (Map) iSurgeon.surgeon$dispatch("-1789777483", new Object[]{this, creditCardUserInputData});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = creditCardUserInputData.cardNo;
        if (str != null) {
            linkedHashMap.put("cardNo", str);
        }
        String str2 = creditCardUserInputData.persistentCardToken;
        if (str2 != null) {
            linkedHashMap.put("cardToken", str2);
        }
        String str3 = creditCardUserInputData.expiryMonth;
        if (str3 != null) {
            linkedHashMap.put("expiryMonth", str3);
        }
        String str4 = creditCardUserInputData.expiryYear;
        if (str4 != null) {
            linkedHashMap.put("expiryYear", str4);
        }
        String str5 = creditCardUserInputData.cvv2;
        if (str5 != null) {
            linkedHashMap.put("securityCode", str5);
        }
        return linkedHashMap;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    @NotNull
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1527143015") ? (C0250e0) iSurgeon.surgeon$dispatch("-1527143015", new Object[]{this}) : this.f11722h;
    }

    @NotNull
    public final IDMComponent e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114861106") ? (IDMComponent) iSurgeon.surgeon$dispatch("-2114861106", new Object[]{this}) : this.f11719e;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.w
    @NotNull
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660174510") ? (C0250e0) iSurgeon.surgeon$dispatch("-660174510", new Object[]{this}) : this.f11723i;
    }

    @Nullable
    public final VerifyCardFieldData g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2055539796") ? (VerifyCardFieldData) iSurgeon.surgeon$dispatch("2055539796", new Object[]{this}) : this.f11721g;
    }

    @NotNull
    public final Pair<String, String> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230208821")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1230208821", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        VerifyCardFieldData verifyCardFieldData = this.f11721g;
        if (verifyCardFieldData != null && verifyCardFieldData.needVerifyCardNo) {
            arrayList.add(VerifyEntryActivity.SCENE_CARD_NO);
        } else if (verifyCardFieldData != null && verifyCardFieldData.needVerifyCvv) {
            arrayList.add("expired_date");
        } else if (verifyCardFieldData != null && verifyCardFieldData.needVerifyExpiredDate) {
            arrayList.add("cvv");
        } else if (verifyCardFieldData != null && verifyCardFieldData.needVerifyCpf) {
            arrayList.add("cpf");
        }
        return new Pair<>("verifyType", kotlin.collections.y.N(arrayList, (String) null, (String) null, (String) null, (kv1.l) null, 63));
    }

    public final void i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879532195")) {
            iSurgeon.surgeon$dispatch("-879532195", new Object[]{this});
            return;
        }
        IDMComponent iDMComponent = this.f11719e;
        iDMComponent.record();
        iDMComponent.writeFields("action", "CANCEL");
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void j1() {
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD0;
        String str;
        CardDateLayout cardDateLayoutF0;
        String dateString;
        String str2;
        PaymentVerifyCardViewHolder paymentVerifyCardViewHolder;
        CardCvvLayout cardCvvLayoutE0;
        String cvvString;
        PaymentVerifyCardViewHolder paymentVerifyCardViewHolder2;
        CardNumberLayout cardNumberLayoutG0;
        String cardNumber;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754369107")) {
            iSurgeon.surgeon$dispatch("1754369107", new Object[]{this});
            return;
        }
        VerifyCardFieldData verifyCardFieldData = this.f11721g;
        String inputTextString = null;
        com.alibaba.global.payment.sdk.util.q.c(verifyCardFieldData != null ? verifyCardFieldData.ut : null, null, kotlin.collections.i0.k(new Pair[]{h1()}));
        PaymentVerifyCardViewHolder paymentVerifyCardViewHolder3 = this.f11720f;
        if ((paymentVerifyCardViewHolder3 == null || paymentVerifyCardViewHolder3.j0()) && verifyCardFieldData != null) {
            IDMComponent iDMComponent = this.f11719e;
            iDMComponent.record();
            CreditCardUserInputData creditCardUserInputData = new CreditCardUserInputData();
            boolean z10 = verifyCardFieldData.needVerifyCardNo;
            String str3 = CodeInputView.EMPTY_TEXT;
            if (z10 && (paymentVerifyCardViewHolder2 = this.f11720f) != null && (cardNumberLayoutG0 = paymentVerifyCardViewHolder2.g0()) != null && (cardNumber = cardNumberLayoutG0.getCardNumber()) != null) {
                int length = cardNumber.length() - 1;
                int i10 = 0;
                boolean z11 = false;
                while (i10 <= length) {
                    boolean z12 = kotlin.jvm.internal.i.h(cardNumber.charAt(!z11 ? i10 : length), 32) <= 0;
                    if (z11) {
                        if (!z12) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z12) {
                        i10++;
                    } else {
                        z11 = true;
                    }
                }
                String strC = ah1.e.c(length, 1, i10, cardNumber);
                if (strC != null) {
                    creditCardUserInputData.cardNo = kotlin.text.t.p(strC, " ", CodeInputView.EMPTY_TEXT);
                }
            }
            if (verifyCardFieldData.needVerifyCvv && (paymentVerifyCardViewHolder = this.f11720f) != null && (cardCvvLayoutE0 = paymentVerifyCardViewHolder.e0()) != null && (cvvString = cardCvvLayoutE0.getCvvString()) != null) {
                creditCardUserInputData.cvv2 = cvvString;
            }
            if (verifyCardFieldData.needVerifyExpiredDate) {
                PaymentVerifyCardViewHolder paymentVerifyCardViewHolder4 = this.f11720f;
                if (paymentVerifyCardViewHolder4 == null || (cardDateLayoutF0 = paymentVerifyCardViewHolder4.f0()) == null || (dateString = cardDateLayoutF0.getDateString()) == null) {
                    str = CodeInputView.EMPTY_TEXT;
                } else {
                    List listM = kotlin.text.w.M(dateString, new String[]{"/"}, 0, 6);
                    if (listM.isEmpty() || listM.get(0) == null || (str = (String) listM.get(0)) == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    if (listM.size() >= 2 && listM.get(1) != null && (str2 = (String) listM.get(1)) != null) {
                        str3 = str2;
                    }
                }
                creditCardUserInputData.expiryYear = str3;
                creditCardUserInputData.expiryMonth = str;
            }
            if (verifyCardFieldData.needVerifyCpf) {
                PaymentVerifyCardViewHolder paymentVerifyCardViewHolder5 = this.f11720f;
                if (paymentVerifyCardViewHolder5 != null && (textInputWithPrefixSelectLayoutD0 = paymentVerifyCardViewHolder5.d0()) != null) {
                    inputTextString = textInputWithPrefixSelectLayoutD0.getInputTextString();
                }
                creditCardUserInputData.cpf = inputTextString;
            }
            creditCardUserInputData.persistentCardToken = verifyCardFieldData.permToken;
            iDMComponent.writeFields("action", "PAY");
            String str4 = verifyCardFieldData.clientId;
            String str5 = verifyCardFieldData.tokenServerUrl;
            String str6 = verifyCardFieldData.rsaPublicKey;
            String str7 = verifyCardFieldData.customerId;
            if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                return;
            }
            kv1.p<Boolean, String, kotlin.l> pVar = new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentVerifyCardViewModel$handleConfirm$callback$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(boolean z13, @Nullable String str8) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1390691087")) {
                        iSurgeon2.surgeon$dispatch("1390691087", new Object[]{this, Boolean.valueOf(z13), str8});
                        return;
                    }
                    if (z13) {
                        VerifyCardFieldData verifyCardFieldDataG1 = this.this$0.g1();
                        com.alibaba.global.payment.sdk.util.q.f(verifyCardFieldDataG1 != null ? verifyCardFieldDataG1.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                    } else {
                        VerifyCardFieldData verifyCardFieldDataG2 = this.this$0.g1();
                        com.alibaba.global.payment.sdk.util.q.e(verifyCardFieldDataG2 != null ? verifyCardFieldDataG2.ut : null, null, kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", str8 == null ? CodeInputView.EMPTY_TEXT : str8)}));
                    }
                    if (z13) {
                        this.this$0.e1().writeFields("tempToken", str8);
                        this.this$0.f().j(new com.alibaba.arch.lifecycle.b<>(this.this$0));
                    } else {
                        this.this$0.e1().rollBack();
                        C0250e0<com.alibaba.arch.lifecycle.b<String>> c0250e0L = this.this$0.l();
                        Context context = sj.f.f15910b;
                        c0250e0L.j(new com.alibaba.arch.lifecycle.b<>(context != null ? context.getString(2131890093) : null));
                    }
                }
            };
            com.alibaba.global.payment.sdk.util.q.f(verifyCardFieldData.ut, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
            if (verifyCardFieldData.isAgh) {
                sj.c.f15901a.d(str5, str4, str6, str7, c1(creditCardUserInputData), pVar);
                return;
            }
            Context context = sj.f.f15910b;
            if (context == null) {
                return;
            }
            JSONObject fields = iDMComponent.getFields();
            kotlin.jvm.internal.i.e(fields, "idmComponent.fields");
            sj.c.b(context, creditCardUserInputData, fields, pVar);
        }
    }

    public final void m1(@NotNull PaymentVerifyCardViewHolder paymentVerifyCardViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457972513")) {
            iSurgeon.surgeon$dispatch("1457972513", new Object[]{this, paymentVerifyCardViewHolder});
        } else {
            this.f11720f = paymentVerifyCardViewHolder;
        }
    }
}
