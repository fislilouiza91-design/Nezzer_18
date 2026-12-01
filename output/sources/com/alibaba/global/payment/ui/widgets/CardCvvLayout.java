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
    public final ImageView f14078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CardTypeEnum f14079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f14080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f14081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f14082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout f14083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CommonDialog f14084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f14085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mk.a f14086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f14087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AddCardView.d f14089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f14090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f14091n;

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
            cardCvvLayout.f14084g = null;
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
        public final void onFocusChange(View view, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1073288233")) {
                iSurgeon.surgeon$dispatch("1073288233", new Object[]{this, view, Boolean.valueOf(z12)});
            } else {
                CardCvvLayout.this.b(view, z12);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f14095a;

        public d(View view) {
            this.f14095a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-663654490")) {
                iSurgeon.surgeon$dispatch("-663654490", new Object[]{this});
            } else {
                com.alibaba.global.payment.ui.utils.p.f13478a.d(this.f14095a);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public interface f {
        void e(boolean z12);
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
        cardCvvLayout.f14084g = commonDialog;
        commonDialog.f();
        cardCvvLayout.f14084g.b();
        cardCvvLayout.f14084g.c();
        cardCvvLayout.f14084g.g(cardCvvLayout.f14090m);
        cardCvvLayout.f14084g.i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1718126853")) {
            iSurgeon2.surgeon$dispatch("1718126853", new Object[]{cardCvvLayout});
        } else {
            if (cardCvvLayout.f14085h == null) {
                cardCvvLayout.f14085h = new Handler(cardCvvLayout.f14091n);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1787062035")) {
                iSurgeon3.surgeon$dispatch("1787062035", new Object[]{cardCvvLayout});
            } else {
                Handler handler = cardCvvLayout.f14085h;
                if (handler != null) {
                    handler.removeMessages(1);
                }
            }
            cardCvvLayout.f14085h.sendEmptyMessageDelayed(1, 6000L);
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
        Handler handler = cardCvvLayout.f14085h;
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
        CommonDialog commonDialog = cardCvvLayout.f14084g;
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
        CardTypeEnum cardTypeEnum = this.f14079b;
        if (cardTypeEnum == null) {
            cardTypeEnum = CardTypeEnum.INVALID;
        }
        try {
            return MessageFormat.format(string, Integer.valueOf(cardTypeEnum.getSecurityCodeLen()));
        } catch (Exception e12) {
            e12.printStackTrace();
            return string;
        }
    }

    public final boolean a(boolean z12) {
        TextView textView = this.f14081d;
        ViewGroup viewGroup = this.f14082e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430886883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("430886883", new Object[]{this, Boolean.valueOf(z12)})).booleanValue();
        }
        viewGroup.setSelected(false);
        CardTypeEnum cardTypeEnum = this.f14079b;
        String string = this.f14080c.getText().toString();
        if (TextUtils.isEmpty(string)) {
            if (z12) {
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

    public final void b(View view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825164810")) {
            iSurgeon.surgeon$dispatch("1825164810", new Object[]{this, view, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            postDelayed(new d(view), 50L);
            this.f14082e.setSelected(true);
            showCardFieldTipsText(getNormalTipsString(), false);
        } else {
            a(false);
        }
        f fVar = this.f14088k;
        if (fVar != null) {
            fVar.e(z12);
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
        Editable text = this.f14080c.getText();
        if (text == null) {
            return null;
        }
        return text.toString().trim();
    }

    public CharSequence getTips() {
        TextView textView = this.f14081d;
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
        return InstrumentAPI.support(iSurgeon, "1089586253") ? ((Boolean) iSurgeon.surgeon$dispatch("1089586253", new Object[]{this})).booleanValue() : this.f14080c.isFocused();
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
        CommonDialog commonDialog = this.f14084g;
        if (commonDialog != null) {
            commonDialog.a();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setCvvGuideCardType(CardTypeEnum cardTypeEnum) {
        EditText editText = this.f14080c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213342041")) {
            iSurgeon.surgeon$dispatch("1213342041", new Object[]{this, cardTypeEnum});
            return;
        }
        if (cardTypeEnum == this.f14079b) {
            return;
        }
        this.f14079b = cardTypeEnum;
        if (cardTypeEnum == null) {
            this.f14079b = CardTypeEnum.INVALID;
        }
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f14079b.getSecurityCodeLen())});
        b(editText, editText.hasFocus());
    }

    public void setCvvString(String str) {
        EditText editText = this.f14080c;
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
            this.f14080c.setOnEditorActionListener(aVar);
        }
    }

    public void setImeIsDone(boolean z12) {
        EditText editText = this.f14080c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101325581")) {
            iSurgeon.surgeon$dispatch("-101325581", new Object[]{this, Boolean.valueOf(z12)});
        } else if (z12) {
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
        TextInputLayout textInputLayout = this.f14083f;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
            return;
        }
        EditText editText = this.f14080c;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public void setOnCardCVVChangedListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974513749")) {
            iSurgeon.surgeon$dispatch("974513749", new Object[]{this, eVar});
        } else {
            this.f14087j = eVar;
        }
    }

    public void setOnCardCVVFocusChangedListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898958497")) {
            iSurgeon.surgeon$dispatch("1898958497", new Object[]{this, fVar});
        } else {
            this.f14088k = fVar;
        }
    }

    public void setOnDoneClickListener(mk.a.InterfaceC0771a interfaceC0771a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140981076")) {
            iSurgeon.surgeon$dispatch("2140981076", new Object[]{this, interfaceC0771a});
            return;
        }
        mk.a aVar = this.f14086i;
        if (aVar != null) {
            aVar.a(interfaceC0771a);
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991485050")) {
            iSurgeon.surgeon$dispatch("991485050", new Object[]{this, dVar});
        } else {
            this.f14089l = dVar;
        }
    }

    public void setRequestFocus() {
        EditText editText = this.f14080c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990873581")) {
            iSurgeon.surgeon$dispatch("-990873581", new Object[]{this});
            return;
        }
        editText.requestFocus();
        com.alibaba.global.payment.ui.utils.c.a(editText);
        com.alibaba.global.payment.ui.utils.f.a(editText);
    }

    public void showCardFieldTipsText(String str, boolean z12) {
        TextView textView = this.f14081d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393878718")) {
            iSurgeon.surgeon$dispatch("1393878718", new Object[]{this, str, Boolean.valueOf(z12)});
            return;
        }
        if (TextUtils.isEmpty(str) || !z12) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (z12) {
            AddCardView.d dVar = this.f14089l;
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

    public CardCvvLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f14079b = null;
        this.f14090m = new a();
        this.f14091n = new b();
        c cVar = new c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873874820")) {
            iSurgeon.surgeon$dispatch("-873874820", new Object[]{this});
            return;
        }
        if (sj.f.f68315a.a().a()) {
            LayoutInflater.from(getContext()).inflate(2131560384, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560335, (ViewGroup) this, true);
        }
        this.f14082e = (ViewGroup) findViewById(2131365967);
        this.f14078a = (ImageView) findViewById(2131365878);
        this.f14080c = (EditText) findViewById(2131363288);
        this.f14081d = (TextView) findViewById(2131368059);
        this.f14083f = (TextInputLayout) findViewById(2131366793);
        this.f14080c.setOnFocusChangeListener(cVar);
        mk.a aVar = new mk.a();
        this.f14086i = aVar;
        this.f14080c.setOnEditorActionListener(aVar);
        this.f14080c.addTextChangedListener(new w(this));
        this.f14078a.setOnClickListener(new x(this));
        setCvvGuideCardType(CardTypeEnum.INVALID);
    }
}
