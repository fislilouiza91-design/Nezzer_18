package com.alibaba.felin.core.wishbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.app.d;
import gj.b;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WishButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final DecelerateInterpolator f10356m = new DecelerateInterpolator();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AccelerateDecelerateInterpolator f10357n = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final OvershootInterpolator f10358o = new OvershootInterpolator(4.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f10359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DotsView f10360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CircleView f10361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public gj.a f10362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnimatorSet f10368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f10369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f10370l;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            WishButton wishButton = WishButton.this;
            wishButton.f10361c.setInnerCircleRadiusProgress(0.0f);
            wishButton.f10361c.setOuterCircleRadiusProgress(0.0f);
            wishButton.f10360b.setCurrentProgress(0.0f);
            wishButton.f10359a.setScaleX(1.0f);
            wishButton.f10359a.setScaleY(1.0f);
        }
    }

    public WishButton(Context context) {
        this(context, null);
    }

    public static gj.a a(int i10) {
        for (gj.a aVar : bl1.a.a()) {
            if (aVar.f13625c == i10) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public final void b() {
        int i10 = this.f10364f;
        if (i10 != 0) {
            DotsView dotsView = this.f10360b;
            float f10 = this.f10365g;
            dotsView.setSize((int) (i10 * f10), (int) (i10 * f10));
            CircleView circleView = this.f10361c;
            int i11 = this.f10364f;
            circleView.setSize((int) (((double) i11) * 1.5d), (int) (((double) i11) * 1.5d));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DotsView dotsView = this.f10360b;
        CircleView circleView = this.f10361c;
        ImageView imageView = this.f10359a;
        if (this.f10367i) {
            boolean z10 = this.f10366h;
            this.f10366h = !z10;
            imageView.setImageDrawable(!z10 ? this.f10369k : this.f10370l);
            AnimatorSet animatorSet = this.f10368j;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f10366h) {
                imageView.animate().cancel();
                imageView.setScaleX(0.0f);
                imageView.setScaleY(0.0f);
                circleView.setInnerCircleRadiusProgress(0.0f);
                circleView.setOuterCircleRadiusProgress(0.0f);
                dotsView.setCurrentProgress(0.0f);
                this.f10368j = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(circleView, CircleView.OUTER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                DecelerateInterpolator decelerateInterpolator = f10356m;
                objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(circleView, CircleView.INNER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setStartDelay(200L);
                objectAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) ImageView.SCALE_Y, 0.2f, 1.0f);
                objectAnimatorOfFloat3.setDuration(350L);
                objectAnimatorOfFloat3.setStartDelay(250L);
                OvershootInterpolator overshootInterpolator = f10358o;
                objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) ImageView.SCALE_X, 0.2f, 1.0f);
                objectAnimatorOfFloat4.setDuration(350L);
                objectAnimatorOfFloat4.setStartDelay(250L);
                objectAnimatorOfFloat4.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(dotsView, DotsView.DOTS_PROGRESS, 0.0f, 1.0f);
                objectAnimatorOfFloat5.setDuration(900L);
                objectAnimatorOfFloat5.setStartDelay(50L);
                objectAnimatorOfFloat5.setInterpolator(f10357n);
                this.f10368j.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                this.f10368j.addListener(new a());
                this.f10368j.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f10367i) {
            return true;
        }
        int action = motionEvent.getAction();
        DecelerateInterpolator decelerateInterpolator = f10356m;
        if (action != 0) {
            boolean z10 = false;
            if (action == 1) {
                this.f10359a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(decelerateInterpolator);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                }
            } else if (action == 2) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (x10 > 0.0f && x10 < getWidth() && y10 > 0.0f && y10 < getHeight()) {
                    z10 = true;
                }
                if (isPressed() != z10) {
                    setPressed(z10);
                }
            }
        } else {
            this.f10359a.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(decelerateInterpolator);
            setPressed(true);
        }
        return true;
    }

    public void setAnimationScaleFactor(float f10) {
        this.f10365g = f10;
        b();
    }

    public void setCircleEndColorRes(@ColorRes int i10) {
        this.f10361c.setEndColor(ContextCompat.b(getContext(), i10));
    }

    public void setCircleStartColorRes(@ColorRes int i10) {
        this.f10361c.setStartColor(ContextCompat.b(getContext(), i10));
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.f10367i = z10;
    }

    public void setExplodingDotColorsRes(@ColorRes int i10, @ColorRes int i11) {
        this.f10360b.setColors(ContextCompat.b(getContext(), i10), ContextCompat.b(getContext(), i11));
    }

    public void setIcon(int i10) {
        gj.a aVarA = a(i10);
        this.f10362d = aVarA;
        setLikeDrawableRes(aVarA.f13623a);
        setUnlikeDrawableRes(this.f10362d.f13624b);
    }

    public void setIconSizeDp(int i10) {
        setIconSizePx((int) o.b(getContext(), 1, i10));
    }

    public void setIconSizePx(int i10) {
        this.f10364f = i10;
        b();
        this.f10370l = bl1.a.c(getContext(), this.f10370l, i10, i10);
        this.f10369k = bl1.a.c(getContext(), this.f10369k, i10, i10);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f10369k = drawable;
        if (this.f10364f != 0) {
            Context context = getContext();
            int i10 = this.f10364f;
            this.f10369k = bl1.a.c(context, drawable, i10, i10);
        }
    }

    public void setLikeDrawableRes(@DrawableRes int i10) {
        this.f10369k = ContextCompat.c.b(getContext(), i10);
        if (this.f10364f != 0) {
            Context context = getContext();
            Drawable drawable = this.f10369k;
            int i11 = this.f10364f;
            this.f10369k = bl1.a.c(context, drawable, i11, i11);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.f10366h = true;
            this.f10359a.setImageDrawable(this.f10369k);
        } else {
            this.f10366h = false;
            this.f10359a.setImageDrawable(this.f10370l);
        }
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f10370l = drawable;
        if (this.f10364f != 0) {
            Context context = getContext();
            int i10 = this.f10364f;
            this.f10370l = bl1.a.c(context, drawable, i10, i10);
        }
        this.f10359a.setImageDrawable(drawable);
    }

    public void setUnlikeDrawableRes(@DrawableRes int i10) {
        this.f10370l = ContextCompat.c.b(getContext(), i10);
        if (this.f10364f != 0) {
            Context context = getContext();
            Drawable drawable = this.f10370l;
            int i11 = this.f10364f;
            this.f10370l = bl1.a.c(context, drawable, i11, i11);
        }
        this.f10359a.setImageDrawable(this.f10370l);
    }

    public WishButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WishButton(Context context, AttributeSet attributeSet, int i10) {
        gj.a aVar;
        String str;
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131561005, (ViewGroup) this, true);
        this.f10359a = (ImageView) findViewById(2131363849);
        this.f10360b = (DotsView) findViewById(2131363158);
        this.f10361c = (CircleView) findViewById(2131362769);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.c4, i10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
        this.f10364f = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f10364f = 40;
        }
        String string = typedArrayObtainStyledAttributes.getString(7);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(8);
        this.f10369k = drawable;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(10);
        this.f10370l = drawable2;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            Iterator it = bl1.a.a().iterator();
            do {
                if (it.hasNext()) {
                    aVar = (gj.a) it.next();
                    int i11 = aVar.f13625c;
                    if (i11 == 0) {
                        str = "heart";
                    } else if (i11 != 1) {
                        str = CodeInputView.EMPTY_TEXT;
                    } else {
                        str = "thumb";
                    }
                } else {
                    throw new IllegalArgumentException("Correct icon type not specified.");
                }
            } while (!str.toLowerCase().equals(string.toLowerCase()));
            this.f10362d = aVar;
        }
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        if (color != 0) {
            this.f10361c.setStartColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (color2 != 0) {
            this.f10361c.setEndColor(color2);
        }
        this.f10363e = typedArrayObtainStyledAttributes.getColor(3, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(4, 0);
        int i12 = this.f10363e;
        if (i12 != 0 && color3 != 0) {
            this.f10360b.setColors(i12, color3);
        }
        if (this.f10369k == null && this.f10370l == null) {
            gj.a aVar2 = this.f10362d;
            if (aVar2 != null) {
                setLikeDrawableRes(aVar2.f13623a);
                setUnlikeDrawableRes(this.f10362d.f13624b);
            } else {
                gj.a aVarA = a(0);
                this.f10362d = aVarA;
                setLikeDrawableRes(aVarA.f13623a);
                setUnlikeDrawableRes(this.f10362d.f13624b);
            }
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(5, true));
        Boolean boolValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(9, false));
        setAnimationScaleFactor(typedArrayObtainStyledAttributes.getFloat(0, 3.0f));
        setLiked(boolValueOf);
        setOnClickListener(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setOnLikeListener(b bVar) {
    }
}
