package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EmailAutoCompleteEditText extends AppCompatAutoCompleteTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f40214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f40215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f40216c;
    String mCountryCode;

    public class a extends ArrayAdapter<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(Context context, String[] strArr) {
            super(context, 2131560803, strArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i12, View view, ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044395669")) {
                return (View) iSurgeon.surgeon$dispatch("2044395669", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
            }
            if (view == null) {
                view = LayoutInflater.from(getContext()).inflate(2131560803, (ViewGroup) null);
            }
            TextView textView = (TextView) view.findViewById(2131363225);
            EmailAutoCompleteEditText emailAutoCompleteEditText = EmailAutoCompleteEditText.this;
            String string = emailAutoCompleteEditText.getText().toString();
            int iIndexOf = string.indexOf("@");
            if (iIndexOf != -1) {
                string = string.substring(0, iIndexOf);
            }
            String item = getItem(i12);
            String strB = android.taobao.windvane.jsbridge.api.d.b(string, item);
            int iIndexOf2 = strB.indexOf("@");
            int length = item.length() + iIndexOf2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(emailAutoCompleteEditText.getResources().getColor(2131101021));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(emailAutoCompleteEditText.getResources().getColor(2131101006));
            spannableStringBuilder.setSpan(foregroundColorSpan, 0, iIndexOf2, 34);
            spannableStringBuilder.setSpan(foregroundColorSpan2, iIndexOf2, length, 34);
            textView.setText(spannableStringBuilder);
            return view;
        }
    }

    public EmailAutoCompleteEditText(Context context) {
        super(context);
        this.f40214a = Pattern.compile("[0-9]*");
        this.mCountryCode = "US";
        this.f40216c = new String[]{"@gmail.com", "@hotmail.com", "@yahoo.com", "@outlook.com"};
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567037495")) {
            iSurgeon.surgeon$dispatch("-1567037495", new Object[]{this, context});
            return;
        }
        this.f40215b = context;
        Locale locale = Locale.getDefault();
        int i12 = u1.k.f70214a;
        if (u1.k.a.a(locale) != 1) {
            setDropDownHorizontalOffset((int) convertdp2px(-16.0f, context));
        } else {
            setDropDownHorizontalOffset((int) convertdp2px(-64.0f, context));
        }
        setDropDownVerticalOffset((int) convertdp2px(9.0f, context));
        setDropDownBackgroundResource(2131234287);
        setAdapter(new a(context, this.f40216c));
        setThreshold(1);
        setOnFocusChangeListener(new com.aliexpress.sky.user.widgets.a(this));
    }

    public float convertdp2px(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1173895380") ? ((Float) iSurgeon.surgeon$dispatch("-1173895380", new Object[]{this, Float.valueOf(f12), context})).floatValue() : com.ahe.android.hybridengine.widget.o.b(context, 1, f12);
    }

    @Override // android.widget.AutoCompleteTextView
    public void performFiltering(CharSequence charSequence, int i12) {
        boolean zMatches = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228044711")) {
            iSurgeon.surgeon$dispatch("-228044711", new Object[]{this, charSequence, Integer.valueOf(i12)});
            return;
        }
        String string = charSequence.toString();
        int iIndexOf = string.indexOf("@");
        if (iIndexOf != -1) {
            super.performFiltering(string.substring(iIndexOf), i12);
            return;
        }
        if (!string.matches("^[a-zA-Z0-9_]+$")) {
            dismissDropDown();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "652998054")) {
            zMatches = ((Boolean) iSurgeon2.surgeon$dispatch("652998054", new Object[]{this, string})).booleanValue();
        } else if (!x.c(string)) {
            zMatches = this.f40214a.matcher(string).matches();
        }
        if (zMatches) {
            dismissDropDown();
        }
        super.performFiltering("@", i12);
    }

    public void refreshData(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868443801")) {
            iSurgeon.surgeon$dispatch("-1868443801", new Object[]{this, list});
        } else if (list.size() > 0) {
            setAdapterString((String[]) list.toArray(new String[0]));
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void replaceText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641808706")) {
            iSurgeon.surgeon$dispatch("-641808706", new Object[]{this, charSequence});
            return;
        }
        String string = getText().toString();
        int iIndexOf = string.indexOf("@");
        if (iIndexOf != -1) {
            string = string.substring(0, iIndexOf);
        }
        super.replaceText(string + ((Object) charSequence));
    }

    public void setAdapterString(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686183346")) {
            iSurgeon.surgeon$dispatch("-686183346", new Object[]{this, strArr});
            return;
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.f40216c = strArr;
        if (this.f40215b != null) {
            setAdapter(new a(this.f40215b, this.f40216c));
            if (strArr.length > 4) {
                setDropDownHeight((int) convertdp2px(204.0f, this.f40215b));
            }
        }
    }

    public void setCountryCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959141176")) {
            iSurgeon.surgeon$dispatch("959141176", new Object[]{this, str});
        } else {
            this.mCountryCode = str;
        }
    }

    public EmailAutoCompleteEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40214a = Pattern.compile("[0-9]*");
        this.mCountryCode = "US";
        this.f40216c = new String[]{"@gmail.com", "@hotmail.com", "@yahoo.com", "@outlook.com"};
        a(context);
    }

    public EmailAutoCompleteEditText(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f40214a = Pattern.compile("[0-9]*");
        this.mCountryCode = "US";
        this.f40216c = new String[]{"@gmail.com", "@hotmail.com", "@yahoo.com", "@outlook.com"};
        a(context);
    }
}
