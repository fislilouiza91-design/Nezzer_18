package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.alibaba.aliexpresshd.push.y;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.i0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.j0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.k0;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.b0;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 62\u00020\u0001:\u000278B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010!J\r\u0010%\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b(\u0010!J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b*\u0010!J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u000f¢\u0006\u0004\b,\u0010!R.\u00105\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyEditTextForEmailOrPhone;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "clearFocus", "()V", "", "str", "", "isNumeric", "(Ljava/lang/String;)Z", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "getInputStatus", "()Z", "resid", "setNormalGroundResource", "(I)V", "setonEditbackground", "setOnWarningBackground", "onWarning", "inputStr", "onEditing", "(Ljava/lang/String;)V", "onDefault", "hint", "setHint", "getText", "()Ljava/lang/String;", ProtocolConst.KEY_INPUT, "setText", "type", "setRegisterOrLoginType", CommonConstant.KEY_COUNTRY_CODE, "setCountryCode", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForEmailOrPhone$c;", "value", "d", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForEmailOrPhone$c;", "getInputListener", "()Lcom/aliexpress/sky/user/widgets/SkyEditTextForEmailOrPhone$c;", "setInputListener", "(Lcom/aliexpress/sky/user/widgets/SkyEditTextForEmailOrPhone$c;)V", "inputListener", "Companion", "b", "c", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyEditTextForEmailOrPhone extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public int a;
    public int b;
    public int c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public c inputListener;

    @NotNull
    public final Pattern e;
    public final boolean f;

    @NotNull
    public final TextView g;

    @NotNull
    public final TextView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final TextView j;

    @NotNull
    public final EmailAutoCompleteEditText k;

    @NotNull
    public final ImageView l;

    @NotNull
    public final ImageView m;

    @NotNull
    public final RelativeLayout n;

    @NotNull
    public final LinearLayout o;

    @NotNull
    public String p;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1690304577")) {
                iSurgeon.surgeon$dispatch("-1690304577", new Object[]{this, editable});
                return;
            }
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = SkyEditTextForEmailOrPhone.this;
            c inputListener = skyEditTextForEmailOrPhone.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            skyEditTextForEmailOrPhone.onEditing(String.valueOf(editable));
            if (x.c(skyEditTextForEmailOrPhone.k.getText().toString())) {
                c inputListener2 = skyEditTextForEmailOrPhone.getInputListener();
                if (inputListener2 != null) {
                    inputListener2.a();
                    return;
                }
                return;
            }
            c inputListener3 = skyEditTextForEmailOrPhone.getInputListener();
            if (inputListener3 != null) {
                inputListener3.b();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-626344988")) {
                iSurgeon.surgeon$dispatch("-626344988", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "175506052")) {
                iSurgeon.surgeon$dispatch("175506052", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone$b, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "658420996") ? (String) iSurgeon.surgeon$dispatch("658420996", new Object[]{this}) : ProtocolConst.VAL_CORNER_TYPE_BOTH;
        }
    }

    public interface c {
        void a();

        void b();

        void c();

        void d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.widget.TextView, com.aliexpress.sky.user.widgets.EmailAutoCompleteEditText] */
    public SkyEditTextForEmailOrPhone(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234225;
        this.b = 2131234226;
        this.c = 2131234228;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.f = w.u(strA, strG, false);
        this.p = "US";
        LayoutInflater.from(getContext()).inflate(2131560766, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.g = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.h = textView2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.i = textView3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        TextView textView4 = (TextView) viewFindViewById4;
        this.j = textView4;
        Object objFindViewById = findViewById(2131361901);
        kotlin.jvm.internal.i.e(objFindViewById, "findViewById(R.id.account_edit_area_ev)");
        ?? r3 = (EmailAutoCompleteEditText) objFindViewById;
        this.k = r3;
        View viewFindViewById5 = findViewById(2131363227);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.email_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.l = imageView;
        View viewFindViewById6 = findViewById(2131365399);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_edit_text_clear_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById6;
        this.m = imageView2;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById7 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.n = relativeLayout;
        View viewFindViewById8 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.phone_code_area)");
        this.o = (LinearLayout) viewFindViewById8;
        textView.setOnClickListener(new be1.p(this, 7));
        textView2.setOnClickListener(new be1.q(this, 5));
        textView3.setOnClickListener(new i0(this, 2));
        textView4.setOnClickListener(new ap0.a(this, 4));
        setOnClickListener(new j0(this, 2));
        imageView.setOnClickListener(new k0(this, 5));
        imageView2.setOnClickListener(new com.alibaba.aliexpresshd.push.x(this, 2));
        relativeLayout.setOnClickListener(new y(this, 4));
        r3.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForEmailOrPhone.i(this.a, view, motionEvent);
            }
        });
        onDefault();
        if (b0.e().b(this.p)) {
            String string = com.aidc.immortal.a.a.getString(2131886909);
            kotlin.jvm.internal.i.e(string, "getContext().getString(R…on_email_or_phone_number)");
            setHint(string);
        } else {
            String string2 = com.aidc.immortal.a.a.getString(2131891043);
            kotlin.jvm.internal.i.e(string2, "getContext().getString(R…user_register_email_hint)");
            setHint(string2);
        }
        r3.addTextChangedListener(new a());
        r3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForEmailOrPhone.b(this.a, view, z);
            }
        });
    }

    public static void a(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1701187129")) {
            iSurgeon.surgeon$dispatch("-1701187129", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static final /* synthetic */ String access$getLOGIN_OR_REGISTER_TYPE_EMAIL$cp() {
        return "email";
    }

    public static final /* synthetic */ String access$getLOGIN_OR_REGISTER_TYPE_PHONE$cp() {
        return "phone";
    }

    public static void b(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331655034")) {
            iSurgeon.surgeon$dispatch("-1331655034", new Object[]{skyEditTextForEmailOrPhone, view, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            skyEditTextForEmailOrPhone.onDefault();
            return;
        }
        c cVar = skyEditTextForEmailOrPhone.inputListener;
        if (cVar != null) {
            cVar.c();
        }
        skyEditTextForEmailOrPhone.onEditing(skyEditTextForEmailOrPhone.getText());
    }

    public static void c(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268923973")) {
            iSurgeon.surgeon$dispatch("1268923973", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static void d(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376330935")) {
            iSurgeon.surgeon$dispatch("-376330935", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static void e(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216131578")) {
            iSurgeon.surgeon$dispatch("-216131578", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static void f(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861386486")) {
            iSurgeon.surgeon$dispatch("-1861386486", new Object[]{skyEditTextForEmailOrPhone, view});
            return;
        }
        skyEditTextForEmailOrPhone.k.setText("");
        c cVar = skyEditTextForEmailOrPhone.inputListener;
        if (cVar != null) {
            cVar.a();
        }
    }

    public static void g(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536530292")) {
            iSurgeon.surgeon$dispatch("-536530292", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static void h(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108724616")) {
            iSurgeon.surgeon$dispatch("1108724616", new Object[]{skyEditTextForEmailOrPhone, view});
        } else {
            skyEditTextForEmailOrPhone.k();
        }
    }

    public static boolean i(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329041446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1329041446", new Object[]{skyEditTextForEmailOrPhone, view, motionEvent})).booleanValue();
        }
        skyEditTextForEmailOrPhone.onEditing(skyEditTextForEmailOrPhone.getText());
        c cVar = skyEditTextForEmailOrPhone.inputListener;
        if (cVar != null) {
            cVar.d();
        }
        return false;
    }

    public static void j(SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948525259")) {
            iSurgeon.surgeon$dispatch("948525259", new Object[]{skyEditTextForEmailOrPhone, view});
            return;
        }
        skyEditTextForEmailOrPhone.k.setText("");
        c cVar = skyEditTextForEmailOrPhone.inputListener;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003208019")) {
            iSurgeon.surgeon$dispatch("2003208019", new Object[]{this});
            return;
        }
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.k;
        appCompatAutoCompleteTextView.clearFocus();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-670850683")) {
            iSurgeon2.surgeon$dispatch("-670850683", new Object[]{this, appCompatAutoCompleteTextView});
        } else {
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(appCompatAutoCompleteTextView.getWindowToken(), 2);
        }
        onDefault();
        if (!x.c(getText())) {
            boolean zIsNumeric = isNumeric(getText());
            ImageView imageView = this.l;
            ImageView imageView2 = this.m;
            if (zIsNumeric) {
                imageView2.setVisibility(0);
                imageView.setVisibility(8);
            } else {
                imageView2.setVisibility(8);
                imageView.setVisibility(0);
            }
        }
        super.clearFocus();
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1199985010") ? (EditText) iSurgeon.surgeon$dispatch("-1199985010", new Object[]{this}) : this.k;
    }

    @Nullable
    public final c getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124644530") ? (c) iSurgeon.surgeon$dispatch("-2124644530", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895478876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("895478876", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1729073545") ? (String) iSurgeon.surgeon$dispatch("-1729073545", new Object[]{this}) : w.X(this.k.getText().toString()).toString();
    }

    public final boolean isNumeric(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865581111")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("865581111", new Object[]{this, str})).booleanValue();
        }
        if (x.c(str)) {
            return false;
        }
        return this.e.matcher(str).matches();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838114079")) {
            iSurgeon.surgeon$dispatch("838114079", new Object[]{this});
            return;
        }
        this.k.requestFocus();
        onEditing(getText());
        c cVar = this.inputListener;
        if (cVar != null) {
            cVar.d();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564235070")) {
            iSurgeon.surgeon$dispatch("564235070", new Object[]{this});
            return;
        }
        this.h.setVisibility(8);
        this.g.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(0);
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101383683")) {
            iSurgeon.surgeon$dispatch("1101383683", new Object[]{this});
            return;
        }
        this.h.setVisibility(0);
        this.g.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
    }

    public final void onDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780792170")) {
            iSurgeon.surgeon$dispatch("780792170", new Object[]{this});
            return;
        }
        this.n.setBackgroundResource(this.a);
        boolean zC = x.c(getText());
        boolean z = this.f;
        if (zC) {
            c cVar = this.inputListener;
            if (cVar != null) {
                cVar.a();
            }
            TextView textView = this.j;
            TextView textView2 = this.i;
            TextView textView3 = this.g;
            TextView textView4 = this.h;
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "98556693")) {
                    iSurgeon2.surgeon$dispatch("98556693", new Object[]{this});
                } else {
                    textView4.setVisibility(8);
                    textView3.setVisibility(8);
                    textView2.setVisibility(0);
                    textView.setVisibility(8);
                }
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1344488026")) {
                    iSurgeon3.surgeon$dispatch("1344488026", new Object[]{this});
                } else {
                    textView4.setVisibility(8);
                    textView3.setVisibility(0);
                    textView2.setVisibility(8);
                    textView.setVisibility(8);
                }
            }
        } else {
            c cVar2 = this.inputListener;
            if (cVar2 != null) {
                cVar2.b();
            }
            if (z) {
                l();
            } else {
                m();
            }
        }
        boolean zB = b0.e().b(this.p);
        LinearLayout linearLayout = this.o;
        if (zB && isNumeric(getText())) {
            linearLayout.setVisibility(0);
            boolean zC2 = x.c(getText());
            ImageView imageView = this.m;
            if (zC2) {
                imageView.setVisibility(8);
                return;
            } else {
                imageView.setVisibility(0);
                return;
            }
        }
        linearLayout.setVisibility(8);
        boolean zC3 = x.c(getText());
        ImageView imageView2 = this.l;
        if (zC3) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setVisibility(0);
        }
    }

    public final void onEditing(@Nullable String inputStr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949761091")) {
            iSurgeon.surgeon$dispatch("-1949761091", new Object[]{this, inputStr});
            return;
        }
        this.n.setBackgroundResource(this.b);
        if (this.f) {
            l();
        } else {
            m();
        }
        boolean zIsNumeric = isNumeric(inputStr);
        ImageView imageView = this.l;
        ImageView imageView2 = this.m;
        LinearLayout linearLayout = this.o;
        if (zIsNumeric && b0.e().b(this.p)) {
            linearLayout.setVisibility(0);
            imageView2.setVisibility(0);
            imageView.setVisibility(8);
        } else {
            linearLayout.setVisibility(8);
            imageView2.setVisibility(8);
            imageView.setVisibility(0);
        }
    }

    public final void onWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026296879")) {
            iSurgeon.surgeon$dispatch("2026296879", new Object[]{this});
        } else {
            this.n.setBackgroundResource(this.c);
        }
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660388679")) {
            iSurgeon.surgeon$dispatch("1660388679", new Object[]{this, countryCode});
        } else {
            kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
            this.p = countryCode;
        }
    }

    public final void setHint(@NotNull String hint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266476589")) {
            iSurgeon.surgeon$dispatch("1266476589", new Object[]{this, hint});
            return;
        }
        kotlin.jvm.internal.i.f(hint, "hint");
        if (this.f) {
            this.i.setText(hint);
            this.j.setText(hint);
        } else {
            this.g.setText(hint);
            this.h.setText(hint);
        }
        onDefault();
    }

    public final void setInputListener(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479146096")) {
            iSurgeon.surgeon$dispatch("479146096", new Object[]{this, cVar});
        } else {
            this.inputListener = cVar;
        }
    }

    public final void setNormalGroundResource(@DrawableRes int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453413557")) {
            iSurgeon.surgeon$dispatch("1453413557", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.n.setBackgroundResource(resid);
            this.a = resid;
        }
    }

    public final void setOnWarningBackground(int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127007218")) {
            iSurgeon.surgeon$dispatch("-1127007218", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.c = resid;
        }
    }

    public final void setRegisterOrLoginType(@NotNull String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309545005")) {
            iSurgeon.surgeon$dispatch("309545005", new Object[]{this, type});
        } else {
            kotlin.jvm.internal.i.f(type, "type");
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940538183")) {
            iSurgeon.surgeon$dispatch("1940538183", new Object[]{this, input});
        } else {
            this.k.setText(input);
        }
    }

    public final void setonEditbackground(@DrawableRes int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70802320")) {
            iSurgeon.surgeon$dispatch("70802320", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.b = resid;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, android.widget.TextView, com.aliexpress.sky.user.widgets.EmailAutoCompleteEditText] */
    public SkyEditTextForEmailOrPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234225;
        this.b = 2131234226;
        this.c = 2131234228;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.f = w.u(strA, strG, false);
        this.p = "US";
        LayoutInflater.from(getContext()).inflate(2131560766, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.g = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.h = textView2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.i = textView3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        TextView textView4 = (TextView) viewFindViewById4;
        this.j = textView4;
        Object objFindViewById = findViewById(2131361901);
        kotlin.jvm.internal.i.e(objFindViewById, "findViewById(R.id.account_edit_area_ev)");
        ?? r2 = (EmailAutoCompleteEditText) objFindViewById;
        this.k = r2;
        View viewFindViewById5 = findViewById(2131363227);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.email_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.l = imageView;
        View viewFindViewById6 = findViewById(2131365399);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_edit_text_clear_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById6;
        this.m = imageView2;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById7 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.n = relativeLayout;
        View viewFindViewById8 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.phone_code_area)");
        this.o = (LinearLayout) viewFindViewById8;
        textView.setOnClickListener(new be1.p(this, 7));
        textView2.setOnClickListener(new be1.q(this, 5));
        textView3.setOnClickListener(new i0(this, 2));
        textView4.setOnClickListener(new ap0.a(this, 4));
        setOnClickListener(new j0(this, 2));
        imageView.setOnClickListener(new k0(this, 5));
        imageView2.setOnClickListener(new com.alibaba.aliexpresshd.push.x(this, 2));
        relativeLayout.setOnClickListener(new y(this, 4));
        r2.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForEmailOrPhone.i(this.a, view, motionEvent);
            }
        });
        onDefault();
        if (b0.e().b(this.p)) {
            String string = com.aidc.immortal.a.a.getString(2131886909);
            kotlin.jvm.internal.i.e(string, "getContext().getString(R…on_email_or_phone_number)");
            setHint(string);
        } else {
            String string2 = com.aidc.immortal.a.a.getString(2131891043);
            kotlin.jvm.internal.i.e(string2, "getContext().getString(R…user_register_email_hint)");
            setHint(string2);
        }
        r2.addTextChangedListener(new a());
        r2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForEmailOrPhone.b(this.a, view, z);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.widget.TextView, com.aliexpress.sky.user.widgets.EmailAutoCompleteEditText] */
    public SkyEditTextForEmailOrPhone(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = 2131234225;
        this.b = 2131234226;
        this.c = 2131234228;
        Pattern patternCompile = Pattern.compile("[0-9]*");
        kotlin.jvm.internal.i.e(patternCompile, "compile(\"[0-9]*\")");
        this.e = patternCompile;
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.f = w.u(strA, strG, false);
        this.p = "US";
        LayoutInflater.from(getContext()).inflate(2131560766, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        TextView textView = (TextView) viewFindViewById;
        this.g = textView;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.h = textView2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.i = textView3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        TextView textView4 = (TextView) viewFindViewById4;
        this.j = textView4;
        Object objFindViewById = findViewById(2131361901);
        kotlin.jvm.internal.i.e(objFindViewById, "findViewById(R.id.account_edit_area_ev)");
        ?? r1 = (EmailAutoCompleteEditText) objFindViewById;
        this.k = r1;
        View viewFindViewById5 = findViewById(2131363227);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.email_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.l = imageView;
        View viewFindViewById6 = findViewById(2131365399);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.phone_edit_text_clear_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById6;
        this.m = imageView2;
        kotlin.jvm.internal.i.e(findViewById(2131365397), "findViewById(R.id.phone_country_code_spinner)");
        View viewFindViewById7 = findViewById(2131366446);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.sky_edit_account_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.n = relativeLayout;
        View viewFindViewById8 = findViewById(2131365395);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.phone_code_area)");
        this.o = (LinearLayout) viewFindViewById8;
        textView.setOnClickListener(new be1.p(this, 7));
        textView2.setOnClickListener(new be1.q(this, 5));
        textView3.setOnClickListener(new i0(this, 2));
        textView4.setOnClickListener(new ap0.a(this, 4));
        setOnClickListener(new j0(this, 2));
        imageView.setOnClickListener(new k0(this, 5));
        imageView2.setOnClickListener(new com.alibaba.aliexpresshd.push.x(this, 2));
        relativeLayout.setOnClickListener(new y(this, 4));
        r1.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForEmailOrPhone.i(this.a, view, motionEvent);
            }
        });
        onDefault();
        if (b0.e().b(this.p)) {
            String string = com.aidc.immortal.a.a.getString(2131886909);
            kotlin.jvm.internal.i.e(string, "getContext().getString(R…on_email_or_phone_number)");
            setHint(string);
        } else {
            String string2 = com.aidc.immortal.a.a.getString(2131891043);
            kotlin.jvm.internal.i.e(string2, "getContext().getString(R…user_register_email_hint)");
            setHint(string2);
        }
        r1.addTextChangedListener(new a());
        r1.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForEmailOrPhone.b(this.a, view, z);
            }
        });
    }
}
