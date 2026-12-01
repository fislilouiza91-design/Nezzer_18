package com.alibaba.global.payment.ui.widgets;

import android.app.DatePickerDialog;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.SimpleInputFieldViewData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BirthdayTextInputLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int BIRTHDAY_LIMIT_18 = 18;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DatePickerDialog f11924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SimpleDateFormat f11925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f11926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f11928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f11929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SimpleInputFieldViewData f11930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f11931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f11932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f11933j;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "880796916")) {
                iSurgeon.surgeon$dispatch("880796916", new Object[]{this, editable});
            } else {
                if (editable == null || TextUtils.isEmpty(editable.toString())) {
                    return;
                }
                BirthdayTextInputLayout.this.f11928e.setEnabled(true);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1359138767")) {
                iSurgeon.surgeon$dispatch("1359138767", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1724726289")) {
                iSurgeon.surgeon$dispatch("-1724726289", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements DatePickerDialog.OnDateSetListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-146513862")) {
                    iSurgeon.surgeon$dispatch("-146513862", new Object[]{this, datePicker, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
                    return;
                }
                BirthdayTextInputLayout birthdayTextInputLayout = BirthdayTextInputLayout.this;
                if (birthdayTextInputLayout.f11925b == null) {
                    birthdayTextInputLayout.f11925b = new SimpleDateFormat("yyyy-MM-dd");
                }
                Calendar calendar = Calendar.getInstance();
                calendar.set(i10, i11, i12);
                birthdayTextInputLayout.f11926c.setText(birthdayTextInputLayout.f11925b.format(calendar.getTime()));
                if (birthdayTextInputLayout.f11931h != null) {
                    KlarnaView.b((KlarnaView) ((o0) birthdayTextInputLayout.f11931h).f12414a);
                }
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "935719330")) {
                iSurgeon.surgeon$dispatch("935719330", new Object[]{this, view});
                return;
            }
            Calendar calendar = Calendar.getInstance();
            int i10 = calendar.get(1);
            int i11 = calendar.get(2);
            int i12 = calendar.get(5);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(i10 - 18, i11, i12);
            BirthdayTextInputLayout birthdayTextInputLayout = BirthdayTextInputLayout.this;
            if (birthdayTextInputLayout.f11924a == null) {
                birthdayTextInputLayout.f11924a = new DatePickerDialog(birthdayTextInputLayout.getContext(), new a(), i10, i11, i12);
                birthdayTextInputLayout.f11924a.getDatePicker().setMaxDate(calendar2.getTimeInMillis());
            }
            birthdayTextInputLayout.f11924a.show();
        }
    }

    public interface c {
    }

    public BirthdayTextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924803763")) {
            iSurgeon.surgeon$dispatch("1924803763", new Object[]{this, textView, str, Boolean.TRUE});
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
        TextView textView = this.f11927d;
        ViewGroup viewGroup = this.f11928e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105603183")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2105603183", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1089086413")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1089086413", new Object[]{this, Boolean.TRUE})).booleanValue();
        }
        viewGroup.setSelected(false);
        String strTrim = this.f11926c.getText().toString().trim();
        SimpleInputFieldViewData simpleInputFieldViewData = this.f11930g;
        if (simpleInputFieldViewData == null || (list = simpleInputFieldViewData.regexItemDataList) == null || list.isEmpty()) {
            viewGroup.setEnabled(true);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-932907588")) {
                iSurgeon3.surgeon$dispatch("-932907588", new Object[]{this, textView});
                return true;
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            return true;
        }
        for (RegexItemData regexItemData : this.f11930g.regexItemDataList) {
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
        if (InstrumentAPI.support(iSurgeon4, "-932907588")) {
            iSurgeon4.surgeon$dispatch("-932907588", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        return true;
    }

    public String getInputContentStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972939283")) {
            return (String) iSurgeon.surgeon$dispatch("-1972939283", new Object[]{this});
        }
        Editable text = this.f11926c.getText();
        if (text == null) {
            return null;
        }
        return text.toString().trim();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-651300213") ? ((Boolean) iSurgeon.surgeon$dispatch("-651300213", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getInputContentStr());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "481962624") ? ((Boolean) iSurgeon.surgeon$dispatch("481962624", new Object[]{this})).booleanValue() : this.f11926c.isFocused();
    }

    public void setBirthdayTextChangeListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137638907")) {
            iSurgeon.surgeon$dispatch("1137638907", new Object[]{this, cVar});
        } else {
            this.f11931h = cVar;
        }
    }

    public void setInputFieldViewData(SimpleInputFieldViewData simpleInputFieldViewData) {
        EditText editText = this.f11926c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075713318")) {
            iSurgeon.surgeon$dispatch("2075713318", new Object[]{this, simpleInputFieldViewData});
            return;
        }
        this.f11930g = simpleInputFieldViewData;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1956619138")) {
            iSurgeon2.surgeon$dispatch("1956619138", new Object[]{this});
            return;
        }
        SimpleInputFieldViewData simpleInputFieldViewData2 = this.f11930g;
        if (simpleInputFieldViewData2 != null) {
            if (!TextUtils.isEmpty(simpleInputFieldViewData2.inputHint)) {
                editText.setHint(this.f11930g.inputHint);
            }
            if (!TextUtils.isEmpty(this.f11930g.initValue)) {
                editText.setText(this.f11930g.initValue);
            }
        } else {
            editText.setHint(CodeInputView.EMPTY_TEXT);
        }
        b bVar = this.f11933j;
        editText.setOnClickListener(bVar);
        this.f11929f.setOnClickListener(bVar);
        editText.addTextChangedListener(this.f11932i);
    }

    public void setInputText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555271276")) {
            iSurgeon.surgeon$dispatch("-555271276", new Object[]{this, str});
            return;
        }
        EditText editText = this.f11926c;
        if (editText != null) {
            editText.setText(str);
        }
    }

    public void setIntentFilter(InputFilter[] inputFilterArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618698833")) {
            iSurgeon.surgeon$dispatch("-1618698833", new Object[]{this, inputFilterArr});
        } else {
            this.f11926c.setFilters(inputFilterArr);
        }
    }

    public BirthdayTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BirthdayTextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11932i = new a();
        this.f11933j = new b();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014025007")) {
            iSurgeon.surgeon$dispatch("2014025007", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560328, (ViewGroup) this, true);
        this.f11928e = (ViewGroup) findViewById(2131365967);
        this.f11929f = (ImageView) findViewById(2131362545);
        this.f11926c = (EditText) findViewById(2131363288);
        this.f11927d = (TextView) findViewById(2131368059);
    }
}
