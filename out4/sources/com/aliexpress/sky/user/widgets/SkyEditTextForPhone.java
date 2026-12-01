package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.CouponCodeHalfScreenView;
import com.aliexpress.service.utils.x;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001.B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010 J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010 R.\u0010-\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyEditTextForPhone;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "clearFocus", "()V", "", "str", "", "isNumeric", "(Ljava/lang/String;)Z", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "getInputStatus", "()Z", "onWarning", "onEditing", "onDefault", "getText", "()Ljava/lang/String;", ProtocolConst.KEY_INPUT, "setText", "(Ljava/lang/String;)V", "type", "setRegisterOrLoginType", CommonConstant.KEY_COUNTRY_CODE, "setCountryCode", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForPhone$b;", "value", "d", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForPhone$b;", "getInputListener", "()Lcom/aliexpress/sky/user/widgets/SkyEditTextForPhone$b;", "setInputListener", "(Lcom/aliexpress/sky/user/widgets/SkyEditTextForPhone$b;)V", "inputListener", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyEditTextForPhone extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public b inputListener;

    @NotNull
    public final Pattern e;

    @NotNull
    public final TextView f;

    @NotNull
    public final TextView g;

    @NotNull
    public final EditText h;

    @NotNull
    public final ImageView i;

    @NotNull
    public final RelativeLayout j;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1831813013")) {
                iSurgeon.surgeon$dispatch("-1831813013", new Object[]{this, editable});
                return;
            }
            SkyEditTextForPhone skyEditTextForPhone = SkyEditTextForPhone.this;
            b inputListener = skyEditTextForPhone.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            skyEditTextForPhone.onEditing();
            if (x.c(skyEditTextForPhone.h.getText().toString())) {
                b inputListener2 = skyEditTextForPhone.getInputListener();
                if (inputListener2 != null) {
                    inputListener2.a();
                    return;
                }
                return;
            }
            b inputListener3 = skyEditTextForPhone.getInputListener();
            if (inputListener3 != null) {
                inputListener3.b();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-451705160")) {
                iSurgeon.surgeon$dispatch("-451705160", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "83711832")) {
                iSurgeon.surgeon$dispatch("83711832", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public interface b {
        void a();

        void b();

        void c();

        void d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditTextForPhone(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234224;
        this.b = 2131234227;
        this.c = 2131234229;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560746, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.i = imageView;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById5 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById5;
        this.j = relativeLayout;
        View viewFindViewById6 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new k(this, 0));
        textView2.setOnClickListener(new l(this, 0));
        setOnClickListener(new m(this, 0));
        imageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, 2));
        relativeLayout.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 1));
        onDefault();
        editText.addTextChangedListener(new a());
        final int i = 0;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                switch (i) {
                    case 0:
                        SkyEditTextForPhone.b((SkyEditTextForPhone) this, view, z);
                        break;
                    default:
                        CouponCodeHalfScreenView.a(this, view, z);
                        break;
                }
            }
        });
    }

    public static void a(SkyEditTextForPhone skyEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596834151")) {
            iSurgeon.surgeon$dispatch("-596834151", new Object[]{skyEditTextForPhone, view});
        } else {
            skyEditTextForPhone.g();
        }
    }

    public static void b(SkyEditTextForPhone skyEditTextForPhone, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308410916")) {
            iSurgeon.surgeon$dispatch("-1308410916", new Object[]{skyEditTextForPhone, view, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            skyEditTextForPhone.onDefault();
            return;
        }
        b bVar = skyEditTextForPhone.inputListener;
        if (bVar != null) {
            bVar.c();
        }
        skyEditTextForPhone.onEditing();
    }

    public static void c(SkyEditTextForPhone skyEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705649350")) {
            iSurgeon.surgeon$dispatch("-1705649350", new Object[]{skyEditTextForPhone, view});
        } else {
            skyEditTextForPhone.h.setText("");
        }
    }

    public static void d(SkyEditTextForPhone skyEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371687548")) {
            iSurgeon.surgeon$dispatch("371687548", new Object[]{skyEditTextForPhone, view});
        } else {
            skyEditTextForPhone.g();
        }
    }

    public static void e(SkyEditTextForPhone skyEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480502747")) {
            iSurgeon.surgeon$dispatch("1480502747", new Object[]{skyEditTextForPhone, view});
        } else {
            skyEditTextForPhone.g();
        }
    }

    public static void f(SkyEditTextForPhone skyEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737127651")) {
            iSurgeon.surgeon$dispatch("-737127651", new Object[]{skyEditTextForPhone, view});
        } else {
            skyEditTextForPhone.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577186722")) {
            iSurgeon.surgeon$dispatch("1577186722", new Object[]{this});
            return;
        }
        EditText editText = this.h;
        editText.clearFocus();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1032247956")) {
            iSurgeon2.surgeon$dispatch("1032247956", new Object[]{this, editText});
        } else {
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        }
        onDefault();
        super.clearFocus();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194208722")) {
            iSurgeon.surgeon$dispatch("-1194208722", new Object[]{this});
            return;
        }
        this.h.requestFocus();
        onEditing();
        b bVar = this.inputListener;
        if (bVar != null) {
            bVar.d();
        }
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-637098209") ? (EditText) iSurgeon.surgeon$dispatch("-637098209", new Object[]{this}) : this.h;
    }

    @Nullable
    public final b getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-108092506") ? (b) iSurgeon.surgeon$dispatch("-108092506", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760402219")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1760402219", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453926022") ? (String) iSurgeon.surgeon$dispatch("1453926022", new Object[]{this}) : w.X(this.h.getText().toString()).toString();
    }

    public final boolean isNumeric(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317720520")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1317720520", new Object[]{this, str})).booleanValue();
        }
        if (x.c(str)) {
            return false;
        }
        return this.e.matcher(str).matches();
    }

    public final void onDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212860219")) {
            iSurgeon.surgeon$dispatch("212860219", new Object[]{this});
            return;
        }
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(this.a);
        }
        boolean zC = x.c(getText());
        TextView textView = this.f;
        TextView textView2 = this.g;
        ImageView imageView = this.i;
        if (zC) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void onEditing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097875588")) {
            iSurgeon.surgeon$dispatch("2097875588", new Object[]{this});
            return;
        }
        this.j.setBackgroundResource(this.b);
        this.i.setVisibility(0);
        this.g.setVisibility(0);
        this.f.setVisibility(8);
    }

    public final void onWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458364928")) {
            iSurgeon.surgeon$dispatch("1458364928", new Object[]{this});
        } else {
            this.j.setBackgroundResource(this.c);
        }
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931479978")) {
            iSurgeon.surgeon$dispatch("-931479978", new Object[]{this, countryCode});
        } else {
            kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        }
    }

    public final void setInputListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282246848")) {
            iSurgeon.surgeon$dispatch("1282246848", new Object[]{this, bVar});
        } else {
            this.inputListener = bVar;
        }
    }

    public final void setRegisterOrLoginType(@NotNull String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833618492")) {
            iSurgeon.surgeon$dispatch("833618492", new Object[]{this, type});
        } else {
            kotlin.jvm.internal.i.f(type, "type");
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829276952")) {
            iSurgeon.surgeon$dispatch("1829276952", new Object[]{this, input});
        } else {
            this.h.setText(input);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditTextForPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234224;
        this.b = 2131234227;
        this.c = 2131234229;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560746, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.i = imageView;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById5 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById5;
        this.j = relativeLayout;
        View viewFindViewById6 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new k(this, 0));
        textView2.setOnClickListener(new l(this, 0));
        setOnClickListener(new m(this, 0));
        imageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, 2));
        relativeLayout.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 1));
        onDefault();
        editText.addTextChangedListener(new a());
        final int i = 0;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                switch (i) {
                    case 0:
                        SkyEditTextForPhone.b((SkyEditTextForPhone) this, view, z);
                        break;
                    default:
                        CouponCodeHalfScreenView.a(this, view, z);
                        break;
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditTextForPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234224;
        this.b = 2131234227;
        this.c = 2131234229;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560746, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.i = imageView;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById5 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById5;
        this.j = relativeLayout;
        View viewFindViewById6 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new k(this, 0));
        textView2.setOnClickListener(new l(this, 0));
        setOnClickListener(new m(this, 0));
        imageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, 2));
        relativeLayout.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 1));
        onDefault();
        editText.addTextChangedListener(new a());
        final int i2 = 0;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                switch (i2) {
                    case 0:
                        SkyEditTextForPhone.b((SkyEditTextForPhone) this, view, z);
                        break;
                    default:
                        CouponCodeHalfScreenView.a(this, view, z);
                        break;
                }
            }
        });
    }
}
