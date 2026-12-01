package com.alibaba.global.payment.ui.viewmodel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.credentials.d1;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.BindCardVerifyHelper;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.AliPayResultInfo;
import com.alibaba.global.payment.sdk.pojo.AlipayCardBinQueryResult;
import com.alibaba.global.payment.sdk.pojo.BillingAddressUserInputData;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.pojo.AddCardData;
import com.alibaba.global.payment.ui.pojo.BillingAddressEntryData;
import com.alibaba.global.payment.ui.pojo.CardInfo;
import com.alibaba.global.payment.ui.pojo.CreditCardLocalCachedData;
import com.alibaba.global.payment.ui.pojo.OcrConfigData;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaisku.ui.AISkuNSPropertiesProvider;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.b2;
import com.aliexpress.android.placeorder.ui.popup.AHEPageDialogFragment;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentAddCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentAddCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentAddCardViewModel\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,958:1\n107#2:959\n79#2,22:960\n107#2:982\n79#2,22:983\n107#2:1009\n79#2,22:1010\n107#2:1032\n79#2,22:1033\n37#3,2:1005\n37#3,2:1007\n1#4:1055\n*S KotlinDebug\n*F\n+ 1 PaymentAddCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentAddCardViewModel\n*L\n549#1:959\n549#1:960,22\n571#1:982\n571#1:983,22\n610#1:1009\n610#1:1010,22\n616#1:1032\n616#1:1033,22\n571#1:1005,2\n594#1:1007,2\n*E\n"})
public final class PaymentAddCardViewModel extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b, com.alibaba.global.payment.sdk.viewmodel.d, com.alibaba.global.payment.sdk.viewmodel.w, com.alibaba.global.payment.sdk.viewmodel.m, com.alibaba.global.payment.sdk.viewmodel.n, hk.i, hk.l, com.alibaba.global.payment.sdk.viewmodel.k, com.alibaba.global.payment.sdk.viewmodel.p, com.alibaba.global.payment.sdk.viewmodel.l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a C = new a();

    @Nullable
    public String A;

    @NotNull
    public final vm.b B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f11669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Context f11670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<String> f11671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<String> f11672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C0250e0<AddCardData> f11673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<CreditCardLocalCachedData> f11674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<CreditCardLocalCachedData> f11675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final androidx.p002lifecycle.d0<Pair<AddCardData, CreditCardLocalCachedData>> f11676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<CardInfo> f11677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f11679m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11680n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11681o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11682p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<Boolean>> f11683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11686t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> f11687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public PaymentAddCardViewModel$navToPage$1 f11688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final C0250e0<Pair<String, kv1.p<Boolean, String, kotlin.l>>> f11689w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final ArrayList f11690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final ArrayList f11691y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final BindCardVerifyHelper f11692z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1628567064") ? (String) iSurgeon.surgeon$dispatch("-1628567064", new Object[]{this}) : "EDIT_BILLING_ADDRESS";
        }
    }

    @SourceDebugExtension({"SMAP\nPaymentAddCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentAddCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentAddCardViewModel$PaymentAddCardViewModelParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,958:1\n1#2:959\n*E\n"})
    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2011729161")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-2011729161", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$addCard")) {
                return null;
            }
            PaymentAddCardViewModel paymentAddCardViewModel = new PaymentAddCardViewModel(iDMComponent);
            paymentAddCardViewModel.L1();
            return paymentAddCardViewModel;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentAddCardViewModel(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$addCard");
        kotlin.jvm.internal.i.f(iDMComponent, AHEScrollableLayout.MSG_PROPERTY_data);
        this.f11669c = "https://m.aliexpress.com/w/addaddress.htm";
        this.f11671e = new C0250e0<>();
        this.f11672f = new C0250e0<>();
        C0250e0<AddCardData> c0250e0 = new C0250e0<>();
        this.f11673g = c0250e0;
        this.f11674h = new com.alibaba.global.payment.sdk.model.a<>("creditCardLocalCachedData", this);
        this.f11675i = new com.alibaba.global.payment.sdk.model.a<>("creditCardLocalCachedData-QueryCardBin", this);
        final androidx.p002lifecycle.d0<Pair<AddCardData, CreditCardLocalCachedData>> d0Var = new androidx.p002lifecycle.d0<>();
        final int i10 = 0;
        d0Var.n(c0250e0, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewmodel.g
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        PaymentAddCardViewModel.e1((PaymentAddCardViewModel) this, (androidx.p002lifecycle.d0) d0Var, (AddCardData) obj);
                        break;
                    case 1:
                        AISkuNSPropertiesProvider.AISkuAncNSPropertiesViewHolder.U((AISkuNSPropertiesProvider.AISkuAncNSPropertiesViewHolder) this, (b2) d0Var, (List) obj);
                        break;
                    default:
                        AISkuPanelViewModel.b1((AISkuPanelViewModel) this, (androidx.p002lifecycle.d0) d0Var, (String) obj);
                        break;
                }
            }
        });
        this.f11676j = d0Var;
        this.f11677k = new com.alibaba.global.payment.sdk.model.a<>("cardInfoOcrResultCachedData", this);
        this.f11678l = new C0250e0<>();
        this.f11679m = new LinkedHashMap();
        this.f11680n = new C0250e0<>();
        this.f11681o = new C0250e0<>();
        this.f11682p = new C0250e0<>();
        this.f11683q = new C0250e0<>();
        this.f11684r = new C0250e0<>();
        this.f11685s = new C0250e0<>();
        this.f11686t = new C0250e0<>();
        this.f11687u = new C0250e0<>();
        this.f11689w = new C0250e0<>();
        this.f11690x = new ArrayList();
        this.f11691y = new ArrayList();
        this.f11692z = new BindCardVerifyHelper();
        this.B = new vm.b("action_open_wallet_address_add", new androidx.credentials.playservices.j(this, 1));
    }

    public static EventStatus X0(PaymentAddCardViewModel paymentAddCardViewModel, xm.a aVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065425031")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("2065425031", new Object[]{paymentAddCardViewModel, aVar});
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        if (aVar == null) {
            return EventStatus.SUCCESS;
        }
        Object objA = aVar.a();
        Long l10 = objA instanceof Long ? (Long) objA : null;
        if (l10 == null || (string = l10.toString()) == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        paymentAddCardViewModel.O0().writeFields("billingAddressId", string);
        paymentAddCardViewModel.f().j(new com.alibaba.arch.lifecycle.b<>(paymentAddCardViewModel));
        return EventStatus.SUCCESS;
    }

    public static void Y0(PaymentAddCardViewModel paymentAddCardViewModel, BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686575274")) {
            iSurgeon.surgeon$dispatch("1686575274", new Object[]{paymentAddCardViewModel, basePageViewModel$Companion$excuteCollect$1});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        HashMap map = new HashMap();
        map.put("collectParams", paymentAddCardViewModel.f11679m);
        basePageViewModel$Companion$excuteCollect$1.invoke(Boolean.TRUE, map);
        paymentAddCardViewModel.R1();
    }

    public static void Z0(final com.alibaba.aliexpress.android.search.activate.nav.view.a aVar, final e eVar, final PaymentAddCardViewModel paymentAddCardViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151706372")) {
            iSurgeon.surgeon$dispatch("151706372", new Object[]{paymentAddCardViewModel, aVar, eVar});
        } else {
            kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
            paymentAddCardViewModel.j1(new Runnable() { // from class: com.alibaba.global.payment.ui.viewmodel.i
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentAddCardViewModel.c1(aVar, eVar, paymentAddCardViewModel);
                }
            }, aVar);
        }
    }

    public static void a1(PaymentAddCardViewModel paymentAddCardViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766551075")) {
            iSurgeon.surgeon$dispatch("1766551075", new Object[]{paymentAddCardViewModel});
        } else {
            kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
            paymentAddCardViewModel.f().j(new com.alibaba.arch.lifecycle.b<>(paymentAddCardViewModel));
        }
    }

    public static void b1(PaymentAddCardViewModel paymentAddCardViewModel, BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192662825")) {
            iSurgeon.surgeon$dispatch("192662825", new Object[]{paymentAddCardViewModel, basePageViewModel$Companion$excuteCollect$1});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        C0250e0<com.alibaba.arch.lifecycle.b<Boolean>> c0250e0N0 = paymentAddCardViewModel.n0();
        Boolean bool = Boolean.FALSE;
        c0250e0N0.j(new com.alibaba.arch.lifecycle.b<>(bool));
        basePageViewModel$Companion$excuteCollect$1.invoke(bool, (Object) null);
    }

    public static void c1(com.alibaba.aliexpress.android.search.activate.nav.view.a aVar, e eVar, PaymentAddCardViewModel paymentAddCardViewModel) {
        C0250e0<AddCardData> c0250e0;
        AddCardData addCardDataD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077379290")) {
            iSurgeon.surgeon$dispatch("2077379290", new Object[]{paymentAddCardViewModel, eVar, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        CreditCardLocalCachedData creditCardLocalCachedDataD = paymentAddCardViewModel.f11675i.d();
        if (creditCardLocalCachedDataD == null || true != creditCardLocalCachedDataD.isSaveCardChecked || (addCardDataD = (c0250e0 = paymentAddCardViewModel.f11673g).d()) == null || true != addCardDataD.freeCardVerify) {
            eVar.run();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1304042415")) {
            iSurgeon2.surgeon$dispatch("-1304042415", new Object[]{paymentAddCardViewModel, eVar, aVar});
            return;
        }
        AddCardData addCardDataD2 = c0250e0.d();
        if (addCardDataD2 == null) {
            aVar.run();
        } else {
            Object obj = paymentAddCardViewModel.f11679m.get("tempToken");
            paymentAddCardViewModel.f11692z.d(obj instanceof String ? (String) obj : null, addCardDataD2.bindCardBizScene, com.alibaba.global.payment.sdk.util.p.f11171a.k(), new j(aVar, eVar, paymentAddCardViewModel));
        }
    }

    public static void d1(String str, PaymentAddCardViewModel paymentAddCardViewModel, BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206464673")) {
            iSurgeon.surgeon$dispatch("1206464673", new Object[]{str, paymentAddCardViewModel, basePageViewModel$Companion$excuteCollect$1});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        HashMap map = new HashMap();
        Boolean bool = Boolean.TRUE;
        map.put("showEdit", bool);
        map.put("foldTitle", com.alibaba.global.payment.sdk.util.j.b(str));
        C0250e0<AddCardData> c0250e0 = paymentAddCardViewModel.f11673g;
        AddCardData addCardDataD = c0250e0.d();
        if ((addCardDataD == null || (strD = addCardDataD.cardBrand) == null) && (strD = paymentAddCardViewModel.f11671e.d()) == null) {
            strD = CodeInputView.EMPTY_TEXT;
        }
        AddCardData addCardDataD2 = c0250e0.d();
        map.put("foldIcon", com.alibaba.global.payment.sdk.util.j.a(strD, addCardDataD2 != null ? addCardDataD2.cardBrandItemList : null));
        map.put("collectParams", paymentAddCardViewModel.f11679m);
        basePageViewModel$Companion$excuteCollect$1.invoke(bool, map);
        paymentAddCardViewModel.R1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "361061635")) {
            iSurgeon2.surgeon$dispatch("361061635", new Object[]{paymentAddCardViewModel});
            return;
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD = paymentAddCardViewModel.f11675i.d();
        if (creditCardLocalCachedDataD == null) {
            creditCardLocalCachedDataD = new CreditCardLocalCachedData();
        }
        creditCardLocalCachedDataD.cardCountry = paymentAddCardViewModel.f11672f.d();
        paymentAddCardViewModel.f11674h.m(creditCardLocalCachedDataD);
    }

    public static void e1(PaymentAddCardViewModel paymentAddCardViewModel, androidx.p002lifecycle.d0 d0Var, AddCardData addCardData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170148401")) {
            iSurgeon.surgeon$dispatch("-170148401", new Object[]{paymentAddCardViewModel, d0Var, addCardData});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "this$0");
        CreditCardLocalCachedData creditCardLocalCachedDataD = paymentAddCardViewModel.f11675i.d();
        if (creditCardLocalCachedDataD == null) {
            creditCardLocalCachedDataD = paymentAddCardViewModel.f11674h.d();
        }
        CreditCardLocalCachedData creditCardLocalCachedDataCopy = creditCardLocalCachedDataD != null ? creditCardLocalCachedDataD.copy() : null;
        if (addCardData != null) {
            d0Var.m(new Pair(addCardData, creditCardLocalCachedDataCopy));
        }
        if (creditCardLocalCachedDataCopy != null) {
            paymentAddCardViewModel.f11672f.m(creditCardLocalCachedDataCopy.cardCountry);
        }
    }

    public static final void f1(PaymentAddCardViewModel paymentAddCardViewModel, String str) {
        paymentAddCardViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646888038")) {
            iSurgeon.surgeon$dispatch("646888038", new Object[]{paymentAddCardViewModel, str});
        } else if (str == null || str.length() == 0 || kotlin.jvm.internal.i.a(str, paymentAddCardViewModel.A)) {
            paymentAddCardViewModel.f().j(new com.alibaba.arch.lifecycle.b<>(paymentAddCardViewModel));
        }
    }

    public static final void g1(PaymentAddCardViewModel paymentAddCardViewModel, Map map) {
        String string;
        paymentAddCardViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821554316")) {
            iSurgeon.surgeon$dispatch("821554316", new Object[]{paymentAddCardViewModel, map});
            return;
        }
        JSONObject fields = paymentAddCardViewModel.getData().getFields();
        if (fields == null || (string = fields.getString("canIntelligentRepay")) == null || !Boolean.parseBoolean(string)) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        paymentAddCardViewModel.getData().writeFields("intelligentRetryCacheKey", strValueOf);
        paymentAddCardViewModel.f11679m.put("intelligentRetryCacheKey", strValueOf);
        com.alibaba.global.payment.sdk.util.o.f11170a.b(strValueOf, map);
    }

    public static final void h1(PaymentAddCardViewModel paymentAddCardViewModel, String str, boolean z10) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        paymentAddCardViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611444022")) {
            iSurgeon.surgeon$dispatch("-1611444022", new Object[]{paymentAddCardViewModel, Boolean.valueOf(z10), str});
            return;
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD = paymentAddCardViewModel.f11675i.d();
        CardInfo cardInfoD = paymentAddCardViewModel.f11677k.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("result", z10 ? "success" : "failure");
        if (str != null) {
        }
        String str9 = sj.f.f15911c;
        String str10 = CodeInputView.EMPTY_TEXT;
        if (str9 == null) {
            str9 = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("pageName", str9);
        if (cardInfoD != null && (str8 = cardInfoD.ocrType) != null) {
        }
        if (cardInfoD != null && (str7 = cardInfoD.bankNumber) != null) {
        }
        if (cardInfoD != null && (str6 = cardInfoD.expireTime) != null) {
        }
        if (cardInfoD != null && (str5 = cardInfoD.holderName) != null) {
        }
        if (creditCardLocalCachedDataD != null && (str4 = creditCardLocalCachedDataD.cardNo) != null) {
        }
        if (creditCardLocalCachedDataD != null && (str3 = creditCardLocalCachedDataD.expireDate) != null) {
        }
        if (creditCardLocalCachedDataD != null && (str2 = creditCardLocalCachedDataD.cardHolderName) != null) {
            linkedHashMap.put("holderName", str2);
        }
        fk.a aVar = fk.a.f13387a;
        if (z10) {
            String strL = aVar.l();
            if (strL != null) {
                str10 = strL;
            }
            com.alibaba.global.payment.sdk.util.p.e(str10, linkedHashMap);
            return;
        }
        String strK = aVar.k();
        if (strK != null) {
            str10 = strK;
        }
        com.alibaba.global.payment.sdk.util.p.e(str10, linkedHashMap);
    }

    public static final void i1(PaymentAddCardViewModel paymentAddCardViewModel, String str, boolean z10) {
        Object obj;
        Object obj2;
        String str2;
        String str3;
        String str4;
        AddCardData addCardDataD;
        String str5;
        String str6;
        boolean zBooleanValue = true;
        paymentAddCardViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015901094")) {
            iSurgeon.surgeon$dispatch("2015901094", new Object[]{paymentAddCardViewModel, str, Boolean.valueOf(z10)});
            return;
        }
        try {
            obj = Result.constructor-impl(JSON.toJSONString(paymentAddCardViewModel.f11691y));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str7 = (String) obj;
        try {
            obj2 = Result.constructor-impl(JSON.toJSONString(paymentAddCardViewModel.f11690x));
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(kotlin.g.a(th3));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        String str8 = (String) obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str7 != null) {
        }
        if (str8 != null) {
        }
        linkedHashMap.put("result", z10 ? "true" : "false");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1426558331")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1426558331", new Object[]{paymentAddCardViewModel})).booleanValue();
        } else {
            CreditCardLocalCachedData creditCardLocalCachedDataD = paymentAddCardViewModel.f11675i.d();
            C0250e0<AddCardData> c0250e0 = paymentAddCardViewModel.f11673g;
            AddCardData addCardDataD2 = c0250e0.d();
            boolean zEquals = "false".equals(addCardDataD2 != null ? addCardDataD2.needHolderName : null);
            if (creditCardLocalCachedDataD == null || (str2 = creditCardLocalCachedDataD.cardNo) == null || !(!kotlin.text.w.E(str2)) || ((!zEquals && ((str6 = creditCardLocalCachedDataD.cardHolderName) == null || !(!kotlin.text.w.E(str6)))) || (str3 = creditCardLocalCachedDataD.expireDate) == null || !(!kotlin.text.w.E(str3)) || (str4 = creditCardLocalCachedDataD.cvv2) == null || !(!kotlin.text.w.E(str4)) || (addCardDataD = c0250e0.d()) == null || !addCardDataD.needCpf || (str5 = creditCardLocalCachedDataD.cpf) == null || !(!kotlin.text.w.E(str5)))) {
                zBooleanValue = false;
            }
        }
        linkedHashMap.put("isFormComplete", String.valueOf(zBooleanValue));
        com.alibaba.global.payment.sdk.util.p.e(str, linkedHashMap);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.d
    @NotNull
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2120263856") ? (C0250e0) iSurgeon.surgeon$dispatch("-2120263856", new Object[]{this}) : this.f11681o;
    }

    @Nullable
    public final String B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180575000")) {
            return (String) iSurgeon.surgeon$dispatch("180575000", new Object[]{this});
        }
        AddCardData addCardDataD = this.f11673g.d();
        OcrConfigData ocrConfigData = addCardDataD != null ? addCardDataD.ocrConfig : null;
        if (ocrConfigData == null || ocrConfigData.isLegacy()) {
            return null;
        }
        return ocrConfigData.bubbleTip;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.l
    @NotNull
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555938074") ? (C0250e0) iSurgeon.surgeon$dispatch("-555938074", new Object[]{this}) : this.f11686t;
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669833691")) {
            return (String) iSurgeon.surgeon$dispatch("1669833691", new Object[]{this});
        }
        String strV1 = v1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1579864384")) {
            return (String) iSurgeon2.surgeon$dispatch("-1579864384", new Object[]{this, strV1});
        }
        if (strV1 == null || !(!kotlin.text.w.E(strV1))) {
            return CodeInputView.EMPTY_TEXT;
        }
        int length = strV1.length();
        if (strV1.length() <= 4) {
            return CodeInputView.EMPTY_TEXT;
        }
        int i10 = length - 4;
        String strSubstring = strV1.substring(i10, length);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("*");
        }
        return gk.b.a(sb2, strSubstring, "echoFirstPartNumberSB.toString()");
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.m
    @NotNull
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<Boolean>> n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-666171000") ? (C0250e0) iSurgeon.surgeon$dispatch("-666171000", new Object[]{this}) : this.f11683q;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.p
    @NotNull
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-213886015") ? (C0250e0) iSurgeon.surgeon$dispatch("-213886015", new Object[]{this}) : this.f11687u;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.w
    @NotNull
    /* JADX INFO: renamed from: F1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "378693582") ? (C0250e0) iSurgeon.surgeon$dispatch("378693582", new Object[]{this}) : this.f11682p;
    }

    public final void G1() {
        OcrConfigData ocrConfigData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813681259")) {
            iSurgeon.surgeon$dispatch("-813681259", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AddCardData addCardDataD = this.f11673g.d();
        if (addCardDataD != null && (ocrConfigData = addCardDataD.ocrConfig) != null) {
            String str = ocrConfigData.ocrType;
            if (str != null) {
            }
            String str2 = ocrConfigData.ocrUrl;
            if (str2 != null) {
                linkedHashMap.put("url", str2);
            }
        }
        com.alibaba.global.payment.sdk.util.p.c("Cards_Page_scan_click", linkedHashMap, "scan");
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "952010567") ? (C0250e0) iSurgeon2.surgeon$dispatch("952010567", new Object[]{this}) : this.f11685s).j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void H1(@NotNull String str) {
        String strK1;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892983427")) {
            iSurgeon.surgeon$dispatch("-892983427", new Object[]{this, str});
        } else {
            if (this.f11673g.d() == null || (strK1 = K1(str)) == null) {
                return;
            }
            M1(new Runnable() { // from class: com.alibaba.global.payment.ui.viewmodel.h
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            PaymentAddCardViewModel.a1((PaymentAddCardViewModel) this);
                            break;
                        case 1:
                            AHEPageDialogFragment.L2((AHEPageDialogFragment) this);
                            break;
                        case 2:
                            com.aliexpress.module.navigation.s.a((com.aliexpress.module.navigation.s) this);
                            break;
                        default:
                            o61.g0.z((m61.g) this);
                            break;
                    }
                }
            }, strK1);
        }
    }

    public final boolean I1() {
        String str;
        String str2;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760727572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-760727572", new Object[]{this})).booleanValue();
        }
        AddCardData addCardDataD = this.f11673g.d();
        if (addCardDataD == null || addCardDataD.disabledCardNumberField) {
            return false;
        }
        OcrConfigData ocrConfigData = addCardDataD.ocrConfig;
        if (ocrConfigData != null && !ocrConfigData.isLegacy() && (str2 = ocrConfigData.ocrUrl) != null && str2.length() != 0) {
            z10 = true;
        }
        if (z10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (ocrConfigData != null && (str = ocrConfigData.ocrType) != null) {
                linkedHashMap.put("ocrType", str);
            }
            com.alibaba.global.payment.sdk.util.p.h("Cards_Page_scan_exp", linkedHashMap, "scan");
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r15v14, types: [com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$navToPage$1] */
    public final void J1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762353777")) {
            iSurgeon.surgeon$dispatch("-1762353777", new Object[]{this, str});
            return;
        }
        vm.b bVar = this.B;
        if (str != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1987642956")) {
                iSurgeon2.surgeon$dispatch("1987642956", new Object[]{this, str});
                return;
            }
            this.A = str;
            u().j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, null, false, null, 10)));
            vm.e.a().b(bVar);
            if (this.f11688v != null || sj.f.f15910b == null) {
                return;
            }
            this.f11688v = new BroadcastReceiver() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$navToPage$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2070643708")) {
                        iSurgeon3.surgeon$dispatch("-2070643708", new Object[]{this, context, intent});
                    } else {
                        PaymentAddCardViewModel.f1(this.this$0, intent != null ? intent.getStringExtra("origUrl") : null);
                    }
                }
            };
            Context context = sj.f.f15910b;
            kotlin.jvm.internal.i.c(context);
            l2.a aVarB = l2.a.b(context);
            PaymentAddCardViewModel$navToPage$1 paymentAddCardViewModel$navToPage$1 = this.f11688v;
            kotlin.jvm.internal.i.c(paymentAddCardViewModel$navToPage$1);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("walletProcessSuccess");
            kotlin.l lVar = kotlin.l.a;
            aVarB.c(paymentAddCardViewModel$navToPage$1, intentFilter);
            return;
        }
        AddCardData addCardDataD = this.f11673g.d();
        String str2 = addCardDataD != null ? addCardDataD.billingAddressId : null;
        String str3 = addCardDataD != null ? addCardDataD.bizScene : null;
        String str4 = addCardDataD != null ? addCardDataD.cardBinCountry : null;
        BillingAddressEntryData billingAddressEntryData = addCardDataD != null ? addCardDataD.addCardBillingAddress : null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2120405871")) {
            iSurgeon3.surgeon$dispatch("-2120405871", new Object[]{this, str2, str3, str4, billingAddressEntryData});
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1740177796")) {
            iSurgeon4.surgeon$dispatch("-1740177796", new Object[]{this});
        } else {
            vm.e.a().b(bVar);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("canBack", true);
        bundle.putString("addressId", str2);
        bundle.putString("country", str4);
        bundle.putString("title", billingAddressEntryData != null ? billingAddressEntryData.addressTitle : null);
        bundle.putString("content", billingAddressEntryData != null ? billingAddressEntryData.addressSubTitle : null);
        bundle.putString("biz_scene", str3);
        bundle.putString("channel", str3);
        u().j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(this.f11669c, null, false, bundle, 2)));
    }

    public final String K1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305867021")) {
            return (String) iSurgeon.surgeon$dispatch("-305867021", new Object[]{this, str});
        }
        if (str == null || str.length() == 0 || UltronCreditCardValidationUtil.d(str) != UltronCardFieldValidationErrorTypeEnum.SUCCESS) {
            return null;
        }
        return kotlin.text.t.p(str, " ", CodeInputView.EMPTY_TEXT);
    }

    public final void L1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684271794")) {
            iSurgeon.surgeon$dispatch("684271794", new Object[]{this});
            return;
        }
        try {
            obj = Result.constructor-impl((AddCardData) JSON.toJavaObject(getData().getFields(), AddCardData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isSuccess-impl(obj)) {
            this.f11673g.m((AddCardData) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$queryCardBin$1] */
    public final void M1(final Runnable runnable, final String str) {
        String strSubstring;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005586476")) {
            iSurgeon.surgeon$dispatch("-1005586476", new Object[]{this, str, runnable});
            return;
        }
        try {
            final AddCardData addCardDataD = this.f11673g.d();
            if (addCardDataD != null && str.length() != 0) {
                com.alibaba.global.payment.sdk.util.p.e("paymentQueryCardBin", null);
                com.alibaba.global.payment.sdk.util.q.f(addCardDataD.ut, "queryCardBin", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
                n0().j(new com.alibaba.arch.lifecycle.b<>(Boolean.TRUE));
                if (addCardDataD.prefixIndexLength > 0) {
                    int length = str.length();
                    int i10 = addCardDataD.prefixIndexLength;
                    if (length > i10) {
                        strSubstring = str.substring(0, i10);
                        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = str;
                    }
                } else {
                    strSubstring = str;
                }
                getData().writeFields("prefixIndex", strSubstring);
                this.f11679m.put("prefixIndex", strSubstring);
                Context context = sj.f.f15910b;
                String str2 = addCardDataD.queryCardBinType;
                kotlin.jvm.internal.i.e(str2, "addCardData.queryCardBinType");
                sj.c.e(context, str2, addCardDataD.queryCardBinUrl, addCardDataD.queryCardBinRsaPublicKey, addCardDataD.clientId, addCardDataD.queryCardBinTimeout, str, new kv1.q<Boolean, AlipayCardBinQueryResult.BodyPart, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$queryCardBin$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (AlipayCardBinQueryResult.BodyPart) obj2, (String) obj3);
                        return kotlin.l.a;
                    }

                    public final void invoke(boolean z10, @Nullable AlipayCardBinQueryResult.BodyPart bodyPart, @Nullable String str3) {
                        AliPayResultInfo aliPayResultInfo;
                        Pair pair;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1889173517")) {
                            iSurgeon2.surgeon$dispatch("1889173517", new Object[]{this, Boolean.valueOf(z10), bodyPart, str3});
                            return;
                        }
                        if (z10) {
                            com.alibaba.global.payment.sdk.util.q.f(addCardDataD.ut, "queryCardBin", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                        } else {
                            JSONObject jSONObject = addCardDataD.ut;
                            String str4 = (bodyPart == null || (aliPayResultInfo = bodyPart.resultInfo) == null) ? null : aliPayResultInfo.resultCode;
                            if (str4 == null) {
                                str4 = CodeInputView.EMPTY_TEXT;
                            }
                            com.alibaba.global.payment.sdk.util.q.e(jSONObject, "queryCardBin", kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", str4)}));
                        }
                        if (!z10 || bodyPart == null) {
                            JSONObject fields = this.getData().getFields();
                            if (fields != null) {
                                fields.remove("cardBrand");
                            }
                            JSONObject fields2 = this.getData().getFields();
                            if (fields2 != null) {
                                fields2.remove("recommendCardBrand");
                            }
                            JSONObject fields3 = this.getData().getFields();
                            if (fields3 != null) {
                                fields3.remove("localCardBrand");
                            }
                            JSONObject fields4 = this.getData().getFields();
                            if (fields4 != null) {
                                fields4.remove("cardBinCountry");
                            }
                            JSONObject fields5 = this.getData().getFields();
                            if (fields5 != null) {
                                fields5.remove("cardBinCountryCode");
                            }
                            JSONObject fields6 = this.getData().getFields();
                            if (fields6 != null) {
                                fields6.remove("cardClass");
                            }
                            JSONObject fields7 = this.getData().getFields();
                            if (fields7 != null) {
                                fields7.remove("cardIssuer");
                            }
                            JSONObject fields8 = this.getData().getFields();
                            if (fields8 != null) {
                                fields8.remove("cardIssuerCode");
                            }
                            JSONObject fields9 = this.getData().getFields();
                            if (fields9 != null) {
                                fields9.remove("cardBin");
                            }
                            JSONObject fields10 = this.getData().getFields();
                            if (fields10 != null) {
                                fields10.remove("binBlockStatus");
                            }
                            this.f11679m.remove("cardBrand");
                            this.f11679m.remove("binBlockStatus");
                            this.f11679m.remove("recommendCardBrand");
                            this.f11679m.remove("cardBinCountry");
                            this.f11679m.remove("cardBinCountryCode");
                            this.f11679m.remove("cardClass");
                            this.f11679m.remove("cardBin");
                            this.f11679m.remove("cardIssuer");
                            this.f11679m.remove("cardIssuerCode");
                            CardTypeEnum cardTypeEnumA = UltronCreditCardValidationUtil.a(str);
                            kotlin.jvm.internal.i.e(cardTypeEnumA, "getCardTypeByCardNumber(cardNumber)");
                            LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{new Pair("cardBrand", cardTypeEnumA.getValue()), new Pair("message", str3)});
                            if ((bodyPart != null ? bodyPart.resultInfo : null) != null) {
                                linkedHashMapK.put("resultCode", bodyPart.resultInfo.resultCode);
                                linkedHashMapK.put("resultCodeId", bodyPart.resultInfo.resultCodeId);
                                linkedHashMapK.put("resultMsg", bodyPart.resultInfo.resultMsg);
                                linkedHashMapK.put("resultStatus", bodyPart.resultInfo.resultStatus);
                            }
                            com.alibaba.global.payment.sdk.util.p.e("paymentQueryCardBinError", linkedHashMapK);
                            pair = new Pair(cardTypeEnumA.getValue(), CodeInputView.EMPTY_TEXT);
                        } else {
                            this.getData().writeFields("cardBrand", bodyPart.cardBrand);
                            this.getData().writeFields("recommendCardBrand", bodyPart.recommendCardBrand);
                            this.getData().writeFields("localCardBrand", bodyPart.localCardBrand);
                            this.getData().writeFields("cardBinCountry", bodyPart.country);
                            this.getData().writeFields("cardBinCountryCode", bodyPart.countryCode);
                            this.getData().writeFields("cardClass", bodyPart.cardClass);
                            this.getData().writeFields("cardIssuer", bodyPart.cardIssuer);
                            this.getData().writeFields("cardIssuerCode", bodyPart.cardIssuerCode);
                            this.getData().writeFields("cardBin", bodyPart.cardBin);
                            this.getData().writeFields("binBlockStatus", Boolean.valueOf(bodyPart.binBlockStatus));
                            LinkedHashMap linkedHashMap = this.f11679m;
                            String str5 = bodyPart.cardBrand;
                            kotlin.jvm.internal.i.e(str5, "bodyPart.cardBrand");
                            linkedHashMap.put("cardBrand", str5);
                            this.f11679m.put("binBlockStatus", Boolean.valueOf(bodyPart.binBlockStatus));
                            LinkedHashMap linkedHashMap2 = this.f11679m;
                            String str6 = bodyPart.recommendCardBrand;
                            kotlin.jvm.internal.i.e(str6, "bodyPart.recommendCardBrand");
                            linkedHashMap2.put("recommendCardBrand", str6);
                            LinkedHashMap linkedHashMap3 = this.f11679m;
                            String str7 = bodyPart.country;
                            kotlin.jvm.internal.i.e(str7, "bodyPart.country");
                            linkedHashMap3.put("cardBinCountry", str7);
                            LinkedHashMap linkedHashMap4 = this.f11679m;
                            String str8 = bodyPart.countryCode;
                            kotlin.jvm.internal.i.e(str8, "bodyPart.countryCode");
                            linkedHashMap4.put("cardBinCountryCode", str8);
                            LinkedHashMap linkedHashMap5 = this.f11679m;
                            String str9 = bodyPart.cardClass;
                            kotlin.jvm.internal.i.e(str9, "bodyPart.cardClass");
                            linkedHashMap5.put("cardClass", str9);
                            LinkedHashMap linkedHashMap6 = this.f11679m;
                            String str10 = bodyPart.cardBin;
                            kotlin.jvm.internal.i.e(str10, "bodyPart.cardBin");
                            linkedHashMap6.put("cardBin", str10);
                            String str11 = bodyPart.cardIssuer;
                            if (str11 != null) {
                                this.f11679m.put("cardIssuer", str11);
                            }
                            String str12 = bodyPart.cardIssuerCode;
                            if (str12 != null) {
                                this.f11679m.put("cardIssuerCode", str12);
                            }
                            com.alibaba.global.payment.sdk.util.p.e("paymentQueryCardBinSuccess", kotlin.collections.i0.i(new Pair[]{new Pair("cardBrand", bodyPart.cardBrand), new Pair("recommendCardBrand", bodyPart.recommendCardBrand)}));
                            pair = new Pair(bodyPart.cardBrand, bodyPart.country);
                        }
                        String str13 = (String) pair.component1();
                        String str14 = (String) pair.component2();
                        this.getData().writeFields("cardBrand", str13);
                        this.getData().writeFields("cardMaskNo", com.alibaba.global.payment.sdk.util.j.b(str));
                        this.getData().writeFields("enc", bodyPart != null ? bodyPart.enc : null);
                        this.getData().writeFields("supportCardFundings", bodyPart != null ? bodyPart.supportCardFundings : null);
                        this.s1().m(bodyPart != null ? bodyPart.cardBrand : null);
                        this.t1().m(str14);
                        runnable.run();
                    }
                });
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void Q1(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113895482")) {
            iSurgeon.surgeon$dispatch("1113895482", new Object[]{this, context});
        } else {
            this.f11670d = context;
        }
    }

    public final void R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319500418")) {
            iSurgeon.surgeon$dispatch("319500418", new Object[]{this, Boolean.TRUE});
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("result", "success");
        String strN = fk.a.f13387a.n();
        if (strN == null) {
            strN = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.util.p.e(strN, linkedHashMapC);
    }

    public final void S1(@NotNull CreditCardLocalCachedData.CardFocusKey cardFocusKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887108229")) {
            iSurgeon.surgeon$dispatch("1887108229", new Object[]{this, cardFocusKey});
            return;
        }
        kotlin.jvm.internal.i.f(cardFocusKey, "focusKey");
        if (cardFocusKey != CreditCardLocalCachedData.CardFocusKey.NONE) {
            com.alibaba.global.payment.sdk.model.a<CreditCardLocalCachedData> aVar = this.f11675i;
            CreditCardLocalCachedData creditCardLocalCachedDataD = aVar.d();
            if (creditCardLocalCachedDataD == null) {
                creditCardLocalCachedDataD = new CreditCardLocalCachedData();
            }
            creditCardLocalCachedDataD.cardFocusKey = cardFocusKey;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1646571564")) {
                iSurgeon2.surgeon$dispatch("-1646571564", new Object[]{this, creditCardLocalCachedDataD});
            } else {
                aVar.m(creditCardLocalCachedDataD);
            }
        }
    }

    @Override // hk.c
    public final boolean T0() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052417536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1052417536", new Object[]{this})).booleanValue();
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD = this.f11675i.d();
        return ((creditCardLocalCachedDataD == null || (str8 = creditCardLocalCachedDataD.cardNo) == null || str8.length() <= 0) && (creditCardLocalCachedDataD == null || (str7 = creditCardLocalCachedDataD.cardHolderName) == null || str7.length() <= 0) && ((creditCardLocalCachedDataD == null || (str6 = creditCardLocalCachedDataD.expireDate) == null || str6.length() <= 0) && ((creditCardLocalCachedDataD == null || (str5 = creditCardLocalCachedDataD.cvv2) == null || str5.length() <= 0) && ((creditCardLocalCachedDataD == null || (str4 = creditCardLocalCachedDataD.cpf) == null || str4.length() <= 0) && ((creditCardLocalCachedDataD == null || (str3 = creditCardLocalCachedDataD.birth) == null || str3.length() <= 0) && ((creditCardLocalCachedDataD == null || (str2 = creditCardLocalCachedDataD.bizNo) == null || str2.length() <= 0) && (creditCardLocalCachedDataD == null || (str = creditCardLocalCachedDataD.password) == null || str.length() <= 0))))))) ? false : true;
    }

    public final void U1(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081367511")) {
            iSurgeon.surgeon$dispatch("-2081367511", new Object[]{this, str, str2, str3, str4, str5, str6, str7, str8, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        com.alibaba.global.payment.sdk.model.a<CreditCardLocalCachedData> aVar = this.f11675i;
        CreditCardLocalCachedData creditCardLocalCachedDataD = aVar.d();
        if (creditCardLocalCachedDataD == null) {
            creditCardLocalCachedDataD = new CreditCardLocalCachedData();
        }
        creditCardLocalCachedDataD.cardNo = str;
        creditCardLocalCachedDataD.cardHolderName = str2;
        creditCardLocalCachedDataD.cardCountry = this.f11672f.d();
        creditCardLocalCachedDataD.expireDate = str3;
        creditCardLocalCachedDataD.cvv2 = str4;
        String str9 = CodeInputView.EMPTY_TEXT;
        creditCardLocalCachedDataD.cpf = str5 == null ? CodeInputView.EMPTY_TEXT : str5;
        creditCardLocalCachedDataD.birth = str6 == null ? CodeInputView.EMPTY_TEXT : str6;
        creditCardLocalCachedDataD.bizNo = str7 == null ? CodeInputView.EMPTY_TEXT : str7;
        creditCardLocalCachedDataD.bizNoChecked = z10;
        if (str8 != null) {
            str9 = str8;
        }
        creditCardLocalCachedDataD.password = str9;
        creditCardLocalCachedDataD.isSaveCardChecked = z11;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1646571564")) {
            iSurgeon2.surgeon$dispatch("-1646571564", new Object[]{this, creditCardLocalCachedDataD});
        } else {
            aVar.m(creditCardLocalCachedDataD);
        }
    }

    @Override // hk.c
    public final void V(@NotNull final kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948992470")) {
            iSurgeon.surgeon$dispatch("-948992470", new Object[]{this, pVar});
        } else {
            J0().j(new com.alibaba.arch.lifecycle.b<>("SCROLL_TOP"));
            this.f11689w.m(new Pair<>("full", new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$validate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(boolean z10, @Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-380673296")) {
                        iSurgeon2.surgeon$dispatch("-380673296", new Object[]{this, Boolean.valueOf(z10), str});
                    } else {
                        pVar.invoke(Boolean.valueOf(z10), (Object) null);
                        PaymentAddCardViewModel.i1(this, fk.a.f13387a.z(), z10);
                    }
                }
            }));
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986883584")) {
            iSurgeon.surgeon$dispatch("986883584", new Object[]{this, pVar});
            return;
        }
        final BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1 = (BasePageViewModel$Companion$excuteCollect$1) pVar;
        final com.alibaba.aliexpress.android.search.activate.nav.view.a aVar = new com.alibaba.aliexpress.android.search.activate.nav.view.a(this, basePageViewModel$Companion$excuteCollect$1, 1);
        AddCardData addCardDataD = this.f11673g.d();
        if ("EDIT_BILLING_ADDRESS".equals(addCardDataD != null ? addCardDataD.bizScene : null)) {
            j1(new Runnable() { // from class: com.alibaba.global.payment.ui.viewmodel.d
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            PaymentAddCardViewModel.Y0((PaymentAddCardViewModel) this, (BasePageViewModel$Companion$excuteCollect$1) basePageViewModel$Companion$excuteCollect$1);
                            return;
                        case 1:
                            com.google.firebase.components.m mVar = (com.google.firebase.components.m) this;
                            wk1.a aVar2 = (wk1.a) basePageViewModel$Companion$excuteCollect$1;
                            synchronized (mVar) {
                                try {
                                    if (mVar.b == null) {
                                        mVar.a.add(aVar2);
                                    } else {
                                        mVar.b.add(aVar2.get());
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return;
                        default:
                            String str = (String) this;
                            AppEvent appEvent = (AppEvent) basePageViewModel$Companion$excuteCollect$1;
                            if (dh1.a.b(ug1.a.class)) {
                                return;
                            }
                            try {
                                kotlin.jvm.internal.i.f(str, "$applicationId");
                                kotlin.jvm.internal.i.f(appEvent, "$event");
                                RemoteServiceWrapper remoteServiceWrapper = RemoteServiceWrapper.a;
                                List listB = kotlin.collections.q.b(appEvent);
                                if (dh1.a.b(RemoteServiceWrapper.class)) {
                                    return;
                                }
                                try {
                                    RemoteServiceWrapper.a.b(RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS, str, listB);
                                    return;
                                } catch (Throwable th3) {
                                    dh1.a.a(RemoteServiceWrapper.class, th3);
                                    return;
                                }
                            } catch (Throwable th4) {
                                dh1.a.a(ug1.a.class, th4);
                                return;
                            }
                    }
                }
            }, aVar);
            return;
        }
        String strK1 = K1(v1());
        if (strK1 != null) {
            final e eVar = new e(strK1, this, basePageViewModel$Companion$excuteCollect$1);
            M1(new Runnable() { // from class: com.alibaba.global.payment.ui.viewmodel.f
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentAddCardViewModel.Z0(aVar, eVar, this);
                }
            }, strK1);
        } else {
            C0250e0<com.alibaba.arch.lifecycle.b<String>> c0250e0L = l();
            Context context = sj.f.f15910b;
            c0250e0L.j(new com.alibaba.arch.lifecycle.b<>(context != null ? context.getString(2131890093) : null));
            aVar.run();
        }
    }

    @Override // hk.l
    @NotNull
    public final C0250e0<Boolean> Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-417498064") ? (C0250e0) iSurgeon.surgeon$dispatch("-417498064", new Object[]{this}) : this.f11678l;
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        String str;
        com.alibaba.global.payment.sdk.model.d dVarA;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705863730")) {
            return (Map) iSurgeon.surgeon$dispatch("-1705863730", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (mapB = bVarN0.b()) == null || (str = mapB.get("methodCode")) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.model.b bVarN1 = N0();
        if (bVarN1 == null || (dVarA = bVarN1.a()) == null) {
            return null;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getData().getKey());
        return dVarA.b(sbA.toString());
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x0200  */
    /* JADX WARN: Code duplicated, block: B:139:0x020e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0218  */
    /* JADX WARN: Code duplicated, block: B:149:0x0232 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0234  */
    /* JADX WARN: Code duplicated, block: B:151:0x0236  */
    /* JADX WARN: Code duplicated, block: B:154:0x0243  */
    /* JADX WARN: Code duplicated, block: B:155:0x0245  */
    /* JADX WARN: Code duplicated, block: B:163:0x0253  */
    /* JADX WARN: Code duplicated, block: B:233:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0212 A[EDGE_INSN: B:238:0x0212->B:141:0x0212 BREAK  A[LOOP:2: B:124:0x01eb->B:239:0x01eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0257 A[EDGE_INSN: B:247:0x0257->B:165:0x0257 BREAK  A[LOOP:3: B:148:0x0230->B:249:0x0230], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016c  */
    public final void j1(final Runnable runnable, final com.alibaba.aliexpress.android.search.activate.nav.view.a aVar) {
        String str;
        String str2;
        char c10;
        String[] strArr;
        String str3;
        Map mapK;
        String str4;
        String string;
        String str5;
        String string2;
        String str6;
        String string3;
        String str7;
        int length;
        int i10;
        boolean z10;
        int i11;
        String strC;
        int i12;
        boolean z11;
        String str8;
        int length2;
        int i13;
        boolean z12;
        int i14;
        String strC2;
        int i15;
        boolean z13;
        String str9;
        String str10;
        String str11;
        int i16;
        List listSplit;
        String[] strArr2;
        String str12;
        String str13;
        BillingAddressUserInputData billingAddressUserInputData;
        int i17 = 0;
        int i18 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308537127")) {
            iSurgeon.surgeon$dispatch("-308537127", new Object[]{this, runnable, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1373654856");
        C0250e0<AddCardData> c0250e0 = this.f11673g;
        com.alibaba.global.payment.sdk.model.a<CreditCardLocalCachedData> aVar2 = this.f11675i;
        if (zSupport) {
            mapK = (Map) iSurgeon2.surgeon$dispatch("1373654856", new Object[]{this});
            c0250e0 = c0250e0;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CreditCardUserInputData creditCardUserInputData = new CreditCardUserInputData();
            CreditCardLocalCachedData creditCardLocalCachedDataD = aVar2.d();
            AddCardData addCardDataD = c0250e0.d();
            if (addCardDataD != null) {
                BillingAddressEntryData billingAddressEntryData = addCardDataD.addCardBillingAddress;
                if (billingAddressEntryData != null && (billingAddressUserInputData = billingAddressEntryData.cacheCardAddress) != null) {
                    linkedHashMap.put("billingAddress", billingAddressUserInputData);
                    creditCardUserInputData.billingAddress = billingAddressUserInputData;
                }
                String str14 = addCardDataD.cardToken;
                if (str14 != null) {
                    linkedHashMap.put("cardToken", str14);
                    creditCardUserInputData.cardToken = str14;
                }
            }
            String str15 = CodeInputView.EMPTY_TEXT;
            int i19 = 32;
            if (creditCardLocalCachedDataD != null && (str13 = creditCardLocalCachedDataD.cardNo) != null) {
                int length3 = str13.length() - 1;
                boolean z14 = false;
                while (i17 <= length3) {
                    boolean z15 = kotlin.jvm.internal.i.h(str13.charAt(!z14 ? i17 : length3), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            i18 = 1;
                            break;
                        }
                        length3--;
                    } else if (z15) {
                        i17++;
                    } else {
                        i18 = 1;
                        z14 = true;
                    }
                    i18 = 1;
                }
                String strC3 = ah1.e.c(length3, i18, i17, str13);
                if (strC3 != null) {
                    String strP = kotlin.text.t.p(strC3, " ", CodeInputView.EMPTY_TEXT);
                    linkedHashMap.put("cardNo", strP);
                    creditCardUserInputData.cardNo = strP;
                }
            }
            AddCardData addCardDataD2 = c0250e0.d();
            if (addCardDataD2 != null && (str12 = addCardDataD2.assetType) != null) {
                creditCardUserInputData.cardType = str12;
            }
            String strD = this.f11671e.d();
            if (strD != null) {
                linkedHashMap.put("brand", strD);
                creditCardUserInputData.cardBrand = strD;
            }
            AddCardData addCardDataD3 = c0250e0.d();
            if ("false".equals(addCardDataD3 != null ? addCardDataD3.needHolderName : null)) {
                c0250e0 = c0250e0;
                str = CodeInputView.EMPTY_TEXT;
                str2 = str;
            } else {
                if (creditCardLocalCachedDataD == null || (str11 = creditCardLocalCachedDataD.cardHolderName) == null) {
                    c0250e0 = c0250e0;
                } else {
                    int length4 = str11.length() - 1;
                    int i20 = 0;
                    boolean z16 = false;
                    while (true) {
                        c0250e0 = c0250e0;
                        if (i20 > length4) {
                            i16 = 1;
                            break;
                        }
                        boolean z17 = kotlin.jvm.internal.i.h(str11.charAt(!z16 ? i20 : length4), i19) <= 0;
                        if (z16) {
                            i16 = 1;
                            if (!z17) {
                                break;
                            }
                            length4--;
                            i19 = 32;
                        } else if (z17) {
                            i20++;
                        } else {
                            z16 = true;
                        }
                    }
                    String strC4 = ah1.e.c(length4, i16, i20, str11);
                    if (strC4 != null && (listSplit = new Regex(" ").split(strC4, 0)) != null && (strArr2 = (String[]) listSplit.toArray(new String[0])) != null) {
                        str2 = strArr2.length >= 1 ? strArr2[0] : CodeInputView.EMPTY_TEXT;
                        str = strArr2.length >= 2 ? strArr2[1] : CodeInputView.EMPTY_TEXT;
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = str2;
                    }
                }
                str = CodeInputView.EMPTY_TEXT;
                str2 = str;
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                }
            }
            linkedHashMap.put("instUserName", kotlin.collections.i0.i(new Pair[]{new Pair("firstName", str2), new Pair("lastName", str)}));
            creditCardUserInputData.firstName = str2;
            creditCardUserInputData.lastName = str;
            if (creditCardLocalCachedDataD == null || (str10 = creditCardLocalCachedDataD.expireDate) == null) {
                c10 = 0;
            } else {
                c10 = 0;
                List listSplit2 = new Regex("/").split(str10, 0);
                strArr = listSplit2 != null ? (String[]) listSplit2.toArray(new String[0]) : null;
                if (strArr != null) {
                    if (strArr.length >= 1) {
                        str9 = strArr[c10];
                    } else {
                        str9 = CodeInputView.EMPTY_TEXT;
                    }
                    if (strArr.length >= 2) {
                        str15 = strArr[1];
                    }
                    str3 = str15;
                    str15 = str9;
                } else {
                    str3 = CodeInputView.EMPTY_TEXT;
                }
                linkedHashMap.put("expiryMonth", str15);
                linkedHashMap.put("expiryYear", str3);
                creditCardUserInputData.expiryMonth = str15;
                creditCardUserInputData.expiryYear = str3;
                if (creditCardLocalCachedDataD != null && (str8 = creditCardLocalCachedDataD.cvv2) != null) {
                    length2 = str8.length() - 1;
                    i13 = 0;
                    z12 = false;
                    while (true) {
                        if (i13 <= length2) {
                            i14 = 1;
                            break;
                        }
                        if (z12) {
                            i15 = length2;
                        } else {
                            i15 = i13;
                        }
                        if (kotlin.jvm.internal.i.h(str8.charAt(i15), 32) <= 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z12) {
                            i14 = 1;
                            if (!z13) {
                                break;
                            } else {
                                length2--;
                            }
                        } else if (z13) {
                            i13++;
                        } else {
                            z12 = true;
                        }
                    }
                    strC2 = ah1.e.c(length2, i14, i13, str8);
                    if (strC2 != null) {
                        linkedHashMap.put("securityCode", strC2);
                        creditCardUserInputData.cvv2 = strC2;
                    }
                }
                if (creditCardLocalCachedDataD != null && (str7 = creditCardLocalCachedDataD.cpf) != null) {
                    length = str7.length() - 1;
                    i10 = 0;
                    z10 = false;
                    while (true) {
                        if (i10 <= length) {
                            i11 = 1;
                            break;
                        }
                        if (z10) {
                            i12 = length;
                        } else {
                            i12 = i10;
                        }
                        if (kotlin.jvm.internal.i.h(str7.charAt(i12), 32) <= 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z10) {
                            i11 = 1;
                            if (!z11) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    strC = ah1.e.c(length, i11, i10, str7);
                    if (strC != null && strC.length() > 0) {
                        String jSONString = JSON.toJSONString(kotlin.collections.h0.b(new Pair("cardTIN", strC)));
                        kotlin.jvm.internal.i.e(jSONString, "toJSONString(mapOf(\"cardTIN\" to cpf))");
                        linkedHashMap.put("paymentMethodDetailMetadata", jSONString);
                    }
                }
                if (creditCardLocalCachedDataD != null && (str6 = creditCardLocalCachedDataD.birth) != null && (string3 = kotlin.text.w.X(str6).toString()) != null && !kotlin.text.w.E(string3)) {
                    linkedHashMap.put("customerIdentityNumber", string3);
                }
                if (creditCardLocalCachedDataD != null && (str5 = creditCardLocalCachedDataD.bizNo) != null && (string2 = kotlin.text.w.X(str5).toString()) != null && !kotlin.text.w.E(string2)) {
                    linkedHashMap.put("customerIdentityNumber", string2);
                }
                if (creditCardLocalCachedDataD != null && (str4 = creditCardLocalCachedDataD.password) != null && (string = kotlin.text.w.X(str4).toString()) != null && !kotlin.text.w.E(string)) {
                    linkedHashMap.put("passwordDigest", string);
                }
                mapK = kotlin.collections.i0.k(new Pair[]{new Pair("cardData", linkedHashMap), new Pair("creditCardUserInputData", creditCardUserInputData)});
            }
            if (strArr != null) {
                if (strArr.length >= 1) {
                    str9 = strArr[c10];
                } else {
                    str9 = CodeInputView.EMPTY_TEXT;
                }
                if (strArr.length >= 2) {
                    str15 = strArr[1];
                }
                str3 = str15;
                str15 = str9;
            } else {
                str3 = CodeInputView.EMPTY_TEXT;
            }
            linkedHashMap.put("expiryMonth", str15);
            linkedHashMap.put("expiryYear", str3);
            creditCardUserInputData.expiryMonth = str15;
            creditCardUserInputData.expiryYear = str3;
            if (creditCardLocalCachedDataD != null) {
                length2 = str8.length() - 1;
                i13 = 0;
                z12 = false;
                while (true) {
                    if (i13 <= length2) {
                        i14 = 1;
                        break;
                    }
                    if (z12) {
                        i15 = i13;
                    } else {
                        i15 = length2;
                    }
                    if (kotlin.jvm.internal.i.h(str8.charAt(i15), 32) <= 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z12) {
                        i14 = 1;
                        if (!z13) {
                            break;
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        z12 = true;
                    } else {
                        i13++;
                    }
                }
                strC2 = ah1.e.c(length2, i14, i13, str8);
                if (strC2 != null) {
                    linkedHashMap.put("securityCode", strC2);
                    creditCardUserInputData.cvv2 = strC2;
                }
            }
            if (creditCardLocalCachedDataD != null) {
                length = str7.length() - 1;
                i10 = 0;
                z10 = false;
                while (true) {
                    if (i10 <= length) {
                        i11 = 1;
                        break;
                    }
                    if (z10) {
                        i12 = i10;
                    } else {
                        i12 = length;
                    }
                    if (kotlin.jvm.internal.i.h(str7.charAt(i12), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z10) {
                        i11 = 1;
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    } else if (z11) {
                        z10 = true;
                    } else {
                        i10++;
                    }
                }
                strC = ah1.e.c(length, i11, i10, str7);
                if (strC != null) {
                    String jSONString2 = JSON.toJSONString(kotlin.collections.h0.b(new Pair("cardTIN", strC)));
                    kotlin.jvm.internal.i.e(jSONString2, "toJSONString(mapOf(\"cardTIN\" to cpf))");
                    linkedHashMap.put("paymentMethodDetailMetadata", jSONString2);
                }
            }
            if (creditCardLocalCachedDataD != null) {
                linkedHashMap.put("customerIdentityNumber", string3);
            }
            if (creditCardLocalCachedDataD != null) {
                linkedHashMap.put("customerIdentityNumber", string2);
            }
            if (creditCardLocalCachedDataD != null) {
                linkedHashMap.put("passwordDigest", string);
            }
            mapK = kotlin.collections.i0.k(new Pair[]{new Pair("cardData", linkedHashMap), new Pair("creditCardUserInputData", creditCardUserInputData)});
        }
        Object obj = mapK.get("cardData");
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        final Map<String, ? extends Object> map = (Map) obj;
        Object obj2 = mapK.get("creditCardUserInputData");
        kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData");
        CreditCardUserInputData creditCardUserInputData2 = (CreditCardUserInputData) obj2;
        final IDMComponent data = getData();
        data.record();
        final CreditCardLocalCachedData creditCardLocalCachedDataD2 = aVar2.d();
        Object objValueOf = creditCardLocalCachedDataD2 != null ? Boolean.valueOf(creditCardLocalCachedDataD2.isSaveCardChecked) : "false";
        data.writeFields("saveCard", objValueOf);
        this.f11679m.put("saveCard", objValueOf);
        AddCardData addCardDataD4 = c0250e0.d();
        com.alibaba.global.payment.sdk.util.q.f(addCardDataD4 != null ? addCardDataD4.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
        AddCardData addCardDataD5 = c0250e0.d();
        if (addCardDataD5 == null) {
            return;
        }
        kv1.p<Boolean, String, kotlin.l> pVar = new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$cacheCard$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                invoke(((Boolean) obj3).booleanValue(), (String) obj4);
                return kotlin.l.a;
            }

            public final void invoke(boolean z18, @Nullable String str16) {
                String str17;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2134329105")) {
                    iSurgeon3.surgeon$dispatch("2134329105", new Object[]{this, Boolean.valueOf(z18), str16});
                    return;
                }
                if (z18) {
                    AddCardData addCardDataD6 = this.this$0.o1().d();
                    com.alibaba.global.payment.sdk.util.q.f(addCardDataD6 != null ? addCardDataD6.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                } else {
                    AddCardData addCardDataD7 = this.this$0.o1().d();
                    com.alibaba.global.payment.sdk.util.q.e(addCardDataD7 != null ? addCardDataD7.ut : null, "cacheCard", kotlin.collections.i0.k(new Pair[]{new Pair("errorCode", str16 == null ? CodeInputView.EMPTY_TEXT : str16)}));
                }
                if (!z18) {
                    C0250e0<com.alibaba.arch.lifecycle.b<String>> c0250e0L = this.this$0.l();
                    Context context = sj.f.f15910b;
                    c0250e0L.j(new com.alibaba.arch.lifecycle.b<>(context != null ? context.getString(2131890093) : null));
                    data.rollBack();
                    this.this$0.f11679m.clear();
                    aVar.run();
                    PaymentAddCardViewModel.h1(this.this$0, str16, false);
                    return;
                }
                PaymentAddCardViewModel.g1(this.this$0, map);
                data.writeFields("tempToken", str16);
                if (str16 != null) {
                    this.this$0.f11679m.put("tempToken", str16);
                }
                CreditCardLocalCachedData creditCardLocalCachedData = creditCardLocalCachedDataD2;
                if (creditCardLocalCachedData != null && (str17 = creditCardLocalCachedData.cpf) != null) {
                    int length5 = str17.length() - 1;
                    int i21 = 0;
                    boolean z19 = false;
                    while (i21 <= length5) {
                        boolean z20 = kotlin.jvm.internal.i.h(str17.charAt(!z19 ? i21 : length5), 32) <= 0;
                        if (z19) {
                            if (!z20) {
                                break;
                            } else {
                                length5--;
                            }
                        } else if (z20) {
                            i21++;
                        } else {
                            z19 = true;
                        }
                    }
                    String strC5 = ah1.e.c(length5, 1, i21, str17);
                    if (strC5 != null) {
                        IDMComponent iDMComponent = data;
                        PaymentAddCardViewModel paymentAddCardViewModel = this.this$0;
                        iDMComponent.writeFields("cpf", strC5);
                        paymentAddCardViewModel.f11679m.put("cpf", strC5);
                    }
                }
                runnable.run();
                PaymentAddCardViewModel.h1(this.this$0, str16, true);
            }
        };
        if (addCardDataD5.isAgh) {
            sj.c.f15901a.d(addCardDataD5.tokenServerUrl, addCardDataD5.clientId, addCardDataD5.rsaPublicKey, addCardDataD5.customerId, map, pVar);
            return;
        }
        Context context = sj.f.f15910b;
        if (context == null) {
            return;
        }
        JSONObject fields = data.getFields();
        kotlin.jvm.internal.i.e(fields, "idmComponent.fields");
        sj.c.b(context, creditCardUserInputData2, fields, pVar);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.n
    public final C0250e0 m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "974855268") ? (C0250e0) iSurgeon.surgeon$dispatch("974855268", new Object[]{this}) : this.f11684r;
    }

    public final void m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053480274")) {
            iSurgeon.surgeon$dispatch("-2053480274", new Object[]{this});
        } else {
            this.f11689w.m(new Pair<>("full", new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$collapseRadioItem$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(boolean z10, @Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1966637573")) {
                        iSurgeon2.surgeon$dispatch("1966637573", new Object[]{this, Boolean.valueOf(z10), str});
                        return;
                    }
                    if (z10) {
                        this.this$0.r0().j(new com.alibaba.arch.lifecycle.b<>("collapse"));
                    }
                    PaymentAddCardViewModel paymentAddCardViewModel = this.this$0;
                    String strP = fk.a.f13387a.p();
                    if (strP == null) {
                        strP = CodeInputView.EMPTY_TEXT;
                    }
                    PaymentAddCardViewModel.i1(paymentAddCardViewModel, strP, z10);
                }
            }));
        }
    }

    public final void n1(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269231192")) {
            iSurgeon.surgeon$dispatch("-269231192", new Object[]{this, str, str2, str3, str4});
        } else {
            this.f11677k.m(new CardInfo(str, str2 != null ? kotlin.text.t.p(str2, " ", CodeInputView.EMPTY_TEXT) : null, str3, str4));
        }
    }

    @Override // hk.i
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542405463")) {
            iSurgeon.surgeon$dispatch("-1542405463", new Object[]{this});
            return;
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD = this.f11675i.d();
        if (creditCardLocalCachedDataD == null) {
            creditCardLocalCachedDataD = this.f11674h.d();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1437275014")) {
            iSurgeon2.surgeon$dispatch("1437275014", new Object[]{this, creditCardLocalCachedDataD});
        } else {
            this.f11672f.m(creditCardLocalCachedDataD != null ? creditCardLocalCachedDataD.cardCountry : null);
        }
    }

    @NotNull
    public final C0250e0<AddCardData> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "630627710") ? (C0250e0) iSurgeon.surgeon$dispatch("630627710", new Object[]{this}) : this.f11673g;
    }

    public final void onCleared() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476127518")) {
            iSurgeon.surgeon$dispatch("-476127518", new Object[]{this});
            return;
        }
        super/*com.aliexpress.anc.core.container.vm.n*/.onCleared();
        vm.e.a().g(this.B);
        if (this.f11688v == null || (context = sj.f.f15910b) == null) {
            return;
        }
        l2.a aVarB = l2.a.b(context);
        PaymentAddCardViewModel$navToPage$1 paymentAddCardViewModel$navToPage$1 = this.f11688v;
        kotlin.jvm.internal.i.c(paymentAddCardViewModel$navToPage$1);
        aVarB.e(paymentAddCardViewModel$navToPage$1);
    }

    @NotNull
    public final androidx.p002lifecycle.d0<Pair<AddCardData, CreditCardLocalCachedData>> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-755860542") ? (androidx.p002lifecycle.d0) iSurgeon.surgeon$dispatch("-755860542", new Object[]{this}) : this.f11676j;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    @NotNull
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723126173") ? (C0250e0) iSurgeon.surgeon$dispatch("723126173", new Object[]{this}) : this.f11680n;
    }

    @NotNull
    public final String r1() {
        Map<String, String> mapB;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591591584")) {
            return (String) iSurgeon.surgeon$dispatch("-591591584", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        return (bVarN0 == null || (mapB = bVarN0.b()) == null || (str = mapB.get("bizScene")) == null) ? CodeInputView.EMPTY_TEXT : str;
    }

    @NotNull
    public final C0250e0<String> s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751028026") ? (C0250e0) iSurgeon.surgeon$dispatch("1751028026", new Object[]{this}) : this.f11671e;
    }

    @NotNull
    public final C0250e0<String> t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1853279497") ? (C0250e0) iSurgeon.surgeon$dispatch("1853279497", new Object[]{this}) : this.f11672f;
    }

    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<CardInfo> u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-73696216") ? (com.alibaba.global.payment.sdk.model.a) iSurgeon.surgeon$dispatch("-73696216", new Object[]{this}) : this.f11677k;
    }

    public final String v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201141664")) {
            return (String) iSurgeon.surgeon$dispatch("1201141664", new Object[]{this});
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD = this.f11675i.d();
        if (creditCardLocalCachedDataD != null) {
            return creditCardLocalCachedDataD.cardNo;
        }
        CreditCardLocalCachedData creditCardLocalCachedDataD2 = this.f11674h.d();
        if (creditCardLocalCachedDataD2 != null) {
            return creditCardLocalCachedDataD2.cardNo;
        }
        return null;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.k
    public final LiveData x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "952010567") ? (C0250e0) iSurgeon.surgeon$dispatch("952010567", new Object[]{this}) : this.f11685s;
    }

    @NotNull
    public final List<String> x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "336065657") ? (List) iSurgeon.surgeon$dispatch("336065657", new Object[]{this}) : this.f11690x;
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381656063")) {
            iSurgeon.surgeon$dispatch("1381656063", new Object[]{this});
        } else {
            this.f11675i.j(null);
        }
    }

    @NotNull
    public final List<String> y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-909617513") ? (List) iSurgeon.surgeon$dispatch("-909617513", new Object[]{this}) : this.f11691y;
    }

    @NotNull
    public final C0250e0<Pair<String, kv1.p<Boolean, String, kotlin.l>>> z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1861963082") ? (C0250e0) iSurgeon.surgeon$dispatch("-1861963082", new Object[]{this}) : this.f11689w;
    }
}
