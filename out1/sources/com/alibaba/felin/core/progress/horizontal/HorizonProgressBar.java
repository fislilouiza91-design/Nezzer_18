package com.alibaba.felin.core.progress.horizontal;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HorizonProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9890a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ColorStateList f9892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f9893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f9894d;
    }

    public HorizonProgressBar(Context context) {
        super(context);
        this.f9890a = new a();
        b(context, null, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public final void a(Drawable drawable, a aVar) {
        boolean z10 = aVar.f9891a;
        if (z10 || aVar.f9893c) {
            if (z10) {
                if (drawable instanceof m) {
                    ((m) drawable).setTintList(aVar.f9892b);
                } else {
                    drawable.setTintList(aVar.f9892b);
                }
            }
            if (aVar.f9893c) {
                if (drawable instanceof m) {
                    ((m) drawable).setTintMode(aVar.f9894d);
                } else {
                    drawable.setTintMode(aVar.f9894d);
                }
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
    }

    public final void b(Context context, AttributeSet attributeSet, int i10, int i11) {
        char c10;
        char c11;
        PorterDuff.Mode mode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.n2, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
        a aVar = this.f9890a;
        if (zHasValue) {
            aVar.f9892b = typedArrayObtainStyledAttributes.getColorStateList(0);
            aVar.f9891a = true;
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            int i12 = typedArrayObtainStyledAttributes.getInt(3, -1);
            if (i12 == 3) {
                mode = PorterDuff.Mode.SRC_OVER;
            } else if (i12 == 5) {
                mode = PorterDuff.Mode.SRC_IN;
            } else if (i12 != 9) {
                switch (i12) {
                    case JSONToken.LBRACKET /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                    default:
                        mode = null;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
            aVar.f9894d = mode;
            aVar.f9893c = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (isIndeterminate() || z10) {
            IndeterminateHorizontalProgressDrawable indeterminateHorizontalProgressDrawable = new IndeterminateHorizontalProgressDrawable(context);
            indeterminateHorizontalProgressDrawable.f9902l = true;
            IndeterminateHorizontalProgressDrawable.RectTransformX rectTransformX = new IndeterminateHorizontalProgressDrawable.RectTransformX(IndeterminateHorizontalProgressDrawable.f9898s);
            indeterminateHorizontalProgressDrawable.f9904n = rectTransformX;
            IndeterminateHorizontalProgressDrawable.RectTransformX rectTransformX2 = new IndeterminateHorizontalProgressDrawable.RectTransformX(IndeterminateHorizontalProgressDrawable.f9899t);
            indeterminateHorizontalProgressDrawable.f9905o = rectTransformX2;
            float f10 = context.getResources().getDisplayMetrics().density;
            indeterminateHorizontalProgressDrawable.f9900j = Math.round(3.2f * f10);
            indeterminateHorizontalProgressDrawable.f9901k = Math.round(f10 * 16.0f);
            indeterminateHorizontalProgressDrawable.f9903m = l.a(context);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rectTransformX, "translateX", (String) null, com.alibaba.felin.core.progress.horizontal.a.f9908a);
            c10 = 1;
            c11 = 0;
            objectAnimatorOfFloat.setDuration(2000L);
            objectAnimatorOfFloat.setInterpolator(e.f9918a);
            objectAnimatorOfFloat.setRepeatCount(-1);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(rectTransformX, (String) null, "scaleX", com.alibaba.felin.core.progress.horizontal.a.f9909b);
            objectAnimatorOfFloat2.setDuration(2000L);
            objectAnimatorOfFloat2.setInterpolator(d.f9917a);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(rectTransformX2, "translateX", (String) null, com.alibaba.felin.core.progress.horizontal.a.f9910c);
            objectAnimatorOfFloat3.setDuration(2000L);
            objectAnimatorOfFloat3.setInterpolator(g.f9920a);
            objectAnimatorOfFloat3.setRepeatCount(-1);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(rectTransformX2, (String) null, "scaleX", com.alibaba.felin.core.progress.horizontal.a.f9911d);
            objectAnimatorOfFloat4.setDuration(2000L);
            objectAnimatorOfFloat4.setInterpolator(f.f9919a);
            objectAnimatorOfFloat4.setRepeatCount(-1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            indeterminateHorizontalProgressDrawable.f9916i = new Animator[]{animatorSet, animatorSet2};
            setIndeterminateDrawable(indeterminateHorizontalProgressDrawable);
        } else {
            c10 = 1;
            c11 = 0;
        }
        if (!isIndeterminate() || z10) {
            k kVar = new k(context);
            k kVar2 = new k(context);
            k kVar3 = new k(context);
            Drawable[] drawableArr = new Drawable[3];
            drawableArr[c11] = kVar;
            drawableArr[c10] = kVar2;
            drawableArr[2] = kVar3;
            b bVar = new b(drawableArr);
            bVar.setId(0, R.id.background);
            bVar.f9913b = (k) bVar.getDrawable(0);
            bVar.setId(1, R.id.secondaryProgress);
            k kVar4 = (k) bVar.getDrawable(1);
            bVar.f9914c = kVar4;
            int iRound = Math.round(l.a(context) * 255.0f);
            bVar.f9912a = iRound;
            kVar4.setAlpha(iRound);
            if (kVar4.f9933k) {
                kVar4.f9933k = false;
                kVar4.invalidateSelf();
            }
            bVar.setId(2, R.id.progress);
            k kVar5 = (k) bVar.getDrawable(2);
            bVar.f9915d = kVar5;
            if (kVar5.f9933k) {
                kVar5.f9933k = false;
                kVar5.invalidateSelf();
            }
            setProgressDrawable(bVar);
        }
        setUseIntrinsicPadding(z11);
        setShowPathway(z12);
    }

    public Drawable getDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public ColorStateList getProgressTintList() {
        return this.f9890a.f9892b;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public PorterDuff.Mode getProgressTintMode() {
        return this.f9890a.f9894d;
    }

    public boolean getShowPathway() {
        Object drawable = getDrawable();
        if (drawable instanceof j) {
            return ((j) drawable).getShowTrack();
        }
        return false;
    }

    public boolean getUseIntrinsicPadding() {
        Object drawable = getDrawable();
        if (drawable instanceof h) {
            return ((h) drawable).getUseIntrinsicPadding();
        }
        throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        Drawable indeterminateDrawable;
        super.setIndeterminateDrawable(drawable);
        a aVar = this.f9890a;
        if (aVar != null) {
            if ((aVar.f9891a || aVar.f9893c) && (indeterminateDrawable = getIndeterminateDrawable()) != null) {
                a(indeterminateDrawable, aVar);
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        Drawable progressDrawable;
        super.setProgressDrawable(drawable);
        a aVar = this.f9890a;
        if (aVar != null) {
            if ((aVar.f9891a || aVar.f9893c) && (progressDrawable = getProgressDrawable()) != null) {
                a(progressDrawable, aVar);
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintList(@Nullable ColorStateList colorStateList) {
        Drawable indeterminateDrawable;
        a aVar = this.f9890a;
        aVar.f9892b = colorStateList;
        aVar.f9891a = true;
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            a(progressDrawable, aVar);
        }
        a aVar2 = this.f9890a;
        if ((aVar2.f9891a || aVar2.f9893c) && (indeterminateDrawable = getIndeterminateDrawable()) != null) {
            a(indeterminateDrawable, aVar2);
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintMode(@Nullable PorterDuff.Mode mode) {
        Drawable indeterminateDrawable;
        a aVar = this.f9890a;
        aVar.f9894d = mode;
        aVar.f9893c = true;
        boolean z10 = aVar.f9891a;
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            a(progressDrawable, aVar);
        }
        a aVar2 = this.f9890a;
        if ((aVar2.f9891a || aVar2.f9893c) && (indeterminateDrawable = getIndeterminateDrawable()) != null) {
            a(indeterminateDrawable, aVar2);
        }
    }

    public void setShowPathway(boolean z10) {
        Object drawable = getDrawable();
        if (drawable instanceof j) {
            ((j) drawable).setShowTrack(z10);
        } else if (z10) {
            throw new IllegalStateException("Drawable does not implement ShowTrackDrawable");
        }
    }

    public void setUseIntrinsicPadding(boolean z10) {
        Object drawable = getDrawable();
        if (!(drawable instanceof h)) {
            throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
        }
        ((h) drawable).setUseIntrinsicPadding(z10);
    }

    public HorizonProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9890a = new a();
        b(context, attributeSet, 0, 0);
    }

    public HorizonProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9890a = new a();
        b(context, attributeSet, i10, 0);
    }

    @TargetApi(JSONToken.SET)
    public HorizonProgressBar(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f9890a = new a();
        b(context, attributeSet, i10, i11);
    }
}
