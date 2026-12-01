package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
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
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.SimpleInputFieldViewData;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.sdk.util.CreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SimpleTextInputLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String DEFAULT_TIP = "This field need valid input value";
    public static final String INPUT_TEXT_SHOW_REGULAR_STAR_FLAG_STR = "*";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f12208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EditText f12209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f12211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SimpleInputFieldViewData f12212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f12214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f12216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f12217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f12218k;

    public class a implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1004514628")) {
                iSurgeon.surgeon$dispatch("-1004514628", new Object[]{this, view, Boolean.valueOf(z10)});
                return;
            }
            SimpleTextInputLayout simpleTextInputLayout = SimpleTextInputLayout.this;
            if (!z10) {
                simpleTextInputLayout.a(false);
            } else {
                simpleTextInputLayout.f12211d.setSelected(true);
                simpleTextInputLayout.c(simpleTextInputLayout.f12210c, CodeInputView.EMPTY_TEXT, false);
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
            if (InstrumentAPI.support(iSurgeon, "387403552")) {
                iSurgeon.surgeon$dispatch("387403552", new Object[]{this, editable});
                return;
            }
            SimpleTextInputLayout simpleTextInputLayout = SimpleTextInputLayout.this;
            if (TextUtils.isEmpty(simpleTextInputLayout.f12214g)) {
                simpleTextInputLayout.f12215h = editable.toString();
            } else {
                String string = editable.toString();
                if (simpleTextInputLayout.f12213f) {
                    return;
                }
                String strReplaceFirst = simpleTextInputLayout.f12214g;
                String strReplaceAll = string.replaceAll("\\D", CodeInputView.EMPTY_TEXT);
                if (TextUtils.isEmpty(strReplaceAll)) {
                    string = CodeInputView.EMPTY_TEXT;
                } else {
                    int iIndexOf = -1;
                    for (char c10 : strReplaceAll.toCharArray()) {
                        iIndexOf = strReplaceFirst.indexOf("*");
                        strReplaceFirst = strReplaceFirst.replaceFirst("\\*", c10 + CodeInputView.EMPTY_TEXT);
                    }
                    if (iIndexOf >= 0) {
                        string = strReplaceFirst.substring(0, iIndexOf + 1);
                    }
                }
                simpleTextInputLayout.f12213f = true;
                simpleTextInputLayout.f12209b.setText(string);
                simpleTextInputLayout.f12209b.setSelection(string.length());
                simpleTextInputLayout.f12213f = false;
                simpleTextInputLayout.f12215h = strReplaceAll;
            }
            if (simpleTextInputLayout.f12216i == null || simpleTextInputLayout.f12215h == null) {
                return;
            }
            simpleTextInputLayout.f12216i.a(simpleTextInputLayout.f12215h);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1584209629")) {
                iSurgeon.surgeon$dispatch("-1584209629", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "159948611")) {
                iSurgeon.surgeon$dispatch("159948611", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public interface c {
        void a(String str);
    }

    public SimpleTextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    public final boolean a(boolean z10) {
        Boolean bool;
        TextView textView = this.f12210c;
        ViewGroup viewGroup = this.f12211d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250709218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-250709218", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        viewGroup.setSelected(false);
        SimpleInputFieldViewData simpleInputFieldViewData = this.f12212e;
        if (simpleInputFieldViewData != null && !TextUtils.isEmpty(simpleInputFieldViewData.validateMethod) && TextInputFieldData.CPF_VALID_METHOD.equals(this.f12212e.validateMethod)) {
            String str = this.f12215h;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1785958082")) {
                bool = (Boolean) iSurgeon2.surgeon$dispatch("1785958082", new Object[]{this, str});
            } else {
                CardFieldValidationErrorTypeEnum cardFieldValidationErrorTypeEnumA = CreditCardValidationUtil.a(str);
                if (CardFieldValidationErrorTypeEnum.SUCCESS.equals(cardFieldValidationErrorTypeEnumA)) {
                    viewGroup.setEnabled(true);
                    b(textView);
                    bool = Boolean.TRUE;
                } else {
                    viewGroup.setEnabled(false);
                    c(textView, getContext().getString(cardFieldValidationErrorTypeEnumA.getErrorStrResId()), true);
                    bool = Boolean.FALSE;
                }
            }
            return bool.booleanValue();
        }
        RegexItemData regexItemDataA = com.alibaba.global.payment.sdk.util.t.a(this.f12215h, this.f12212e);
        if (regexItemDataA == null) {
            viewGroup.setEnabled(true);
            b(textView);
            return true;
        }
        if (TextUtils.isEmpty(this.f12215h) && !z10) {
            viewGroup.setEnabled(true);
            b(textView);
            return false;
        }
        viewGroup.setEnabled(false);
        String str2 = regexItemDataA.msg;
        if (TextUtils.isEmpty(str2)) {
            str2 = DEFAULT_TIP;
        }
        c(textView, str2, true);
        return false;
    }

    public final void b(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179382055")) {
            iSurgeon.surgeon$dispatch("1179382055", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void c(TextView textView, String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320345240")) {
            iSurgeon.surgeon$dispatch("-320345240", new Object[]{this, textView, str, Boolean.valueOf(z10)});
            return;
        }
        if (getContext() != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            if (z10) {
                textView.setTextColor(getContext().getResources().getColor(2131100272));
            } else {
                textView.setTextColor(getContext().getResources().getColor(2131100253));
            }
            textView.setText(str);
        }
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687901732") ? ((Boolean) iSurgeon.surgeon$dispatch("1687901732", new Object[]{this})).booleanValue() : a(true);
    }

    public String getInputContentStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1682712104") ? (String) iSurgeon.surgeon$dispatch("-1682712104", new Object[]{this}) : this.f12215h;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1697843978") ? ((Boolean) iSurgeon.surgeon$dispatch("-1697843978", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getInputContentStr());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1804578933") ? ((Boolean) iSurgeon.surgeon$dispatch("1804578933", new Object[]{this})).booleanValue() : this.f12209b.isFocused();
    }

    public void setDoneClickEventListener(mk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1631737060")) {
            iSurgeon.surgeon$dispatch("1631737060", new Object[]{this, aVar});
        } else {
            this.f12209b.setOnEditorActionListener(aVar);
        }
    }

    public void setFocus() {
        EditText editText = this.f12209b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "581084382")) {
            iSurgeon.surgeon$dispatch("581084382", new Object[]{this});
        } else if (editText != null) {
            editText.requestFocus();
            com.alibaba.global.payment.ui.utils.c.a(editText);
            com.alibaba.global.payment.ui.utils.f.a(editText);
        }
    }

    public void setImeIsDone(boolean z10) {
        EditText editText = this.f12209b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941154251")) {
            iSurgeon.surgeon$dispatch("1941154251", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            editText.setImeOptions(6);
        } else {
            editText.setImeOptions(5);
        }
    }

    public void setInputFieldViewData(SimpleInputFieldViewData simpleInputFieldViewData) {
        EditText editText = this.f12209b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109639441")) {
            iSurgeon.surgeon$dispatch("1109639441", new Object[]{this, simpleInputFieldViewData});
            return;
        }
        this.f12212e = simpleInputFieldViewData;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1182232915")) {
            iSurgeon2.surgeon$dispatch("-1182232915", new Object[]{this});
            return;
        }
        a aVar = this.f12217j;
        editText.setOnFocusChangeListener(aVar);
        b bVar = this.f12218k;
        editText.addTextChangedListener(bVar);
        SimpleInputFieldViewData simpleInputFieldViewData2 = this.f12212e;
        if (simpleInputFieldViewData2 != null) {
            if (!TextUtils.isEmpty(simpleInputFieldViewData2.inputHint)) {
                editText.setHint(this.f12212e.inputHint);
            }
            if (!TextUtils.isEmpty(this.f12212e.initValue)) {
                editText.setText(this.f12212e.initValue);
            }
            if (!TextUtils.isEmpty(this.f12212e.inputFormat)) {
                this.f12214g = this.f12212e.inputFormat;
            }
        } else {
            editText.setHint(CodeInputView.EMPTY_TEXT);
            this.f12208a.setVisibility(8);
        }
        editText.setOnFocusChangeListener(aVar);
        editText.addTextChangedListener(bVar);
    }

    public void setInputText(String str) {
        EditText editText = this.f12209b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304918729")) {
            iSurgeon.surgeon$dispatch("304918729", new Object[]{this, str});
        } else if (editText != null) {
            editText.setText(str);
            com.alibaba.global.payment.ui.utils.c.a(editText);
        }
    }

    public void setIntentFilter(InputFilter[] inputFilterArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449323364")) {
            iSurgeon.surgeon$dispatch("1449323364", new Object[]{this, inputFilterArr});
        } else {
            this.f12209b.setFilters(inputFilterArr);
        }
    }

    public void setIsLastInput(boolean z10) {
        EditText editText = this.f12209b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529647768")) {
            iSurgeon.surgeon$dispatch("-1529647768", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            editText.setImeOptions(6);
        } else {
            editText.setImeOptions(5);
        }
    }

    public void setRivTipsIcon(Drawable drawable) {
        ImageView imageView = this.f12208a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298683402")) {
            iSurgeon.surgeon$dispatch("298683402", new Object[]{this, drawable});
        } else {
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(drawable == null ? 4 : 0);
        }
    }

    public void setSimpleTextChangeListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050831385")) {
            iSurgeon.surgeon$dispatch("-1050831385", new Object[]{this, cVar});
        } else {
            this.f12216i = cVar;
        }
    }

    public void setSimpleTextLayoutBackground(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964777798")) {
            iSurgeon.surgeon$dispatch("1964777798", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            this.f12211d.setBackgroundResource(i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public SimpleTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12213f = false;
        this.f12214g = CodeInputView.EMPTY_TEXT;
        this.f12215h = CodeInputView.EMPTY_TEXT;
        this.f12217j = new a();
        this.f12218k = new b();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412080292")) {
            iSurgeon.surgeon$dispatch("1412080292", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560431, (ViewGroup) this, true);
        this.f12211d = (ViewGroup) findViewById(2131365967);
        this.f12208a = (ImageView) findViewById(2131365878);
        this.f12209b = (EditText) findViewById(2131363288);
        this.f12210c = (TextView) findViewById(2131368059);
        setIsLastInput(false);
    }
}
