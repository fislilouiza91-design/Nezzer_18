package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.ui.utils.CreditCardFieldInputTipsEnum;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardNumberLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f12002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f12003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f12005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f12006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f12007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AddCardView.d f12008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f12009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f12011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f12012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f12013l;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1521325264")) {
                iSurgeon.surgeon$dispatch("1521325264", new Object[]{this});
            } else {
                CardNumberLayout.this.f12002a.requestFocus();
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1936102721")) {
                iSurgeon.surgeon$dispatch("-1936102721", new Object[]{this, view});
                return;
            }
            CardNumberLayout cardNumberLayout = CardNumberLayout.this;
            if (cardNumberLayout.f12009h != null) {
                AddCardView.d((AddCardView) ((k) cardNumberLayout.f12009h).f12366a);
            }
        }
    }

    public class c implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-925160838")) {
                iSurgeon.surgeon$dispatch("-925160838", new Object[]{this, editable});
                return;
            }
            CardNumberLayout cardNumberLayout = CardNumberLayout.this;
            if (cardNumberLayout.f12012k && !TextUtils.isEmpty(cardNumberLayout.f12010i) && !CardNumberLayout.access$700(cardNumberLayout, cardNumberLayout.getCardNumber()).equals(cardNumberLayout.f12011j)) {
                cardNumberLayout.f12010i = null;
                cardNumberLayout.f12011j = null;
                cardNumberLayout.a(cardNumberLayout.f12004c);
            }
            if (cardNumberLayout.f12006e != null) {
                if (editable != null) {
                    cardNumberLayout.f12006e.a(cardNumberLayout.e(editable.toString()).toString());
                } else {
                    cardNumberLayout.f12006e.a(null);
                }
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-527167991")) {
                iSurgeon.surgeon$dispatch("-527167991", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        /* JADX WARN: Code duplicated, block: B:82:0x019e  */
        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            int i13 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1874841815")) {
                iSurgeon.surgeon$dispatch("-1874841815", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
                return;
            }
            CardNumberLayout cardNumberLayout = CardNumberLayout.this;
            Pair pairF = cardNumberLayout.f(charSequence);
            CharSequence charSequence2 = (CharSequence) pairF.second;
            if (charSequence2 == null || charSequence2.length() == 0) {
                if (((Boolean) pairF.first).booleanValue()) {
                    return;
                }
                cardNumberLayout.b(null, null);
                cardNumberLayout.f12002a.setSelection(1);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            CardTypeEnum cardTypeEnumA = UltronCreditCardValidationUtil.a(charSequence2.toString());
            int maxDivSpaceLen = cardTypeEnumA.getMaxDivSpaceLen() + cardTypeEnumA.getMaxCardNumLen();
            cardNumberLayout.f12002a.setFilters(new InputFilter[]{new InputFilter.LengthFilter(maxDivSpaceLen + 1)});
            if (CardTypeEnum.AMEX.equals(UltronCreditCardValidationUtil.a(charSequence2.toString()))) {
                while (i13 < charSequence2.length()) {
                    if (i13 == 4 || i13 == 11 || charSequence2.charAt(i13) != ' ') {
                        sb2.append(charSequence2.charAt(i13));
                        if ((sb2.length() == 5 || sb2.length() == 12) && sb2.charAt(sb2.length() - 1) != ' ') {
                            sb2.insert(sb2.length() - 1, ' ');
                        }
                    }
                    i13++;
                }
            } else if (CardTypeEnum.DINERS.equals(UltronCreditCardValidationUtil.a(charSequence2.toString()))) {
                while (i13 < charSequence2.length()) {
                    if (i13 == 5 || i13 == 10 || charSequence2.charAt(i13) != ' ') {
                        sb2.append(charSequence2.charAt(i13));
                        if ((sb2.length() == 6 || sb2.length() == 11) && sb2.charAt(sb2.length() - 1) != ' ') {
                            sb2.insert(sb2.length() - 1, ' ');
                        }
                    }
                    i13++;
                }
            } else {
                while (i13 < charSequence2.length()) {
                    if (i13 == 4 || i13 == 9 || i13 == 14 || i13 == 19 || charSequence2.charAt(i13) != ' ') {
                        sb2.append(charSequence2.charAt(i13));
                        if ((sb2.length() == 5 || sb2.length() == 10 || sb2.length() == 15 || sb2.length() == 20) && sb2.charAt(sb2.length() - 1) != ' ') {
                            sb2.insert(sb2.length() - 1, ' ');
                        }
                    }
                    i13++;
                }
            }
            int length = sb2.length() - maxDivSpaceLen;
            if (length > 0) {
                sb2.delete(sb2.length() - length, sb2.length());
            }
            if (((Boolean) pairF.first).booleanValue() && sb2.toString().equals(charSequence2.toString())) {
                return;
            }
            int length2 = i10 + 1;
            if (i10 < sb2.length()) {
                if (sb2.charAt(i10) == ' ') {
                    if (i11 == 0) {
                        length2 = i10 + 2;
                    } else {
                        length2 = i10;
                    }
                } else if (i11 == 1) {
                    length2 = i10;
                } else {
                    length2 = sb2.length();
                }
            }
            cardNumberLayout.b(sb2.toString(), null);
            try {
                if (cardNumberLayout.getResources().getConfiguration().getLayoutDirection() == 1) {
                    cardNumberLayout.f12002a.setSelection(length2);
                } else {
                    cardNumberLayout.f12002a.setSelection(length2 + 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "828123160")) {
                iSurgeon.surgeon$dispatch("828123160", new Object[]{this, view, Boolean.valueOf(z10)});
                return;
            }
            CardNumberLayout cardNumberLayout = CardNumberLayout.this;
            if (z10) {
                if (!cardNumberLayout.f12012k) {
                    cardNumberLayout.f12010i = null;
                }
                cardNumberLayout.f12005d.setSelected(true);
                cardNumberLayout.c(cardNumberLayout.f12004c, CreditCardFieldInputTipsEnum.CARD_NUMBER_INPUT_TIPS.getTipsStrResId(), false);
                if (cardNumberLayout.f12002a.getText() == null || cardNumberLayout.f12002a.getText().length() < 1) {
                    cardNumberLayout.b(null, null);
                }
            } else {
                cardNumberLayout.checkCardNumberValid(false);
            }
            if (cardNumberLayout.f12007f != null) {
                cardNumberLayout.f12007f.c(z10);
            }
        }
    }

    public class e implements yj.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // yj.b
        public final void a(@NotNull Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2030155602")) {
                iSurgeon.surgeon$dispatch("2030155602", new Object[]{this, bitmap});
            } else {
                CardNumberLayout cardNumberLayout = CardNumberLayout.this;
                cardNumberLayout.b(cardNumberLayout.f12002a.getText(), new BitmapDrawable(cardNumberLayout.getContext().getResources(), bitmap));
            }
        }
    }

    public static class f extends ImageSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12020b;

        public f(@NonNull Drawable drawable, int i10, int i11) {
            super(drawable, 2);
            this.f12019a = i10;
            this.f12020b = i11;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-432363956") ? ((Integer) iSurgeon.surgeon$dispatch("-432363956", new Object[]{this, paint, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), fontMetricsInt})).intValue() : this.f12019a + super.getSize(paint, charSequence, i10, i11, fontMetricsInt) + this.f12020b;
        }
    }

    public interface g {
        void a(String str);
    }

    public interface h {
        void c(boolean z10);
    }

    public interface i {
    }

    public CardNumberLayout(@NonNull Context context) {
        this(context, null);
    }

    public static String access$700(CardNumberLayout cardNumberLayout, String str) {
        cardNumberLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908704626")) {
            return (String) iSurgeon.surgeon$dispatch("-1908704626", new Object[]{cardNumberLayout, str});
        }
        return str == null ? CodeInputView.EMPTY_TEXT : str.replace(" ", CodeInputView.EMPTY_TEXT);
    }

    public final void a(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024151965")) {
            iSurgeon.surgeon$dispatch("-2024151965", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void b(CharSequence charSequence, Drawable drawable) {
        EditText editText = this.f12002a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720634521")) {
            iSurgeon.surgeon$dispatch("-1720634521", new Object[]{this, charSequence, drawable});
            return;
        }
        if (drawable == null) {
            drawable = this.f12013l;
        }
        int iA = com.alibaba.global.payment.sdk.util.h.a(getContext(), 24.0f);
        int iA2 = com.alibaba.global.payment.sdk.util.h.a(getContext(), 16.0f);
        int iA3 = com.alibaba.global.payment.sdk.util.h.a(getContext(), 2.0f);
        drawable.setBounds(0, 0, iA, iA2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        f fVar = new f(drawable, iA3, iA3);
        CharSequence charSequenceE = e(charSequence);
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            editText.setTextDirection(2);
            if (charSequenceE != null) {
                spannableStringBuilder.append(charSequenceE);
            }
            spannableStringBuilder.append((CharSequence) "B");
            spannableStringBuilder.setSpan(fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            editText.setTextDirection(0);
            spannableStringBuilder.append((CharSequence) "B");
            spannableStringBuilder.setSpan(fVar, 0, 1, 33);
            if (charSequenceE != null) {
                spannableStringBuilder.append(charSequenceE);
            }
        }
        editText.setText(spannableStringBuilder);
    }

    public final void c(TextView textView, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419076281")) {
            iSurgeon.surgeon$dispatch("419076281", new Object[]{this, textView, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        if (i10 <= 0 || !z10) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (z10) {
            AddCardView.d dVar = this.f12008g;
            if (dVar != null) {
                dVar.a();
            }
            textView.setTextColor(getContext().getResources().getColor(2131100272));
        } else {
            textView.setTextColor(getContext().getResources().getColor(2131100253));
        }
        textView.setText(getContext().getResources().getString(i10));
    }

    public boolean checkCardNumberValid(boolean z10) {
        TextView textView = this.f12004c;
        ViewGroup viewGroup = this.f12005d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136386391")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1136386391", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        viewGroup.setSelected(false);
        String strTrim = e(this.f12002a.getText()).toString().trim();
        if (strTrim != null) {
            strTrim = strTrim.replace(" ", CodeInputView.EMPTY_TEXT);
        }
        if (TextUtils.isEmpty(strTrim)) {
            if (z10) {
                viewGroup.setEnabled(false);
                c(textView, CreditCardFieldInputTipsEnum.CARD_NUMBER_INPUT_TIPS.getTipsStrResId(), true);
                return false;
            }
            viewGroup.setEnabled(true);
            a(textView);
            return false;
        }
        UltronCardFieldValidationErrorTypeEnum ultronCardFieldValidationErrorTypeEnumD = UltronCreditCardValidationUtil.d(strTrim);
        if (!UltronCardFieldValidationErrorTypeEnum.SUCCESS.equals(ultronCardFieldValidationErrorTypeEnumD)) {
            viewGroup.setEnabled(false);
            c(textView, ultronCardFieldValidationErrorTypeEnumD.getErrorStrResId(), true);
            return false;
        }
        if (TextUtils.isEmpty(this.f12010i)) {
            viewGroup.setEnabled(true);
            a(textView);
            return true;
        }
        viewGroup.setEnabled(false);
        d(textView, this.f12010i);
        return false;
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1545628364") ? ((Boolean) iSurgeon.surgeon$dispatch("1545628364", new Object[]{this})).booleanValue() : checkCardNumberValid(true);
    }

    public void clearCardLogo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930361050")) {
            iSurgeon.surgeon$dispatch("-1930361050", new Object[]{this});
        }
    }

    public final void d(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283372226")) {
            iSurgeon.surgeon$dispatch("283372226", new Object[]{this, textView, str, Boolean.TRUE});
        } else {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            textView.setTextColor(getContext().getResources().getColor(2131100272));
            textView.setText(str);
        }
    }

    public final CharSequence e(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2115737499") ? (CharSequence) iSurgeon.surgeon$dispatch("-2115737499", new Object[]{this, charSequence}) : (CharSequence) f(charSequence).second;
    }

    public final Pair<Boolean, CharSequence> f(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56227274")) {
            return (Pair) iSurgeon.surgeon$dispatch("-56227274", new Object[]{this, charSequence});
        }
        if (charSequence != null) {
            if (getResources().getConfiguration().getLayoutDirection() == 1 && charSequence.toString().endsWith("B")) {
                return new Pair<>(Boolean.TRUE, charSequence.subSequence(0, charSequence.length() - 1));
            }
            if (charSequence.toString().startsWith("B")) {
                return new Pair<>(Boolean.TRUE, charSequence.subSequence(1, charSequence.length()));
            }
        }
        return new Pair<>(Boolean.FALSE, charSequence);
    }

    public String getCardNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600639713")) {
            return (String) iSurgeon.surgeon$dispatch("600639713", new Object[]{this});
        }
        CharSequence charSequenceE = e(this.f12002a.getText());
        if (charSequenceE == null) {
            return null;
        }
        return charSequenceE.toString().trim();
    }

    public CharSequence getTips() {
        TextView textView = this.f12004c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848765690")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1848765690", new Object[]{this});
        }
        if (textView == null || textView.getVisibility() != 0) {
            return null;
        }
        return textView.getText();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "44589390") ? ((Boolean) iSurgeon.surgeon$dispatch("44589390", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getCardNumber());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1626560739") ? ((Boolean) iSurgeon.surgeon$dispatch("-1626560739", new Object[]{this})).booleanValue() : this.f12002a.isFocused();
    }

    public void setCardLogo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432296379")) {
            iSurgeon.surgeon$dispatch("1432296379", new Object[]{this, str});
            return;
        }
        dp0.f fVar = yj.a.f17348b;
        if (fVar == null || str == null) {
            return;
        }
        fVar.c(str, new e());
    }

    public void setCardNumber(String str) {
        EditText editText = this.f12002a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669921507")) {
            iSurgeon.surgeon$dispatch("-669921507", new Object[]{this, str});
        } else if (editText != null) {
            b(str, null);
            com.alibaba.global.payment.ui.utils.c.a(editText);
        }
    }

    public void setCardNumberInputError(String str) {
        String strReplace;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111435231")) {
            iSurgeon.surgeon$dispatch("1111435231", new Object[]{this, str});
            return;
        }
        this.f12010i = str;
        String cardNumber = getCardNumber();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1908704626")) {
            strReplace = (String) iSurgeon2.surgeon$dispatch("-1908704626", new Object[]{this, cardNumber});
        } else {
            strReplace = cardNumber == null ? CodeInputView.EMPTY_TEXT : cardNumber.replace(" ", CodeInputView.EMPTY_TEXT);
        }
        this.f12011j = strReplace;
        d(this.f12004c, this.f12010i);
    }

    public void setCardNumberInputHint(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728616432")) {
            iSurgeon.surgeon$dispatch("728616432", new Object[]{this, str});
            return;
        }
        TextInputLayout textInputLayout = this.f12003b;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
            return;
        }
        EditText editText = this.f12002a;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public void setCardOcrEnabled(boolean z10, String str, String str2) {
        dp0.j jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036305873")) {
            iSurgeon.surgeon$dispatch("-2036305873", new Object[]{this, Boolean.valueOf(z10), str, str2});
            return;
        }
        ImageView imageView = (ImageView) findViewById(2131365873);
        if (imageView == null) {
            return;
        }
        if (!z10) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (str2 != null && !str2.isEmpty()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1463495686")) {
                iSurgeon2.surgeon$dispatch("-1463495686", new Object[]{this, imageView, str, str2});
            } else if (sj.f.f15909a.a().b() && (jVar = yj.a.f17353g) != null && jVar.a()) {
                imageView.post(new b0(this, str2, imageView, jVar));
            }
        }
        imageView.setOnClickListener(new b());
    }

    public void setDoneClickEventListener(mk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310361284")) {
            iSurgeon.surgeon$dispatch("-1310361284", new Object[]{this, aVar});
        } else {
            this.f12002a.setOnEditorActionListener(aVar);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        ViewGroup viewGroup = this.f12005d;
        EditText editText = this.f12002a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397920311")) {
            iSurgeon.surgeon$dispatch("397920311", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.setEnabled(z10);
        editText.setEnabled(z10);
        if (z10) {
            editText.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100265, getContext().getTheme()));
            viewGroup.setBackgroundResource(2131232054);
        } else {
            editText.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100257, getContext().getTheme()));
            viewGroup.setBackgroundResource(2131232052);
        }
    }

    public void setImeIsDone(boolean z10) {
        EditText editText = this.f12002a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686997981")) {
            iSurgeon.surgeon$dispatch("-1686997981", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            editText.setImeOptions(6);
        } else {
            editText.setImeOptions(5);
        }
    }

    public void setMatchCardBrandLogoByCardType(CardTypeEnum cardTypeEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757616686")) {
            iSurgeon.surgeon$dispatch("1757616686", new Object[]{this, cardTypeEnum});
        }
    }

    public void setOnCardNumberChangedListener(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193498343")) {
            iSurgeon.surgeon$dispatch("1193498343", new Object[]{this, gVar});
        } else {
            this.f12006e = gVar;
        }
    }

    public void setOnCardNumberFocusChangedListener(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299019803")) {
            iSurgeon.surgeon$dispatch("1299019803", new Object[]{this, hVar});
        } else {
            this.f12007f = hVar;
        }
    }

    public void setOnCardOcrClickListener(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414082491")) {
            iSurgeon.surgeon$dispatch("1414082491", new Object[]{this, iVar});
        } else {
            this.f12009h = iVar;
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "804518730")) {
            iSurgeon.surgeon$dispatch("804518730", new Object[]{this, dVar});
        } else {
            this.f12008g = dVar;
        }
    }

    public void setRequestFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108659901")) {
            iSurgeon.surgeon$dispatch("-108659901", new Object[]{this});
        } else {
            setRequestFocus(true);
        }
    }

    public void setSupportCardBrandList(ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833206588")) {
            iSurgeon.surgeon$dispatch("-833206588", new Object[]{this, arrayList});
        }
    }

    public CardNumberLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRequestFocus(boolean z10) {
        EditText editText = this.f12002a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926556145")) {
            iSurgeon.surgeon$dispatch("926556145", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (editText != null) {
            editText.post(new a());
            com.alibaba.global.payment.ui.utils.c.a(editText);
            if (z10) {
                com.alibaba.global.payment.ui.utils.f.a(editText);
            }
        }
    }

    public CardNumberLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12012k = "true".equals(OrangeConfig.getInstance().getConfig("ae_payment_config", "android_add_card_clear_error_on_cardno_changed", "true"));
        c cVar = new c();
        d dVar = new d();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202083148")) {
            iSurgeon.surgeon$dispatch("1202083148", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560387, (ViewGroup) this, true);
        this.f12013l = ContextCompat.c.b(getContext(), 2131232042);
        this.f12005d = (ViewGroup) findViewById(2131365967);
        this.f12002a = (EditText) findViewById(2131363288);
        this.f12004c = (TextView) findViewById(2131368059);
        this.f12003b = findViewById(2131366793);
        this.f12002a.addTextChangedListener(cVar);
        this.f12002a.setOnFocusChangeListener(dVar);
    }
}
