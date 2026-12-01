package com.etao.feimagesearch.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IntelliLoadingView extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f42112d = p.b(145.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f42113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f42114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f42115c;

    public IntelliLoadingView(@NonNull Context context) {
        this(context, null);
    }

    public void setText(String str) {
        this.f42115c.setText(str);
        setVisibility(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.7f, 0.2f);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.4f, 1.0f, 1.4f, 1, 0.5f, 1, 0.5f);
        alphaAnimation.setDuration(300L);
        scaleAnimation.setDuration(300L);
        alphaAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new LinearInterpolator());
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setDuration(1000L);
        this.f42113a.startAnimation(animationSet);
    }

    public IntelliLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IntelliLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        View view = new View(context);
        this.f42113a = view;
        int i13 = f42112d;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i13, i13);
        layoutParams.gravity = 17;
        view.setAlpha(0.45f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-16777216);
        view.setBackgroundDrawable(gradientDrawable);
        addView(view, layoutParams);
        View view2 = new View(context);
        this.f42114b = view2;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i13, i13);
        layoutParams2.gravity = 17;
        view2.setAlpha(0.45f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-16777216);
        view2.setBackgroundDrawable(gradientDrawable2);
        addView(view2, layoutParams2);
        TextView textView = new TextView(context);
        this.f42115c = textView;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i13, i13);
        layoutParams3.gravity = 17;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setMaxLines(2);
        addView(textView, layoutParams3);
        setVisibility(4);
    }
}
