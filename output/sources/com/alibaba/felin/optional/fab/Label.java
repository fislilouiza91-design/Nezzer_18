package com.alibaba.felin.optional.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Label extends TextView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final PorterDuffXfermode f12777r = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f12782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatingActionButton f12790m;
    GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Animation f12791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animation f12792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12793p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12794q;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Label label = Label.this;
            label.onActionDown();
            if (label.f12790m != null) {
                label.f12790m.onActionDown();
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Label label = Label.this;
            label.onActionUp();
            if (label.f12790m != null) {
                label.f12790m.onActionUp();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    public class b extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f12796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f12797b;

        public b() {
            Paint paint = new Paint(1);
            this.f12796a = paint;
            Paint paint2 = new Paint(1);
            this.f12797b = paint2;
            Label.this.setLayerType(1, null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Label.this.f12786i);
            paint2.setXfermode(Label.f12777r);
            if (Label.this.isInEditMode()) {
                return;
            }
            paint.setShadowLayer(Label.this.f12778a, Label.this.f12779b, Label.this.f12780c, Label.this.f12781d);
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Label label = Label.this;
            RectF rectF = new RectF(Math.abs(label.f12779b) + label.f12778a, Math.abs(label.f12780c) + label.f12778a, label.f12784g, label.f12785h);
            canvas.drawRoundRect(rectF, label.f12789l, label.f12789l, this.f12796a);
            canvas.drawRoundRect(rectF, label.f12789l, label.f12789l, this.f12797b);
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i12) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public Label(Context context) {
        super(context);
        this.f12783f = true;
        this.f12794q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }

    @TargetApi(21)
    private void setBackgroundCompat(Drawable drawable) {
        setBackground(drawable);
    }

    private void setShadow(FloatingActionButton floatingActionButton) {
        this.f12781d = floatingActionButton.getShadowColor();
        this.f12778a = floatingActionButton.getShadowRadius();
        this.f12779b = floatingActionButton.getShadowXOffset();
        this.f12780c = floatingActionButton.getShadowYOffset();
        this.f12783f = floatingActionButton.hasShadow();
    }

    @TargetApi(21)
    public final RippleDrawable a() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, b(this.f12787j));
        stateListDrawable.addState(new int[0], b(this.f12786i));
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f12788k}), stateListDrawable, null);
        setOutlineProvider(new c());
        setClipToOutline(true);
        this.f12782e = rippleDrawable;
        return rippleDrawable;
    }

    public final ShapeDrawable b(int i12) {
        float f12 = this.f12789l;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f12, f12, f12, f12, f12, f12, f12, f12}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public int calculateShadowHeight() {
        if (!this.f12783f) {
            return 0;
        }
        return Math.abs(this.f12780c) + this.f12778a;
    }

    public int calculateShadowWidth() {
        if (!this.f12783f) {
            return 0;
        }
        return Math.abs(this.f12779b) + this.f12778a;
    }

    public void hide(boolean z12) {
        if (z12 && this.f12792o != null) {
            this.f12791n.cancel();
            startAnimation(this.f12792o);
        }
        setVisibility(4);
    }

    public boolean isHandleVisibilityChanges() {
        return this.f12794q;
    }

    @TargetApi(21)
    public void onActionDown() {
        if (this.f12793p) {
            this.f12782e = getBackground();
        }
        Drawable drawable = this.f12782e;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_pressed});
        } else if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            rippleDrawable.setVisible(true, true);
        }
        setPressed(true);
    }

    @TargetApi(21)
    public void onActionUp() {
        if (this.f12793p) {
            this.f12782e = getBackground();
        }
        Drawable drawable = this.f12782e;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[0]);
        } else if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            rippleDrawable.setState(new int[0]);
            rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            rippleDrawable.setVisible(true, true);
        }
        setPressed(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        if (this.f12784g == 0) {
            this.f12784g = getMeasuredWidth();
        }
        int iCalculateShadowWidth = calculateShadowWidth() + getMeasuredWidth();
        if (this.f12785h == 0) {
            this.f12785h = getMeasuredHeight();
        }
        setMeasuredDimension(iCalculateShadowWidth, calculateShadowHeight() + getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        FloatingActionButton floatingActionButton = this.f12790m;
        if (floatingActionButton == null || floatingActionButton.getOnClickListener() == null || !this.f12790m.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            onActionUp();
            this.f12790m.onActionUp();
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setColors(int i12, int i13, int i14) {
        this.f12786i = i12;
        this.f12787j = i13;
        this.f12788k = i14;
    }

    public void setCornerRadius(int i12) {
        this.f12789l = i12;
    }

    public void setFab(FloatingActionButton floatingActionButton) {
        this.f12790m = floatingActionButton;
        setShadow(floatingActionButton);
    }

    public void setHandleVisibilityChanges(boolean z12) {
        this.f12794q = z12;
    }

    public void setHideAnimation(Animation animation) {
        this.f12792o = animation;
    }

    public void setShowAnimation(Animation animation) {
        this.f12791n = animation;
    }

    public void setShowShadow(boolean z12) {
        this.f12783f = z12;
    }

    public void setUsingStyle(boolean z12) {
        this.f12793p = z12;
    }

    public void show(boolean z12) {
        if (z12 && this.f12791n != null) {
            this.f12792o.cancel();
            startAnimation(this.f12791n);
        }
        setVisibility(0);
    }

    public void updateBackground() {
        LayerDrawable layerDrawable;
        if (this.f12783f) {
            layerDrawable = new LayerDrawable(new Drawable[]{new b(), a()});
            layerDrawable.setLayerInset(1, Math.abs(this.f12779b) + this.f12778a, Math.abs(this.f12780c) + this.f12778a, Math.abs(this.f12779b) + this.f12778a, Math.abs(this.f12780c) + this.f12778a);
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{a()});
        }
        setBackgroundCompat(layerDrawable);
    }

    public Label(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12783f = true;
        this.f12794q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }

    public Label(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12783f = true;
        this.f12794q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }
}
