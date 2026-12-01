package com.aliexpress.android.aesearch.srp.module.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/feedback/FeedbackButtonView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "Lkotlin/l;", "setButtonText", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "callback", "setOnFeedbackClickListener", "(Lkv1/a;)V", "showButton", "()V", "hideButton", "onEnd", "playToastAnimation", "(Ljava/lang/String;Lkv1/a;)V", "startCollapseAnimation", "scheduleRestoreAnimation", "cancelAnimations", "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FeedbackButtonView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final TextView a;

    @NotNull
    public final Handler b;

    @Nullable
    public ValueAnimator c;

    @Nullable
    public ValueAnimator d;

    @Nullable
    public ValueAnimator e;

    @Nullable
    public ValueAnimator f;
    public boolean g;
    public boolean h;

    @Nullable
    public kv1.a<l> i;
    public final float j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;

    @NotNull
    public final AccelerateDecelerateInterpolator p;

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1830315179")) {
                iSurgeon.surgeon$dispatch("1830315179", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
                FeedbackButtonView.this.h = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FeedbackButtonView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(TextView textView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498303235")) {
            iSurgeon.surgeon$dispatch("1498303235", new Object[]{textView, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(textView, "$textView");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        textView.setLayoutParams(layoutParams);
    }

    public static final void access$collapseText(FeedbackButtonView feedbackButtonView, int i, kv1.a aVar) {
        feedbackButtonView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074641268")) {
            iSurgeon.surgeon$dispatch("1074641268", new Object[]{feedbackButtonView, Integer.valueOf(i), aVar});
            return;
        }
        final TextView textView = feedbackButtonView.a;
        if (textView == null) {
            feedbackButtonView.h(aVar);
            return;
        }
        ValueAnimator valueAnimator = feedbackButtonView.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
        valueAnimatorOfInt.setDuration(feedbackButtonView.o);
        valueAnimatorOfInt.setInterpolator(feedbackButtonView.p);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                FeedbackButtonView.a(textView, valueAnimator2);
            }
        });
        valueAnimatorOfInt.addListener(new e(feedbackButtonView, aVar));
        valueAnimatorOfInt.start();
        feedbackButtonView.f = valueAnimatorOfInt;
    }

    public static final void access$expandTextThenCollapse(FeedbackButtonView feedbackButtonView, int i, kv1.a aVar) {
        feedbackButtonView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332555947")) {
            iSurgeon.surgeon$dispatch("332555947", new Object[]{feedbackButtonView, Integer.valueOf(i), aVar});
            return;
        }
        final TextView textView = feedbackButtonView.a;
        if (textView == null) {
            feedbackButtonView.h(aVar);
            return;
        }
        int i2 = textView.getLayoutParams().width;
        int i3 = i2 >= 0 ? i2 : 0;
        ValueAnimator valueAnimator = feedbackButtonView.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i);
        valueAnimatorOfInt.setDuration(feedbackButtonView.m);
        valueAnimatorOfInt.setInterpolator(feedbackButtonView.p);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                FeedbackButtonView.e(textView, valueAnimator2);
            }
        });
        valueAnimatorOfInt.addListener(new g(feedbackButtonView, i, aVar));
        valueAnimatorOfInt.start();
        feedbackButtonView.e = valueAnimatorOfInt;
    }

    public static final int access$measureTextWidth(FeedbackButtonView feedbackButtonView, String str) {
        feedbackButtonView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350253902")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-350253902", new Object[]{feedbackButtonView, str})).intValue();
        }
        TextView textView = feedbackButtonView.a;
        if (textView == null) {
            return 0;
        }
        textView.setText(str);
        textView.measure(0, 0);
        return textView.getMeasuredWidth();
    }

    public static void b(FeedbackButtonView feedbackButtonView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421885726")) {
            iSurgeon.surgeon$dispatch("421885726", new Object[]{feedbackButtonView, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        feedbackButtonView.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static void c(FeedbackButtonView feedbackButtonView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531464944")) {
            iSurgeon.surgeon$dispatch("531464944", new Object[]{feedbackButtonView});
        } else {
            feedbackButtonView.i(null);
        }
    }

    public static void d(FeedbackButtonView feedbackButtonView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536407402")) {
            iSurgeon.surgeon$dispatch("-536407402", new Object[]{feedbackButtonView, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackButtonView, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        feedbackButtonView.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static void e(TextView textView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302913136")) {
            iSurgeon.surgeon$dispatch("1302913136", new Object[]{textView, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(textView, "$textView");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        textView.setLayoutParams(layoutParams);
    }

    public static void f(FeedbackButtonView feedbackButtonView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713972092")) {
            iSurgeon.surgeon$dispatch("1713972092", new Object[]{feedbackButtonView, view});
            return;
        }
        kv1.a<l> aVar = feedbackButtonView.i;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void cancelAnimations() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232617273")) {
            iSurgeon.surgeon$dispatch("-1232617273", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.c = null;
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.d = null;
        ValueAnimator valueAnimator3 = this.e;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.e = null;
        ValueAnimator valueAnimator4 = this.f;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.f = null;
        this.b.removeCallbacksAndMessages(null);
        this.i = null;
        this.g = false;
        this.h = false;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450076991")) {
            iSurgeon.surgeon$dispatch("1450076991", new Object[]{this});
            return;
        }
        this.b.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
    }

    public final void h(kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510625351")) {
            iSurgeon.surgeon$dispatch("510625351", new Object[]{this, aVar});
        } else {
            this.g = false;
            aVar.invoke();
        }
    }

    public final void hideButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023399836")) {
            iSurgeon.surgeon$dispatch("2023399836", new Object[]{this});
        } else {
            setVisibility(8);
        }
    }

    public final void i(AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189479734")) {
            iSurgeon.surgeon$dispatch("-1189479734", new Object[]{this, anonymousClass1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1955749470")) {
            iSurgeon2.surgeon$dispatch("-1955749470", new Object[]{this});
        } else {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c = null;
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getTranslationX(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        valueAnimatorOfFloat.setDuration(this.k);
        valueAnimatorOfFloat.setInterpolator(this.p);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                FeedbackButtonView.d(this.a, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.addListener(new h(this, anonymousClass1));
        valueAnimatorOfFloat.start();
        this.d = valueAnimatorOfFloat;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView$playToastAnimation$1] */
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
    public final void playToastAnimation(@NotNull final String text, @NotNull final kv1.a<l> onEnd) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776150160")) {
            iSurgeon.surgeon$dispatch("776150160", new Object[]{this, text, onEnd});
            return;
        }
        kotlin.jvm.internal.i.f(text, AEDetailRichTextBannerItem.TYPE_TEXT);
        kotlin.jvm.internal.i.f(onEnd, "onEnd");
        if (this.g) {
            return;
        }
        this.g = true;
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(text);
        }
        final kv1.a<l> aVar = new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView$playToastAnimation$runAnimation$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m531invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m531invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "581611939")) {
                    iSurgeon2.surgeon$dispatch("581611939", new Object[]{this});
                } else {
                    FeedbackButtonView.access$expandTextThenCollapse(this.this$0, FeedbackButtonView.access$measureTextWidth(this.this$0, text), onEnd);
                }
            }
        };
        if (this.h) {
            i(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView.playToastAnimation.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m530invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m530invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-812326402")) {
                        iSurgeon2.surgeon$dispatch("-812326402", new Object[]{this});
                    } else {
                        aVar.invoke();
                    }
                }
            });
        } else {
            aVar.invoke();
        }
    }

    public final void scheduleRestoreAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925799037")) {
            iSurgeon.surgeon$dispatch("-925799037", new Object[]{this});
        } else {
            if (this.g) {
                return;
            }
            g();
            this.b.postDelayed(new com.alibaba.aliexpress.android.search.image.presenter.g(this, 3), this.l);
        }
    }

    public final void setButtonText(@NotNull String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73561021")) {
            iSurgeon.surgeon$dispatch("-73561021", new Object[]{this, text});
            return;
        }
        kotlin.jvm.internal.i.f(text, AEDetailRichTextBannerItem.TYPE_TEXT);
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(text);
    }

    public final void setOnFeedbackClickListener(@NotNull kv1.a<l> callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579521183")) {
            iSurgeon.surgeon$dispatch("-579521183", new Object[]{this, callback});
        } else {
            kotlin.jvm.internal.i.f(callback, "callback");
            this.i = callback;
        }
    }

    public final void showButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132979777")) {
            iSurgeon.surgeon$dispatch("1132979777", new Object[]{this});
        } else {
            setVisibility(0);
        }
    }

    public final void startCollapseAnimation() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455145083")) {
            iSurgeon.surgeon$dispatch("455145083", new Object[]{this});
            return;
        }
        if (this.g || this.h) {
            return;
        }
        g();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "140252158")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("140252158", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = getLayoutDirection() == 1;
        }
        float f = this.j;
        if (zBooleanValue) {
            f = -f;
        }
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getTranslationX(), f);
        valueAnimatorOfFloat.setDuration(this.k);
        valueAnimatorOfFloat.setInterpolator(this.p);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                FeedbackButtonView.b(this.a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.addListener(new b());
        valueAnimatorOfFloat.start();
        this.c = valueAnimatorOfFloat;
    }

    public /* synthetic */ FeedbackButtonView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.b = new Handler(Looper.getMainLooper());
        this.k = 100L;
        this.l = 150L;
        this.m = 100L;
        this.n = 2500L;
        this.o = 500L;
        this.p = new AccelerateDecelerateInterpolator();
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131560907, (ViewGroup) this, true);
        setBackground(getResources().getDrawable(2131231912, context.getTheme()));
        setElevation(getResources().getDimension(2131165632));
        this.a = (TextView) new iy.a(this).b(2131363380);
        this.j = 56.0f;
        setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.a(this, 1));
    }
}
