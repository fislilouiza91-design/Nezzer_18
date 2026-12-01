package com.aliexpress.w.library.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import hd1.g0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0011J\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010\"\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010 J\u0019\u0010#\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010 R#\u0010*\u001a\n %*\u0004\u0018\u00010$0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u0010-\u001a\n %*\u0004\u0018\u00010$0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u001b\u00100\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\fR\u001b\u00103\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010\fR0\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010I\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/aliexpress/w/library/widget/BonusAndCardTooBar;", "Landroid/widget/FrameLayout;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Landroid/animation/Animator$AnimatorListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getScrollWith", "()I", "Lcom/aliexpress/w/library/page/home/bean/SelectType;", "selectType", "Lkotlin/l;", "setType", "(Lcom/aliexpress/w/library/page/home/bean/SelectType;)V", "", "bonusTitle", "cardTitle", "padTitle", "setTitle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "type", "init", "Landroid/animation/ValueAnimator;", AKPopConfig.TAK_ABILITY_SHOW_POP_ANIMATION, "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "Landroid/animation/Animator;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "b", "Lkotlin/e;", "getSelectTypeface", "()Landroid/graphics/Typeface;", "selectTypeface", "c", "getUnSelectTypeface", "unSelectTypeface", "f", "getSelectColor", "selectColor", "g", "getUnSelectColor", "unSelectColor", "Lkotlin/Function1;", "h", "Lkv1/l;", "getSwitchListener", "()Lkv1/l;", "setSwitchListener", "(Lkv1/l;)V", "switchListener", "", "i", "F", "getCurrentTranslateX", "()F", "setCurrentTranslateX", "(F)V", "currentTranslateX", "j", "I", "getCurrentTabWidth", "setCurrentTabWidth", "(I)V", "currentTabWidth", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusAndCardTooBar extends FrameLayout implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public SelectType a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e selectTypeface;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e unSelectTypeface;
    public final ValueAnimator d;

    @NotNull
    public final g0 e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e selectColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e unSelectColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public kv1.l<? super SelectType, kotlin.l> switchListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float currentTranslateX;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int currentTabWidth;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SelectType.values().length];
            try {
                iArr[SelectType.Bonus.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectType.PAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectType.MyCard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public BonusAndCardTooBar(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(BonusAndCardTooBar bonusAndCardTooBar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206267162")) {
            iSurgeon.surgeon$dispatch("-1206267162", new Object[]{bonusAndCardTooBar, view});
            return;
        }
        SelectType selectType = bonusAndCardTooBar.a;
        SelectType selectType2 = SelectType.MyCard;
        if (selectType != selectType2) {
            bonusAndCardTooBar.a = selectType2;
            bonusAndCardTooBar.f();
            kv1.l<? super SelectType, kotlin.l> lVar = bonusAndCardTooBar.switchListener;
            if (lVar != null) {
                lVar.invoke(bonusAndCardTooBar.a);
            }
        }
    }

    public static void b(BonusAndCardTooBar bonusAndCardTooBar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073319387")) {
            iSurgeon.surgeon$dispatch("-2073319387", new Object[]{bonusAndCardTooBar, view});
            return;
        }
        SelectType selectType = bonusAndCardTooBar.a;
        SelectType selectType2 = SelectType.PAD;
        if (selectType != selectType2) {
            bonusAndCardTooBar.a = selectType2;
            bonusAndCardTooBar.f();
            kv1.l<? super SelectType, kotlin.l> lVar = bonusAndCardTooBar.switchListener;
            if (lVar != null) {
                lVar.invoke(bonusAndCardTooBar.a);
            }
        }
    }

    public static void d(BonusAndCardTooBar bonusAndCardTooBar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354595684")) {
            iSurgeon.surgeon$dispatch("1354595684", new Object[]{bonusAndCardTooBar, view});
            return;
        }
        SelectType selectType = bonusAndCardTooBar.a;
        SelectType selectType2 = SelectType.Bonus;
        if (selectType != selectType2) {
            bonusAndCardTooBar.a = selectType2;
            bonusAndCardTooBar.f();
            kv1.l<? super SelectType, kotlin.l> lVar = bonusAndCardTooBar.switchListener;
            if (lVar != null) {
                lVar.invoke(bonusAndCardTooBar.a);
            }
        }
    }

    private final int getScrollWith() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982042360")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-982042360", new Object[]{this})).intValue();
        }
        g0 g0Var = this.e;
        return ((g0Var.a().getRight() - g0Var.a().getLeft()) - g0Var.a().getPaddingEnd()) - g0Var.a().getPaddingStart();
    }

    private final int getSelectColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-443091730") ? ((Integer) iSurgeon.surgeon$dispatch("-443091730", new Object[]{this})).intValue() : ((Number) this.selectColor.getValue()).intValue();
    }

    private final Typeface getSelectTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1183711541") ? (Typeface) iSurgeon.surgeon$dispatch("-1183711541", new Object[]{this}) : (Typeface) this.selectTypeface.getValue();
    }

    private final int getUnSelectColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "167237799") ? ((Integer) iSurgeon.surgeon$dispatch("167237799", new Object[]{this})).intValue() : ((Number) this.unSelectColor.getValue()).intValue();
    }

    private final Typeface getUnSelectTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "168296882") ? (Typeface) iSurgeon.surgeon$dispatch("168296882", new Object[]{this}) : (Typeface) this.unSelectTypeface.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setType$lambda$4(BonusAndCardTooBar bonusAndCardTooBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046237307")) {
            iSurgeon.surgeon$dispatch("-1046237307", new Object[]{bonusAndCardTooBar});
        } else {
            kotlin.jvm.internal.i.f(bonusAndCardTooBar, "this$0");
            bonusAndCardTooBar.f();
        }
    }

    public final void e(SelectType selectType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119720624")) {
            iSurgeon.surgeon$dispatch("1119720624", new Object[]{this, selectType});
            return;
        }
        g0 g0Var = this.e;
        g0Var.b.setTypeface(getUnSelectTypeface());
        g0Var.b.setTextColor(getUnSelectColor());
        g0Var.d.setTypeface(getUnSelectTypeface());
        g0Var.d.setTextColor(getUnSelectColor());
        g0Var.c.setTypeface(getUnSelectTypeface());
        g0Var.c.setTextColor(getUnSelectColor());
        int i = a.a[selectType.ordinal()];
        if (i == 1) {
            g0Var.b.setTypeface(getSelectTypeface());
            g0Var.b.setTextColor(getSelectColor());
        } else if (i == 2) {
            g0Var.d.setTypeface(getSelectTypeface());
            g0Var.d.setTextColor(getSelectColor());
        } else {
            if (i != 3) {
                return;
            }
            g0Var.c.setTypeface(getSelectTypeface());
            g0Var.c.setTextColor(getSelectColor());
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171789977")) {
            iSurgeon.surgeon$dispatch("-1171789977", new Object[]{this});
            return;
        }
        setEnabled(false);
        g0 g0Var = this.e;
        this.currentTranslateX = g0Var.e.getTranslationX();
        this.currentTabWidth = g0Var.e.getWidth();
        this.d.start();
    }

    public final int getCurrentTabWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218165131") ? ((Integer) iSurgeon.surgeon$dispatch("218165131", new Object[]{this})).intValue() : this.currentTabWidth;
    }

    public final float getCurrentTranslateX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-443700657") ? ((Float) iSurgeon.surgeon$dispatch("-443700657", new Object[]{this})).floatValue() : this.currentTranslateX;
    }

    @Nullable
    public final kv1.l<SelectType, kotlin.l> getSwitchListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-480944708") ? (kv1.l) iSurgeon.surgeon$dispatch("-480944708", new Object[]{this}) : this.switchListener;
    }

    public final void init(@NotNull SelectType type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189824097")) {
            iSurgeon.surgeon$dispatch("1189824097", new Object[]{this, type});
            return;
        }
        kotlin.jvm.internal.i.f(type, "type");
        g0 g0Var = this.e;
        g0Var.e.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        this.currentTranslateX = BitmapDescriptorFactory.HUE_RED;
        this.currentTabWidth = g0Var.e.getWidth();
        e(type);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@Nullable Animator animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507539036")) {
            iSurgeon.surgeon$dispatch("507539036", new Object[]{this, animation});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@Nullable Animator animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965738579")) {
            iSurgeon.surgeon$dispatch("1965738579", new Object[]{this, animation});
        } else {
            e(this.a);
            setEnabled(true);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@Nullable Animator animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473852645")) {
            iSurgeon.surgeon$dispatch("-1473852645", new Object[]{this, animation});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@Nullable Animator animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139729644")) {
            iSurgeon.surgeon$dispatch("2139729644", new Object[]{this, animation});
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@Nullable ValueAnimator animation) {
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051636260")) {
            iSurgeon.surgeon$dispatch("2051636260", new Object[]{this, animation});
            return;
        }
        Object animatedValue = animation != null ? animation.getAnimatedValue() : null;
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        SelectType selectType = this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "214411660");
        float f2 = BitmapDescriptorFactory.HUE_RED;
        g0 g0Var = this.e;
        if (zSupport) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("214411660", new Object[]{this, selectType})).floatValue();
        } else {
            float scrollWith = getScrollWith();
            int i = a.a[selectType.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    fFloatValue = BitmapDescriptorFactory.HUE_RED;
                } else {
                    fFloatValue = (g0Var.d.getVisibility() != 0 ? 2 : 3) * (scrollWith / 4);
                }
            } else {
                fFloatValue = scrollWith / 4;
            }
        }
        int scrollWith2 = getScrollWith();
        int i2 = (a.a[this.a.ordinal()] != 2 && g0Var.d.getVisibility() == 0) ? scrollWith2 / 4 : scrollWith2 / 2;
        if (f != null) {
            float fFloatValue2 = f.floatValue() * (i2 - this.currentTabWidth);
            g0Var.e.getLayoutParams().width = (int) (this.currentTabWidth + fFloatValue2);
            g0Var.e.requestLayout();
            View view = g0Var.e;
            float f3 = this.currentTranslateX;
            float fFloatValue3 = (f.floatValue() * (fFloatValue - f3)) + f3;
            if (fFloatValue2 > BitmapDescriptorFactory.HUE_RED) {
                f2 = fFloatValue2 / 2;
            }
            view.setTranslationX(fFloatValue3 + f2);
        }
        int i3 = g0Var.e.getLayoutParams().width;
        g0Var.e.getTranslationX();
    }

    public final void setCurrentTabWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513657377")) {
            iSurgeon.surgeon$dispatch("-513657377", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.currentTabWidth = i;
        }
    }

    public final void setCurrentTranslateX(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673872459")) {
            iSurgeon.surgeon$dispatch("-1673872459", new Object[]{this, Float.valueOf(f)});
        } else {
            this.currentTranslateX = f;
        }
    }

    public final void setSwitchListener(@Nullable kv1.l<? super SelectType, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659320026")) {
            iSurgeon.surgeon$dispatch("1659320026", new Object[]{this, lVar});
        } else {
            this.switchListener = lVar;
        }
    }

    public final void setTitle(@Nullable String bonusTitle, @Nullable String cardTitle, @Nullable String padTitle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729699596")) {
            iSurgeon.surgeon$dispatch("-1729699596", new Object[]{this, bonusTitle, cardTitle, padTitle});
            return;
        }
        g0 g0Var = this.e;
        g0Var.b.setText(bonusTitle);
        g0Var.c.setText(cardTitle);
        if (padTitle == null || w.E(padTitle)) {
            g0Var.d.setVisibility(8);
        } else {
            g0Var.d.setVisibility(0);
            g0Var.d.setText(padTitle);
        }
    }

    public final void setType(@NotNull SelectType selectType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859547623")) {
            iSurgeon.surgeon$dispatch("1859547623", new Object[]{this, selectType});
            return;
        }
        kotlin.jvm.internal.i.f(selectType, "selectType");
        if (this.a != selectType) {
            this.a = selectType;
            this.e.e.post(new androidx.appcompat.widget.l(this, 4));
        }
    }

    public /* synthetic */ BonusAndCardTooBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BonusAndCardTooBar(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = SelectType.Bonus;
        this.selectTypeface = kotlin.f.b(new kv1.a<Typeface>() { // from class: com.aliexpress.w.library.widget.BonusAndCardTooBar$selectTypeface$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Typeface m30invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1474111595") ? (Typeface) iSurgeon.surgeon$dispatch("-1474111595", new Object[]{this}) : Typeface.create("sans-serif-medium", 1);
            }
        });
        this.unSelectTypeface = kotlin.f.b(new kv1.a<Typeface>() { // from class: com.aliexpress.w.library.widget.BonusAndCardTooBar$unSelectTypeface$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Typeface m32invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "331403644") ? (Typeface) iSurgeon.surgeon$dispatch("331403644", new Object[]{this}) : Typeface.create("sans-serif", 0);
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(this);
        valueAnimatorOfFloat.addListener(this);
        this.d = valueAnimatorOfFloat;
        g0 g0VarB = g0.b(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(g0VarB, "inflate(LayoutInflater.from(context), this, true)");
        this.e = g0VarB;
        this.selectColor = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.widget.BonusAndCardTooBar$selectColor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m29invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-928578166") ? (Integer) iSurgeon.surgeon$dispatch("-928578166", new Object[]{this}) : Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100710, (Resources.Theme) null));
            }
        });
        this.unSelectColor = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.widget.BonusAndCardTooBar$unSelectColor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m31invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-467519997") ? (Integer) iSurgeon.surgeon$dispatch("-467519997", new Object[]{this}) : Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100710, (Resources.Theme) null));
            }
        });
        g0VarB.b.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 2));
        g0VarB.d.setOnClickListener(new com.aliexpress.module.home.debug.k(this, 1));
        g0VarB.c.setOnClickListener(new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 3));
    }
}
