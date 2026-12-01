package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.n0;
import com.aliexpress.module.cart.anc.biz.r;
import com.aliexpress.module.placeorder.biz.ui.c0;
import com.aliexpress.service.utils.x;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u00018B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\b\b\u0001\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000eJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b)\u0010%J\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\t¢\u0006\u0004\b+\u0010\u001eJ\u0015\u0010,\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b,\u0010\u001eJ\u0015\u0010-\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b-\u0010\u001eJ\u0015\u0010.\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b.\u0010\u001eR.\u00107\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyEditTextForPassword;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "clearFocus", "()V", "Landroid/view/View;", "v", "closeKeyboard", "(Landroid/view/View;)V", "Landroid/widget/EditText;", "et", "showKeyboard", "(Landroid/widget/EditText;)V", "getEditText", "()Landroid/widget/EditText;", "", "getInputStatus", "()Z", "resid", "setBackGroundResource", "(I)V", "onWarning", "onEditing", "onDefault", "", "hint", "setHint", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", ProtocolConst.KEY_INPUT, "setText", "type", "setInputType", "setNormalGroundResource", "setonEditbackground", "setOnWarningBackground", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForPassword$b;", "value", "a", "Lcom/aliexpress/sky/user/widgets/SkyEditTextForPassword$b;", "getInputListener", "()Lcom/aliexpress/sky/user/widgets/SkyEditTextForPassword$b;", "setInputListener", "(Lcom/aliexpress/sky/user/widgets/SkyEditTextForPassword$b;)V", "inputListener", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyEditTextForPassword.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyEditTextForPassword.kt\ncom/aliexpress/sky/user/widgets/SkyEditTextForPassword\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
public final class SkyEditTextForPassword extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public b inputListener;
    public final boolean b;

    @NotNull
    public final TextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final EditText g;

    @NotNull
    public final ImageView h;

    @NotNull
    public final ImageView i;

    @NotNull
    public final RelativeLayout j;
    public boolean k;
    public int l;
    public int m;
    public int n;

    @Nullable
    public Integer o;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1915291558")) {
                iSurgeon.surgeon$dispatch("1915291558", new Object[]{this, editable});
                return;
            }
            SkyEditTextForPassword skyEditTextForPassword = SkyEditTextForPassword.this;
            b inputListener = skyEditTextForPassword.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            skyEditTextForPassword.onEditing();
            if (x.c(skyEditTextForPassword.g.getText().toString())) {
                b inputListener2 = skyEditTextForPassword.getInputListener();
                if (inputListener2 != null) {
                    inputListener2.a();
                    return;
                }
                return;
            }
            b inputListener3 = skyEditTextForPassword.getInputListener();
            if (inputListener3 != null) {
                inputListener3.b();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1769835613")) {
                iSurgeon.surgeon$dispatch("1769835613", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "279836541")) {
                iSurgeon.surgeon$dispatch("279836541", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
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
    public SkyEditTextForPassword(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.b = w.u(strA, strG, false);
        this.k = true;
        this.l = 2131234225;
        this.m = 2131234226;
        this.n = 2131234228;
        LayoutInflater.from(getContext()).inflate(2131560767, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        this.f = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131365304);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.password_edit_area_ev)");
        EditText editText = (EditText) viewFindViewById5;
        this.g = editText;
        View viewFindViewById6 = findViewById(2131365307);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.password_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.h = imageView;
        View viewFindViewById7 = findViewById(2131365308);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.password_edit_text_eye_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById7;
        this.i = imageView2;
        View viewFindViewById8 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById8;
        this.j = relativeLayout;
        imageView.setOnClickListener(new n0(this, 3));
        imageView2.setOnClickListener(new c0(this, 1));
        relativeLayout.setOnClickListener(new r(this, 2));
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForPassword.c(this.a, view, motionEvent);
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForPassword.e(this.a, view, z);
            }
        });
        onDefault();
        editText.addTextChangedListener(new a());
    }

    public static void a(SkyEditTextForPassword skyEditTextForPassword, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914808966")) {
            iSurgeon.surgeon$dispatch("914808966", new Object[]{skyEditTextForPassword, view});
            return;
        }
        boolean z = skyEditTextForPassword.k;
        ImageView imageView = skyEditTextForPassword.i;
        EditText editText = skyEditTextForPassword.g;
        if (z) {
            imageView.setImageDrawable(com.aidc.immortal.a.a.getDrawable(2131232503));
            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            skyEditTextForPassword.k = false;
        } else {
            imageView.setImageDrawable(com.aidc.immortal.a.a.getDrawable(2131232502));
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            skyEditTextForPassword.k = true;
        }
        editText.setSelection(w.X(editText.getText().toString()).toString().length());
    }

    public static void b(SkyEditTextForPassword skyEditTextForPassword, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034928839")) {
            iSurgeon.surgeon$dispatch("1034928839", new Object[]{skyEditTextForPassword, view});
            return;
        }
        EditText editText = skyEditTextForPassword.g;
        editText.requestFocus();
        b bVar = skyEditTextForPassword.inputListener;
        if (bVar != null) {
            bVar.d();
        }
        skyEditTextForPassword.showKeyboard(editText);
        skyEditTextForPassword.onEditing();
    }

    public static boolean c(SkyEditTextForPassword skyEditTextForPassword, View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113430817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2113430817", new Object[]{skyEditTextForPassword, view, motionEvent})).booleanValue();
        }
        skyEditTextForPassword.onEditing();
        b bVar = skyEditTextForPassword.inputListener;
        if (bVar != null) {
            bVar.d();
        }
        return false;
    }

    public static void d(SkyEditTextForPassword skyEditTextForPassword, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794689093")) {
            iSurgeon.surgeon$dispatch("794689093", new Object[]{skyEditTextForPassword, view});
            return;
        }
        skyEditTextForPassword.g.setText("");
        b bVar = skyEditTextForPassword.inputListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public static void e(SkyEditTextForPassword skyEditTextForPassword, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875566251")) {
            iSurgeon.surgeon$dispatch("875566251", new Object[]{skyEditTextForPassword, view, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            skyEditTextForPassword.onDefault();
            return;
        }
        b bVar = skyEditTextForPassword.inputListener;
        if (bVar != null) {
            bVar.c();
        }
        skyEditTextForPassword.onEditing();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079273927")) {
            iSurgeon.surgeon$dispatch("1079273927", new Object[]{this});
            return;
        }
        EditText editText = this.g;
        editText.clearFocus();
        closeKeyboard(editText);
        this.j.setBackgroundResource(2131234225);
        boolean zC = x.c(getText());
        ImageView imageView = this.h;
        if (zC) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        super.clearFocus();
    }

    public final void closeKeyboard(@NotNull View v) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386566919")) {
            iSurgeon.surgeon$dispatch("-386566919", new Object[]{this, v});
            return;
        }
        kotlin.jvm.internal.i.f(v, "v");
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(v.getWindowToken(), 2);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42940750")) {
            iSurgeon.surgeon$dispatch("-42940750", new Object[]{this});
            return;
        }
        this.d.setVisibility(8);
        this.c.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(0);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036015753")) {
            iSurgeon.surgeon$dispatch("-2036015753", new Object[]{this});
            return;
        }
        this.d.setVisibility(0);
        this.c.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1777879398") ? (EditText) iSurgeon.surgeon$dispatch("-1777879398", new Object[]{this}) : this.g;
    }

    @Nullable
    public final b getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770057806") ? (b) iSurgeon.surgeon$dispatch("1770057806", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921662672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("921662672", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710342123") ? (String) iSurgeon.surgeon$dispatch("710342123", new Object[]{this}) : this.g.getText().toString();
    }

    public final void onDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881411466")) {
            iSurgeon.surgeon$dispatch("-1881411466", new Object[]{this});
            return;
        }
        this.j.setBackgroundResource(this.l);
        boolean zC = x.c(getText());
        boolean z = this.b;
        ImageView imageView = this.h;
        if (!zC) {
            b bVar = this.inputListener;
            if (bVar != null) {
                bVar.b();
            }
            imageView.setVisibility(0);
            if (z) {
                f();
                return;
            } else {
                g();
                return;
            }
        }
        b bVar2 = this.inputListener;
        if (bVar2 != null) {
            bVar2.a();
        }
        imageView.setVisibility(8);
        TextView textView = this.f;
        TextView textView2 = this.e;
        TextView textView3 = this.c;
        TextView textView4 = this.d;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1256124553")) {
                iSurgeon2.surgeon$dispatch("1256124553", new Object[]{this});
                return;
            }
            textView4.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(0);
            textView.setVisibility(8);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1951347150")) {
            iSurgeon3.surgeon$dispatch("1951347150", new Object[]{this});
            return;
        }
        textView4.setVisibility(8);
        textView3.setVisibility(0);
        textView2.setVisibility(8);
        textView.setVisibility(8);
    }

    public final void onEditing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3603903")) {
            iSurgeon.surgeon$dispatch("3603903", new Object[]{this});
            return;
        }
        this.j.setBackgroundResource(this.m);
        this.h.setVisibility(0);
        b bVar = this.inputListener;
        if (bVar != null) {
            bVar.b();
        }
        if (this.b) {
            f();
        } else {
            g();
        }
    }

    public final void onWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635906757")) {
            iSurgeon.surgeon$dispatch("-635906757", new Object[]{this});
        } else {
            this.j.setBackgroundResource(this.n);
        }
    }

    public final void setBackGroundResource(@DrawableRes int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "328284137")) {
            iSurgeon.surgeon$dispatch("328284137", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.j.setBackgroundResource(resid);
        }
    }

    public final void setHint(@NotNull String hint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421049031")) {
            iSurgeon.surgeon$dispatch("-421049031", new Object[]{this, hint});
            return;
        }
        kotlin.jvm.internal.i.f(hint, "hint");
        if (this.b) {
            this.e.setText(hint);
            this.f.setText(hint);
        } else {
            this.c.setText(hint);
            this.d.setText(hint);
        }
        onDefault();
    }

    public final void setInputListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446522456")) {
            iSurgeon.surgeon$dispatch("1446522456", new Object[]{this, bVar});
        } else {
            this.inputListener = bVar;
        }
    }

    public final void setInputType(int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611478733")) {
            iSurgeon.surgeon$dispatch("-611478733", new Object[]{this, Integer.valueOf(type)});
        } else {
            this.g.setInputType(type);
            this.o = Integer.valueOf(type);
        }
    }

    public final void setNormalGroundResource(int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402138071")) {
            iSurgeon.surgeon$dispatch("-402138071", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.j.setBackgroundResource(resid);
            this.l = resid;
        }
    }

    public final void setOnWarningBackground(int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048316390")) {
            iSurgeon.surgeon$dispatch("-1048316390", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.n = resid;
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253012563")) {
            iSurgeon.surgeon$dispatch("253012563", new Object[]{this, input});
        } else {
            this.g.setText(input);
        }
    }

    public final void setonEditbackground(int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504396028")) {
            iSurgeon.surgeon$dispatch("-1504396028", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.m = resid;
        }
    }

    public final void showKeyboard(@NotNull EditText et) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554943855")) {
            iSurgeon.surgeon$dispatch("-554943855", new Object[]{this, et});
            return;
        }
        kotlin.jvm.internal.i.f(et, "et");
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        Integer num = this.o;
        if (num != null) {
            inputMethodManager.showSoftInput(et, num.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditTextForPassword(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.b = w.u(strA, strG, false);
        this.k = true;
        this.l = 2131234225;
        this.m = 2131234226;
        this.n = 2131234228;
        LayoutInflater.from(getContext()).inflate(2131560767, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        this.f = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131365304);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.password_edit_area_ev)");
        EditText editText = (EditText) viewFindViewById5;
        this.g = editText;
        View viewFindViewById6 = findViewById(2131365307);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.password_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.h = imageView;
        View viewFindViewById7 = findViewById(2131365308);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.password_edit_text_eye_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById7;
        this.i = imageView2;
        View viewFindViewById8 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById8;
        this.j = relativeLayout;
        imageView.setOnClickListener(new n0(this, 3));
        imageView2.setOnClickListener(new c0(this, 1));
        relativeLayout.setOnClickListener(new r(this, 2));
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForPassword.c(this.a, view, motionEvent);
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForPassword.e(this.a, view, z);
            }
        });
        onDefault();
        editText.addTextChangedListener(new a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditTextForPassword(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…I_COUNTRY_CODE_LIST\n    )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        this.b = w.u(strA, strG, false);
        this.k = true;
        this.l = 2131234225;
        this.m = 2131234226;
        this.n = 2131234228;
        LayoutInflater.from(getContext()).inflate(2131560767, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363219);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_text_hint_tv_mini)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363217);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_hint_tv_bold)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131363218);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.edit_text_hint_tv_bold_mini)");
        this.f = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131365304);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.password_edit_area_ev)");
        EditText editText = (EditText) viewFindViewById5;
        this.g = editText;
        View viewFindViewById6 = findViewById(2131365307);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.password_edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.h = imageView;
        View viewFindViewById7 = findViewById(2131365308);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.password_edit_text_eye_iv)");
        ImageView imageView2 = (ImageView) viewFindViewById7;
        this.i = imageView2;
        View viewFindViewById8 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById8;
        this.j = relativeLayout;
        imageView.setOnClickListener(new n0(this, 3));
        imageView2.setOnClickListener(new c0(this, 1));
        relativeLayout.setOnClickListener(new r(this, 2));
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.sky.user.widgets.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SkyEditTextForPassword.c(this.a, view, motionEvent);
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SkyEditTextForPassword.e(this.a, view, z);
            }
        });
        onDefault();
        editText.addTextChangedListener(new a());
    }
}
