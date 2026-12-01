package com.aliexpress.android.aesearch.common.searchbar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final CommonSearchBar$shadingTextAnimator$2.AnonymousClass1 b;

    @Nullable
    public AnimatorSet c;
    public long d;

    public static final class a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;
        public final /* synthetic */ h b;

        public a(long j, h hVar) {
            this.a = j;
            this.b = hVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86541253")) {
                iSurgeon.surgeon$dispatch("-86541253", new Object[]{this, animator});
                return;
            }
            i.f(animator, "animation");
            h hVar = this.b;
            if (this.a != hVar.d) {
                return;
            }
            hVar.c = null;
            hVar.a.setAlpha(1.0f);
            hVar.a.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;
        public final /* synthetic */ h b;
        public final /* synthetic */ String c;
        public final /* synthetic */ float d;

        public b(long j, h hVar, String str, float f) {
            this.a = j;
            this.b = hVar;
            this.c = str;
            this.d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "664211710")) {
                iSurgeon.surgeon$dispatch("664211710", new Object[]{this, animator});
                return;
            }
            i.f(animator, "animation");
            h hVar = this.b;
            if (this.a != hVar.d) {
                return;
            }
            hVar.a(this.c);
            hVar.a.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            hVar.a.setTranslationY(this.d);
        }
    }

    public h(@NotNull TextView textView, @NotNull CommonSearchBar$shadingTextAnimator$2.AnonymousClass1 anonymousClass1) {
        this.a = textView;
        this.b = anonymousClass1;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634177748")) {
            iSurgeon.surgeon$dispatch("-1634177748", new Object[]{this, str});
        } else {
            this.a.setText(str);
            invoke(str);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445730739")) {
            iSurgeon.surgeon$dispatch("445730739", new Object[]{this});
            return;
        }
        this.d++;
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.c = null;
        TextView textView = this.a;
        textView.setAlpha(1.0f);
        textView.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }

    public final void c(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152332602")) {
            iSurgeon.surgeon$dispatch("-1152332602", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        b();
        if (z) {
            TextView textView = this.a;
            if (!str.equals(textView.getText().toString()) && textView.isAttachedToWindow()) {
                long j = this.d + 1;
                this.d = j;
                float f = 12.0f * textView.getResources().getDisplayMetrics().density;
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(new h2.b());
                Property property2 = View.TRANSLATION_Y;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, -f);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(new h2.b());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.addListener(new b(j, this, str, f));
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(new h2.b());
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setInterpolator(new h2.b());
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(animatorSet, animatorSet2);
                animatorSet3.addListener(new a(j, this));
                animatorSet3.start();
                this.c = animatorSet3;
                return;
            }
        }
        a(str);
    }
}
