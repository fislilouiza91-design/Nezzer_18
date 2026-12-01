package com.alibaba.aliexpresshd.push.ui;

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
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.floors.productitem.f;
import com.aliexpress.android.placeorder.ui.floors.productitem.g;
import com.aliexpress.module.cart.anc.biz.r;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.widgets.k;
import com.aliexpress.sky.user.widgets.l;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001.B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010 J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010 R.\u0010-\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/alibaba/aliexpresshd/push/ui/NotificationEditTextForPhone;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "clearFocus", "()V", CodeInputView.EMPTY_TEXT, "str", CodeInputView.EMPTY_TEXT, "isNumeric", "(Ljava/lang/String;)Z", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "getInputStatus", "()Z", "onWarning", "onEditing", "onDefault", "getText", "()Ljava/lang/String;", "input", "setText", "(Ljava/lang/String;)V", "type", "setRegisterOrLoginType", "countryCode", "setCountryCode", "Lcom/alibaba/aliexpresshd/push/ui/NotificationEditTextForPhone$b;", "value", "d", "Lcom/alibaba/aliexpresshd/push/ui/NotificationEditTextForPhone$b;", "getInputListener", "()Lcom/alibaba/aliexpresshd/push/ui/NotificationEditTextForPhone$b;", "setInputListener", "(Lcom/alibaba/aliexpresshd/push/ui/NotificationEditTextForPhone$b;)V", "inputListener", "b", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationEditTextForPhone extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b inputListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pattern f8814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f8815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final TextView f8816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final EditText f8817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ImageView f8818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final RelativeLayout f8819j;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1385469982")) {
                iSurgeon.surgeon$dispatch("-1385469982", new Object[]{this, editable});
                return;
            }
            NotificationEditTextForPhone notificationEditTextForPhone = NotificationEditTextForPhone.this;
            b inputListener = notificationEditTextForPhone.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            notificationEditTextForPhone.onEditing();
            if (x.c(notificationEditTextForPhone.f8817h.getText().toString())) {
                b inputListener2 = notificationEditTextForPhone.getInputListener();
                if (inputListener2 == null) {
                    return;
                }
                inputListener2.a();
                return;
            }
            b inputListener3 = notificationEditTextForPhone.getInputListener();
            if (inputListener3 == null) {
                return;
            }
            inputListener3.b();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "521793953")) {
                iSurgeon.surgeon$dispatch("521793953", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1035443905")) {
                iSurgeon.surgeon$dispatch("1035443905", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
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
    public NotificationEditTextForPhone(@NonNull @NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.f8810a = 2131233540;
        this.f8811b = 2131233541;
        this.f8812c = 2131233542;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        this.f8814e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560306, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f8815f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f8816g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.f8817h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f8818i = imageView;
        View viewFindViewById5 = findViewById(2131365397);
        i.e(viewFindViewById5, "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById6 = findViewById(2131366446);
        i.e(viewFindViewById6, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById6;
        this.f8819j = relativeLayout;
        View viewFindViewById7 = findViewById(2131365395);
        i.e(viewFindViewById7, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new r(this, 5));
        textView2.setOnClickListener(new f(this, 3));
        setOnClickListener(new g(this, 4));
        imageView.setOnClickListener(new k(this, 2));
        relativeLayout.setOnClickListener(new l(this, 4));
        onDefault();
        editText.addTextChangedListener(new a());
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: zg.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                NotificationEditTextForPhone.f(this.f17468a, view, z10);
            }
        });
    }

    public static void a(NotificationEditTextForPhone notificationEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145225646")) {
            iSurgeon.surgeon$dispatch("-2145225646", new Object[]{notificationEditTextForPhone, view});
        } else {
            notificationEditTextForPhone.g();
        }
    }

    public static void b(NotificationEditTextForPhone notificationEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977029391")) {
            iSurgeon.surgeon$dispatch("-977029391", new Object[]{notificationEditTextForPhone, view});
        } else {
            notificationEditTextForPhone.f8817h.setText(CodeInputView.EMPTY_TEXT);
        }
    }

    public static void c(NotificationEditTextForPhone notificationEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981545395")) {
            iSurgeon.surgeon$dispatch("981545395", new Object[]{notificationEditTextForPhone, view});
        } else {
            notificationEditTextForPhone.g();
        }
    }

    public static void d(NotificationEditTextForPhone notificationEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191166864")) {
            iSurgeon.surgeon$dispatch("191166864", new Object[]{notificationEditTextForPhone, view});
        } else {
            notificationEditTextForPhone.g();
        }
    }

    public static void e(NotificationEditTextForPhone notificationEditTextForPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186650860")) {
            iSurgeon.surgeon$dispatch("-186650860", new Object[]{notificationEditTextForPhone, view});
        } else {
            notificationEditTextForPhone.g();
        }
    }

    public static void f(NotificationEditTextForPhone notificationEditTextForPhone, View view, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809370491")) {
            iSurgeon.surgeon$dispatch("-809370491", new Object[]{notificationEditTextForPhone, view, Boolean.valueOf(z10)});
            return;
        }
        if (!z10) {
            notificationEditTextForPhone.onDefault();
            return;
        }
        b inputListener = notificationEditTextForPhone.getInputListener();
        if (inputListener != null) {
            inputListener.c();
        }
        notificationEditTextForPhone.onEditing();
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892353909")) {
            iSurgeon.surgeon$dispatch("892353909", new Object[]{this});
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458481397")) {
            iSurgeon.surgeon$dispatch("-458481397", new Object[]{this});
            return;
        }
        EditText editText = this.f8817h;
        editText.clearFocus();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-876175043")) {
            iSurgeon2.surgeon$dispatch("-876175043", new Object[]{this, editText});
        } else {
            Object systemService = getContext().getSystemService("input_method");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        }
        onDefault();
        super.clearFocus();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985874647")) {
            iSurgeon.surgeon$dispatch("1985874647", new Object[]{this});
            return;
        }
        this.f8817h.requestFocus();
        onEditing();
        b bVar = this.inputListener;
        if (bVar == null) {
            return;
        }
        bVar.d();
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1984564266") ? (EditText) iSurgeon.surgeon$dispatch("-1984564266", new Object[]{this}) : this.f8817h;
    }

    @Nullable
    public final b getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-146936200") ? (b) iSurgeon.surgeon$dispatch("-146936200", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296621548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-296621548", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582651857")) {
            return (String) iSurgeon.surgeon$dispatch("-1582651857", new Object[]{this});
        }
        String string = this.f8817h.getText().toString();
        if (string != null) {
            return w.X(string).toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public final boolean isNumeric(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772684417")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-772684417", new Object[]{this, str})).booleanValue();
        }
        if (x.c(str)) {
            return false;
        }
        return this.f8814e.matcher(str).matches();
    }

    public final void onDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701382834")) {
            iSurgeon.surgeon$dispatch("701382834", new Object[]{this});
            return;
        }
        RelativeLayout relativeLayout = this.f8819j;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(this.f8810a);
        }
        boolean zC = x.c(getText());
        TextView textView = this.f8815f;
        TextView textView2 = this.f8816g;
        ImageView imageView = this.f8818i;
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
        if (InstrumentAPI.support(iSurgeon, "-1708569093")) {
            iSurgeon.surgeon$dispatch("-1708569093", new Object[]{this});
            return;
        }
        this.f8819j.setBackgroundResource(this.f8811b);
        this.f8818i.setVisibility(0);
        this.f8816g.setVisibility(0);
        this.f8815f.setVisibility(8);
    }

    public final void onWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946887543")) {
            iSurgeon.surgeon$dispatch("1946887543", new Object[]{this});
        } else {
            this.f8819j.setBackgroundResource(this.f8812c);
        }
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455064319")) {
            iSurgeon.surgeon$dispatch("1455064319", new Object[]{this, countryCode});
        } else {
            i.f(countryCode, "countryCode");
        }
    }

    public final void setInputListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260650528")) {
            iSurgeon.surgeon$dispatch("-1260650528", new Object[]{this, bVar});
        } else {
            this.inputListener = bVar;
        }
    }

    public final void setRegisterOrLoginType(@NotNull String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537456667")) {
            iSurgeon.surgeon$dispatch("-537456667", new Object[]{this, type});
        } else {
            i.f(type, "type");
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110324081")) {
            iSurgeon.surgeon$dispatch("-2110324081", new Object[]{this, input});
        } else {
            this.f8817h.setText(input);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationEditTextForPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f8810a = 2131233540;
        this.f8811b = 2131233541;
        this.f8812c = 2131233542;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        this.f8814e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560306, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f8815f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f8816g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.f8817h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f8818i = imageView;
        View viewFindViewById5 = findViewById(2131365397);
        i.e(viewFindViewById5, "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById6 = findViewById(2131366446);
        i.e(viewFindViewById6, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById6;
        this.f8819j = relativeLayout;
        View viewFindViewById7 = findViewById(2131365395);
        i.e(viewFindViewById7, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new r(this, 5));
        textView2.setOnClickListener(new f(this, 3));
        setOnClickListener(new g(this, 4));
        imageView.setOnClickListener(new k(this, 2));
        relativeLayout.setOnClickListener(new l(this, 4));
        onDefault();
        editText.addTextChangedListener(new a());
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: zg.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                NotificationEditTextForPhone.f(this.f17468a, view, z10);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationEditTextForPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
        this.f8810a = 2131233540;
        this.f8811b = 2131233541;
        this.f8812c = 2131233542;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        this.f8814e = patternCompile;
        LayoutInflater.from(getContext()).inflate(2131560306, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.f8815f = textView;
        View viewFindViewById2 = findViewById(2131363219);
        i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f8816g = textView2;
        View viewFindViewById3 = findViewById(2131363198);
        i.e(viewFindViewById3, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById3;
        this.f8817h = editText;
        View viewFindViewById4 = findViewById(2131363215);
        i.e(viewFindViewById4, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f8818i = imageView;
        View viewFindViewById5 = findViewById(2131365397);
        i.e(viewFindViewById5, "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById6 = findViewById(2131366446);
        i.e(viewFindViewById6, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById6;
        this.f8819j = relativeLayout;
        View viewFindViewById7 = findViewById(2131365395);
        i.e(viewFindViewById7, "findViewById(R.id.phone_code_area)");
        textView.setOnClickListener(new r(this, 5));
        textView2.setOnClickListener(new f(this, 3));
        setOnClickListener(new g(this, 4));
        imageView.setOnClickListener(new k(this, 2));
        relativeLayout.setOnClickListener(new l(this, 4));
        onDefault();
        editText.addTextChangedListener(new a());
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: zg.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                NotificationEditTextForPhone.f(this.f17468a, view, z10);
            }
        });
    }
}
