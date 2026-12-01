package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p002lifecycle.C0250e0;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.sdk.util.CreditCardValidationUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TextInputWithPrefixSelectLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String INPUT_TEXT_SHOW_REGULAR_STAR_FLAG_STR = "*";
    public static final String NUM_KEY_INPUT_TYPE = "num";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f12239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Spinner f12240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f12241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f12242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f12243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EditText f12244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f12245i;
    public C0250e0<String> inputDataLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f12246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextInputLayout f12247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f12249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f12250n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12251o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f12253q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s1 f12254r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextInputFieldData f12255s;
    public C0250e0<String> selectPrefixIdLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List<TextInputFieldData.PrefixItemData> f12256t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d f12257u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f12258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AddCardView.d f12259w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f12260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f12261y;

    public class a implements AdapterView.OnItemSelectedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            TextInputFieldData.PrefixItemData prefixItemData;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "623764441")) {
                iSurgeon.surgeon$dispatch("623764441", new Object[]{this, adapterView, view, Integer.valueOf(i10), Long.valueOf(j10)});
                return;
            }
            TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = TextInputWithPrefixSelectLayout.this;
            if (textInputWithPrefixSelectLayout.f12256t == null || (prefixItemData = (TextInputFieldData.PrefixItemData) textInputWithPrefixSelectLayout.f12256t.get(i10)) == null) {
                return;
            }
            textInputWithPrefixSelectLayout.f12253q = prefixItemData.id;
            textInputWithPrefixSelectLayout.selectPrefixIdLiveData.m(prefixItemData.id);
            textInputWithPrefixSelectLayout.f12252p = i10;
            textInputWithPrefixSelectLayout.f12243g.setText(prefixItemData.value);
            if (textInputWithPrefixSelectLayout.f12257u != null) {
                textInputWithPrefixSelectLayout.f12257u.c(prefixItemData.id);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430026854")) {
                iSurgeon.surgeon$dispatch("1430026854", new Object[]{this, adapterView});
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
            if (InstrumentAPI.support(iSurgeon, "1069200039")) {
                iSurgeon.surgeon$dispatch("1069200039", new Object[]{this, editable});
                return;
            }
            TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = TextInputWithPrefixSelectLayout.this;
            if (TextUtils.isEmpty(textInputWithPrefixSelectLayout.f12249m)) {
                textInputWithPrefixSelectLayout.f12250n = editable.toString();
                textInputWithPrefixSelectLayout.inputDataLiveData.m(editable.toString());
                if (textInputWithPrefixSelectLayout.f12257u != null) {
                    textInputWithPrefixSelectLayout.f12257u.a(editable.toString());
                    return;
                }
                return;
            }
            String string = editable.toString();
            if (textInputWithPrefixSelectLayout.f12248l) {
                return;
            }
            String strReplaceFirst = textInputWithPrefixSelectLayout.f12249m;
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
            textInputWithPrefixSelectLayout.f12248l = true;
            textInputWithPrefixSelectLayout.f12244h.setText(string);
            textInputWithPrefixSelectLayout.f12244h.setSelection(string.length());
            textInputWithPrefixSelectLayout.f12248l = false;
            textInputWithPrefixSelectLayout.f12250n = strReplaceAll;
            textInputWithPrefixSelectLayout.inputDataLiveData.m(strReplaceAll);
            if (textInputWithPrefixSelectLayout.f12257u != null) {
                textInputWithPrefixSelectLayout.f12257u.a(strReplaceAll);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1022597628")) {
                iSurgeon.surgeon$dispatch("1022597628", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-179196772")) {
                iSurgeon.surgeon$dispatch("-179196772", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public class c implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2015586811")) {
                iSurgeon.surgeon$dispatch("-2015586811", new Object[]{this, view, Boolean.valueOf(z10)});
                return;
            }
            TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = TextInputWithPrefixSelectLayout.this;
            if (z10) {
                textInputWithPrefixSelectLayout.f12241e.setSelected(true);
            } else {
                textInputWithPrefixSelectLayout.a(false);
            }
            if (textInputWithPrefixSelectLayout.f12258v != null) {
                textInputWithPrefixSelectLayout.f12258v.b(z10);
            }
        }
    }

    public interface d {
        void a(String str);

        void b(int i10);

        void c(String str);
    }

    public interface e {
        void b(boolean z10);
    }

    public TextInputWithPrefixSelectLayout(@NonNull Context context) {
        this(context, null);
    }

    private void setIntentFilter(InputFilter[] inputFilterArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001442018")) {
            iSurgeon.surgeon$dispatch("-2001442018", new Object[]{this, inputFilterArr});
        } else {
            this.f12244h.setFilters(inputFilterArr);
        }
    }

    public final boolean a(boolean z10) {
        boolean zBooleanValue;
        Map<String, List<TextInputFieldData.RegexItemData>> map;
        TextView textView = this.f12246j;
        LinearLayout linearLayout = this.f12241e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323876004")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1323876004", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        linearLayout.setSelected(false);
        String str = this.f12250n;
        TextInputFieldData textInputFieldData = this.f12255s;
        if (textInputFieldData == null) {
            linearLayout.setEnabled(true);
            c(textView);
            return true;
        }
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        List<TextInputFieldData.RegexItemData> list = textInputFieldData.regexItemList;
        Map<String, List<TextInputFieldData.RegexItemData>> map2 = textInputFieldData.allRegexInfo;
        if ((list == null || list.isEmpty()) && (map2 == null || map2.isEmpty())) {
            linearLayout.setEnabled(true);
            c(textView);
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1618381647")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1618381647", new Object[]{this, Boolean.valueOf(z10), str, list})).booleanValue();
        } else if (TextUtils.isEmpty(this.f12253q) || (map = this.f12255s.allRegexInfo) == null || !map.containsKey(this.f12253q)) {
            Iterator<TextInputFieldData.RegexItemData> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    TextInputFieldData.RegexItemData next = it.next();
                    if (next != null && (!TextUtils.isEmpty(next.regex) || !TextUtils.isEmpty(next.validateMethod))) {
                        if (!TextUtils.isEmpty(next.regex)) {
                            try {
                                if (Pattern.compile(next.regex).matcher(str).matches()) {
                                    continue;
                                } else {
                                    b(next.msg, TextUtils.isEmpty(str) && !z10);
                                    zBooleanValue = true;
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        } else if (!TextUtils.isEmpty(next.validateMethod) && TextInputFieldData.CPF_VALID_METHOD.equals(next.validateMethod) && CardFieldValidationErrorTypeEnum.SUCCESS != CreditCardValidationUtil.a(str)) {
                            b(next.msg, TextUtils.isEmpty(str) && !z10);
                            zBooleanValue = true;
                        }
                    }
                } else {
                    zBooleanValue = false;
                }
            }
        } else {
            List<TextInputFieldData.RegexItemData> list2 = this.f12255s.allRegexInfo.get(this.f12253q);
            if (list2 != null && list2.size() > 0) {
                String strA = com.alibaba.global.payment.ui.utils.i.a(str, list2);
                if (!TextUtils.isEmpty(strA)) {
                    b(strA, TextUtils.isEmpty(str) && !z10);
                    zBooleanValue = true;
                }
            }
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return false;
        }
        linearLayout.setEnabled(true);
        c(textView);
        return true;
    }

    public final void b(String str, boolean z10) {
        TextView textView = this.f12246j;
        LinearLayout linearLayout = this.f12241e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222281269")) {
            iSurgeon.surgeon$dispatch("-1222281269", new Object[]{this, Boolean.valueOf(z10), str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = SimpleTextInputLayout.DEFAULT_TIP;
        }
        if (z10) {
            linearLayout.setEnabled(true);
            c(textView);
            return;
        }
        linearLayout.setEnabled(false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1903856496")) {
            iSurgeon2.surgeon$dispatch("1903856496", new Object[]{this, textView, str, Boolean.TRUE});
            return;
        }
        if (getContext() != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            AddCardView.d dVar = this.f12259w;
            if (dVar != null) {
                dVar.a();
            }
            textView.setTextColor(getContext().getResources().getColor(2131100272));
            textView.setText(str);
        }
    }

    public final void c(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714926475")) {
            iSurgeon.surgeon$dispatch("-714926475", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public boolean checkValid() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249231394")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1249231394", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1378002861")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1378002861", new Object[]{this})).booleanValue();
        } else if (this.f12251o == 1 || !TextUtils.isEmpty(this.f12253q)) {
            zBooleanValue = true;
        }
        return zBooleanValue & a(true);
    }

    public final void d(ImageView imageView, String str) {
        dp0.f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487848981")) {
            iSurgeon.surgeon$dispatch("-487848981", new Object[]{this, str, imageView});
        } else {
            if (imageView == null || TextUtils.isEmpty(str) || (fVar = yj.a.f17348b) == null) {
                return;
            }
            fVar.b(imageView, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    public final void e() {
        int i10;
        d dVar;
        List<TextInputFieldData.PrefixItemData> list;
        String str;
        SpinnerAdapter spinnerAdapter;
        TextInputFieldData.PrefixItemData prefixItemData;
        Spinner spinner = this.f12240d;
        LinearLayout linearLayout = this.f12239c;
        ImageView imageView = this.f12242f;
        TextView textView = this.f12243g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499832743")) {
            iSurgeon.surgeon$dispatch("499832743", new Object[]{this});
            return;
        }
        TextInputFieldData textInputFieldData = this.f12255s;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "916848597")) {
            iSurgeon2.surgeon$dispatch("916848597", new Object[]{this, textInputFieldData});
        } else {
            if (textInputFieldData == null || (list = textInputFieldData.prefixList) == null) {
                this.f12256t = null;
                this.f12252p = 0;
                this.f12253q = CodeInputView.EMPTY_TEXT;
                this.selectPrefixIdLiveData.m(CodeInputView.EMPTY_TEXT);
                d dVar2 = this.f12257u;
                if (dVar2 != null) {
                    dVar2.c(CodeInputView.EMPTY_TEXT);
                }
            } else {
                int size = list.size();
                if (size <= 0) {
                    this.f12256t = null;
                    this.f12252p = 0;
                    this.f12253q = CodeInputView.EMPTY_TEXT;
                    this.selectPrefixIdLiveData.m(CodeInputView.EMPTY_TEXT);
                    d dVar3 = this.f12257u;
                    if (dVar3 != null) {
                        dVar3.c(CodeInputView.EMPTY_TEXT);
                    }
                } else {
                    if (size == 1) {
                        this.f12252p = 0;
                        List<TextInputFieldData.PrefixItemData> list2 = textInputFieldData.prefixList;
                        this.f12256t = list2;
                        TextInputFieldData.PrefixItemData prefixItemData2 = list2.get(0);
                        if (prefixItemData2 != null) {
                            String str2 = prefixItemData2.id;
                            this.f12253q = str2;
                            this.selectPrefixIdLiveData.m(str2);
                            d dVar4 = this.f12257u;
                            if (dVar4 != null) {
                                dVar4.c(prefixItemData2.id);
                            }
                        }
                        i10 = 2;
                    } else if (size > 1) {
                        this.f12256t = textInputFieldData.prefixList;
                        String str3 = textInputFieldData.selectPrefixId;
                        this.f12253q = str3;
                        this.selectPrefixIdLiveData.m(str3);
                        d dVar5 = this.f12257u;
                        if (dVar5 != null) {
                            dVar5.c(textInputFieldData.selectPrefixId);
                        }
                        for (int i11 = 0; i11 < textInputFieldData.prefixList.size(); i11++) {
                            TextInputFieldData.PrefixItemData prefixItemData3 = textInputFieldData.prefixList.get(i11);
                            if (prefixItemData3 != null && (str = this.f12253q) != null && str.equals(prefixItemData3.id)) {
                                this.f12252p = i11;
                                break;
                            }
                        }
                        i10 = 3;
                    }
                    this.f12251o = i10;
                    dVar = this.f12257u;
                    if (dVar != null) {
                        dVar.b(i10);
                    }
                }
            }
            i10 = 1;
            this.f12251o = i10;
            dVar = this.f12257u;
            if (dVar != null) {
                dVar.b(i10);
            }
        }
        textView.setText((CharSequence) null);
        int i12 = this.f12251o;
        if (i12 == 1) {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        if (i12 == 2) {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
            textView.setVisibility(8);
            List<TextInputFieldData.PrefixItemData> list3 = this.f12255s.prefixList;
            if (list3 == null || list3.get(0) == null || (prefixItemData = this.f12255s.prefixList.get(0)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(prefixItemData.icon)) {
                imageView.setVisibility(0);
                d(imageView, prefixItemData.icon);
            }
            if (TextUtils.isEmpty(prefixItemData.value)) {
                return;
            }
            textView.setVisibility(0);
            textView.setText(prefixItemData.value);
            return;
        }
        if (i12 == 3) {
            imageView.setVisibility(8);
            textView.setVisibility(8);
            linearLayout.setVisibility(0);
            List<TextInputFieldData.PrefixItemData> list4 = this.f12255s.prefixList;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "426487505")) {
                spinnerAdapter = (ArrayAdapter) iSurgeon3.surgeon$dispatch("426487505", new Object[]{this, list4});
            } else {
                if (this.f12254r == null) {
                    this.f12254r = new s1(this, getContext(), list4);
                }
                spinnerAdapter = this.f12254r;
            }
            spinner.setAdapter(spinnerAdapter);
            spinner.setSelection(this.f12252p, true);
            int size2 = list4.size();
            int i13 = this.f12252p;
            if (size2 > i13 && list4.get(i13) != null && list4.get(this.f12252p).value != null) {
                textView.setText(list4.get(this.f12252p).value);
            }
            spinner.setOnItemSelectedListener(new a());
        }
    }

    public String getInputTextDisplayString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137512170")) {
            return (String) iSurgeon.surgeon$dispatch("-2137512170", new Object[]{this});
        }
        Editable text = this.f12244h.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public int getInputTextInputType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "590326380") ? ((Integer) iSurgeon.surgeon$dispatch("590326380", new Object[]{this})).intValue() : this.f12244h.getInputType();
    }

    public String getInputTextString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1990913788") ? (String) iSurgeon.surgeon$dispatch("-1990913788", new Object[]{this}) : this.f12250n;
    }

    public String getSelectedPrefixId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1426003650") ? (String) iSurgeon.surgeon$dispatch("1426003650", new Object[]{this}) : this.f12253q;
    }

    public String getSelectedPrefixValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236525024")) {
            return (String) iSurgeon.surgeon$dispatch("1236525024", new Object[]{this});
        }
        CharSequence text = this.f12243g.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public CharSequence getTips() {
        TextView textView = this.f12246j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298482932")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-298482932", new Object[]{this});
        }
        if (textView == null || textView.getVisibility() != 0) {
            return null;
        }
        return textView.getText();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1099675516") ? ((Boolean) iSurgeon.surgeon$dispatch("1099675516", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getInputTextString());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "12346543") ? ((Boolean) iSurgeon.surgeon$dispatch("12346543", new Object[]{this})).booleanValue() : this.f12244h.isFocused();
    }

    public void setDoneClickEventListener(mk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459027818")) {
            iSurgeon.surgeon$dispatch("459027818", new Object[]{this, aVar});
        } else {
            this.f12244h.setOnEditorActionListener(aVar);
        }
    }

    public void setImeIsDone(boolean z10) {
        EditText editText = this.f12244h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118048303")) {
            iSurgeon.surgeon$dispatch("-1118048303", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            editText.setImeOptions(6);
        } else {
            editText.setImeOptions(5);
        }
    }

    public void setInputLayoutBackground(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294587637")) {
            iSurgeon.surgeon$dispatch("1294587637", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            this.f12241e.setBackgroundResource(i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setInputTextString(String str) {
        EditText editText = this.f12244h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1306971918")) {
            iSurgeon.surgeon$dispatch("-1306971918", new Object[]{this, str});
        } else {
            editText.setText(str);
            com.alibaba.global.payment.ui.utils.c.a(editText);
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714955684")) {
            iSurgeon.surgeon$dispatch("-1714955684", new Object[]{this, dVar});
        } else {
            this.f12259w = dVar;
        }
    }

    public void setOnTextInputWithPrefixFocusChangeListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696662604")) {
            iSurgeon.surgeon$dispatch("1696662604", new Object[]{this, eVar});
        } else {
            this.f12258v = eVar;
        }
    }

    public void setOnTextInputWithPrefixListener(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571632750")) {
            iSurgeon.surgeon$dispatch("-1571632750", new Object[]{this, dVar});
        } else {
            this.f12257u = dVar;
        }
    }

    public void setPrefixLayoutBackground(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816339309")) {
            iSurgeon.surgeon$dispatch("-816339309", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            this.f12239c.setBackgroundResource(i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setRequestFocus() {
        EditText editText = this.f12244h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191134065")) {
            iSurgeon.surgeon$dispatch("1191134065", new Object[]{this});
        } else if (editText != null) {
            editText.requestFocus();
            com.alibaba.global.payment.ui.utils.c.a(editText);
            com.alibaba.global.payment.ui.utils.f.a(editText);
        }
    }

    public void setSelectPrefixIdWithCheck(String str) {
        List<TextInputFieldData.PrefixItemData> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204271071")) {
            iSurgeon.surgeon$dispatch("-1204271071", new Object[]{this, str});
            return;
        }
        if (TextUtils.equals(this.f12253q, str) || (list = this.f12256t) == null || list.isEmpty()) {
            return;
        }
        for (TextInputFieldData.PrefixItemData prefixItemData : this.f12256t) {
            if (prefixItemData != null && TextUtils.equals(prefixItemData.id, str)) {
                TextInputFieldData textInputFieldData = this.f12255s;
                if (textInputFieldData != null) {
                    textInputFieldData.selectPrefixId = str;
                    e();
                    return;
                }
                return;
            }
        }
    }

    public void setTextInputFieldData(TextInputFieldData textInputFieldData) {
        ImageView imageView = this.f12245i;
        TextView textView = this.f12238b;
        TextView textView2 = this.f12237a;
        EditText editText = this.f12244h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917319833")) {
            iSurgeon.surgeon$dispatch("1917319833", new Object[]{this, textInputFieldData});
            return;
        }
        this.f12255s = textInputFieldData;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1038673719")) {
            iSurgeon2.surgeon$dispatch("-1038673719", new Object[]{this});
            return;
        }
        if (this.f12255s != null) {
            e();
            if (TextUtils.isEmpty(this.f12255s.title)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(this.f12255s.title);
            }
            if (TextUtils.isEmpty(this.f12255s.description)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(this.f12255s.description);
            }
            if (!TextUtils.isEmpty(this.f12255s.hint)) {
                TextInputLayout textInputLayout = this.f12247k;
                if (textInputLayout != null) {
                    textInputLayout.setHint(this.f12255s.hint);
                } else {
                    editText.setHint(this.f12255s.hint);
                }
            }
            if (TextUtils.isEmpty(this.f12255s.rightIcon)) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                d(imageView, this.f12255s.rightIcon);
            }
            if (TextUtils.isEmpty(this.f12255s.format)) {
                this.f12249m = CodeInputView.EMPTY_TEXT;
            } else {
                String str = this.f12255s.format;
                this.f12249m = str;
                if (!TextUtils.isEmpty(str)) {
                    setIntentFilter(new InputFilter[]{new InputFilter.LengthFilter(this.f12249m.length())});
                }
            }
            if (!TextUtils.isEmpty(this.f12255s.keyboardType) && NUM_KEY_INPUT_TYPE.equals(this.f12255s.keyboardType)) {
                editText.setInputType(2);
            }
            editText.addTextChangedListener(this.f12260x);
            editText.setOnFocusChangeListener(this.f12261y);
            String str2 = this.f12255s.value;
            if (str2 != null) {
                editText.setText(str2);
            }
        }
    }

    public TextInputWithPrefixSelectLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextInputWithPrefixSelectLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12248l = false;
        this.f12249m = CodeInputView.EMPTY_TEXT;
        this.f12250n = CodeInputView.EMPTY_TEXT;
        this.inputDataLiveData = new C0250e0<>();
        this.selectPrefixIdLiveData = new C0250e0<>();
        this.f12251o = 1;
        this.f12252p = 0;
        this.f12253q = CodeInputView.EMPTY_TEXT;
        this.f12254r = null;
        this.f12255s = null;
        this.f12260x = new b();
        this.f12261y = new c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545484961")) {
            iSurgeon.surgeon$dispatch("-1545484961", new Object[]{this, context, attributeSet, Integer.valueOf(i10)});
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.J3, i10, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10 && sj.f.f15909a.a().a()) {
            LayoutInflater.from(getContext()).inflate(2131560388, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560438, (ViewGroup) this, true);
        }
        this.f12237a = (TextView) findViewById(2131368049);
        this.f12238b = (TextView) findViewById(2131368048);
        this.f12239c = (LinearLayout) findViewById(2131364825);
        this.f12240d = (Spinner) findViewById(2131366472);
        this.f12241e = (LinearLayout) findViewById(2131364687);
        this.f12242f = (ImageView) findViewById(2131364231);
        this.f12243g = (TextView) findViewById(2131367392);
        this.f12244h = (EditText) findViewById(2131363302);
        this.f12245i = (ImageView) findViewById(2131364232);
        this.f12246j = (TextView) findViewById(2131368050);
        this.f12247k = findViewById(2131366793);
    }
}
