package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p002lifecycle.C0250e0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.AddCardData;
import com.alibaba.global.payment.ui.pojo.BillingAddressEntryData;
import com.alibaba.global.payment.ui.pojo.CardInfo;
import com.alibaba.global.payment.ui.pojo.CreditCardLocalCachedData;
import com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.srp.share.SearchListCoordinator;
import com.aliexpress.android.aesearch.srp.share.viewmodel.SearchListViewModel;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaisku.ui.AISkuANCQuantityVH;
import com.aliexpress.android.moduleaisku.viewmodel.c2;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.w.counter.signup.WSignUpCounterRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentAddCardViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/PaymentAddCardViewModel;", "Lcom/alibaba/global/payment/ui/widgets/AddCardView$a;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentAddCardViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<PaymentAddCardViewModel> implements AddCardView.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AddCardView f11367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f11370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final TextView f11371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final View f11372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final TextView f11373i;

    public static final class a extends PaymentBaseComponent<PaymentAddCardViewModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1874957359")) {
                return (PaymentAddCardViewHolder) iSurgeon.surgeon$dispatch("1874957359", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560323, viewGroup, viewGroup, "viewGroup", false);
            kotlin.jvm.internal.i.e(viewB, "view");
            return new PaymentAddCardViewHolder(viewB);
        }
    }

    public PaymentAddCardViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131361958);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.add_card_view)");
        this.f11367c = (AddCardView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131366812);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.title)");
        this.f11368d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365388);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.person_title)");
        this.f11369e = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131367009);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.tv_address)");
        this.f11370f = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131362341);
        kotlin.jvm.internal.i.e(viewFindViewById5, "itemView.findViewById(R.id.billing_addr_tips)");
        this.f11371g = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131362342);
        kotlin.jvm.internal.i.e(viewFindViewById6, "itemView.findViewById(R.id.billing_address_layout)");
        this.f11372h = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131362340);
        kotlin.jvm.internal.i.e(viewFindViewById7, "itemView.findViewById(R.id.billing_addr_btn)");
        this.f11373i = (TextView) viewFindViewById7;
    }

    public static void U(PaymentAddCardViewHolder paymentAddCardViewHolder, PaymentAddCardViewModel paymentAddCardViewModel, Pair pair) {
        boolean zBooleanValue;
        boolean zBooleanValue2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415228262")) {
            iSurgeon.surgeon$dispatch("1415228262", new Object[]{paymentAddCardViewHolder, paymentAddCardViewModel, pair});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "$viewModel");
        kv1.p pVar = (kv1.p) pair.getSecond();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-208274505")) {
            zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-208274505", new Object[]{paymentAddCardViewHolder, paymentAddCardViewModel})).booleanValue();
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1927509691")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1927509691", new Object[]{paymentAddCardViewHolder, paymentAddCardViewModel})).booleanValue();
            } else {
                AddCardData addCardDataD = paymentAddCardViewModel.o1().d();
                BillingAddressEntryData billingAddressEntryData = addCardDataD != null ? addCardDataD.addCardBillingAddress : null;
                TextView textView = paymentAddCardViewHolder.f11371g;
                if (billingAddressEntryData == null || !Boolean.FALSE.equals(billingAddressEntryData.hasChosen)) {
                    textView.setVisibility(8);
                    zBooleanValue = true;
                } else {
                    textView.setText(billingAddressEntryData.errorMsg);
                    textView.setVisibility(0);
                    zBooleanValue = false;
                }
            }
            String strA = PaymentAddCardViewModel.C.a();
            AddCardData addCardDataD2 = paymentAddCardViewModel.o1().d();
            if (kotlin.jvm.internal.i.a(strA, addCardDataD2 != null ? addCardDataD2.bizScene : null)) {
                paymentAddCardViewHolder.b0(paymentAddCardViewModel, true, true, true, true, true, true, true, true, zBooleanValue);
                zBooleanValue2 = zBooleanValue;
            } else {
                AddCardView addCardView = paymentAddCardViewHolder.f11367c;
                boolean zCheckCardNumberValid = addCardView.checkCardNumberValid();
                boolean zCheckCardHolderNameValid = addCardView.checkCardHolderNameValid();
                boolean zCheckExpireDateValid = addCardView.checkExpireDateValid();
                boolean zCheckCardCVVValid = addCardView.checkCardCVVValid();
                boolean zCheckCPFValid = addCardView.checkCPFValid();
                boolean zCheckBirthValid = addCardView.checkBirthValid();
                boolean zCheckBizNoValid = addCardView.checkBizNoValid();
                boolean zCheckPasswordValid = addCardView.checkPasswordValid();
                paymentAddCardViewHolder.b0(paymentAddCardViewModel, zCheckCardNumberValid, zCheckCardHolderNameValid, zCheckExpireDateValid, zCheckCardCVVValid, zCheckCPFValid, zCheckBirthValid, zCheckBizNoValid, zCheckPasswordValid, zBooleanValue);
                if (!zCheckCardNumberValid || !zCheckCardHolderNameValid || !zCheckExpireDateValid || !zCheckCardCVVValid || !zCheckCPFValid || !zCheckBirthValid || !zCheckBizNoValid || !zCheckPasswordValid || !zBooleanValue) {
                    zBooleanValue2 = false;
                }
            }
        }
        pVar.invoke(Boolean.valueOf(zBooleanValue2), (Object) null);
    }

    public static void V(PaymentAddCardViewHolder paymentAddCardViewHolder, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44129267")) {
            iSurgeon.surgeon$dispatch("44129267", new Object[]{paymentAddCardViewHolder, str});
        } else if (str != null) {
            paymentAddCardViewHolder.f11367c.setCardCountry(str);
        }
    }

    public static void W(AddCardData addCardData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234064450")) {
            iSurgeon.surgeon$dispatch("1234064450", new Object[]{addCardData});
        } else {
            com.alibaba.global.payment.sdk.util.q.f(addCardData.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
        }
    }

    public static void X(PaymentAddCardViewHolder paymentAddCardViewHolder, CardInfo cardInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324323506")) {
            iSurgeon.surgeon$dispatch("1324323506", new Object[]{paymentAddCardViewHolder, cardInfo});
        } else {
            if (cardInfo == null || cardInfo.isConsumed) {
                return;
            }
            cardInfo.isConsumed = true;
            paymentAddCardViewHolder.f11367c.setCardInfo(cardInfo);
        }
    }

    public static void Y(PaymentAddCardViewHolder paymentAddCardViewHolder, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832933963")) {
            iSurgeon.surgeon$dispatch("-1832933963", new Object[]{paymentAddCardViewHolder, str});
        } else if (str != null) {
            paymentAddCardViewHolder.f11367c.setCardType(str);
        }
    }

    public static void Z(PaymentAddCardViewModel paymentAddCardViewModel, BillingAddressEntryData billingAddressEntryData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359380414")) {
            iSurgeon.surgeon$dispatch("359380414", new Object[]{paymentAddCardViewModel, billingAddressEntryData, view});
        } else {
            kotlin.jvm.internal.i.f(paymentAddCardViewModel, "$viewModel");
            paymentAddCardViewModel.J1(billingAddressEntryData.redirectUrl);
        }
    }

    public static void a0(PaymentAddCardViewHolder paymentAddCardViewHolder, PaymentAddCardViewModel paymentAddCardViewModel, Pair pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796136691")) {
            iSurgeon.surgeon$dispatch("-1796136691", new Object[]{paymentAddCardViewHolder, paymentAddCardViewModel, pair});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "$viewModel");
        if (pair != null) {
            AddCardData addCardData = (AddCardData) pair.getFirst();
            CreditCardLocalCachedData creditCardLocalCachedData = (CreditCardLocalCachedData) pair.getSecond();
            AddCardView addCardView = paymentAddCardViewHolder.f11367c;
            addCardView.bindData(addCardData, creditCardLocalCachedData);
            addCardView.setCardOcrEnabled(paymentAddCardViewModel.I1(), paymentAddCardViewModel.r1(), paymentAddCardViewModel.B1());
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final boolean H() {
        C0250e0<Boolean> c0250e0Y;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-723032778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-723032778", new Object[]{this})).booleanValue();
        }
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        Boolean boolD = (paymentAddCardViewModel == null || (c0250e0Y = paymentAddCardViewModel.Y()) == null) ? null : c0250e0Y.d();
        if (boolD == null) {
            return false;
        }
        return boolD.booleanValue();
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        final PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574004149")) {
            iSurgeon.surgeon$dispatch("-574004149", new Object[]{this, paymentAddCardViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAddCardViewModel, "viewModel");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "116534104")) {
            iSurgeon2.surgeon$dispatch("116534104", new Object[]{this, paymentAddCardViewModel});
        } else {
            androidx.p002lifecycle.x owner = getOwner();
            if (owner != null) {
                paymentAddCardViewModel.Q1(this.itemView.getContext());
                paymentAddCardViewModel.p1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.c
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        PaymentAddCardViewHolder.a0(this.f11575a, paymentAddCardViewModel, (Pair) obj);
                    }
                });
                paymentAddCardViewModel.u1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.d
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentAddCardViewHolder.X((PaymentAddCardViewHolder) this, (CardInfo) obj);
                                break;
                            case 1:
                                SearchListCoordinator.d((SearchListCoordinator) this, (SearchListViewModel.b) obj);
                                break;
                            case 2:
                                AIDetailBottomBarHelper.b((AIDetailBottomBarHelper) this, (z50.h) obj);
                                break;
                            case 3:
                                AISkuANCQuantityVH.W((AISkuANCQuantityVH) this, (c2) obj);
                                break;
                            case 4:
                                ANCCartChoiceBarImpl.h((ANCCartChoiceBarImpl) this, (Integer) obj);
                                break;
                            case 5:
                                WSignUpCounterRepository.b((WSignUpCounterRepository.asyncData.1.1) this, obj);
                                break;
                            default:
                                AEPaymentBillingAddressViewHolder.U((AEPaymentBillingAddressViewHolder) this, (Boolean) obj);
                                break;
                        }
                    }
                });
                paymentAddCardViewModel.s1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.e
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentAddCardViewHolder.Y((PaymentAddCardViewHolder) this, (String) obj);
                                break;
                            case 1:
                                AIDetailBottomBarHelper.m((AIDetailBottomBarHelper) this, (com.alibaba.arch.i) obj);
                                break;
                            default:
                                ANCCartChoiceBarImpl.g((ANCCartChoiceBarImpl) this, (String) obj);
                                break;
                        }
                    }
                });
                paymentAddCardViewModel.t1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.f
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentAddCardViewHolder.V((PaymentAddCardViewHolder) this, (String) obj);
                                break;
                            default:
                                AIDetailBottomBarHelper.f((AIDetailBottomBarHelper) this, (c60.g) obj);
                                break;
                        }
                    }
                });
                paymentAddCardViewModel.o1().f(owner, new g());
                paymentAddCardViewModel.z1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.h
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        PaymentAddCardViewHolder.U(this.f11598a, paymentAddCardViewModel, (Pair) obj);
                    }
                });
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1166138938")) {
            iSurgeon3.surgeon$dispatch("-1166138938", new Object[]{this, paymentAddCardViewModel});
        } else {
            AddCardData addCardDataD = paymentAddCardViewModel.o1().d();
            final BillingAddressEntryData billingAddressEntryData = addCardDataD != null ? addCardDataD.addCardBillingAddress : null;
            View view = this.f11372h;
            if (billingAddressEntryData != null) {
                this.f11368d.setText(billingAddressEntryData.title);
                String str = billingAddressEntryData.name;
                TextView textView = this.f11369e;
                textView.setText(str);
                String str2 = billingAddressEntryData.address;
                TextView textView2 = this.f11370f;
                textView2.setText(str2);
                this.f11373i.setText(billingAddressEntryData.addressTitle);
                if (Boolean.TRUE.equals(billingAddressEntryData.hasChosen)) {
                    textView2.setVisibility(0);
                } else {
                    textView.setText(billingAddressEntryData.content);
                    textView2.setVisibility(8);
                }
                view.setVisibility(0);
                view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i10) {
                            case 0:
                                PaymentAddCardViewHolder.Z((PaymentAddCardViewModel) paymentAddCardViewModel, (BillingAddressEntryData) billingAddressEntryData, view2);
                                break;
                            default:
                                com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.b.b.W((com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.b) paymentAddCardViewModel, billingAddressEntryData, view2);
                                break;
                        }
                    }
                });
            } else {
                view.setVisibility(8);
            }
        }
        this.f11367c.setAddCardViewListener(this);
    }

    public final void b0(PaymentAddCardViewModel paymentAddCardViewModel, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        BillingAddressEntryData billingAddressEntryData;
        String str = "CARD_ADDRESS";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522522395")) {
            iSurgeon.surgeon$dispatch("-522522395", new Object[]{this, paymentAddCardViewModel, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14), Boolean.valueOf(z15), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18)});
            return;
        }
        List<String> listY1 = paymentAddCardViewModel.y1();
        List<String> listX1 = paymentAddCardViewModel.x1();
        listY1.clear();
        listX1.clear();
        AddCardView addCardView = this.f11367c;
        if (!z10) {
            try {
                listY1.add("CARD_NUMBER");
                String cardNumberTips = addCardView.getCardNumberTips();
                if (cardNumberTips == null) {
                    cardNumberTips = "CARD_NUMBER_ERROR";
                }
                listX1.add(cardNumberTips);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        if (!z11) {
            listY1.add("CARD_HOLDER_NAME");
            String holderNameTips = addCardView.getHolderNameTips();
            if (holderNameTips == null) {
                holderNameTips = "CARD_HOLDER_NAME_ERROR";
            }
            listX1.add(holderNameTips);
        }
        if (!z12) {
            listY1.add("CARD_DATE");
            String expireDateTips = addCardView.getExpireDateTips();
            if (expireDateTips == null) {
                expireDateTips = "CARD_DATE_ERROR";
            }
            listX1.add(expireDateTips);
        }
        if (!z13) {
            listY1.add("CARD_CVV");
            String cvvTips = addCardView.getCvvTips();
            if (cvvTips == null) {
                cvvTips = "CARD_CVV_ERROR";
            }
            listX1.add(cvvTips);
        }
        if (!z14) {
            listY1.add("CARD_CPF");
            String cpfTips = addCardView.getCpfTips();
            if (cpfTips == null) {
                cpfTips = "CARD_CPF_ERROR";
            }
            listX1.add(cpfTips);
        }
        if (!z15) {
            listY1.add("CARD_BIRTH");
            String birthTips = addCardView.getBirthTips();
            if (birthTips == null) {
                birthTips = "CARD_BIRTH_ERROR";
            }
            listX1.add(birthTips);
        }
        if (!z16) {
            listY1.add("CARD_BIZNO");
            String bizNoTips = addCardView.getBizNoTips();
            if (bizNoTips == null) {
                bizNoTips = "CARD_BIZNO_ERROR";
            }
            listX1.add(bizNoTips);
        }
        if (!z17) {
            listY1.add("CARD_PWD");
            String passwordTips = addCardView.getPasswordTips();
            if (passwordTips == null) {
                passwordTips = "CARD_PWD_ERROR";
            }
            listX1.add(passwordTips);
        }
        if (!z18) {
            listY1.add("CARD_ADDRESS");
            AddCardData addCardDataD = paymentAddCardViewModel.o1().d();
            String str2 = (addCardDataD == null || (billingAddressEntryData = addCardDataD.addCardBillingAddress) == null) ? null : billingAddressEntryData.errorMsg;
            if (str2 != null) {
                str = str2;
            }
            listX1.add(str);
        }
        Result.constructor-impl(kotlin.l.a);
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final void d(@NotNull CreditCardLocalCachedData.CardFocusKey cardFocusKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425640054")) {
            iSurgeon.surgeon$dispatch("-1425640054", new Object[]{this, cardFocusKey});
            return;
        }
        kotlin.jvm.internal.i.f(cardFocusKey, "focusKey");
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        if (paymentAddCardViewModel != null) {
            paymentAddCardViewModel.S1(cardFocusKey);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final void k(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863045117")) {
            iSurgeon.surgeon$dispatch("-863045117", new Object[]{this, str, str2, str3, str4, str5, str6, str7, str8, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        if (paymentAddCardViewModel != null) {
            paymentAddCardViewModel.U1(str, str2, str3, str4, str5, str6, str7, str8, z10, z11);
        }
    }

    public final void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823445098")) {
            iSurgeon.surgeon$dispatch("1823445098", new Object[]{this});
        } else {
            this.f11367c.onVisibleChanged(true, null);
        }
    }

    public final void onViewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965783544")) {
            iSurgeon.surgeon$dispatch("-1965783544", new Object[]{this});
        } else {
            this.f11367c.onVisibleChanged(false, null);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717093758")) {
            iSurgeon.surgeon$dispatch("-1717093758", new Object[]{this});
            return;
        }
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        if (paymentAddCardViewModel != null) {
            paymentAddCardViewModel.G1();
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final void u(@NotNull String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715430937")) {
            iSurgeon.surgeon$dispatch("-1715430937", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        if (paymentAddCardViewModel != null) {
            paymentAddCardViewModel.H1(str);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.AddCardView.a
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769339630")) {
            iSurgeon.surgeon$dispatch("769339630", new Object[]{this});
            return;
        }
        PaymentAddCardViewModel paymentAddCardViewModel = (PaymentAddCardViewModel) this.f11179b;
        if (paymentAddCardViewModel != null) {
            paymentAddCardViewModel.m1();
        }
    }
}
