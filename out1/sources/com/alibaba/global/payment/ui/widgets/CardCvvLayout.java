package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.ui.dialog.CommonDialog;
import com.alibaba.global.payment.ui.utils.CreditCardFieldInputTipsEnum;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import java.text.MessageFormat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardCvvLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CardTypeEnum f11962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f11963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f11965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout f11966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CommonDialog f11967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f11968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mk.a f11969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f11970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f11971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AddCardView.d f11972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f11973m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f11974n;

    public class a implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "902446083")) {
                iSurgeon.surgeon$dispatch("902446083", new Object[]{this, dialogInterface});
                return;
            }
            CardCvvLayout cardCvvLayout = CardCvvLayout.this;
            CardCvvLayout.access$300(cardCvvLayout);
            cardCvvLayout.f11967g = null;
        }
    }

    public class b implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1156455481")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1156455481", new Object[]{this, message})).booleanValue();
            }
            if (message.what != 1) {
                return false;
            }
            CardCvvLayout.access$400(CardCvvLayout.this);
            return true;
        }
    }

    public class c implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1073288233")) {
                iSurgeon.surgeon$dispatch("1073288233", new Object[]{this, view, Boolean.valueOf(z10)});
            } else {
                CardCvvLayout.this.b(view, z10);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f11978a;

        public d(View view) {
            this.f11978a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-663654490")) {
                iSurgeon.surgeon$dispatch("-663654490", new Object[]{this});
            } else {
                com.alibaba.global.payment.ui.utils.p.f11361a.d(this.f11978a);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public interface f {
        void e(boolean z10);
    }

    public CardCvvLayout(@NonNull Context context) {
        this(context, null);
    }

    public static void access$100(CardCvvLayout cardCvvLayout) {
        cardCvvLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097786462")) {
            iSurgeon.surgeon$dispatch("2097786462", new Object[]{cardCvvLayout});
            return;
        }
        View viewInflate = View.inflate(cardCvvLayout.getContext(), 2131560451, null);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(2131368341);
        CommonDialog commonDialog = new CommonDialog(cardCvvLayout.getContext(), viewInflate);
        cardCvvLayout.f11967g = commonDialog;
        commonDialog.f();
        cardCvvLayout.f11967g.b();
        cardCvvLayout.f11967g.c();
        cardCvvLayout.f11967g.g(cardCvvLayout.f11973m);
        cardCvvLayout.f11967g.i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1718126853")) {
            iSurgeon2.surgeon$dispatch("1718126853", new Object[]{cardCvvLayout});
        } else {
            if (cardCvvLayout.f11968h == null) {
                cardCvvLayout.f11968h = new Handler(cardCvvLayout.f11974n);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1787062035")) {
                iSurgeon3.surgeon$dispatch("1787062035", new Object[]{cardCvvLayout});
            } else {
                Handler handler = cardCvvLayout.f11968h;
                if (handler != null) {
                    handler.removeMessages(1);
                }
            }
            cardCvvLayout.f11968h.sendEmptyMessageDelayed(1, 6000L);
        }
        viewGroup.setOnClickListener(new y(cardCvvLayout));
    }

    public static void access$300(CardCvvLayout cardCvvLayout) {
        cardCvvLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787062035")) {
            iSurgeon.surgeon$dispatch("1787062035", new Object[]{cardCvvLayout});
            return;
        }
        Handler handler = cardCvvLayout.f11968h;
        if (handler == null) {
            return;
        }
        handler.removeMessages(1);
    }

    public static void access$400(CardCvvLayout cardCvvLayout) {
        cardCvvLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808358516")) {
            iSurgeon.surgeon$dispatch("-808358516", new Object[]{cardCvvLayout});
            return;
        }
        CommonDialog commonDialog = cardCvvLayout.f11967g;
        if (commonDialog != null) {
            commonDialog.a();
        }
    }

    private String getNormalTipsString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586305528")) {
            return (String) iSurgeon.surgeon$dispatch("-1586305528", new Object[]{this});
        }
        String string = getContext().getResources().getString(CreditCardFieldInputTipsEnum.CARD_CVV_INPUT_TIPS.getTipsStrResId());
        CardTypeEnum cardTypeEnum = this.f11962b;
        if (cardTypeEnum == null) {
            cardTypeEnum = CardTypeEnum.INVALID;
        }
        try {
            return MessageFormat.format(string, Integer.valueOf(cardTypeEnum.getSecurityCodeLen()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return string;
        }
    }

    public final boolean a(boolean z10) {
        TextView textView = this.f11964d;
        ViewGroup viewGroup = this.f11965e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430886883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("430886883", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        viewGroup.setSelected(false);
        CardTypeEnum cardTypeEnum = this.f11962b;
        String string = this.f11963c.getText().toString();
        if (TextUtils.isEmpty(string)) {
            if (z10) {
                viewGroup.setEnabled(false);
                showCardFieldTipsText(getNormalTipsString(), true);
                return false;
            }
            viewGroup.setEnabled(true);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-724316781")) {
                iSurgeon2.surgeon$dispatch("-724316781", new Object[]{this, textView});
                return false;
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            return false;
        }
        UltronCardFieldValidationErrorTypeEnum ultronCardFieldValidationErrorTypeEnumE = UltronCreditCardValidationUtil.e(cardTypeEnum, string);
        if (!UltronCardFieldValidationErrorTypeEnum.SUCCESS.equals(ultronCardFieldValidationErrorTypeEnumE)) {
            viewGroup.setEnabled(false);
            showCardFieldTipsText(getContext().getResources().getString(ultronCardFieldValidationErrorTypeEnumE.getErrorStrResId()), true);
            return false;
        }
        viewGroup.setEnabled(true);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-724316781")) {
            iSurgeon3.surgeon$dispatch("-724316781", new Object[]{this, textView});
            return true;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        return true;
    }

    public final void b(View view, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825164810")) {
            iSurgeon.surgeon$dispatch("1825164810", new Object[]{this, view, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            postDelayed(new d(view), 50L);
            this.f11965e.setSelected(true);
            showCardFieldTipsText(getNormalTipsString(), false);
        } else {
            a(false);
        }
        f fVar = this.f11971k;
        if (fVar != null) {
            fVar.e(z10);
        }
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "581905404") ? ((Boolean) iSurgeon.surgeon$dispatch("581905404", new Object[]{this})).booleanValue() : a(true);
    }

    public String getCvvString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776758734")) {
            return (String) iSurgeon.surgeon$dispatch("-776758734", new Object[]{this});
        }
        Editable text = this.f11963c.getText();
        if (text == null) {
            return null;
        }
        return text.toString().trim();
    }

    public CharSequence getTips() {
        TextView textView = this.f11964d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260322858")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("260322858", new Object[]{this});
        }
        if (textView == null || textView.getVisibility() != 0) {
            return null;
        }
        return textView.getText();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1585140194") ? ((Boolean) iSurgeon.surgeon$dispatch("-1585140194", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getCvvString());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1089586253") ? ((Boolean) iSurgeon.surgeon$dispatch("1089586253", new Object[]{this})).booleanValue() : this.f11963c.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897281503")) {
            iSurgeon.surgeon$dispatch("-897281503", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-808358516")) {
            iSurgeon2.surgeon$dispatch("-808358516", new Object[]{this});
            return;
        }
        CommonDialog commonDialog = this.f11967g;
        if (commonDialog != null) {
            commonDialog.a();
        }
    }

    public void setCvvGuideCardType(CardTypeEnum cardTypeEnum) {
        EditText editText = this.f11963c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213342041")) {
            iSurgeon.surgeon$dispatch("1213342041", new Object[]{this, cardTypeEnum});
            return;
        }
        if (cardTypeEnum == this.f11962b) {
            return;
        }
        this.f11962b = cardTypeEnum;
        if (cardTypeEnum == null) {
            this.f11962b = CardTypeEnum.INVALID;
        }
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f11962b.getSecurityCodeLen())});
        b(editText, editText.hasFocus());
    }

    public void setCvvString(String str) {
        EditText editText = this.f11963c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274921852")) {
            iSurgeon.surgeon$dispatch("-274921852", new Object[]{this, str});
        } else if (editText != null) {
            editText.setText(str);
            com.alibaba.global.payment.ui.utils.c.a(editText);
        }
    }

    public void setDoneClickEventListener(mk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099814412")) {
            iSurgeon.surgeon$dispatch("1099814412", new Object[]{this, aVar});
        } else {
            this.f11963c.setOnEditorActionListener(aVar);
        }
    }

    public void setImeIsDone(boolean z10) {
        EditText editText = this.f11963c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101325581")) {
            iSurgeon.surgeon$dispatch("-101325581", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            editText.setImeOptions(6);
        } else {
            editText.setImeOptions(5);
        }
    }

    public void setInputHint(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974795385")) {
            iSurgeon.surgeon$dispatch("-974795385", new Object[]{this, str});
            return;
        }
        TextInputLayout textInputLayout = this.f11966f;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
            return;
        }
        EditText editText = this.f11963c;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public void setOnCardCVVChangedListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974513749")) {
            iSurgeon.surgeon$dispatch("974513749", new Object[]{this, eVar});
        } else {
            this.f11970j = eVar;
        }
    }

    public void setOnCardCVVFocusChangedListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898958497")) {
            iSurgeon.surgeon$dispatch("1898958497", new Object[]{this, fVar});
        } else {
            this.f11971k = fVar;
        }
    }

    public void setOnDoneClickListener(mk.a.InterfaceC0164a interfaceC0164a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140981076")) {
            iSurgeon.surgeon$dispatch("2140981076", new Object[]{this, interfaceC0164a});
            return;
        }
        mk.a aVar = this.f11969i;
        if (aVar != null) {
            aVar.a(interfaceC0164a);
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991485050")) {
            iSurgeon.surgeon$dispatch("991485050", new Object[]{this, dVar});
        } else {
            this.f11972l = dVar;
        }
    }

    public void setRequestFocus() {
        EditText editText = this.f11963c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990873581")) {
            iSurgeon.surgeon$dispatch("-990873581", new Object[]{this});
            return;
        }
        editText.requestFocus();
        com.alibaba.global.payment.ui.utils.c.a(editText);
        com.alibaba.global.payment.ui.utils.f.a(editText);
    }

    public void showCardFieldTipsText(String str, boolean z10) {
        TextView textView = this.f11964d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393878718")) {
            iSurgeon.surgeon$dispatch("1393878718", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (TextUtils.isEmpty(str) || !z10) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (z10) {
            AddCardView.d dVar = this.f11972l;
            if (dVar != null) {
                dVar.a();
            }
            textView.setTextColor(getContext().getResources().getColor(2131100272));
        } else {
            textView.setTextColor(getContext().getResources().getColor(2131100253));
        }
        textView.setText(str);
    }

    public CardCvvLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CardCvvLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11962b = null;
        this.f11973m = new a();
        this.f11974n = new b();
        c cVar = new c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873874820")) {
            iSurgeon.surgeon$dispatch("-873874820", new Object[]{this});
            return;
        }
        if (sj.f.f15909a.a().a()) {
            LayoutInflater.from(getContext()).inflate(2131560384, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560335, (ViewGroup) this, true);
        }
        this.f11965e = (ViewGroup) findViewById(2131365967);
        this.f11961a = (ImageView) findViewById(2131365878);
        this.f11963c = (EditText) findViewById(2131363288);
        this.f11964d = (TextView) findViewById(2131368059);
        this.f11966f = findViewById(2131366793);
        this.f11963c.setOnFocusChangeListener(cVar);
        mk.a aVar = new mk.a();
        this.f11969i = aVar;
        this.f11963c.setOnEditorActionListener(aVar);
        this.f11963c.addTextChangedListener(new w(this));
        this.f11961a.setOnClickListener(new x(this));
        setCvvGuideCardType(CardTypeEnum.INVALID);
    }
}
