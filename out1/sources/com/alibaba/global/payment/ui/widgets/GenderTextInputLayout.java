package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.DialogInterface;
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
import androidx.appcompat.app.AlertDialog;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.SimpleInputFieldViewData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GenderTextInputLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String FEMALE_STR = "FEMALE";
    public static final String MALE_STR = "MALE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f12029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f12031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f12032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SimpleInputFieldViewData f12033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f12035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f12037i;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-971442704")) {
                iSurgeon.surgeon$dispatch("-971442704", new Object[]{this, editable});
            } else {
                if (editable == null || TextUtils.isEmpty(editable.toString())) {
                    return;
                }
                GenderTextInputLayout.this.f12031c.setEnabled(true);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-761725869")) {
                iSurgeon.surgeon$dispatch("-761725869", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "985387635")) {
                iSurgeon.surgeon$dispatch("985387635", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2018379414")) {
                    iSurgeon.surgeon$dispatch("2018379414", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
                } else {
                    try {
                        dialogInterface.cancel();
                    } catch (Exception unused) {
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.widgets.GenderTextInputLayout$b$b, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0097b implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public DialogInterfaceOnClickListenerC0097b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-305648425")) {
                    iSurgeon.surgeon$dispatch("-305648425", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
                    return;
                }
                GenderTextInputLayout genderTextInputLayout = GenderTextInputLayout.this;
                genderTextInputLayout.f12034f = i10;
                if (i10 == 0) {
                    genderTextInputLayout.f12029a.setText(2131891408);
                } else if (i10 == 1) {
                    genderTextInputLayout.f12029a.setText(2131891407);
                }
                if (genderTextInputLayout.f12035g != null) {
                    KlarnaView.a((KlarnaView) ((com.alibaba.aliexpresshd.home.ui.i) genderTextInputLayout.f12035g).f8517a);
                }
                try {
                    dialogInterface.cancel();
                } catch (Exception unused) {
                }
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "945354534")) {
                iSurgeon.surgeon$dispatch("945354534", new Object[]{this, view});
            } else {
                GenderTextInputLayout genderTextInputLayout = GenderTextInputLayout.this;
                new AlertDialog.Builder(genderTextInputLayout.getContext()).setTitle(2131891409).setSingleChoiceItems(new CharSequence[]{genderTextInputLayout.getResources().getString(2131891408), genderTextInputLayout.getResources().getString(2131891407)}, genderTextInputLayout.f12034f, new DialogInterfaceOnClickListenerC0097b()).setNegativeButton(2131887146, new a()).create().show();
            }
        }
    }

    public interface c {
    }

    public GenderTextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375451447")) {
            iSurgeon.surgeon$dispatch("375451447", new Object[]{this, textView, str, Boolean.TRUE});
            return;
        }
        if (getContext() != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            textView.setTextColor(getContext().getResources().getColor(2131100272));
            textView.setText(str);
        }
    }

    public boolean checkValid() {
        List<RegexItemData> list;
        TextView textView = this.f12030b;
        ViewGroup viewGroup = this.f12031c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63247091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("63247091", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2097813039")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("2097813039", new Object[]{this, Boolean.TRUE})).booleanValue();
        }
        viewGroup.setSelected(false);
        String strTrim = this.f12029a.getText().toString().trim();
        SimpleInputFieldViewData simpleInputFieldViewData = this.f12033e;
        if (simpleInputFieldViewData == null || (list = simpleInputFieldViewData.regexItemDataList) == null || list.isEmpty()) {
            viewGroup.setEnabled(true);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2039765432")) {
                iSurgeon3.surgeon$dispatch("2039765432", new Object[]{this, textView});
                return true;
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            return true;
        }
        for (RegexItemData regexItemData : this.f12033e.regexItemDataList) {
            if (regexItemData != null && !TextUtils.isEmpty(regexItemData.regex)) {
                try {
                    if (!Pattern.compile(regexItemData.regex).matcher(strTrim).matches()) {
                        TextUtils.isEmpty(strTrim);
                        viewGroup.setEnabled(false);
                        String str = regexItemData.msg;
                        if (TextUtils.isEmpty(str)) {
                            str = SimpleTextInputLayout.DEFAULT_TIP;
                        }
                        a(textView, str);
                        return false;
                    }
                    continue;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        viewGroup.setEnabled(true);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2039765432")) {
            iSurgeon4.surgeon$dispatch("2039765432", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        return true;
    }

    public String getInputContentStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148179433")) {
            return (String) iSurgeon.surgeon$dispatch("1148179433", new Object[]{this});
        }
        int i10 = this.f12034f;
        if (i10 == 0) {
            return MALE_STR;
        }
        return i10 == 1 ? FEMALE_STR : CodeInputView.EMPTY_TEXT;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1171389817") ? ((Boolean) iSurgeon.surgeon$dispatch("-1171389817", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getInputContentStr());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564549124") ? ((Boolean) iSurgeon.surgeon$dispatch("564549124", new Object[]{this})).booleanValue() : this.f12029a.isFocused();
    }

    public void setGenderTextChangeListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899262891")) {
            iSurgeon.surgeon$dispatch("1899262891", new Object[]{this, cVar});
        } else {
            this.f12035g = cVar;
        }
    }

    public void setInputFieldViewData(SimpleInputFieldViewData simpleInputFieldViewData) {
        EditText editText = this.f12029a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050217182")) {
            iSurgeon.surgeon$dispatch("-1050217182", new Object[]{this, simpleInputFieldViewData});
            return;
        }
        this.f12033e = simpleInputFieldViewData;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-455734658")) {
            iSurgeon2.surgeon$dispatch("-455734658", new Object[]{this});
            return;
        }
        SimpleInputFieldViewData simpleInputFieldViewData2 = this.f12033e;
        if (simpleInputFieldViewData2 != null) {
            if (!TextUtils.isEmpty(simpleInputFieldViewData2.inputHint)) {
                editText.setHint(this.f12033e.inputHint);
            }
            if (!TextUtils.isEmpty(this.f12033e.initValue)) {
                if (MALE_STR.equals(this.f12033e.initValue)) {
                    this.f12034f = 0;
                    editText.setText(2131891408);
                } else if (FEMALE_STR.equals(this.f12033e.initValue)) {
                    this.f12034f = 1;
                    editText.setText(2131891407);
                }
            }
        } else {
            editText.setHint(CodeInputView.EMPTY_TEXT);
        }
        b bVar = this.f12037i;
        editText.setOnClickListener(bVar);
        this.f12032d.setOnClickListener(bVar);
        editText.addTextChangedListener(this.f12036h);
    }

    public void setInputText(String str) {
        EditText editText = this.f12029a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114225176")) {
            iSurgeon.surgeon$dispatch("114225176", new Object[]{this, str});
            return;
        }
        if (editText == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (MALE_STR.equals(str)) {
            this.f12034f = 0;
            editText.setText(2131891408);
        } else if (FEMALE_STR.equals(str)) {
            this.f12034f = 1;
            editText.setText(2131891407);
        }
    }

    public void setIntentFilter(InputFilter[] inputFilterArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091415091")) {
            iSurgeon.surgeon$dispatch("1091415091", new Object[]{this, inputFilterArr});
        } else {
            this.f12029a.setFilters(inputFilterArr);
        }
    }

    public GenderTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GenderTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12034f = -1;
        this.f12036h = new a();
        this.f12037i = new b();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856379213")) {
            iSurgeon.surgeon$dispatch("-1856379213", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560359, (ViewGroup) this, true);
        this.f12031c = (ViewGroup) findViewById(2131365967);
        this.f12032d = (ImageView) findViewById(2131362545);
        this.f12029a = (EditText) findViewById(2131363288);
        this.f12030b = (TextView) findViewById(2131368059);
    }
}
