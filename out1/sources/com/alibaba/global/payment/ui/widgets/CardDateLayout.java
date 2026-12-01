package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.payment.ui.utils.CreditCardFieldInputTipsEnum;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardDateLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f11979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f11980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f11981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputLayout f11982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f11983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CardExpiryDateValidationData f11984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f11985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f11986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddCardView.d f11987i;

    public class a implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1591873529")) {
                iSurgeon.surgeon$dispatch("1591873529", new Object[]{this, view, Boolean.valueOf(z10)});
                return;
            }
            CardDateLayout cardDateLayout = CardDateLayout.this;
            if (z10) {
                cardDateLayout.c();
                cardDateLayout.f11981c.setSelected(true);
                cardDateLayout.b(cardDateLayout.f11980b, CreditCardFieldInputTipsEnum.CARD_EXPIRE_DATE_INPUT_TIPS.getTipsStrResId(), false);
            } else {
                cardDateLayout.a(false);
            }
            if (cardDateLayout.f11986h != null) {
                cardDateLayout.f11986h.a(z10);
            }
        }
    }

    public class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1907583645")) {
                iSurgeon.surgeon$dispatch("1907583645", new Object[]{this, editable});
                return;
            }
            CardDateLayout cardDateLayout = CardDateLayout.this;
            if (cardDateLayout.f11985g == null || editable == null) {
                return;
            }
            cardDateLayout.f11985g.a(editable.toString());
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1889364934")) {
                iSurgeon.surgeon$dispatch("1889364934", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "40891238")) {
                iSurgeon.surgeon$dispatch("40891238", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1624650451")) {
                iSurgeon.surgeon$dispatch("-1624650451", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            CardDateLayout cardDateLayout = CardDateLayout.this;
            TextView textView = cardDateLayout.f11979a;
            Locale locale = Locale.ENGLISH;
            textView.setTextLocale(locale);
            cardDateLayout.f11979a.setText(String.format(locale, "%02d/%d", Integer.valueOf(i11 + 1), Integer.valueOf(i10 % 100)));
            View viewFocusSearch = cardDateLayout.focusSearch(130);
            if (viewFocusSearch != null) {
                viewFocusSearch.requestFocus();
            }
        }
    }

    public class d implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-93539442")) {
                iSurgeon.surgeon$dispatch("-93539442", new Object[]{this, dialogInterface});
                return;
            }
            CardDateLayout cardDateLayout = CardDateLayout.this;
            if (cardDateLayout.f11986h != null) {
                cardDateLayout.f11986h.a(false);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public interface f {
        void a(boolean z10);
    }

    public CardDateLayout(@NonNull Context context) {
        this(context, null);
    }

    public final boolean a(boolean z10) {
        String str;
        String[] strArrSplit;
        String str2;
        TextView textView = this.f11980b;
        ViewGroup viewGroup = this.f11981c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771365060")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1771365060", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        viewGroup.setSelected(false);
        String strTrim = this.f11979a.getText().toString().trim();
        String str3 = CodeInputView.EMPTY_TEXT;
        if (strTrim == null || (strArrSplit = strTrim.split("/")) == null) {
            str = CodeInputView.EMPTY_TEXT;
        } else {
            if (strArrSplit.length < 1 || (str2 = strArrSplit[0]) == null) {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            if (strArrSplit.length < 2 || (str = strArrSplit[1]) == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            str3 = str2;
        }
        if (TextUtils.isEmpty(strTrim)) {
            if (z10) {
                viewGroup.setEnabled(false);
                b(textView, CreditCardFieldInputTipsEnum.CARD_EXPIRE_DATE_INPUT_TIPS.getTipsStrResId(), true);
                return false;
            }
            viewGroup.setEnabled(true);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-88699298")) {
                iSurgeon2.surgeon$dispatch("-88699298", new Object[]{this, textView});
                return false;
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            return false;
        }
        UltronCardFieldValidationErrorTypeEnum ultronCardFieldValidationErrorTypeEnumB = UltronCreditCardValidationUtil.b(str3, str, this.f11984f);
        if (!UltronCardFieldValidationErrorTypeEnum.SUCCESS.equals(ultronCardFieldValidationErrorTypeEnumB)) {
            viewGroup.setEnabled(false);
            b(textView, ultronCardFieldValidationErrorTypeEnumB.getErrorStrResId(), true);
            return false;
        }
        viewGroup.setEnabled(true);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-88699298")) {
            iSurgeon3.surgeon$dispatch("-88699298", new Object[]{this, textView});
            return true;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        return true;
    }

    public final void b(TextView textView, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668250100")) {
            iSurgeon.surgeon$dispatch("668250100", new Object[]{this, textView, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else {
            showCardFieldTipsText(getContext().getResources().getString(i10), z10);
        }
    }

    public final void c() {
        String str;
        Integer numH;
        String str2;
        Integer numH2;
        String str3;
        Integer numH3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941717954")) {
            iSurgeon.surgeon$dispatch("-941717954", new Object[]{this});
            return;
        }
        Activity activity = (Activity) getContext();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        if (this.f11983e == null) {
            CardExpiryDateValidationData cardExpiryDateValidationData = this.f11984f;
            final f0 f0Var = new f0(activity, 2131952079);
            Context context = f0Var.getContext();
            kotlin.jvm.internal.i.e(context, "getContext()");
            View viewInflate = LayoutInflater.from(context).inflate(2131560354, (ViewGroup) null);
            kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…expire_date_picker, null)");
            f0Var.setView(viewInflate);
            f0Var.setButton(-1, context.getString(2131890115), f0Var);
            f0Var.setButton(-2, context.getString(2131887146), f0Var);
            Window window = f0Var.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
            }
            Window window2 = f0Var.getWindow();
            if (window2 != null) {
                window2.setGravity(80);
            }
            f0Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.alibaba.global.payment.ui.widgets.d0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    f0.c(f0Var, dialogInterface);
                }
            });
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.i.e(calendar, "getInstance()");
            NumberPicker numberPicker = (NumberPicker) viewInflate.findViewById(2131365418);
            f0Var.f12337b = numberPicker;
            NumberPicker numberPicker2 = (NumberPicker) viewInflate.findViewById(2131365426);
            f0Var.f12338c = numberPicker2;
            int iIntValue = (cardExpiryDateValidationData == null || (str3 = cardExpiryDateValidationData.currentMonth) == null || (numH3 = kotlin.text.s.h(str3)) == null) ? calendar.get(2) : numH3.intValue() - 1;
            int iIntValue2 = (cardExpiryDateValidationData == null || (str2 = cardExpiryDateValidationData.currentYear) == null || (numH2 = kotlin.text.s.h(str2)) == null) ? calendar.get(1) : numH2.intValue();
            int iIntValue3 = (cardExpiryDateValidationData == null || (str = cardExpiryDateValidationData.limitYear) == null || (numH = kotlin.text.s.h(str)) == null) ? 2050 : numH.intValue();
            if (numberPicker != null) {
                numberPicker.setMinValue(0);
            }
            if (numberPicker != null) {
                numberPicker.setMaxValue(11);
            }
            if (numberPicker != null) {
                numberPicker.setDisplayedValues(context.getResources().getStringArray(2130903056));
            }
            if (numberPicker != null) {
                numberPicker.setValue(iIntValue);
            }
            if (numberPicker2 != null) {
                numberPicker2.setMinValue(iIntValue2);
            }
            if (numberPicker2 != null) {
                numberPicker2.setMaxValue(iIntValue3);
            }
            if (numberPicker2 != null) {
                numberPicker2.setFormatter(new e0());
            }
            if (numberPicker2 != null) {
                numberPicker2.setValue(iIntValue2);
            }
            this.f11983e = f0Var;
            f0Var.d(new c());
            this.f11983e.setOnDismissListener(new d());
        }
        this.f11983e.show();
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-209455545") ? ((Boolean) iSurgeon.surgeon$dispatch("-209455545", new Object[]{this})).booleanValue() : a(true);
    }

    public String getDateString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179119298")) {
            return (String) iSurgeon.surgeon$dispatch("179119298", new Object[]{this});
        }
        CharSequence text = this.f11979a.getText();
        if (text == null) {
            return null;
        }
        return text.toString().trim();
    }

    public CharSequence getTips() {
        TextView textView = this.f11980b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864373003")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-1864373003", new Object[]{this});
        }
        if (textView == null || textView.getVisibility() != 0) {
            return null;
        }
        return textView.getText();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507459149") ? ((Boolean) iSurgeon.surgeon$dispatch("-1507459149", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getDateString());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1291479640") ? ((Boolean) iSurgeon.surgeon$dispatch("1291479640", new Object[]{this})).booleanValue() : this.f11979a.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234879828")) {
            iSurgeon.surgeon$dispatch("-1234879828", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        f0 f0Var = this.f11983e;
        if (f0Var != null) {
            f0Var.dismiss();
        }
    }

    public void requestEditTextFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389058149")) {
            iSurgeon.surgeon$dispatch("1389058149", new Object[]{this});
        } else {
            this.f11979a.requestFocus();
        }
    }

    public void setCardExpiryDateValidationData(CardExpiryDateValidationData cardExpiryDateValidationData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945397612")) {
            iSurgeon.surgeon$dispatch("945397612", new Object[]{this, cardExpiryDateValidationData});
        } else {
            this.f11984f = cardExpiryDateValidationData;
        }
    }

    public void setDoneClickEventListener(mk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107939489")) {
            iSurgeon.surgeon$dispatch("1107939489", new Object[]{this, aVar});
        } else {
            this.f11979a.setOnEditorActionListener(aVar);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        ViewGroup viewGroup = this.f11981c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824893980")) {
            iSurgeon.surgeon$dispatch("1824893980", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.setEnabled(z10);
        this.f11979a.setEnabled(z10);
        if (z10) {
            viewGroup.setBackgroundResource(2131232054);
        } else {
            viewGroup.setBackgroundResource(2131232052);
        }
    }

    public void setExpireDate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199300082")) {
            iSurgeon.surgeon$dispatch("-199300082", new Object[]{this, str});
        } else {
            setExpireDate(str, false);
        }
    }

    public void setFocusDisable() {
        TextView textView = this.f11979a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687472097")) {
            iSurgeon.surgeon$dispatch("1687472097", new Object[]{this});
        } else {
            textView.setFocusable(false);
            textView.setFocusableInTouchMode(false);
        }
    }

    public void setImeIsDone(boolean z10) {
        TextView textView = this.f11979a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459869496")) {
            iSurgeon.surgeon$dispatch("-459869496", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            textView.setImeOptions(6);
        } else {
            textView.setImeOptions(5);
        }
    }

    public void setInputHint(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195476050")) {
            iSurgeon.surgeon$dispatch("1195476050", new Object[]{this, str});
            return;
        }
        TextInputLayout textInputLayout = this.f11982d;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
            return;
        }
        TextView textView = this.f11979a;
        if (textView != null) {
            textView.setHint(str);
        }
    }

    public void setOnCardExpiredDataChangedListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231211333")) {
            iSurgeon.surgeon$dispatch("-231211333", new Object[]{this, eVar});
        } else {
            this.f11985g = eVar;
        }
    }

    public void setOnCardExpiredDataFocusChangedListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140753827")) {
            iSurgeon.surgeon$dispatch("-140753827", new Object[]{this, fVar});
        } else {
            this.f11986h = fVar;
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984229691")) {
            iSurgeon.surgeon$dispatch("-984229691", new Object[]{this, dVar});
        } else {
            this.f11987i = dVar;
        }
    }

    public void showCardFieldTipsText(String str, boolean z10) {
        TextView textView = this.f11980b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954278967")) {
            iSurgeon.surgeon$dispatch("-954278967", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (TextUtils.isEmpty(str) || !z10) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (z10) {
            AddCardView.d dVar = this.f11987i;
            if (dVar != null) {
                dVar.a();
            }
            textView.setTextColor(getContext().getResources().getColor(2131100272));
        } else {
            textView.setTextColor(getContext().getResources().getColor(2131100257));
        }
        textView.setText(str);
    }

    public CardDateLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setExpireDate(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883289466")) {
            iSurgeon.surgeon$dispatch("-1883289466", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        TextView textView = this.f11979a;
        if (textView != null) {
            textView.setText(str);
            if (z10) {
                a(false);
            }
        }
    }

    public CardDateLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        b bVar = new b();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703598343")) {
            iSurgeon.surgeon$dispatch("1703598343", new Object[]{this});
            return;
        }
        if (sj.f.f15909a.a().a()) {
            LayoutInflater.from(getContext()).inflate(2131560385, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560336, (ViewGroup) this, true);
        }
        this.f11981c = (ViewGroup) findViewById(2131365967);
        this.f11979a = (TextView) findViewById(2131363288);
        this.f11980b = (TextView) findViewById(2131368059);
        this.f11982d = findViewById(2131366793);
        this.f11979a.addTextChangedListener(bVar);
        this.f11979a.setOnFocusChangeListener(aVar);
        this.f11979a.setOnClickListener(new z(this, 0));
    }
}
