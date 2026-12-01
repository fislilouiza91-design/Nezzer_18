package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/UpdateCardView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/VerifyCardFieldData;", "verifyCardFieldData", "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/VerifyCardFieldData;)V", CodeInputView.EMPTY_TEXT, "isFormValidate", "()Z", "Lcom/alibaba/global/payment/sdk/pojo/CreditCardUserInputData;", "collectUserInputCreditCardData", "()Lcom/alibaba/global/payment/sdk/pojo/CreditCardUserInputData;", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdateCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateCardView.kt\ncom/alibaba/global/payment/ui/widgets/UpdateCardView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,219:1\n1855#2,2:220\n107#3:222\n79#3,22:223\n*S KotlinDebug\n*F\n+ 1 UpdateCardView.kt\ncom/alibaba/global/payment/ui/widgets/UpdateCardView\n*L\n75#1:220,2\n187#1:222\n187#1:223,22\n*E\n"})
public final class UpdateCardView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f12266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f12267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f12268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f12269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f12270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinearLayout f12271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public CardNumberLayout f12272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public CardDateLayout f12273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public CardCvvLayout f12274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public TextInputWithPrefixSelectLayout f12275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public VerifyCardFieldData f12276l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpdateCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(String str, UpdateCardView updateCardView) {
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896890387")) {
            iSurgeon.surgeon$dispatch("-1896890387", new Object[]{str, updateCardView});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$cardName");
        if (str.equals(updateCardView.f12265a)) {
            CardNumberLayout cardNumberLayout = updateCardView.f12272h;
            if (cardNumberLayout != null) {
                cardNumberLayout.setRequestFocus();
                return;
            }
            return;
        }
        if (str.equals(updateCardView.f12266b)) {
            CardDateLayout cardDateLayout = updateCardView.f12273i;
            if (cardDateLayout != null) {
                cardDateLayout.setFocusDisable();
                return;
            }
            return;
        }
        if (str.equals(updateCardView.f12267c)) {
            CardCvvLayout cardCvvLayout = updateCardView.f12274j;
            if (cardCvvLayout != null) {
                cardCvvLayout.setRequestFocus();
                return;
            }
            return;
        }
        if (!str.equals(updateCardView.f12268d) || (textInputWithPrefixSelectLayout = updateCardView.f12275k) == null) {
            return;
        }
        textInputWithPrefixSelectLayout.setRequestFocus();
    }

    public final View b(String str) {
        TextInputFieldData textInputFieldData;
        CardCvvLayout cardCvvLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286323722")) {
            return (View) iSurgeon.surgeon$dispatch("286323722", new Object[]{this, str});
        }
        String str2 = null;
        if (kotlin.jvm.internal.i.a(str, this.f12265a)) {
            CardNumberLayout cardNumberLayout = new CardNumberLayout(getContext());
            this.f12272h = cardNumberLayout;
            VerifyCardFieldData verifyCardFieldData = this.f12276l;
            if ((verifyCardFieldData != null ? verifyCardFieldData.cardNoHint : null) != null) {
                cardNumberLayout.setCardNumberInputHint(verifyCardFieldData != null ? verifyCardFieldData.cardNoHint : null);
            }
            return this.f12272h;
        }
        if (kotlin.jvm.internal.i.a(str, this.f12267c)) {
            CardCvvLayout cardCvvLayout2 = new CardCvvLayout(getContext());
            this.f12274j = cardCvvLayout2;
            VerifyCardFieldData verifyCardFieldData2 = this.f12276l;
            if ((verifyCardFieldData2 != null ? verifyCardFieldData2.cvvHint : null) != null) {
                cardCvvLayout2.setInputHint(verifyCardFieldData2 != null ? verifyCardFieldData2.cvvHint : null);
            }
            VerifyCardFieldData verifyCardFieldData3 = this.f12276l;
            if ((verifyCardFieldData3 != null ? verifyCardFieldData3.cardBrand : null) != null && (cardCvvLayout = this.f12274j) != null) {
                cardCvvLayout.setCvvGuideCardType(CardTypeEnum.parseFromCardBrand(verifyCardFieldData3 != null ? verifyCardFieldData3.cardBrand : null));
            }
            return this.f12274j;
        }
        if (kotlin.jvm.internal.i.a(str, this.f12268d)) {
            this.f12275k = new TextInputWithPrefixSelectLayout(getContext());
            try {
                VerifyCardFieldData verifyCardFieldData4 = this.f12276l;
                if (verifyCardFieldData4 == null || (textInputFieldData = verifyCardFieldData4.cpfTxtInput) == null) {
                    textInputFieldData = (TextInputFieldData) JSON.parseObject("{\n              \"commitKey\": \"cpf\",\n              \"format\": \"***.***.***-**\",\n              \"hint\": \"CPF (000.000.000-00)\",\n              \"keyboardType\": \"num\",\n              \"regexItemList\": [\n                {\n                  \"msg\": \"" + getContext().getString(CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_INVALID.getErrorStrResId()) + "\",\n                  \"tag\": \"RegexItem\",\n                  \"validateMethod\": \"cpfValidate\"\n                }\n              ]            }", TextInputFieldData.class);
                }
                TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12275k;
                if (textInputWithPrefixSelectLayout != null) {
                    textInputWithPrefixSelectLayout.setTextInputFieldData(textInputFieldData);
                    str2 = kotlin.l.a;
                }
                Result.constructor-impl(str2);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            return this.f12275k;
        }
        if (!kotlin.jvm.internal.i.a(str, this.f12266b)) {
            return null;
        }
        CardDateLayout cardDateLayout = new CardDateLayout(getContext());
        this.f12273i = cardDateLayout;
        VerifyCardFieldData verifyCardFieldData5 = this.f12276l;
        if ((verifyCardFieldData5 != null ? verifyCardFieldData5.expiredDateHint : null) != null) {
            cardDateLayout.setInputHint(verifyCardFieldData5 != null ? verifyCardFieldData5.expiredDateHint : null);
            CardDateLayout cardDateLayout2 = this.f12273i;
            if (cardDateLayout2 != null) {
                cardDateLayout2.setFocusDisable();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1454756351")) {
                iSurgeon2.surgeon$dispatch("-1454756351", new Object[]{this});
            } else if (this.f12276l != null && this.f12273i != null) {
                CardExpiryDateValidationData cardExpiryDateValidationData = new CardExpiryDateValidationData();
                VerifyCardFieldData verifyCardFieldData6 = this.f12276l;
                cardExpiryDateValidationData.currentMonth = verifyCardFieldData6 != null ? verifyCardFieldData6.currentMonth : null;
                cardExpiryDateValidationData.currentYear = verifyCardFieldData6 != null ? verifyCardFieldData6.currentYear : null;
                cardExpiryDateValidationData.limitYear = verifyCardFieldData6 != null ? verifyCardFieldData6.limitYear : null;
                CardDateLayout cardDateLayout3 = this.f12273i;
                if (cardDateLayout3 != null) {
                    cardDateLayout3.setCardExpiryDateValidationData(cardExpiryDateValidationData);
                }
            }
        }
        return this.f12273i;
    }

    public final void bindData(@NotNull VerifyCardFieldData verifyCardFieldData) {
        int iA;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001386162")) {
            iSurgeon.surgeon$dispatch("1001386162", new Object[]{this, verifyCardFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(verifyCardFieldData, "verifyCardFieldData");
        this.f12276l = verifyCardFieldData;
        boolean zIsEmpty = TextUtils.isEmpty(verifyCardFieldData.content);
        TextView textView = this.f12270f;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(Html.fromHtml(verifyCardFieldData.content));
            textView.setVisibility(0);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1716561079")) {
            iSurgeon2.surgeon$dispatch("-1716561079", new Object[]{this, verifyCardFieldData});
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        LinearLayout linearLayout = this.f12271g;
        linearLayout.removeAllViews();
        arrayList.clear();
        if (verifyCardFieldData.needVerifyCardNo) {
            arrayList.add(this.f12265a);
        }
        if (verifyCardFieldData.needVerifyExpiredDate) {
            arrayList.add(this.f12266b);
        }
        if (verifyCardFieldData.needVerifyCvv) {
            arrayList.add(this.f12267c);
        }
        if (verifyCardFieldData.needVerifyCpf) {
            arrayList.add(this.f12268d);
        }
        if (!arrayList.isEmpty()) {
            final String str = (String) kotlin.collections.y.G(arrayList);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1162651234")) {
                iSurgeon3.surgeon$dispatch("1162651234", new Object[]{this, str});
            } else {
                View viewB = b(str);
                if (viewB != null) {
                    viewB.postDelayed(new Runnable() { // from class: com.alibaba.global.payment.ui.widgets.v1
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    UpdateCardView.a((String) str, (UpdateCardView) this);
                                    break;
                                default:
                                    View view = (View) str;
                                    og1.e eVar = (og1.e) this;
                                    if (!dh1.a.b(og1.e.class)) {
                                        try {
                                            kotlin.jvm.internal.i.f(eVar, "this$0");
                                            if (view instanceof EditText) {
                                                eVar.b(view);
                                            }
                                        } catch (Throwable th2) {
                                            dh1.a.a(og1.e.class, th2);
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, 100L);
                }
            }
        }
        for (String str2 : arrayList) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "392259120")) {
                iSurgeon4.surgeon$dispatch("392259120", new Object[]{this, str2});
            } else {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                ISurgeon iSurgeon5 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon5, "-370761256");
                float f10 = this.f12269e;
                if (zSupport) {
                    iA = ((Integer) iSurgeon5.surgeon$dispatch("-370761256", new Object[]{this, Float.valueOf(f10)})).intValue();
                } else {
                    Context context = getContext();
                    kotlin.jvm.internal.i.e(context, "context");
                    iA = com.alibaba.global.payment.sdk.util.h.a(context, f10);
                }
                layoutParams.setMargins(0, iA, 0, 0);
                linearLayout.addView(b(str2), layoutParams);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    @NotNull
    public final CreditCardUserInputData collectUserInputCreditCardData() {
        String str;
        String str2;
        String strP;
        String cardNumber;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159206740")) {
            return (CreditCardUserInputData) iSurgeon.surgeon$dispatch("-1159206740", new Object[]{this});
        }
        CreditCardUserInputData creditCardUserInputData = new CreditCardUserInputData();
        VerifyCardFieldData verifyCardFieldData = this.f12276l;
        String str3 = CodeInputView.EMPTY_TEXT;
        if (verifyCardFieldData != null && verifyCardFieldData.needVerifyCardNo) {
            CardNumberLayout cardNumberLayout = this.f12272h;
            if (cardNumberLayout == null || (cardNumber = cardNumberLayout.getCardNumber()) == null) {
                strP = null;
            } else {
                int length = cardNumber.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = kotlin.jvm.internal.i.h(cardNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String strC = ah1.e.c(length, 1, i10, cardNumber);
                if (strC != null) {
                    strP = kotlin.text.t.p(strC, " ", CodeInputView.EMPTY_TEXT);
                } else {
                    strP = null;
                }
            }
            creditCardUserInputData.cardNo = strP;
            CardTypeEnum cardTypeEnum = CardTypeEnum.INVALID;
            CardTypeEnum cardTypeEnumA = UltronCreditCardValidationUtil.a(strP);
            kotlin.jvm.internal.i.e(cardTypeEnumA, "getCardTypeByCardNumber(…CardUserInputData.cardNo)");
            creditCardUserInputData.cardBrand = cardTypeEnumA.getValue();
        }
        VerifyCardFieldData verifyCardFieldData2 = this.f12276l;
        if (verifyCardFieldData2 != null && verifyCardFieldData2.needVerifyCvv) {
            CardCvvLayout cardCvvLayout = this.f12274j;
            creditCardUserInputData.cvv2 = cardCvvLayout != null ? cardCvvLayout.getCvvString() : null;
        }
        VerifyCardFieldData verifyCardFieldData3 = this.f12276l;
        if (verifyCardFieldData3 != null && verifyCardFieldData3.needVerifyExpiredDate) {
            CardDateLayout cardDateLayout = this.f12273i;
            String dateString = cardDateLayout != null ? cardDateLayout.getDateString() : null;
            if (dateString != null) {
                List listM = kotlin.text.w.M(dateString, new String[]{"/"}, 0, 6);
                if (listM.isEmpty() || listM.get(0) == null) {
                    str2 = CodeInputView.EMPTY_TEXT;
                } else {
                    Object obj = listM.get(0);
                    kotlin.jvm.internal.i.c(obj);
                    str2 = (String) obj;
                }
                if (listM.size() >= 2 && listM.get(1) != null) {
                    Object obj2 = listM.get(1);
                    kotlin.jvm.internal.i.c(obj2);
                    str3 = (String) obj2;
                }
                String str4 = str3;
                str3 = str2;
                str = str4;
            } else {
                str = CodeInputView.EMPTY_TEXT;
            }
            creditCardUserInputData.expiryMonth = str3;
            creditCardUserInputData.expiryYear = str;
        }
        VerifyCardFieldData verifyCardFieldData4 = this.f12276l;
        if (verifyCardFieldData4 != null && verifyCardFieldData4.needVerifyCpf) {
            TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12275k;
            creditCardUserInputData.cpf = textInputWithPrefixSelectLayout != null ? textInputWithPrefixSelectLayout.getInputTextString() : null;
        }
        return creditCardUserInputData;
    }

    public final boolean isFormValidate() {
        boolean zCheckValid;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout;
        CardDateLayout cardDateLayout;
        CardCvvLayout cardCvvLayout;
        CardNumberLayout cardNumberLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817637631")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1817637631", new Object[]{this})).booleanValue();
        }
        VerifyCardFieldData verifyCardFieldData = this.f12276l;
        if (verifyCardFieldData == null) {
            return false;
        }
        if (verifyCardFieldData == null || !verifyCardFieldData.needVerifyCardNo || (cardNumberLayout = this.f12272h) == null) {
            zCheckValid = true;
        } else {
            kotlin.jvm.internal.i.c(cardNumberLayout);
            zCheckValid = cardNumberLayout.checkValid();
        }
        VerifyCardFieldData verifyCardFieldData2 = this.f12276l;
        if (verifyCardFieldData2 != null && verifyCardFieldData2.needVerifyCvv && (cardCvvLayout = this.f12274j) != null) {
            kotlin.jvm.internal.i.c(cardCvvLayout);
            zCheckValid &= cardCvvLayout.checkValid();
        }
        VerifyCardFieldData verifyCardFieldData3 = this.f12276l;
        if (verifyCardFieldData3 != null && verifyCardFieldData3.needVerifyExpiredDate && (cardDateLayout = this.f12273i) != null) {
            kotlin.jvm.internal.i.c(cardDateLayout);
            zCheckValid &= cardDateLayout.checkValid();
        }
        VerifyCardFieldData verifyCardFieldData4 = this.f12276l;
        if (verifyCardFieldData4 == null || !verifyCardFieldData4.needVerifyCpf || (textInputWithPrefixSelectLayout = this.f12275k) == null) {
            return zCheckValid;
        }
        kotlin.jvm.internal.i.c(textInputWithPrefixSelectLayout);
        return zCheckValid & textInputWithPrefixSelectLayout.checkValid();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpdateCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpdateCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.f12265a = "card_number";
        this.f12266b = "card_date";
        this.f12267c = "card_cvv";
        this.f12268d = "card_cpf";
        this.f12269e = 16.0f;
        LayoutInflater.from(context).inflate(2131560444, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_content)");
        this.f12270f = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131362608);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.card_view_container)");
        this.f12271g = (LinearLayout) viewFindViewById2;
    }

    public /* synthetic */ UpdateCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
