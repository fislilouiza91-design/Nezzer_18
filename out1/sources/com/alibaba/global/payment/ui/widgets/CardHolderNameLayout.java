package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.ui.utils.CreditCardFieldInputTipsEnum;
import com.alibaba.global.payment.ui.utils.UltronCardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardHolderNameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f11992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f11993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f11994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputLayout f11995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, List<TextInputFieldData.RegexItemData>> f11997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f11998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f11999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddCardView.d f12000i;

    public class a implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892666467")) {
                iSurgeon.surgeon$dispatch("892666467", new Object[]{this, view, Boolean.valueOf(z10)});
                return;
            }
            CardHolderNameLayout cardHolderNameLayout = CardHolderNameLayout.this;
            if (z10) {
                cardHolderNameLayout.f11994c.setSelected(true);
                cardHolderNameLayout.d(cardHolderNameLayout.f11993b, CreditCardFieldInputTipsEnum.CARD_HOLDER_NAME_INPUT_TIPS.getTipsStrResId(), false);
            } else {
                cardHolderNameLayout.a(false);
            }
            if (cardHolderNameLayout.f11999h != null) {
                cardHolderNameLayout.f11999h.d(z10);
            }
        }
    }

    public interface b {
    }

    public interface c {
        void d(boolean z10);
    }

    public CardHolderNameLayout(@NonNull Context context) {
        this(context, null);
    }

    public final boolean a(boolean z10) {
        ViewGroup viewGroup = this.f11994c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269215511")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("269215511", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        viewGroup.setSelected(false);
        String strTrim = this.f11992a.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim) && !z10) {
            viewGroup.setEnabled(true);
            c(this.f11993b);
            return false;
        }
        Map<String, List<TextInputFieldData.RegexItemData>> map = this.f11997f;
        if (map == null || !map.containsKey(this.f11996e)) {
            return TextUtils.isEmpty(this.f11996e) ? !b(strTrim, "DEFAULT") : !b(strTrim, BottomSectionView.NORMAL);
        }
        return !b(strTrim, this.f11996e);
    }

    public final boolean b(String str, String str2) {
        TextView textView = this.f11993b;
        ViewGroup viewGroup = this.f11994c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748774440")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-748774440", new Object[]{this, str, str2})).booleanValue();
        }
        Map<String, List<TextInputFieldData.RegexItemData>> map = this.f11997f;
        if (map != null && map.containsKey(str2) && this.f11997f.get(str2) != null) {
            String strA = com.alibaba.global.payment.ui.utils.a.a(str, this.f11997f.get(str2));
            if (TextUtils.isEmpty(strA)) {
                viewGroup.setEnabled(true);
                c(textView);
                return false;
            }
            viewGroup.setEnabled(false);
            showCardFieldTipsText(strA, true);
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1252466669")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1252466669", new Object[]{this, str})).booleanValue();
        }
        UltronCardFieldValidationErrorTypeEnum ultronCardFieldValidationErrorTypeEnumC = UltronCreditCardValidationUtil.c(str);
        if (UltronCardFieldValidationErrorTypeEnum.SUCCESS.equals(ultronCardFieldValidationErrorTypeEnumC)) {
            viewGroup.setEnabled(true);
            c(textView);
            return false;
        }
        viewGroup.setEnabled(false);
        d(textView, ultronCardFieldValidationErrorTypeEnumC.getErrorStrResId(), true);
        return true;
    }

    public final void c(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990381675")) {
            iSurgeon.surgeon$dispatch("-1990381675", new Object[]{this, textView});
        } else if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549113602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1549113602", new Object[]{this})).booleanValue();
        }
        boolean zA = a(true);
        if (!zA) {
            String strTrim = this.f11992a.getText().toString().trim();
            HashMap map = new HashMap();
            map.put("reason", this.f11993b.getText().toString());
            map.put("cardHolderName", strTrim);
            com.alibaba.global.payment.sdk.util.p.e("CardHolderNameLayoutInvalid", map);
        }
        return zA;
    }

    public final void d(TextView textView, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487413397")) {
            iSurgeon.surgeon$dispatch("-1487413397", new Object[]{this, textView, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else if (i10 > 0) {
            showCardFieldTipsText(getContext().getResources().getString(i10), z10);
        }
    }

    public String getCardCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655662786") ? (String) iSurgeon.surgeon$dispatch("1655662786", new Object[]{this}) : this.f11996e;
    }

    public String getFullName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924487828")) {
            return (String) iSurgeon.surgeon$dispatch("924487828", new Object[]{this});
        }
        Editable text = this.f11992a.getText();
        if (text == null) {
            return null;
        }
        return text.toString().trim();
    }

    public CharSequence getTips() {
        TextView textView = this.f11993b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631200212")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-1631200212", new Object[]{this});
        }
        if (textView == null || textView.getVisibility() != 0) {
            return null;
        }
        return textView.getText();
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1742807644") ? ((Boolean) iSurgeon.surgeon$dispatch("1742807644", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getFullName());
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1394685391") ? ((Boolean) iSurgeon.surgeon$dispatch("1394685391", new Object[]{this})).booleanValue() : this.f11992a.isFocused();
    }

    public void setCardCountry(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780954868")) {
            iSurgeon.surgeon$dispatch("1780954868", new Object[]{this, str});
        } else {
            this.f11996e = str;
        }
    }

    public void setCardHolderNameRule(Map<String, List<TextInputFieldData.RegexItemData>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930765842")) {
            iSurgeon.surgeon$dispatch("-930765842", new Object[]{this, map});
        } else {
            this.f11997f = map;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        ViewGroup viewGroup = this.f11994c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049800123")) {
            iSurgeon.surgeon$dispatch("-1049800123", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.setEnabled(z10);
        this.f11992a.setEnabled(z10);
        if (z10) {
            viewGroup.setBackgroundResource(2131232054);
        } else {
            viewGroup.setBackgroundResource(2131232052);
        }
    }

    public void setFullName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287976246")) {
            iSurgeon.surgeon$dispatch("-1287976246", new Object[]{this, str});
        } else {
            setFullName(str, false);
        }
    }

    public void setInputHint(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428648841")) {
            iSurgeon.surgeon$dispatch("1428648841", new Object[]{this, str});
            return;
        }
        TextInputLayout textInputLayout = this.f11995d;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
            return;
        }
        EditText editText = this.f11992a;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public void setOnCardHolderNameChangedListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110212377")) {
            iSurgeon.surgeon$dispatch("-2110212377", new Object[]{this, bVar});
        } else {
            this.f11998g = bVar;
        }
    }

    public void setOnCardHolderNameFocusChangeListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253153791")) {
            iSurgeon.surgeon$dispatch("253153791", new Object[]{this, cVar});
        } else {
            this.f11999h = cVar;
        }
    }

    public void setOnErrorListener(@NotNull AddCardView.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975649924")) {
            iSurgeon.surgeon$dispatch("-975649924", new Object[]{this, dVar});
        } else {
            this.f12000i = dVar;
        }
    }

    public void setRequestFocus() {
        EditText editText = this.f11992a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512820305")) {
            iSurgeon.surgeon$dispatch("1512820305", new Object[]{this});
        } else if (editText != null) {
            editText.requestFocus();
            com.alibaba.global.payment.ui.utils.c.a(editText);
            com.alibaba.global.payment.ui.utils.f.a(editText);
        }
    }

    public void showCardFieldTipsText(String str, boolean z10) {
        TextView textView = this.f11993b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87526848")) {
            iSurgeon.surgeon$dispatch("-87526848", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (TextUtils.isEmpty(str) || !z10) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (z10) {
            AddCardView.d dVar = this.f12000i;
            if (dVar != null) {
                dVar.a();
            }
            textView.setTextColor(getContext().getResources().getColor(2131100272));
        } else {
            textView.setTextColor(getContext().getResources().getColor(2131100253));
        }
        textView.setText(str);
    }

    public CardHolderNameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setFullName(String str, boolean z10) {
        EditText editText = this.f11992a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272512182")) {
            iSurgeon.surgeon$dispatch("-1272512182", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (editText != null) {
            editText.setText(str);
            com.alibaba.global.payment.ui.utils.c.a(editText);
            if (z10) {
                a(false);
            }
        }
    }

    public CardHolderNameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935286530")) {
            iSurgeon.surgeon$dispatch("-1935286530", new Object[]{this});
            return;
        }
        if (sj.f.f15909a.a().a()) {
            LayoutInflater.from(getContext()).inflate(2131560386, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560337, (ViewGroup) this, true);
        }
        this.f11994c = (ViewGroup) findViewById(2131365967);
        this.f11992a = (EditText) findViewById(2131363288);
        this.f11993b = (TextView) findViewById(2131368059);
        this.f11995d = findViewById(2131366793);
        this.f11992a.setOnFocusChangeListener(aVar);
        this.f11992a.addTextChangedListener(new a0(this));
    }
}
