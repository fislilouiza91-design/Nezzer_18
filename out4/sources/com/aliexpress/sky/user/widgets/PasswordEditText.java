package com.aliexpress.sky.user.widgets;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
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
import com.aliexpress.service.utils.x;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001/B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b$\u0010%R.\u0010.\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/aliexpress/sky/user/widgets/PasswordEditText;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "dpValue", "convertdp2px", "(FLandroid/content/Context;)F", "Lkotlin/l;", "clearFocus", "()V", "Landroid/view/View;", "v", "closeKeyboard", "(Landroid/view/View;)V", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "", "getInputStatus", "()Z", "isWarn", "setWarningBorder", "(Z)V", "", "getText", "()Ljava/lang/String;", ProtocolConst.KEY_INPUT, "setText", "(Ljava/lang/String;)V", "Lcom/aliexpress/sky/user/widgets/PasswordEditText$b;", "value", "a", "Lcom/aliexpress/sky/user/widgets/PasswordEditText$b;", "getInputListener", "()Lcom/aliexpress/sky/user/widgets/PasswordEditText$b;", "setInputListener", "(Lcom/aliexpress/sky/user/widgets/PasswordEditText$b;)V", "inputListener", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasswordEditText extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public b inputListener;

    @NotNull
    public final TextView b;

    @NotNull
    public final EditText c;

    @NotNull
    public final ImageView d;

    @NotNull
    public final RelativeLayout e;

    @NotNull
    public final Drawable f;

    @NotNull
    public final Drawable g;
    public boolean h;
    public boolean i;
    public ValueAnimator j;
    public ValueAnimator k;
    public ValueAnimator l;
    public ValueAnimator m;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "148989160")) {
                iSurgeon.surgeon$dispatch("148989160", new Object[]{this, editable});
                return;
            }
            PasswordEditText passwordEditText = PasswordEditText.this;
            b inputListener = passwordEditText.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            if (x.c(passwordEditText.c.getText().toString())) {
                b inputListener2 = passwordEditText.getInputListener();
                if (inputListener2 != null) {
                    inputListener2.a();
                    return;
                }
                return;
            }
            b inputListener3 = passwordEditText.getInputListener();
            if (inputListener3 != null) {
                inputListener3.b();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1763125339")) {
                iSurgeon.surgeon$dispatch("1763125339", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1359037051")) {
                iSurgeon.surgeon$dispatch("1359037051", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public interface b {
        void a();

        void b();

        void c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordEditText(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560319, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365311);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365305);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_edit_et)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131365310);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.password_eye_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131365306);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.password_edit_rl)");
        this.e = (RelativeLayout) viewFindViewById4;
        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        Drawable drawable = getResources().getDrawable(2131234247);
        kotlin.jvm.internal.i.e(drawable, "resources.getDrawable(R.…ser_ic_eye_visibility_on)");
        this.f = drawable;
        Drawable drawable2 = getResources().getDrawable(2131234246);
        kotlin.jvm.internal.i.e(drawable2, "resources.getDrawable(R.…er_ic_eye_visibility_off)");
        this.g = drawable2;
        imageView.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.j(this, 5));
        editText.addTextChangedListener(new a());
        i();
    }

    public static void a(PasswordEditText passwordEditText, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255120571")) {
            iSurgeon.surgeon$dispatch("-255120571", new Object[]{passwordEditText, view});
            return;
        }
        boolean z = passwordEditText.i;
        ImageView imageView = passwordEditText.d;
        EditText editText = passwordEditText.c;
        if (z) {
            imageView.setImageDrawable(passwordEditText.g);
            passwordEditText.i = false;
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            imageView.setImageDrawable(passwordEditText.f);
            passwordEditText.i = true;
            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        editText.setSelection(editText.getText().toString().length());
    }

    public static void b(PasswordEditText passwordEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717006378")) {
            iSurgeon.surgeon$dispatch("-1717006378", new Object[]{passwordEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(passwordEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        passwordEditText.g(valueAnimator);
    }

    public static void c(PasswordEditText passwordEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137339159")) {
            iSurgeon.surgeon$dispatch("137339159", new Object[]{passwordEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(passwordEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        passwordEditText.g(valueAnimator);
    }

    public static void d(PasswordEditText passwordEditText, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592305700")) {
            iSurgeon.surgeon$dispatch("-592305700", new Object[]{passwordEditText, view, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(passwordEditText, "this$0");
        EditText editText = passwordEditText.c;
        if (z) {
            passwordEditText.h = true;
            if (TextUtils.isEmpty(w.X(editText.getText().toString()).toString())) {
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator valueAnimator = passwordEditText.k;
                if (valueAnimator == null) {
                    kotlin.jvm.internal.i.o("valueAnimatorReduceHeight");
                    throw null;
                }
                AnimatorSet.Builder builderPlay = animatorSet.play(valueAnimator);
                ValueAnimator valueAnimator2 = passwordEditText.m;
                if (valueAnimator2 == null) {
                    kotlin.jvm.internal.i.o("valueAnimatorReduceMargin");
                    throw null;
                }
                builderPlay.with(valueAnimator2);
                animatorSet.setDuration(200L);
                animatorSet.start();
                return;
            }
            return;
        }
        passwordEditText.h = false;
        if (TextUtils.isEmpty(w.X(editText.getText().toString()).toString())) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimator3 = passwordEditText.j;
            if (valueAnimator3 == null) {
                kotlin.jvm.internal.i.o("valueAnimatorAmplifyHeight");
                throw null;
            }
            AnimatorSet.Builder builderPlay2 = animatorSet2.play(valueAnimator3);
            ValueAnimator valueAnimator4 = passwordEditText.l;
            if (valueAnimator4 == null) {
                kotlin.jvm.internal.i.o("valueAnimatorAmplifyMargin");
                throw null;
            }
            builderPlay2.with(valueAnimator4);
            animatorSet2.setDuration(200L);
            animatorSet2.start();
        }
    }

    public static void e(PasswordEditText passwordEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991684696")) {
            iSurgeon.surgeon$dispatch("1991684696", new Object[]{passwordEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(passwordEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        passwordEditText.h(valueAnimator);
    }

    public static void f(PasswordEditText passwordEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448937063")) {
            iSurgeon.surgeon$dispatch("-448937063", new Object[]{passwordEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(passwordEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        passwordEditText.h(valueAnimator);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738167105")) {
            iSurgeon.surgeon$dispatch("1738167105", new Object[]{this});
            return;
        }
        EditText editText = this.c;
        closeKeyboard(editText);
        editText.clearFocus();
        super.clearFocus();
    }

    public final void closeKeyboard(@NotNull View v) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634097421")) {
            iSurgeon.surgeon$dispatch("-1634097421", new Object[]{this, v});
            return;
        }
        kotlin.jvm.internal.i.f(v, "v");
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(v.getWindowToken(), 2);
    }

    public final float convertdp2px(float dpValue, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677827863")) {
            return ((Float) iSurgeon.surgeon$dispatch("-677827863", new Object[]{this, Float.valueOf(dpValue), context})).floatValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        return TypedValue.applyDimension(1, dpValue, context.getResources().getDisplayMetrics());
    }

    public final void g(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708009306")) {
            iSurgeon.surgeon$dispatch("-1708009306", new Object[]{this, valueAnimator});
            return;
        }
        TextView textView = this.b;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.i.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams2.height = (int) ((Float) animatedValue).floatValue();
        layoutParams2.width = 1000;
        textView.setLayoutParams(layoutParams2);
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687915104") ? (EditText) iSurgeon.surgeon$dispatch("1687915104", new Object[]{this}) : this.c;
    }

    @Nullable
    public final b getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838332366") ? (b) iSurgeon.surgeon$dispatch("838332366", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "231739722") ? ((Boolean) iSurgeon.surgeon$dispatch("231739722", new Object[]{this})).booleanValue() : this.h;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "992068069") ? (String) iSurgeon.surgeon$dispatch("992068069", new Object[]{this}) : this.c.getText().toString();
    }

    public final void h(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011408979")) {
            iSurgeon.surgeon$dispatch("-2011408979", new Object[]{this, valueAnimator});
            return;
        }
        TextView textView = this.b;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.i.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams2.topMargin = (int) ((Float) animatedValue).floatValue();
        textView.setLayoutParams(layoutParams2);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31480566")) {
            iSurgeon.surgeon$dispatch("-31480566", new Object[]{this});
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        float fConvertdp2px = convertdp2px(14.0f, context);
        Context context2 = getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fConvertdp2px, convertdp2px(19.0f, context2));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat, "ofFloat(\n            con…x(19f, context)\n        )");
        this.j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.sky.user.widgets.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PasswordEditText.b(this.a, valueAnimator);
            }
        });
        Context context3 = getContext();
        kotlin.jvm.internal.i.e(context3, "context");
        float fConvertdp2px2 = convertdp2px(19.0f, context3);
        Context context4 = getContext();
        kotlin.jvm.internal.i.e(context4, "context");
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fConvertdp2px2, convertdp2px(14.0f, context4));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat2, "ofFloat(\n            con…x(14f, context)\n        )");
        this.k = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.sky.user.widgets.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PasswordEditText.c(this.a, valueAnimator);
            }
        });
        Context context5 = getContext();
        kotlin.jvm.internal.i.e(context5, "context");
        float fConvertdp2px3 = convertdp2px(4.0f, context5);
        Context context6 = getContext();
        kotlin.jvm.internal.i.e(context6, "context");
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fConvertdp2px3, convertdp2px(14.0f, context6));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat3, "ofFloat(\n            con…x(14f, context)\n        )");
        this.l = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.sky.user.widgets.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PasswordEditText.e(this.a, valueAnimator);
            }
        });
        Context context7 = getContext();
        kotlin.jvm.internal.i.e(context7, "context");
        float fConvertdp2px4 = convertdp2px(14.0f, context7);
        Context context8 = getContext();
        kotlin.jvm.internal.i.e(context8, "context");
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fConvertdp2px4, convertdp2px(4.0f, context8));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat4, "ofFloat(\n            con…px(4f, context)\n        )");
        this.m = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.addUpdateListener(new com.aliexpress.module.home.kr.tab.i(this, 1));
        this.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.sky.user.widgets.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                PasswordEditText.d(this.a, view, z);
            }
        });
    }

    public final void setInputListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782832564")) {
            iSurgeon.surgeon$dispatch("-782832564", new Object[]{this, bVar});
        } else {
            this.inputListener = bVar;
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396582297")) {
            iSurgeon.surgeon$dispatch("396582297", new Object[]{this, input});
        } else {
            this.c.setText(input);
        }
    }

    public final void setWarningBorder(boolean isWarn) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616074382")) {
            iSurgeon.surgeon$dispatch("1616074382", new Object[]{this, Boolean.valueOf(isWarn)});
            return;
        }
        RelativeLayout relativeLayout = this.e;
        if (isWarn) {
            relativeLayout.setBackgroundResource(2131233591);
        } else {
            relativeLayout.setBackgroundResource(2131233590);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordEditText(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560319, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365311);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365305);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_edit_et)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131365310);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.password_eye_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131365306);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.password_edit_rl)");
        this.e = (RelativeLayout) viewFindViewById4;
        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        Drawable drawable = getResources().getDrawable(2131234247);
        kotlin.jvm.internal.i.e(drawable, "resources.getDrawable(R.…ser_ic_eye_visibility_on)");
        this.f = drawable;
        Drawable drawable2 = getResources().getDrawable(2131234246);
        kotlin.jvm.internal.i.e(drawable2, "resources.getDrawable(R.…er_ic_eye_visibility_off)");
        this.g = drawable2;
        imageView.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.j(this, 5));
        editText.addTextChangedListener(new a());
        i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordEditText(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560319, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365311);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365305);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_edit_et)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131365310);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.password_eye_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131365306);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.password_edit_rl)");
        this.e = (RelativeLayout) viewFindViewById4;
        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        Drawable drawable = getResources().getDrawable(2131234247);
        kotlin.jvm.internal.i.e(drawable, "resources.getDrawable(R.…ser_ic_eye_visibility_on)");
        this.f = drawable;
        Drawable drawable2 = getResources().getDrawable(2131234246);
        kotlin.jvm.internal.i.e(drawable2, "resources.getDrawable(R.…er_ic_eye_visibility_off)");
        this.g = drawable2;
        imageView.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.j(this, 5));
        editText.addTextChangedListener(new a());
        i();
    }
}
