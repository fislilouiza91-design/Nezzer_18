package com.aliexpress.android.moduleaisku.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ?\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010!\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\u001a¢\u0006\u0004\b!\u0010$J\r\u0010%\u001a\u00020\u0011¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\u0011¢\u0006\u0004\b(\u0010&¨\u0006)"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuDetailMarketInfoCountDownView;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "textColor", "bgColor", "splitColor", "unitColor", "labelColor", "Lkotlin/l;", "setColorTheme", "(IIIII)V", InitSecurityBridge.BLANK_STRING, "extraWidth", "setExtraWidth", "(F)V", InitSecurityBridge.BLANK_STRING, "label", InitSecurityBridge.BLANK_STRING, "start", "end", "now", InitSecurityBridge.BLANK_STRING, "showCountDown", "textSize", "startCountDown", "(Ljava/lang/String;JJJLjava/lang/Boolean;Ljava/lang/Float;)V", "remainTime", "(Ljava/lang/String;J)V", "cancel", "()V", "onPause", "onResume", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuDetailMarketInfoCountDownView extends FlexboxLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RichFloorCountDownView q;

    @NotNull
    public final AppCompatTextView r;

    @NotNull
    public final AppCompatTextView s;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ float b;

        public a(float f) {
            this.b = f;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.android.moduleaisku.ui.view.AISkuDetailMarketInfoCountDownView] */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "868000322")) {
                iSurgeon.surgeon$dispatch("868000322", new Object[]{this});
                return;
            }
            ?? r0 = AISkuDetailMarketInfoCountDownView.this;
            r0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            RichFloorCountDownView richFloorCountDownView = r0.q;
            ViewGroup.LayoutParams layoutParams = richFloorCountDownView.getLayoutParams();
            layoutParams.width = com.aliexpress.service.utils.a.a(r0.getContext(), this.b) + richFloorCountDownView.getMeasuredWidth();
            richFloorCountDownView.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuDetailMarketInfoCountDownView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "ctx");
        View.inflate(getContext(), 2131558720, this);
        RichFloorCountDownView richFloorCountDownViewFindViewById = findViewById(2131365808);
        kotlin.jvm.internal.i.e(richFloorCountDownViewFindViewById, "findViewById(R.id.rfctv_count_down)");
        this.q = richFloorCountDownViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131362975);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.count_down_label)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.s = appCompatTextViewFindViewById2;
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
    }

    public static /* synthetic */ void startCountDown$default(AISkuDetailMarketInfoCountDownView aISkuDetailMarketInfoCountDownView, String str, long j, long j2, long j3, Boolean bool, Float f, int i, Object obj) {
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            f = null;
        }
        aISkuDetailMarketInfoCountDownView.startCountDown(str, j, j2, j3, bool, f);
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190692670")) {
            iSurgeon.surgeon$dispatch("-1190692670", new Object[]{this});
        } else {
            this.q.cancel();
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-395397225")) {
            iSurgeon.surgeon$dispatch("-395397225", new Object[]{this});
        } else {
            this.q.onPause();
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019592880")) {
            iSurgeon.surgeon$dispatch("-2019592880", new Object[]{this});
        } else {
            this.q.onResume();
        }
    }

    public final void setColorTheme(@ColorInt int textColor, @ColorInt int bgColor, @ColorInt int splitColor, @ColorInt int unitColor, @ColorInt int labelColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145098141")) {
            iSurgeon.surgeon$dispatch("145098141", new Object[]{this, Integer.valueOf(textColor), Integer.valueOf(bgColor), Integer.valueOf(splitColor), Integer.valueOf(unitColor), Integer.valueOf(labelColor)});
            return;
        }
        RichFloorCountDownView richFloorCountDownView = this.q;
        richFloorCountDownView.setTextColor(textColor);
        richFloorCountDownView.setTextBackgroundColor(bgColor);
        richFloorCountDownView.setSplitTextColor(splitColor);
        richFloorCountDownView.setUnitColor(unitColor);
        this.r.setTextColor(labelColor);
        this.s.setTextColor(labelColor);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setExtraWidth(float extraWidth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991821194")) {
            iSurgeon.surgeon$dispatch("1991821194", new Object[]{this, Float.valueOf(extraWidth)});
            return;
        }
        try {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(extraWidth));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void startCountDown(@Nullable String label, long start, long end, long now, @Nullable Boolean showCountDown, @Nullable Float textSize) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891504121")) {
            iSurgeon.surgeon$dispatch("1891504121", new Object[]{this, label, Long.valueOf(start), Long.valueOf(end), Long.valueOf(now), showCountDown, textSize});
            return;
        }
        AppCompatTextView appCompatTextView = this.r;
        appCompatTextView.setText(label);
        appCompatTextView.setVisibility((label == null || label.length() <= 0) ? 8 : 0);
        AppCompatTextView appCompatTextView2 = this.s;
        if (now < end) {
            boolean zA = kotlin.jvm.internal.i.a(showCountDown, Boolean.TRUE);
            RichFloorCountDownView richFloorCountDownView = this.q;
            if (zA) {
                richFloorCountDownView.startCountDown(end - now);
                richFloorCountDownView.setVisibility(0);
                appCompatTextView2.setVisibility(8);
            } else {
                appCompatTextView2.setText(pm0.b.a(getContext().getApplicationContext(), end));
                richFloorCountDownView.setVisibility(8);
                appCompatTextView2.setVisibility(0);
            }
        }
        if (textSize != null) {
            try {
                if (textSize.floatValue() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    appCompatTextView.setTextSize(1, textSize.floatValue());
                    appCompatTextView2.setTextSize(1, textSize.floatValue());
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuDetailMarketInfoCountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "ctx");
        View.inflate(getContext(), 2131558720, this);
        RichFloorCountDownView richFloorCountDownViewFindViewById = findViewById(2131365808);
        kotlin.jvm.internal.i.e(richFloorCountDownViewFindViewById, "findViewById(R.id.rfctv_count_down)");
        this.q = richFloorCountDownViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131362975);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.count_down_label)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.s = appCompatTextViewFindViewById2;
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
    }

    public final void startCountDown(@Nullable String label, long remainTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520889587")) {
            iSurgeon.surgeon$dispatch("-1520889587", new Object[]{this, label, Long.valueOf(remainTime)});
            return;
        }
        RichFloorCountDownView richFloorCountDownView = this.q;
        richFloorCountDownView.startCountDown(remainTime);
        richFloorCountDownView.setVisibility(0);
        AppCompatTextView appCompatTextView = this.r;
        appCompatTextView.setText(label);
        appCompatTextView.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuDetailMarketInfoCountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "ctx");
        View.inflate(getContext(), 2131558720, this);
        RichFloorCountDownView richFloorCountDownViewFindViewById = findViewById(2131365808);
        kotlin.jvm.internal.i.e(richFloorCountDownViewFindViewById, "findViewById(R.id.rfctv_count_down)");
        this.q = richFloorCountDownViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131362975);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.count_down_label)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.s = appCompatTextViewFindViewById2;
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
    }
}
