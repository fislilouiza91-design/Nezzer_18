package com.aliexpress.android.aesearch.common.searchbar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;
    public final int b;
    public final int c;

    @NotNull
    public final a d;

    @Nullable
    public Integer e;
    public int f;

    @Nullable
    public ValueAnimator g;

    @NotNull
    public final GradientDrawable h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CommonSearchBar$styleAnimator$2.AnonymousClass1 a;

        @NotNull
        public final CommonSearchBar$styleAnimator$2.AnonymousClass2 b;

        public a(@NotNull CommonSearchBar$styleAnimator$2.AnonymousClass1 anonymousClass1, @NotNull CommonSearchBar$styleAnimator$2.AnonymousClass2 anonymousClass2) {
            this.a = anonymousClass1;
            this.b = anonymousClass2;
        }

        @NotNull
        public final l<Integer, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1156816691") ? (l) iSurgeon.surgeon$dispatch("1156816691", new Object[]{this}) : this.b;
        }

        @NotNull
        public final l<SearchBoxStyle, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2131673704") ? (l) iSurgeon.surgeon$dispatch("2131673704", new Object[]{this}) : this.a;
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int b;
        public final /* synthetic */ SearchBoxStyle c;

        public b(int i, SearchBoxStyle searchBoxStyle) {
            this.b = i;
            this.c = searchBoxStyle;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2051394126")) {
                iSurgeon.surgeon$dispatch("2051394126", new Object[]{this, animator});
                return;
            }
            i.f(animator, "animation");
            g gVar = g.this;
            gVar.getClass();
            gVar.e = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1676297121")) {
                iSurgeon.surgeon$dispatch("1676297121", new Object[]{this, animator});
                return;
            }
            i.f(animator, "animation");
            g gVar = g.this;
            gVar.g = null;
            gVar.getClass();
            gVar.e = null;
            gVar.c(this.b);
            gVar.d.b().invoke(this.c);
        }
    }

    public g(@NotNull View view, int i, int i2, float f, int i3, @NotNull a aVar) {
        i.f(view, "container");
        this.a = view;
        this.b = i;
        this.c = i2;
        this.d = aVar;
        this.f = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(f);
        this.h = gradientDrawable;
    }

    public static void a(g gVar, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926657579")) {
            iSurgeon.surgeon$dispatch("1926657579", new Object[]{gVar, valueAnimator, valueAnimator2});
            return;
        }
        i.f(gVar, "this$0");
        if (!gVar.a.isAttachedToWindow()) {
            valueAnimator.cancel();
            return;
        }
        Object animatedValue = valueAnimator2.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        gVar.c(((Integer) animatedValue).intValue());
    }

    public final void b(int i, int i2, @NotNull SearchBoxStyle searchBoxStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861311322")) {
            iSurgeon.surgeon$dispatch("1861311322", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), searchBoxStyle});
            return;
        }
        i.f(searchBoxStyle, "targetStyle");
        d();
        int iB = kotlin.ranges.h.b(i, 0, CommonSearchBar.STROKE_ALPHA_OPAQUE);
        int iB2 = kotlin.ranges.h.b(i2, 0, CommonSearchBar.STROKE_ALPHA_OPAQUE);
        if (iB2 == iB) {
            g(iB, searchBoxStyle);
            return;
        }
        this.e = Integer.valueOf(iB);
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iB2, iB);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.setInterpolator(new h2.b());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.a(this.a, valueAnimatorOfInt, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new b(iB, searchBoxStyle));
        valueAnimatorOfInt.start();
        this.g = valueAnimatorOfInt;
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841854324")) {
            iSurgeon.surgeon$dispatch("-1841854324", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.f = i;
        this.d.a().invoke(Integer.valueOf(i));
        GradientDrawable gradientDrawable = this.h;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1651264118");
        int i2 = this.b;
        gradientDrawable.setStroke(this.c, zSupport ? ((Integer) iSurgeon2.surgeon$dispatch("1651264118", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i)})).intValue() : Color.argb(i, Color.red(i2), Color.green(i2), Color.blue(i2)));
        this.a.setBackground(gradientDrawable);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090286037")) {
            iSurgeon.surgeon$dispatch("1090286037", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g = null;
        this.e = null;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "593646955") ? ((Integer) iSurgeon.surgeon$dispatch("593646955", new Object[]{this})).intValue() : this.f;
    }

    @Nullable
    public final Integer f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-689761452") ? (Integer) iSurgeon.surgeon$dispatch("-689761452", new Object[]{this}) : this.e;
    }

    public final void g(int i, @NotNull SearchBoxStyle searchBoxStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942531217")) {
            iSurgeon.surgeon$dispatch("1942531217", new Object[]{this, Integer.valueOf(i), searchBoxStyle});
            return;
        }
        i.f(searchBoxStyle, "style");
        d();
        c(kotlin.ranges.h.b(i, 0, CommonSearchBar.STROKE_ALPHA_OPAQUE));
        this.d.b().invoke(searchBoxStyle);
    }
}
