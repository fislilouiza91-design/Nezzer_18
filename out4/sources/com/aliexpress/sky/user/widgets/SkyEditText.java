package com.aliexpress.sky.user.widgets;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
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
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.b0;
import com.aliexpress.service.utils.x;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u00019B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00102\b\b\u0001\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0012J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0012J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0012J\u0015\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020&¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010&¢\u0006\u0004\b-\u0010)J\u0015\u0010/\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\t¢\u0006\u0004\b/\u0010\"R.\u00108\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyEditText;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "dpValue", "convertdp2px", "(FLandroid/content/Context;)F", "Lkotlin/l;", "clearFocus", "()V", "Landroid/view/View;", "v", "closeKeyboard", "(Landroid/view/View;)V", "Landroid/widget/EditText;", "et", "showKeyboard", "(Landroid/widget/EditText;)V", "getEditText", "()Landroid/widget/EditText;", "", "getInputStatus", "()Z", "resid", "setBackGroundResource", "(I)V", "onWarning", "onEditing", "onDefault", "", "hint", "setHint", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", ProtocolConst.KEY_INPUT, "setText", "type", "setInputType", "Lcom/aliexpress/sky/user/widgets/SkyEditText$b;", "value", "a", "Lcom/aliexpress/sky/user/widgets/SkyEditText$b;", "getInputListener", "()Lcom/aliexpress/sky/user/widgets/SkyEditText$b;", "setInputListener", "(Lcom/aliexpress/sky/user/widgets/SkyEditText$b;)V", "inputListener", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyEditText.kt\ncom/aliexpress/sky/user/widgets/SkyEditText\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class SkyEditText extends RelativeLayout {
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
    public boolean f;
    public ValueAnimator g;
    public ValueAnimator h;
    public ValueAnimator i;
    public ValueAnimator j;

    @Nullable
    public Integer k;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-510672541")) {
                iSurgeon.surgeon$dispatch("-510672541", new Object[]{this, editable});
                return;
            }
            SkyEditText skyEditText = SkyEditText.this;
            b inputListener = skyEditText.getInputListener();
            if (inputListener != null) {
                inputListener.c();
            }
            if (x.c(skyEditText.c.getText().toString())) {
                b inputListener2 = skyEditText.getInputListener();
                if (inputListener2 != null) {
                    inputListener2.a();
                }
                skyEditText.onDefault();
                return;
            }
            b inputListener3 = skyEditText.getInputListener();
            if (inputListener3 != null) {
                inputListener3.b();
            }
            skyEditText.onEditing();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1662623552")) {
                iSurgeon.surgeon$dispatch("-1662623552", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1910606496")) {
                iSurgeon.surgeon$dispatch("-1910606496", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public interface b {
        void a();

        void b();

        void c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditText(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560768, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById4;
        this.e = relativeLayout;
        imageView.setOnClickListener(new be1.f(this, 2));
        relativeLayout.setOnClickListener(new be1.g(this, 3));
        editText.addTextChangedListener(new a());
        j();
    }

    public static void a(SkyEditText skyEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22371729")) {
            iSurgeon.surgeon$dispatch("22371729", new Object[]{skyEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(skyEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        skyEditText.h(valueAnimator);
    }

    public static void b(SkyEditText skyEditText, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487516461")) {
            iSurgeon.surgeon$dispatch("-1487516461", new Object[]{skyEditText, view});
        } else {
            skyEditText.c.setText("");
        }
    }

    public static void c(SkyEditText skyEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805750704")) {
            iSurgeon.surgeon$dispatch("805750704", new Object[]{skyEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(skyEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        skyEditText.h(valueAnimator);
    }

    public static void d(SkyEditText skyEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589129679")) {
            iSurgeon.surgeon$dispatch("1589129679", new Object[]{skyEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(skyEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        skyEditText.i(valueAnimator);
    }

    public static void e(SkyEditText skyEditText, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337656887")) {
            iSurgeon.surgeon$dispatch("-1337656887", new Object[]{skyEditText, view, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(skyEditText, "this$0");
        EditText editText = skyEditText.c;
        if (z) {
            skyEditText.f = true;
            skyEditText.showKeyboard(editText);
            if (TextUtils.isEmpty(w.X(editText.getText().toString()).toString())) {
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator valueAnimator = skyEditText.h;
                if (valueAnimator == null) {
                    kotlin.jvm.internal.i.o("valueAnimatorReduceHeight");
                    throw null;
                }
                AnimatorSet.Builder builderPlay = animatorSet.play(valueAnimator);
                ValueAnimator valueAnimator2 = skyEditText.j;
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
        skyEditText.f = false;
        skyEditText.closeKeyboard(editText);
        if (TextUtils.isEmpty(w.X(editText.getText().toString()).toString())) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimator3 = skyEditText.g;
            if (valueAnimator3 == null) {
                kotlin.jvm.internal.i.o("valueAnimatorAmplifyHeight");
                throw null;
            }
            AnimatorSet.Builder builderPlay2 = animatorSet2.play(valueAnimator3);
            ValueAnimator valueAnimator4 = skyEditText.i;
            if (valueAnimator4 == null) {
                kotlin.jvm.internal.i.o("valueAnimatorAmplifyMargin");
                throw null;
            }
            builderPlay2.with(valueAnimator4);
            animatorSet2.setDuration(200L);
            animatorSet2.start();
        }
    }

    public static void f(SkyEditText skyEditText, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136937266")) {
            iSurgeon.surgeon$dispatch("1136937266", new Object[]{skyEditText, view});
        } else {
            skyEditText.c.requestFocus();
        }
    }

    public static void g(SkyEditText skyEditText, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922458642")) {
            iSurgeon.surgeon$dispatch("-1922458642", new Object[]{skyEditText, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(skyEditText, "this$0");
        kotlin.jvm.internal.i.e(valueAnimator, "it");
        skyEditText.i(valueAnimator);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971941241")) {
            iSurgeon.surgeon$dispatch("-1971941241", new Object[]{this});
        } else {
            this.c.clearFocus();
            super.clearFocus();
        }
    }

    public final void closeKeyboard(@NotNull View v) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260705209")) {
            iSurgeon.surgeon$dispatch("260705209", new Object[]{this, v});
            return;
        }
        kotlin.jvm.internal.i.f(v, "v");
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(v.getWindowToken(), 2);
    }

    public final float convertdp2px(float dpValue, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379900625")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1379900625", new Object[]{this, Float.valueOf(dpValue), context})).floatValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        return TypedValue.applyDimension(1, dpValue, context.getResources().getDisplayMetrics());
    }

    @NotNull
    public final EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "997894106") ? (EditText) iSurgeon.surgeon$dispatch("997894106", new Object[]{this}) : this.c;
    }

    @Nullable
    public final b getInputListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1476152688") ? (b) iSurgeon.surgeon$dispatch("1476152688", new Object[]{this}) : this.inputListener;
    }

    public final boolean getInputStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1038074992") ? ((Boolean) iSurgeon.surgeon$dispatch("-1038074992", new Object[]{this})).booleanValue() : this.f;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "122571947") ? (String) iSurgeon.surgeon$dispatch("122571947", new Object[]{this}) : this.c.getText().toString();
    }

    public final void h(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745199776")) {
            iSurgeon.surgeon$dispatch("745199776", new Object[]{this, valueAnimator});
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

    public final void i(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441800103")) {
            iSurgeon.surgeon$dispatch("441800103", new Object[]{this, valueAnimator});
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

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180820988")) {
            iSurgeon.surgeon$dispatch("-1180820988", new Object[]{this});
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        float fConvertdp2px = convertdp2px(15.0f, context);
        Context context2 = getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fConvertdp2px, convertdp2px(20.0f, context2));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat, "ofFloat(\n            con…x(20f, context)\n        )");
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new b0(this, 1));
        Context context3 = getContext();
        kotlin.jvm.internal.i.e(context3, "context");
        float fConvertdp2px2 = convertdp2px(20.0f, context3);
        Context context4 = getContext();
        kotlin.jvm.internal.i.e(context4, "context");
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fConvertdp2px2, convertdp2px(15.0f, context4));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat2, "ofFloat(\n            con…x(15f, context)\n        )");
        this.h = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new com.aliexpress.android.moduleaisku.ui.view.a(this, 1));
        Context context5 = getContext();
        kotlin.jvm.internal.i.e(context5, "context");
        float fConvertdp2px3 = convertdp2px(6.5f, context5);
        Context context6 = getContext();
        kotlin.jvm.internal.i.e(context6, "context");
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fConvertdp2px3, convertdp2px(14.0f, context6));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat3, "ofFloat(\n            con…x(14f, context)\n        )");
        this.i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addUpdateListener(new com.aliexpress.android.moduleaisku.ui.view.b(this, 1));
        Context context7 = getContext();
        kotlin.jvm.internal.i.e(context7, "context");
        float fConvertdp2px4 = convertdp2px(14.0f, context7);
        Context context8 = getContext();
        kotlin.jvm.internal.i.e(context8, "context");
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fConvertdp2px4, convertdp2px(6.5f, context8));
        kotlin.jvm.internal.i.e(valueAnimatorOfFloat4, "ofFloat(\n            con…(6.5f, context)\n        )");
        this.j = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.sky.user.widgets.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SkyEditText.g(this.a, valueAnimator);
            }
        });
        this.c.setOnFocusChangeListener(new com.aliexpress.module.global.payment.wallet.widget.h(this, 1));
    }

    public final void onDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038034870")) {
            iSurgeon.surgeon$dispatch("2038034870", new Object[]{this});
            return;
        }
        this.e.setBackgroundResource(2131234225);
        this.d.setVisibility(8);
        b bVar = this.inputListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void onEditing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371917057")) {
            iSurgeon.surgeon$dispatch("-371917057", new Object[]{this});
            return;
        }
        this.e.setBackgroundResource(2131234226);
        this.d.setVisibility(0);
        b bVar = this.inputListener;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final void onWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011427717")) {
            iSurgeon.surgeon$dispatch("-1011427717", new Object[]{this});
        } else {
            this.e.setBackgroundResource(2131234228);
        }
    }

    public final void setBackGroundResource(@DrawableRes int resid) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880146263")) {
            iSurgeon.surgeon$dispatch("-1880146263", new Object[]{this, Integer.valueOf(resid)});
        } else {
            this.e.setBackgroundResource(resid);
        }
    }

    public final void setHint(@NotNull String hint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462055303")) {
            iSurgeon.surgeon$dispatch("-1462055303", new Object[]{this, hint});
        } else {
            kotlin.jvm.internal.i.f(hint, "hint");
            this.b.setText(hint);
        }
    }

    public final void setInputListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464134432")) {
            iSurgeon.surgeon$dispatch("464134432", new Object[]{this, bVar});
        } else {
            this.inputListener = bVar;
        }
    }

    public final void setInputType(int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674696077")) {
            iSurgeon.surgeon$dispatch("-674696077", new Object[]{this, Integer.valueOf(type)});
        } else {
            this.c.setInputType(type);
            this.k = Integer.valueOf(type);
        }
    }

    public final void setText(@Nullable String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787993709")) {
            iSurgeon.surgeon$dispatch("-787993709", new Object[]{this, input});
        } else {
            this.c.setText(input);
        }
    }

    public final void showKeyboard(@NotNull EditText et) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211297327")) {
            iSurgeon.surgeon$dispatch("-211297327", new Object[]{this, et});
            return;
        }
        kotlin.jvm.internal.i.f(et, "et");
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        Integer num = this.k;
        if (num != null) {
            inputMethodManager.showSoftInput(et, num.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditText(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560768, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById4;
        this.e = relativeLayout;
        imageView.setOnClickListener(new be1.f(this, 2));
        relativeLayout.setOnClickListener(new be1.g(this, 3));
        editText.addTextChangedListener(new a());
        j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyEditText(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560768, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363216);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.edit_text_hint_tv)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363198);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.edit_area_ev)");
        EditText editText = (EditText) viewFindViewById2;
        this.c = editText;
        View viewFindViewById3 = findViewById(2131363215);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.edit_text_clear_iv)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.d = imageView;
        View viewFindViewById4 = findViewById(2131366447);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.sky_edit_rl)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById4;
        this.e = relativeLayout;
        imageView.setOnClickListener(new be1.f(this, 2));
        relativeLayout.setOnClickListener(new be1.g(this, 3));
        editText.addTextChangedListener(new a());
        j();
    }
}
