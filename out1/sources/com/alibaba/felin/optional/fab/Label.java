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
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Label extends TextView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final PorterDuffXfermode f10668r = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f10673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatingActionButton f10681m;
    GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Animation f10682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animation f10683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10684p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10685q;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Label label = Label.this;
            label.onActionDown();
            if (label.f10681m != null) {
                label.f10681m.onActionDown();
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Label label = Label.this;
            label.onActionUp();
            if (label.f10681m != null) {
                label.f10681m.onActionUp();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    public class b extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f10687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f10688b;

        public b() {
            Paint paint = new Paint(1);
            this.f10687a = paint;
            Paint paint2 = new Paint(1);
            this.f10688b = paint2;
            Label.this.setLayerType(1, null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Label.this.f10677i);
            paint2.setXfermode(Label.f10668r);
            if (Label.this.isInEditMode()) {
                return;
            }
            paint.setShadowLayer(Label.this.f10669a, Label.this.f10670b, Label.this.f10671c, Label.this.f10672d);
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Label label = Label.this;
            RectF rectF = new RectF(Math.abs(label.f10670b) + label.f10669a, Math.abs(label.f10671c) + label.f10669a, label.f10675g, label.f10676h);
            canvas.drawRoundRect(rectF, label.f10680l, label.f10680l, this.f10687a);
            canvas.drawRoundRect(rectF, label.f10680l, label.f10680l, this.f10688b);
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public Label(Context context) {
        super(context);
        this.f10674f = true;
        this.f10685q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }

    @TargetApi(JSONToken.SET)
    private void setBackgroundCompat(Drawable drawable) {
        setBackground(drawable);
    }

    private void setShadow(FloatingActionButton floatingActionButton) {
        this.f10672d = floatingActionButton.getShadowColor();
        this.f10669a = floatingActionButton.getShadowRadius();
        this.f10670b = floatingActionButton.getShadowXOffset();
        this.f10671c = floatingActionButton.getShadowYOffset();
        this.f10674f = floatingActionButton.hasShadow();
    }

    @TargetApi(JSONToken.SET)
    public final RippleDrawable a() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, b(this.f10678j));
        stateListDrawable.addState(new int[0], b(this.f10677i));
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f10679k}), stateListDrawable, null);
        setOutlineProvider(new c());
        setClipToOutline(true);
        this.f10673e = rippleDrawable;
        return rippleDrawable;
    }

    public final ShapeDrawable b(int i10) {
        float f10 = this.f10680l;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i10);
        return shapeDrawable;
    }

    public int calculateShadowHeight() {
        if (!this.f10674f) {
            return 0;
        }
        return Math.abs(this.f10671c) + this.f10669a;
    }

    public int calculateShadowWidth() {
        if (!this.f10674f) {
            return 0;
        }
        return Math.abs(this.f10670b) + this.f10669a;
    }

    public void hide(boolean z10) {
        if (z10 && this.f10683o != null) {
            this.f10682n.cancel();
            startAnimation(this.f10683o);
        }
        setVisibility(4);
    }

    public boolean isHandleVisibilityChanges() {
        return this.f10685q;
    }

    @TargetApi(JSONToken.SET)
    public void onActionDown() {
        if (this.f10684p) {
            this.f10673e = getBackground();
        }
        Drawable drawable = this.f10673e;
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

    @TargetApi(JSONToken.SET)
    public void onActionUp() {
        if (this.f10684p) {
            this.f10673e = getBackground();
        }
        Drawable drawable = this.f10673e;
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
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f10675g == 0) {
            this.f10675g = getMeasuredWidth();
        }
        int iCalculateShadowWidth = calculateShadowWidth() + getMeasuredWidth();
        if (this.f10676h == 0) {
            this.f10676h = getMeasuredHeight();
        }
        setMeasuredDimension(iCalculateShadowWidth, calculateShadowHeight() + getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        FloatingActionButton floatingActionButton = this.f10681m;
        if (floatingActionButton == null || floatingActionButton.getOnClickListener() == null || !this.f10681m.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            onActionUp();
            this.f10681m.onActionUp();
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setColors(int i10, int i11, int i12) {
        this.f10677i = i10;
        this.f10678j = i11;
        this.f10679k = i12;
    }

    public void setCornerRadius(int i10) {
        this.f10680l = i10;
    }

    public void setFab(FloatingActionButton floatingActionButton) {
        this.f10681m = floatingActionButton;
        setShadow(floatingActionButton);
    }

    public void setHandleVisibilityChanges(boolean z10) {
        this.f10685q = z10;
    }

    public void setHideAnimation(Animation animation) {
        this.f10683o = animation;
    }

    public void setShowAnimation(Animation animation) {
        this.f10682n = animation;
    }

    public void setShowShadow(boolean z10) {
        this.f10674f = z10;
    }

    public void setUsingStyle(boolean z10) {
        this.f10684p = z10;
    }

    public void show(boolean z10) {
        if (z10 && this.f10682n != null) {
            this.f10683o.cancel();
            startAnimation(this.f10682n);
        }
        setVisibility(0);
    }

    public void updateBackground() {
        LayerDrawable layerDrawable;
        if (this.f10674f) {
            layerDrawable = new LayerDrawable(new Drawable[]{new b(), a()});
            layerDrawable.setLayerInset(1, Math.abs(this.f10670b) + this.f10669a, Math.abs(this.f10671c) + this.f10669a, Math.abs(this.f10670b) + this.f10669a, Math.abs(this.f10671c) + this.f10669a);
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{a()});
        }
        setBackgroundCompat(layerDrawable);
    }

    public Label(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10674f = true;
        this.f10685q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }

    public Label(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10674f = true;
        this.f10685q = true;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
    }
}
