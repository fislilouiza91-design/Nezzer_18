package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.global.payment.ui.viewmodel.PaymentVerifyCardViewModel;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.global.payment.ui.widgets.CardCvvLayout;
import com.alibaba.global.payment.ui.widgets.CardDateLayout;
import com.alibaba.global.payment.ui.widgets.CardNumberLayout;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.description.DescImageProvider;
import com.aliexpress.android.moduleaidetail.ui.description.DescMediaProvider;
import com.aliexpress.module.cart.anc.biz.components.header.UniHeaderVH;
import com.aliexpress.module.cart.us.header.UniHeaderVM;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolder;
import com.aliexpress.module.mytrace.RecentlyViewedFragment;
import com.aliexpress.module.onboard.ui.krlawful.LandingLawfulKrDialog;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentVerifyCardViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/ViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/PaymentVerifyCardViewModel;", CodeInputView.EMPTY_TEXT, "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentVerifyCardViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentVerifyCardViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentVerifyCardViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,318:1\n1#2:319\n1855#3,2:320\n*S KotlinDebug\n*F\n+ 1 PaymentVerifyCardViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentVerifyCardViewHolder\n*L\n114#1:320,2\n*E\n"})
public class PaymentVerifyCardViewHolder extends ViewHolder2<PaymentVerifyCardViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final a f11537s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final z0 f11538t = new z0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Button f11542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final IconTextView f11544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final TextView f11545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public CardNumberLayout f11546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public CardDateLayout f11547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public CardCvvLayout f11548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public TextInputWithPrefixSelectLayout f11549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f11550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f11551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f11552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final String f11553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final mk.a f11554r;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final gk.c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "662428922") ? (gk.c) iSurgeon.surgeon$dispatch("662428922", new Object[]{this}) : PaymentVerifyCardViewHolder.f11538t;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "929296465")) {
                return (hk.a) iSurgeon.surgeon$dispatch("929296465", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$verifyCard")) {
                return new PaymentVerifyCardViewModel(iDMComponent, "native$verifyCard");
            }
            return null;
        }
    }

    public PaymentVerifyCardViewHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131364162);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_close_action)");
        this.f11539c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.tv_title)");
        this.f11540d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_content)");
        this.f11541e = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131362404);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.bt_confirm)");
        this.f11542f = (Button) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131362608);
        kotlin.jvm.internal.i.e(viewFindViewById5, "itemView.findViewById(R.id.card_view_container)");
        this.f11543g = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131363879);
        kotlin.jvm.internal.i.e(viewFindViewById6, "itemView.findViewById(R.id.icon_text_view)");
        this.f11544h = (IconTextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131367353);
        kotlin.jvm.internal.i.e(viewFindViewById7, "itemView.findViewById(R.id.tv_error_tips)");
        this.f11545i = (TextView) viewFindViewById7;
        this.f11550n = "card_number";
        this.f11551o = "card_date";
        this.f11552p = "card_cvv";
        this.f11553q = "card_cpf";
        mk.a aVar = new mk.a();
        aVar.a(new mk.a.InterfaceC0164a() { // from class: com.alibaba.global.payment.ui.viewholder2.a1
            @Override // mk.a.InterfaceC0164a
            public final void c(TextView textView) {
                PaymentVerifyCardViewHolder.a0(this.f11568a, textView);
            }
        });
        this.f11554r = aVar;
    }

    public static void V(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, PaymentVerifyCardViewModel paymentVerifyCardViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143697510")) {
            iSurgeon.surgeon$dispatch("143697510", new Object[]{paymentVerifyCardViewHolder, paymentVerifyCardViewModel, view});
            return;
        }
        kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
        kotlin.jvm.internal.i.f(paymentVerifyCardViewModel, "$viewModel");
        View viewFindFocus = paymentVerifyCardViewHolder.f11543g.findFocus();
        if (viewFindFocus != null) {
            viewFindFocus.clearFocus();
        }
        paymentVerifyCardViewModel.j1();
    }

    public static void W(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281594583")) {
            iSurgeon.surgeon$dispatch("1281594583", new Object[]{paymentVerifyCardViewHolder, str});
        } else {
            kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
            paymentVerifyCardViewHolder.f11545i.setVisibility(8);
        }
    }

    public static gk.a X(PaymentLinearContainerView paymentLinearContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647980145")) {
            return (gk.a) iSurgeon.surgeon$dispatch("-647980145", new Object[]{paymentLinearContainerView});
        }
        View viewInflate = LayoutInflater.from(paymentLinearContainerView.getContext()).inflate(2131560446, (ViewGroup) paymentLinearContainerView, false);
        kotlin.jvm.internal.i.e(viewInflate, "from(parent.context).inf…iewholder, parent, false)");
        return new PaymentVerifyCardViewHolder(viewInflate);
    }

    public static void Y(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, String str) {
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332959870")) {
            iSurgeon.surgeon$dispatch("1332959870", new Object[]{str, paymentVerifyCardViewHolder});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$cardName");
        kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
        if (str.equals(paymentVerifyCardViewHolder.f11550n)) {
            CardNumberLayout cardNumberLayoutG0 = paymentVerifyCardViewHolder.g0();
            if (cardNumberLayoutG0 != null) {
                cardNumberLayoutG0.setRequestFocus();
                return;
            }
            return;
        }
        if (str.equals(paymentVerifyCardViewHolder.f11551o)) {
            CardDateLayout cardDateLayoutF0 = paymentVerifyCardViewHolder.f0();
            if (cardDateLayoutF0 != null) {
                cardDateLayoutF0.setFocusDisable();
                return;
            }
            return;
        }
        if (str.equals(paymentVerifyCardViewHolder.f11552p)) {
            CardCvvLayout cardCvvLayoutE0 = paymentVerifyCardViewHolder.e0();
            if (cardCvvLayoutE0 != null) {
                cardCvvLayoutE0.setRequestFocus();
                return;
            }
            return;
        }
        if (!str.equals(paymentVerifyCardViewHolder.f11553q) || (textInputWithPrefixSelectLayoutD0 = paymentVerifyCardViewHolder.d0()) == null) {
            return;
        }
        textInputWithPrefixSelectLayoutD0.setRequestFocus();
    }

    public static void Z(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688109228")) {
            iSurgeon.surgeon$dispatch("-1688109228", new Object[]{paymentVerifyCardViewHolder, str});
        } else {
            kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
            paymentVerifyCardViewHolder.f11545i.setVisibility(8);
        }
    }

    public static void a0(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161802229")) {
            iSurgeon.surgeon$dispatch("-1161802229", new Object[]{paymentVerifyCardViewHolder, textView});
            return;
        }
        kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
        PaymentVerifyCardViewModel paymentVerifyCardViewModel = (PaymentVerifyCardViewModel) paymentVerifyCardViewHolder.f11179b;
        if (paymentVerifyCardViewModel != null) {
            paymentVerifyCardViewModel.j1();
        }
    }

    public static void b0(PaymentVerifyCardViewHolder paymentVerifyCardViewHolder, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362845743")) {
            iSurgeon.surgeon$dispatch("-362845743", new Object[]{paymentVerifyCardViewHolder, str});
        } else {
            kotlin.jvm.internal.i.f(paymentVerifyCardViewHolder, "this$0");
            paymentVerifyCardViewHolder.f11545i.setVisibility(8);
        }
    }

    public static void c0(PaymentVerifyCardViewModel paymentVerifyCardViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058446743")) {
            iSurgeon.surgeon$dispatch("1058446743", new Object[]{paymentVerifyCardViewModel, view});
        } else {
            kotlin.jvm.internal.i.f(paymentVerifyCardViewModel, "$viewModel");
            paymentVerifyCardViewModel.i1();
        }
    }

    @Nullable
    public final TextInputWithPrefixSelectLayout d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140222999") ? (TextInputWithPrefixSelectLayout) iSurgeon.surgeon$dispatch("1140222999", new Object[]{this}) : this.f11549m;
    }

    @Nullable
    public final CardCvvLayout e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027616939") ? (CardCvvLayout) iSurgeon.surgeon$dispatch("2027616939", new Object[]{this}) : this.f11548l;
    }

    @Nullable
    public final CardDateLayout f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1261988095") ? (CardDateLayout) iSurgeon.surgeon$dispatch("-1261988095", new Object[]{this}) : this.f11547k;
    }

    @Nullable
    public final CardNumberLayout g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "685021473") ? (CardNumberLayout) iSurgeon.surgeon$dispatch("685021473", new Object[]{this}) : this.f11546j;
    }

    public final View h0(String str) {
        VerifyCardFieldData verifyCardFieldDataG1;
        VerifyCardFieldData verifyCardFieldDataG2;
        String str2;
        VerifyCardFieldData verifyCardFieldDataG3;
        VerifyCardFieldData verifyCardFieldDataG4;
        VerifyCardFieldData verifyCardFieldDataG5;
        VerifyCardFieldData verifyCardFieldDataG6;
        TextInputFieldData textInputFieldData;
        kotlin.l lVar;
        VerifyCardFieldData verifyCardFieldDataG7;
        VerifyCardFieldData verifyCardFieldDataG8;
        VerifyCardFieldData verifyCardFieldDataG9;
        String str3;
        CardCvvLayout cardCvvLayoutE0;
        VerifyCardFieldData verifyCardFieldDataG10;
        String str4;
        CardCvvLayout cardCvvLayoutE1;
        VerifyCardFieldData verifyCardFieldDataG11;
        VerifyCardFieldData verifyCardFieldDataG12;
        VerifyCardFieldData verifyCardFieldDataG13;
        String str5;
        CardNumberLayout cardNumberLayoutG0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296877228")) {
            return (View) iSurgeon.surgeon$dispatch("-1296877228", new Object[]{this, str});
        }
        if (kotlin.jvm.internal.i.a(str, this.f11550n)) {
            if (g0() == null) {
                CardNumberLayout cardNumberLayout = new CardNumberLayout(this.itemView.getContext());
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "886754355")) {
                    iSurgeon2.surgeon$dispatch("886754355", new Object[]{this, cardNumberLayout});
                } else {
                    this.f11546j = cardNumberLayout;
                }
                PaymentVerifyCardViewModel paymentVerifyCardViewModel = (PaymentVerifyCardViewModel) this.f11179b;
                if (paymentVerifyCardViewModel != null && (verifyCardFieldDataG13 = paymentVerifyCardViewModel.g1()) != null && (str5 = verifyCardFieldDataG13.cardNoHint) != null && (cardNumberLayoutG0 = g0()) != null) {
                    cardNumberLayoutG0.setCardNumberInputHint(str5);
                }
                CardNumberLayout cardNumberLayoutG1 = g0();
                if (cardNumberLayoutG1 != null) {
                    cardNumberLayoutG1.setOnCardNumberChangedListener(new CardNumberLayout.g() { // from class: com.alibaba.global.payment.ui.viewholder2.b1
                        @Override // com.alibaba.global.payment.ui.widgets.CardNumberLayout.g
                        public void a(String str6) {
                            PaymentVerifyCardViewHolder.b0((PaymentVerifyCardViewHolder) this, str6);
                        }
                    });
                }
                CardNumberLayout cardNumberLayoutG2 = g0();
                if (cardNumberLayoutG2 != null) {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel2 = (PaymentVerifyCardViewModel) this.f11179b;
                    cardNumberLayoutG2.setCardLogo((paymentVerifyCardViewModel2 == null || (verifyCardFieldDataG12 = paymentVerifyCardViewModel2.g1()) == null) ? null : verifyCardFieldDataG12.cardBrandIcon);
                }
                CardNumberLayout cardNumberLayoutG3 = g0();
                if (cardNumberLayoutG3 != null) {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel3 = (PaymentVerifyCardViewModel) this.f11179b;
                    cardNumberLayoutG3.setOnCardNumberFocusChangedListener(new AddCardView.c((paymentVerifyCardViewModel3 == null || (verifyCardFieldDataG11 = paymentVerifyCardViewModel3.g1()) == null) ? null : verifyCardFieldDataG11.ut, "No", null));
                }
            }
            return g0();
        }
        if (kotlin.jvm.internal.i.a(str, this.f11552p)) {
            if (e0() == null) {
                CardCvvLayout cardCvvLayout = new CardCvvLayout(this.itemView.getContext());
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2087531279")) {
                    iSurgeon3.surgeon$dispatch("2087531279", new Object[]{this, cardCvvLayout});
                } else {
                    this.f11548l = cardCvvLayout;
                }
                PaymentVerifyCardViewModel paymentVerifyCardViewModel4 = (PaymentVerifyCardViewModel) this.f11179b;
                if (paymentVerifyCardViewModel4 != null && (verifyCardFieldDataG10 = paymentVerifyCardViewModel4.g1()) != null && (str4 = verifyCardFieldDataG10.cvvHint) != null && (cardCvvLayoutE1 = e0()) != null) {
                    cardCvvLayoutE1.setInputHint(str4);
                }
                PaymentVerifyCardViewModel paymentVerifyCardViewModel5 = (PaymentVerifyCardViewModel) this.f11179b;
                if (paymentVerifyCardViewModel5 != null && (verifyCardFieldDataG9 = paymentVerifyCardViewModel5.g1()) != null && (str3 = verifyCardFieldDataG9.cardBrand) != null && (cardCvvLayoutE0 = e0()) != null) {
                    cardCvvLayoutE0.setCvvGuideCardType(CardTypeEnum.parseFromCardBrand(str3));
                }
                CardCvvLayout cardCvvLayoutE2 = e0();
                if (cardCvvLayoutE2 != null) {
                    cardCvvLayoutE2.setOnCardCVVChangedListener(new CardCvvLayout.e() { // from class: com.alibaba.global.payment.ui.viewholder2.c1
                        @Override // com.alibaba.global.payment.ui.widgets.CardCvvLayout.e
                        public final void a(String str6) {
                            PaymentVerifyCardViewHolder.Z(this.f11580a, str6);
                        }
                    });
                }
                CardCvvLayout cardCvvLayoutE3 = e0();
                if (cardCvvLayoutE3 != null) {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel6 = (PaymentVerifyCardViewModel) this.f11179b;
                    cardCvvLayoutE3.setOnCardCVVFocusChangedListener(new AddCardView.c((paymentVerifyCardViewModel6 == null || (verifyCardFieldDataG8 = paymentVerifyCardViewModel6.g1()) == null) ? null : verifyCardFieldDataG8.ut, "Cvv", null));
                }
            }
            return e0();
        }
        if (kotlin.jvm.internal.i.a(str, this.f11553q)) {
            if (d0() == null) {
                TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = new TextInputWithPrefixSelectLayout(this.itemView.getContext());
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1879028071")) {
                    iSurgeon4.surgeon$dispatch("1879028071", new Object[]{this, textInputWithPrefixSelectLayout});
                } else {
                    this.f11549m = textInputWithPrefixSelectLayout;
                }
                try {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel7 = (PaymentVerifyCardViewModel) this.f11179b;
                    if (paymentVerifyCardViewModel7 == null || (verifyCardFieldDataG7 = paymentVerifyCardViewModel7.g1()) == null || (textInputFieldData = verifyCardFieldDataG7.cpfTxtInput) == null) {
                        textInputFieldData = (TextInputFieldData) JSON.parseObject("{\n              \"commitKey\": \"cpf\",\n              \"format\": \"***.***.***-**\",\n              \"hint\": \"CPF (000.000.000-00)\",\n              \"keyboardType\": \"num\",\n              \"regexItemList\": [\n                {\n                  \"msg\": \"" + this.itemView.getContext().getString(CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_INVALID.getErrorStrResId()) + "\",\n                  \"tag\": \"RegexItem\",\n                  \"validateMethod\": \"cpfValidate\"\n                }\n              ]            }", TextInputFieldData.class);
                    }
                    TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD0 = d0();
                    if (textInputWithPrefixSelectLayoutD0 != null) {
                        textInputWithPrefixSelectLayoutD0.setTextInputFieldData(textInputFieldData);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
                TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD1 = d0();
                if (textInputWithPrefixSelectLayoutD1 != null) {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel8 = (PaymentVerifyCardViewModel) this.f11179b;
                    textInputWithPrefixSelectLayoutD1.setOnTextInputWithPrefixFocusChangeListener(new AddCardView.c((paymentVerifyCardViewModel8 == null || (verifyCardFieldDataG6 = paymentVerifyCardViewModel8.g1()) == null) ? null : verifyCardFieldDataG6.ut, "Cpf", null));
                }
            }
            return d0();
        }
        if (!kotlin.jvm.internal.i.a(str, this.f11551o)) {
            return null;
        }
        if (f0() == null) {
            CardDateLayout cardDateLayout = new CardDateLayout(this.itemView.getContext());
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1440984809")) {
                iSurgeon5.surgeon$dispatch("1440984809", new Object[]{this, cardDateLayout});
            } else {
                this.f11547k = cardDateLayout;
            }
            PaymentVerifyCardViewModel paymentVerifyCardViewModel9 = (PaymentVerifyCardViewModel) this.f11179b;
            if (paymentVerifyCardViewModel9 != null && (verifyCardFieldDataG2 = paymentVerifyCardViewModel9.g1()) != null && (str2 = verifyCardFieldDataG2.expiredDateHint) != null) {
                CardDateLayout cardDateLayoutF0 = f0();
                if (cardDateLayoutF0 != null) {
                    cardDateLayoutF0.setInputHint(str2);
                }
                CardDateLayout cardDateLayoutF1 = f0();
                if (cardDateLayoutF1 != null) {
                    cardDateLayoutF1.setFocusDisable();
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1461995339")) {
                    iSurgeon6.surgeon$dispatch("1461995339", new Object[]{this});
                } else {
                    PaymentVerifyCardViewModel paymentVerifyCardViewModel10 = (PaymentVerifyCardViewModel) this.f11179b;
                    if ((paymentVerifyCardViewModel10 != null ? paymentVerifyCardViewModel10.g1() : null) != null && f0() != null) {
                        CardExpiryDateValidationData cardExpiryDateValidationData = new CardExpiryDateValidationData();
                        PaymentVerifyCardViewModel paymentVerifyCardViewModel11 = (PaymentVerifyCardViewModel) this.f11179b;
                        cardExpiryDateValidationData.currentMonth = (paymentVerifyCardViewModel11 == null || (verifyCardFieldDataG5 = paymentVerifyCardViewModel11.g1()) == null) ? null : verifyCardFieldDataG5.currentMonth;
                        PaymentVerifyCardViewModel paymentVerifyCardViewModel12 = (PaymentVerifyCardViewModel) this.f11179b;
                        cardExpiryDateValidationData.currentYear = (paymentVerifyCardViewModel12 == null || (verifyCardFieldDataG4 = paymentVerifyCardViewModel12.g1()) == null) ? null : verifyCardFieldDataG4.currentYear;
                        PaymentVerifyCardViewModel paymentVerifyCardViewModel13 = (PaymentVerifyCardViewModel) this.f11179b;
                        cardExpiryDateValidationData.limitYear = (paymentVerifyCardViewModel13 == null || (verifyCardFieldDataG3 = paymentVerifyCardViewModel13.g1()) == null) ? null : verifyCardFieldDataG3.limitYear;
                        CardDateLayout cardDateLayoutF2 = f0();
                        if (cardDateLayoutF2 != null) {
                            cardDateLayoutF2.setCardExpiryDateValidationData(cardExpiryDateValidationData);
                        }
                    }
                }
            }
            CardDateLayout cardDateLayoutF3 = f0();
            if (cardDateLayoutF3 != null) {
                cardDateLayoutF3.setOnCardExpiredDataChangedListener(new d1(this));
            }
            CardDateLayout cardDateLayoutF4 = f0();
            if (cardDateLayoutF4 != null) {
                PaymentVerifyCardViewModel paymentVerifyCardViewModel14 = (PaymentVerifyCardViewModel) this.f11179b;
                cardDateLayoutF4.setOnCardExpiredDataFocusChangedListener(new AddCardView.c((paymentVerifyCardViewModel14 == null || (verifyCardFieldDataG1 = paymentVerifyCardViewModel14.g1()) == null) ? null : verifyCardFieldDataG1.ut, "Expire", null));
            }
        }
        return f0();
    }

    public final boolean j0() {
        boolean zCheckValid;
        VerifyCardFieldData verifyCardFieldDataG1;
        VerifyCardFieldData verifyCardFieldDataG2;
        VerifyCardFieldData verifyCardFieldDataG3;
        VerifyCardFieldData verifyCardFieldDataG4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664306007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-664306007", new Object[]{this})).booleanValue();
        }
        PaymentVerifyCardViewModel paymentVerifyCardViewModel = (PaymentVerifyCardViewModel) this.f11179b;
        if ((paymentVerifyCardViewModel != null ? paymentVerifyCardViewModel.g1() : null) == null) {
            return false;
        }
        PaymentVerifyCardViewModel paymentVerifyCardViewModel2 = (PaymentVerifyCardViewModel) this.f11179b;
        if (paymentVerifyCardViewModel2 == null || (verifyCardFieldDataG4 = paymentVerifyCardViewModel2.g1()) == null || !verifyCardFieldDataG4.needVerifyCardNo || g0() == null) {
            zCheckValid = true;
        } else {
            CardNumberLayout cardNumberLayoutG0 = g0();
            kotlin.jvm.internal.i.c(cardNumberLayoutG0);
            zCheckValid = cardNumberLayoutG0.checkValid();
        }
        PaymentVerifyCardViewModel paymentVerifyCardViewModel3 = (PaymentVerifyCardViewModel) this.f11179b;
        if (paymentVerifyCardViewModel3 != null && (verifyCardFieldDataG3 = paymentVerifyCardViewModel3.g1()) != null && verifyCardFieldDataG3.needVerifyCvv && e0() != null) {
            CardCvvLayout cardCvvLayoutE0 = e0();
            kotlin.jvm.internal.i.c(cardCvvLayoutE0);
            zCheckValid &= cardCvvLayoutE0.checkValid();
        }
        PaymentVerifyCardViewModel paymentVerifyCardViewModel4 = (PaymentVerifyCardViewModel) this.f11179b;
        if (paymentVerifyCardViewModel4 != null && (verifyCardFieldDataG2 = paymentVerifyCardViewModel4.g1()) != null && verifyCardFieldDataG2.needVerifyExpiredDate && f0() != null) {
            CardDateLayout cardDateLayoutF0 = f0();
            kotlin.jvm.internal.i.c(cardDateLayoutF0);
            zCheckValid &= cardDateLayoutF0.checkValid();
        }
        PaymentVerifyCardViewModel paymentVerifyCardViewModel5 = (PaymentVerifyCardViewModel) this.f11179b;
        if (paymentVerifyCardViewModel5 == null || (verifyCardFieldDataG1 = paymentVerifyCardViewModel5.g1()) == null || !verifyCardFieldDataG1.needVerifyCpf || d0() == null) {
            return zCheckValid;
        }
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD0 = d0();
        kotlin.jvm.internal.i.c(textInputWithPrefixSelectLayoutD0);
        return zCheckValid & textInputWithPrefixSelectLayoutD0.checkValid();
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.ViewHolder2
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void U(@NotNull final PaymentVerifyCardViewModel paymentVerifyCardViewModel) {
        VerifyCardFieldData.ConfirmButton confirmButton;
        VerifyCardFieldData.ConfirmButton confirmButton2;
        char c10;
        int iA;
        String str;
        char c11 = 1;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045956647")) {
            iSurgeon.surgeon$dispatch("-2045956647", new Object[]{this, paymentVerifyCardViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(paymentVerifyCardViewModel, "viewModel");
        paymentVerifyCardViewModel.m1(this);
        VerifyCardFieldData verifyCardFieldDataG1 = paymentVerifyCardViewModel.g1();
        if (verifyCardFieldDataG1 != null) {
            String str2 = verifyCardFieldDataG1.title;
            if (str2 != null) {
                this.f11540d.setText(str2);
            }
            String str3 = verifyCardFieldDataG1.content;
            TextView textView = this.f11541e;
            if (str3 != null) {
                textView.setText(Html.fromHtml(str3));
            }
            String str4 = verifyCardFieldDataG1.content;
            textView.setVisibility((str4 == null || !(kotlin.text.w.E(str4) ^ true)) ? 8 : 0);
            VerifyCardFieldData.ConfirmButton confirmButton3 = verifyCardFieldDataG1.confirmButton;
            Button button = this.f11542f;
            if (confirmButton3 != null && (str = confirmButton3.text) != null) {
                button.setText(str);
            }
            this.f11539c.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.x0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            PaymentVerifyCardViewHolder.c0((PaymentVerifyCardViewModel) paymentVerifyCardViewModel, view);
                            break;
                        case 1:
                            DescImageProvider.ImageHolder.Y((com.aliexpress.android.moduleaidetail.ui.description.j) paymentVerifyCardViewModel, view);
                            break;
                        case 2:
                            UniHeaderVH.VH.X((UniHeaderVM) paymentVerifyCardViewModel, view);
                            break;
                        case 3:
                            com.aliexpress.module.home.debug.v.j((com.aliexpress.module.home.debug.w) paymentVerifyCardViewModel, view);
                            break;
                        case 4:
                            ANCVenueEntranceViewHolder.n0((ANCVenueEntranceViewHolder) paymentVerifyCardViewModel, view);
                            break;
                        case 5:
                            Nav.d(((RecentlyViewedFragment) paymentVerifyCardViewModel).getContext()).z("https://m.aliexpress.com/home.htm");
                            break;
                        case 6:
                            rl0.f.k((rl0.f) paymentVerifyCardViewModel, view);
                            break;
                        case 7:
                            SkyLoginRegisterGuideFragmentV3.X2((SkyLoginRegisterGuideFragmentV3) paymentVerifyCardViewModel, view);
                            break;
                        default:
                            LandingLawfulKrDialog.E2((LandingLawfulKrDialog) paymentVerifyCardViewModel, view);
                            break;
                    }
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            PaymentVerifyCardViewHolder.V((PaymentVerifyCardViewHolder) this, (PaymentVerifyCardViewModel) paymentVerifyCardViewModel, view);
                            break;
                        default:
                            DescMediaProvider.MediaHolder.X((String) this, (DescMediaProvider.MediaHolder) paymentVerifyCardViewModel, view);
                            break;
                    }
                }
            });
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1185285997")) {
                iSurgeon2.surgeon$dispatch("-1185285997", new Object[]{this, verifyCardFieldDataG1});
            } else {
                ArrayList<String> arrayList = new ArrayList();
                LinearLayout linearLayout = this.f11543g;
                linearLayout.removeAllViews();
                arrayList.clear();
                boolean z10 = verifyCardFieldDataG1.needVerifyCardNo;
                String str5 = this.f11550n;
                if (z10) {
                    arrayList.add(str5);
                }
                boolean z11 = verifyCardFieldDataG1.needVerifyExpiredDate;
                String str6 = this.f11551o;
                if (z11) {
                    arrayList.add(str6);
                }
                boolean z12 = verifyCardFieldDataG1.needVerifyCvv;
                String str7 = this.f11552p;
                if (z12) {
                    arrayList.add(str7);
                }
                boolean z13 = verifyCardFieldDataG1.needVerifyCpf;
                String str8 = this.f11553q;
                if (z13) {
                    arrayList.add(str8);
                }
                for (String str9 : arrayList) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "691374886")) {
                        Object[] objArr = new Object[2];
                        objArr[i10] = this;
                        objArr[c11] = str9;
                        iSurgeon3.surgeon$dispatch("691374886", objArr);
                    } else {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "468760910")) {
                            iA = ((Integer) iSurgeon4.surgeon$dispatch("468760910", new Object[]{this, Float.valueOf(16.0f)})).intValue();
                        } else {
                            Context context = this.itemView.getContext();
                            kotlin.jvm.internal.i.e(context, "itemView.context");
                            iA = com.alibaba.global.payment.sdk.util.h.a(context, 16.0f);
                        }
                        layoutParams.setMargins(0, iA, 0, 0);
                        linearLayout.addView(h0(str9), layoutParams);
                    }
                    c11 = 1;
                    i10 = 0;
                }
                if (!arrayList.isEmpty()) {
                    String str10 = (String) kotlin.collections.y.G(arrayList);
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1098564648")) {
                        iSurgeon5.surgeon$dispatch("-1098564648", new Object[]{this, str10});
                    } else {
                        View viewH0 = h0(str10);
                        if (viewH0 != null) {
                            viewH0.postDelayed(new bn0.t(str10, this, 1), 100L);
                        }
                    }
                    String str11 = (String) kotlin.collections.y.P(arrayList);
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1388627386")) {
                        iSurgeon6.surgeon$dispatch("1388627386", new Object[]{this, str11});
                    } else {
                        boolean zA = kotlin.jvm.internal.i.a(str11, str5);
                        mk.a aVar = this.f11554r;
                        if (zA) {
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "110113570")) {
                                iSurgeon7.surgeon$dispatch("110113570", new Object[]{this});
                            } else {
                                CardNumberLayout cardNumberLayoutG0 = g0();
                                if (cardNumberLayoutG0 != null) {
                                    cardNumberLayoutG0.setImeIsDone(true);
                                    cardNumberLayoutG0.setDoneClickEventListener(aVar);
                                }
                            }
                        } else if (kotlin.jvm.internal.i.a(str11, str6)) {
                            ISurgeon iSurgeon8 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon8, "-259963363")) {
                                iSurgeon8.surgeon$dispatch("-259963363", new Object[]{this});
                            } else {
                                CardDateLayout cardDateLayoutF0 = f0();
                                if (cardDateLayoutF0 != null) {
                                    cardDateLayoutF0.setImeIsDone(true);
                                    cardDateLayoutF0.setDoneClickEventListener(aVar);
                                }
                            }
                        } else if (kotlin.jvm.internal.i.a(str11, str7)) {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-318294730")) {
                                iSurgeon9.surgeon$dispatch("-318294730", new Object[]{this});
                            } else {
                                CardCvvLayout cardCvvLayoutE0 = e0();
                                if (cardCvvLayoutE0 != null) {
                                    cardCvvLayoutE0.setImeIsDone(true);
                                    cardCvvLayoutE0.setDoneClickEventListener(aVar);
                                }
                            }
                        } else if (kotlin.jvm.internal.i.a(str11, str8)) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "722727616")) {
                                iSurgeon10.surgeon$dispatch("722727616", new Object[]{this});
                            } else {
                                TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutD0 = d0();
                                if (textInputWithPrefixSelectLayoutD0 != null) {
                                    textInputWithPrefixSelectLayoutD0.setImeIsDone(true);
                                    textInputWithPrefixSelectLayoutD0.setDoneClickEventListener(aVar);
                                }
                            }
                        }
                    }
                }
            }
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-1978025966")) {
            iSurgeon11.surgeon$dispatch("-1978025966", new Object[]{this, paymentVerifyCardViewModel});
        } else {
            IconTextData iconTextData = new IconTextData();
            VerifyCardFieldData verifyCardFieldDataG2 = paymentVerifyCardViewModel.g1();
            iconTextData.iconUrl = (verifyCardFieldDataG2 == null || (confirmButton2 = verifyCardFieldDataG2.confirmButton) == null) ? null : confirmButton2.safeIcon;
            VerifyCardFieldData verifyCardFieldDataG3 = paymentVerifyCardViewModel.g1();
            iconTextData.text = (verifyCardFieldDataG3 == null || (confirmButton = verifyCardFieldDataG3.confirmButton) == null) ? null : confirmButton.safeText;
            iconTextData.textSize = 11.0d;
            iconTextData.textColor = "#666666";
            iconTextData.bgColor = "#FFFFFF";
            iconTextData.alignment = "center";
            IconTextView.bindData$default(this.f11544h, iconTextData, null, 2, null);
        }
        VerifyCardFieldData verifyCardFieldDataG4 = paymentVerifyCardViewModel.g1();
        String str12 = verifyCardFieldDataG4 != null ? verifyCardFieldDataG4.errorMessage : null;
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "1020968697")) {
            c10 = 0;
            iSurgeon12.surgeon$dispatch("1020968697", new Object[]{this, str12});
        } else {
            c10 = 0;
            boolean zIsEmpty = TextUtils.isEmpty(str12);
            TextView textView2 = this.f11545i;
            if (zIsEmpty) {
                textView2.setVisibility(8);
                textView2.setText((CharSequence) null);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str12);
            }
        }
        VerifyCardFieldData verifyCardFieldDataG5 = paymentVerifyCardViewModel.g1();
        JSONObject jSONObject = verifyCardFieldDataG5 != null ? verifyCardFieldDataG5.ut : null;
        Pair[] pairArr = new Pair[1];
        pairArr[c10] = paymentVerifyCardViewModel.h1();
        com.alibaba.global.payment.sdk.util.q.f(jSONObject, null, kotlin.collections.i0.k(pairArr));
    }
}
