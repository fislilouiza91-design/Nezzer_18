package com.alibaba.felin.optional.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FloatingActionButton extends ImageButton {
    public static final PorterDuffXfermode O = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    public static final int SIZE_MINI = 1;
    public static final int SIZE_NORMAL = 0;
    public float A;
    public long B;
    public double C;
    public boolean D;
    public final int E;
    public float F;
    public float G;
    public float H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f10574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Animation f10576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Animation f10577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnClickListener f10579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RippleDrawable f10580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10582m;
    int mFabSize;
    GestureDetector mGestureDetector;
    int mShadowColor;
    int mShadowRadius;
    int mShadowXOffset;
    int mShadowYOffset;
    boolean mShowShadow;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10583n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10584o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10585p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10589t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10590u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RectF f10591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f10592w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f10593x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10594y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10595z;

    public static class ProgressSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<ProgressSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f10596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10600e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f10602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f10603h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f10604i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f10605j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f10606k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f10607l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f10608m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f10609n;

        public static class a implements Parcelable.Creator<ProgressSavedState> {
            @Override // android.os.Parcelable.Creator
            public final ProgressSavedState createFromParcel(Parcel parcel) {
                ProgressSavedState progressSavedState = new ProgressSavedState(parcel);
                progressSavedState.f10596a = parcel.readFloat();
                progressSavedState.f10597b = parcel.readFloat();
                progressSavedState.f10603h = parcel.readInt() != 0;
                progressSavedState.f10598c = parcel.readFloat();
                progressSavedState.f10599d = parcel.readInt();
                progressSavedState.f10600e = parcel.readInt();
                progressSavedState.f10601f = parcel.readInt();
                progressSavedState.f10602g = parcel.readInt();
                progressSavedState.f10604i = parcel.readInt() != 0;
                progressSavedState.f10605j = parcel.readInt() != 0;
                progressSavedState.f10606k = parcel.readInt() != 0;
                progressSavedState.f10607l = parcel.readInt() != 0;
                progressSavedState.f10608m = parcel.readInt() != 0;
                progressSavedState.f10609n = parcel.readInt() != 0;
                return progressSavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final ProgressSavedState[] newArray(int i10) {
                return new ProgressSavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f10596a);
            parcel.writeFloat(this.f10597b);
            parcel.writeInt(this.f10603h ? 1 : 0);
            parcel.writeFloat(this.f10598c);
            parcel.writeInt(this.f10599d);
            parcel.writeInt(this.f10600e);
            parcel.writeInt(this.f10601f);
            parcel.writeInt(this.f10602g);
            parcel.writeInt(this.f10604i ? 1 : 0);
            parcel.writeInt(this.f10605j ? 1 : 0);
            parcel.writeInt(this.f10606k ? 1 : 0);
            parcel.writeInt(this.f10607l ? 1 : 0);
            parcel.writeInt(this.f10608m ? 1 : 0);
            parcel.writeInt(this.f10609n ? 1 : 0);
        }
    }

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            Label label = (Label) floatingActionButton.getTag(2131363344);
            if (label != null) {
                label.onActionDown();
            }
            floatingActionButton.onActionDown();
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            Label label = (Label) floatingActionButton.getTag(2131363344);
            if (label != null) {
                label.onActionUp();
            }
            floatingActionButton.onActionUp();
            return super.onSingleTapUp(motionEvent);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            if (floatingActionButton.f10579j != null) {
                floatingActionButton.f10579j.onClick(floatingActionButton);
            }
        }
    }

    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setVisibility(8);
            floatingActionButton.getHideAnimation().setAnimationListener(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class d extends ShapeDrawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10614b;

        public d(OvalShape ovalShape) {
            int iAbs;
            super(ovalShape);
            int iAbs2 = 0;
            if (FloatingActionButton.this.hasShadow()) {
                iAbs = Math.abs(FloatingActionButton.this.mShadowXOffset) + FloatingActionButton.this.mShadowRadius;
            } else {
                iAbs = 0;
            }
            this.f10613a = iAbs;
            if (FloatingActionButton.this.hasShadow()) {
                iAbs2 = Math.abs(FloatingActionButton.this.mShadowYOffset) + FloatingActionButton.this.mShadowRadius;
            }
            this.f10614b = iAbs2;
            if (FloatingActionButton.this.f10583n) {
                this.f10613a = FloatingActionButton.this.f10584o + iAbs;
                this.f10614b = FloatingActionButton.this.f10584o + iAbs2;
            }
        }

        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            int iB = floatingActionButton.b();
            int i10 = this.f10613a;
            int iA = floatingActionButton.a();
            int i11 = this.f10614b;
            setBounds(i10, i11, iB - i10, iA - i11);
            super.draw(canvas);
        }
    }

    public class e extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f10616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f10617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f10618c;

        public e() {
            Paint paint = new Paint(1);
            this.f10616a = paint;
            Paint paint2 = new Paint(1);
            this.f10617b = paint2;
            FloatingActionButton.this.setLayerType(1, null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(FloatingActionButton.this.f10570a);
            paint2.setXfermode(FloatingActionButton.O);
            if (!FloatingActionButton.this.isInEditMode()) {
                paint.setShadowLayer(FloatingActionButton.this.mShadowRadius, FloatingActionButton.this.mShadowXOffset, FloatingActionButton.this.mShadowYOffset, FloatingActionButton.this.mShadowColor);
            }
            this.f10618c = FloatingActionButton.this.getCircleSize() / 2;
            if (FloatingActionButton.this.f10583n && FloatingActionButton.this.N) {
                this.f10618c += FloatingActionButton.this.f10584o;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            canvas.drawCircle(FloatingActionButton.access$900(floatingActionButton), FloatingActionButton.access$1000(floatingActionButton), this.f10618c, this.f10616a);
            canvas.drawCircle(FloatingActionButton.access$900(floatingActionButton), FloatingActionButton.access$1000(floatingActionButton), this.f10618c, this.f10617b);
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

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public static float access$1000(FloatingActionButton floatingActionButton) {
        return floatingActionButton.getMeasuredHeight() / 2;
    }

    public static float access$900(FloatingActionButton floatingActionButton) {
        return floatingActionButton.getMeasuredWidth() / 2;
    }

    private int getShadowX() {
        return Math.abs(this.mShadowXOffset) + this.mShadowRadius;
    }

    private int getShadowY() {
        return Math.abs(this.mShadowYOffset) + this.mShadowRadius;
    }

    @TargetApi(16)
    private void setBackgroundCompat(Drawable drawable) {
        setBackground(drawable);
    }

    public final int a() {
        int iCalculateShadowHeight = calculateShadowHeight() + getCircleSize();
        return this.f10583n ? (this.f10584o * 2) + iCalculateShadowHeight : iCalculateShadowHeight;
    }

    public final int b() {
        int iCalculateShadowWidth = calculateShadowWidth() + getCircleSize();
        return this.f10583n ? (this.f10584o * 2) + iCalculateShadowWidth : iCalculateShadowWidth;
    }

    public final d c(int i10) {
        d dVar = new d(new OvalShape());
        dVar.getPaint().setColor(i10);
        return dVar;
    }

    public int calculateShadowHeight() {
        if (hasShadow()) {
            return getShadowY() * 2;
        }
        return 0;
    }

    public int calculateShadowWidth() {
        if (hasShadow()) {
            return getShadowX() * 2;
        }
        return 0;
    }

    @TargetApi(JSONToken.SET)
    public final RippleDrawable d() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, c(this.f10572c));
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, c(this.f10571b));
        stateListDrawable.addState(new int[0], c(this.f10570a));
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f10573d}), stateListDrawable, null);
        setOutlineProvider(new com.alibaba.felin.optional.fab.a());
        setClipToOutline(true);
        this.f10580k = rippleDrawable;
        return rippleDrawable;
    }

    public final void e(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.e1, i10, 0);
        this.f10570a = typedArrayObtainStyledAttributes.getColor(9, -2473162);
        this.f10571b = typedArrayObtainStyledAttributes.getColor(10, -1617853);
        this.f10572c = typedArrayObtainStyledAttributes.getColor(8, -5592406);
        this.f10573d = typedArrayObtainStyledAttributes.getColor(11, -1711276033);
        this.mShowShadow = typedArrayObtainStyledAttributes.getBoolean(26, true);
        this.mShadowColor = typedArrayObtainStyledAttributes.getColor(21, 1711276032);
        this.mShadowRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.mShadowRadius);
        this.mShadowXOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.mShadowXOffset);
        this.mShadowYOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.mShadowYOffset);
        this.mFabSize = typedArrayObtainStyledAttributes.getInt(27, 0);
        this.f10578i = typedArrayObtainStyledAttributes.getString(14);
        this.K = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.f10585p = typedArrayObtainStyledAttributes.getColor(17, -16738680);
        this.f10586q = typedArrayObtainStyledAttributes.getColor(16, 1291845632);
        this.M = typedArrayObtainStyledAttributes.getInt(19, this.M);
        this.N = typedArrayObtainStyledAttributes.getBoolean(20, true);
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            this.I = typedArrayObtainStyledAttributes.getInt(15, 0);
            this.L = true;
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, 0);
            if (isInEditMode()) {
                setElevation(dimensionPixelOffset);
            } else {
                setElevationCompat(dimensionPixelOffset);
            }
        }
        this.f10576g = AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(25, 2130772050));
        this.f10577h = AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(13, 2130772049));
        typedArrayObtainStyledAttributes.recycle();
        if (isInEditMode()) {
            if (this.K) {
                setIndeterminate(true);
            } else if (this.L) {
                f();
                setProgress(this.I, false);
            }
        }
        setClickable(true);
    }

    public final void f() {
        if (this.f10590u) {
            return;
        }
        if (this.f10588s == -1.0f) {
            this.f10588s = getX();
        }
        if (this.f10589t == -1.0f) {
            this.f10589t = getY();
        }
        this.f10590u = true;
    }

    public final void g() {
        int shadowX = hasShadow() ? getShadowX() : 0;
        int shadowY = hasShadow() ? getShadowY() : 0;
        int i10 = this.f10584o;
        this.f10591v = new RectF((i10 / 2) + shadowX, (i10 / 2) + shadowY, (b() - shadowX) - (this.f10584o / 2), (a() - shadowY) - (this.f10584o / 2));
    }

    public int getButtonSize() {
        return this.mFabSize;
    }

    public int getCircleSize() {
        return getResources().getDimensionPixelSize(this.mFabSize == 0 ? 2131165654 : 2131165653);
    }

    public int getColorDisabled() {
        return this.f10572c;
    }

    public int getColorNormal() {
        return this.f10570a;
    }

    public int getColorPressed() {
        return this.f10571b;
    }

    public int getColorRipple() {
        return this.f10573d;
    }

    public Animation getHideAnimation() {
        return this.f10577h;
    }

    public Drawable getIconDrawable() {
        Drawable drawable = this.f10574e;
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    public String getLabelText() {
        return this.f10578i;
    }

    public Label getLabelView() {
        return (Label) getTag(2131363344);
    }

    public int getLabelVisibility() {
        Label labelView = getLabelView();
        if (labelView != null) {
            return labelView.getVisibility();
        }
        return -1;
    }

    public synchronized int getMax() {
        return this.M;
    }

    public View.OnClickListener getOnClickListener() {
        return this.f10579j;
    }

    public synchronized int getProgress() {
        return this.f10594y ? 0 : this.I;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public int getShadowRadius() {
        return this.mShadowRadius;
    }

    public int getShadowXOffset() {
        return this.mShadowXOffset;
    }

    public int getShadowYOffset() {
        return this.mShadowYOffset;
    }

    public Animation getShowAnimation() {
        return this.f10576g;
    }

    public boolean hasShadow() {
        return !this.f10581l && this.mShowShadow;
    }

    public void hide(boolean z10) {
        if (isHidden()) {
            return;
        }
        if (z10) {
            playHideAnimation();
        }
        super.setVisibility(4);
    }

    public void hideButtonInMenu(boolean z10) {
        if (isHidden() || getVisibility() == 8) {
            return;
        }
        hide(z10);
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.hide(z10);
        }
        getHideAnimation().setAnimationListener(new c());
    }

    public synchronized void hideProgress() {
        this.f10583n = false;
        this.f10587r = true;
        updateBackground();
    }

    public boolean isHidden() {
        return getVisibility() == 4;
    }

    public synchronized boolean isProgressBackgroundShown() {
        return this.N;
    }

    @TargetApi(JSONToken.SET)
    public void onActionDown() {
        RippleDrawable rippleDrawable = this.f10580k;
        rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        rippleDrawable.setVisible(true, true);
    }

    @TargetApi(JSONToken.SET)
    public void onActionUp() {
        RippleDrawable rippleDrawable = this.f10580k;
        rippleDrawable.setState(new int[]{R.attr.state_enabled});
        rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        rippleDrawable.setVisible(true, true);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.f10583n) {
            if (this.N) {
                canvas.drawArc(this.f10591v, 360.0f, 360.0f, false, this.f10592w);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            boolean z10 = this.f10594y;
            Paint paint = this.f10593x;
            boolean z11 = true;
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f10595z;
                float f12 = (jUptimeMillis * this.A) / 1000.0f;
                long j10 = this.B;
                int i10 = this.E;
                if (j10 >= 200) {
                    double d10 = this.C + jUptimeMillis;
                    this.C = d10;
                    if (d10 > 500.0d) {
                        this.C = d10 - 500.0d;
                        this.B = 0L;
                        this.D = !this.D;
                    }
                    float fCos = (((float) Math.cos(((this.C / 500.0d) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                    float f13 = 270 - i10;
                    if (this.D) {
                        this.F = fCos * f13;
                    } else {
                        float f14 = (1.0f - fCos) * f13;
                        this.G = (this.F - f14) + this.G;
                        this.F = f14;
                    }
                } else {
                    this.B = j10 + jUptimeMillis;
                }
                float f15 = this.G + f12;
                this.G = f15;
                if (f15 > 360.0f) {
                    this.G = f15 - 360.0f;
                }
                this.f10595z = SystemClock.uptimeMillis();
                float f16 = this.G - 90.0f;
                float f17 = i10 + this.F;
                if (isInEditMode()) {
                    f10 = 0.0f;
                    f11 = 135.0f;
                } else {
                    f10 = f16;
                    f11 = f17;
                }
                canvas2.drawArc(this.f10591v, f10, f11, false, paint);
            } else {
                if (this.G != this.H) {
                    float fUptimeMillis = ((SystemClock.uptimeMillis() - this.f10595z) / 1000.0f) * this.A;
                    float f18 = this.G;
                    float f19 = this.H;
                    if (f18 > f19) {
                        this.G = Math.max(f18 - fUptimeMillis, f19);
                    } else {
                        this.G = Math.min(f18 + fUptimeMillis, f19);
                    }
                    this.f10595z = SystemClock.uptimeMillis();
                } else {
                    z11 = false;
                }
                canvas2.drawArc(this.f10591v, -90.0f, this.G, false, paint);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(b(), a());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ProgressSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ProgressSavedState progressSavedState = (ProgressSavedState) parcelable;
        super.onRestoreInstanceState(progressSavedState.getSuperState());
        this.G = progressSavedState.f10596a;
        this.H = progressSavedState.f10597b;
        this.A = progressSavedState.f10598c;
        this.f10584o = progressSavedState.f10600e;
        this.f10585p = progressSavedState.f10601f;
        this.f10586q = progressSavedState.f10602g;
        this.K = progressSavedState.f10606k;
        this.L = progressSavedState.f10607l;
        this.I = progressSavedState.f10599d;
        this.J = progressSavedState.f10608m;
        this.N = progressSavedState.f10609n;
        this.f10595z = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ProgressSavedState progressSavedState = new ProgressSavedState(super.onSaveInstanceState());
        progressSavedState.f10596a = this.G;
        progressSavedState.f10597b = this.H;
        progressSavedState.f10598c = this.A;
        progressSavedState.f10600e = this.f10584o;
        progressSavedState.f10601f = this.f10585p;
        progressSavedState.f10602g = this.f10586q;
        boolean z10 = this.f10594y;
        progressSavedState.f10606k = z10;
        progressSavedState.f10607l = this.f10583n && this.I > 0 && !z10;
        progressSavedState.f10599d = this.I;
        progressSavedState.f10608m = this.J;
        progressSavedState.f10609n = this.N;
        return progressSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        float x10;
        float y10;
        f();
        if (this.K) {
            setIndeterminate(true);
            this.K = false;
        } else if (this.L) {
            setProgress(this.I, this.J);
            this.L = false;
        } else if (this.f10587r) {
            if (this.f10583n) {
                x10 = this.f10588s > getX() ? getX() + this.f10584o : getX() - this.f10584o;
                y10 = this.f10589t > getY() ? getY() + this.f10584o : getY() - this.f10584o;
            } else {
                x10 = this.f10588s;
                y10 = this.f10589t;
            }
            setX(x10);
            setY(y10);
            this.f10587r = false;
        }
        super.onSizeChanged(i10, i11, i12, i13);
        g();
        int i14 = this.f10586q;
        Paint paint = this.f10592w;
        paint.setColor(i14);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f10584o);
        int i15 = this.f10585p;
        Paint paint2 = this.f10593x;
        paint2.setColor(i15);
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.f10584o);
        updateBackground();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f10579j != null && isEnabled()) {
            Label label = (Label) getTag(2131363344);
            if (label == null) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                label.onActionUp();
                onActionUp();
            }
            this.mGestureDetector.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void playHideAnimation() {
        this.f10576g.cancel();
        startAnimation(this.f10577h);
    }

    public void playShowAnimation() {
        this.f10577h.cancel();
        startAnimation(this.f10576g);
    }

    public void setButtonSize(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Use @FabSize constants only!");
        }
        if (this.mFabSize != i10) {
            this.mFabSize = i10;
            updateBackground();
        }
    }

    public void setColorDisabled(int i10) {
        if (i10 != this.f10572c) {
            this.f10572c = i10;
            updateBackground();
        }
    }

    public void setColorDisabledResId(int i10) {
        setColorDisabled(getResources().getColor(i10));
    }

    public void setColorNormal(int i10) {
        if (this.f10570a != i10) {
            this.f10570a = i10;
            updateBackground();
        }
    }

    public void setColorNormalResId(int i10) {
        setColorNormal(getResources().getColor(i10));
    }

    public void setColorPressed(int i10) {
        if (i10 != this.f10571b) {
            this.f10571b = i10;
            updateBackground();
        }
    }

    public void setColorPressedResId(int i10) {
        setColorPressed(getResources().getColor(i10));
    }

    public void setColorRipple(int i10) {
        if (i10 != this.f10573d) {
            this.f10573d = i10;
            updateBackground();
        }
    }

    public void setColorRippleResId(int i10) {
        setColorRipple(getResources().getColor(i10));
    }

    public void setColors(int i10, int i11, int i12) {
        this.f10570a = i10;
        this.f10571b = i11;
        this.f10573d = i12;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        if (f10 > 0.0f) {
            super.setElevation(f10);
            if (!isInEditMode()) {
                this.f10581l = true;
                this.mShowShadow = false;
            }
            updateBackground();
        }
    }

    @TargetApi(JSONToken.SET)
    public void setElevationCompat(float f10) {
        this.mShadowColor = 637534208;
        float f11 = f10 / 2.0f;
        this.mShadowRadius = Math.round(f11);
        this.mShadowXOffset = 0;
        if (this.mFabSize == 0) {
            f11 = f10;
        }
        this.mShadowYOffset = Math.round(f11);
        super.setElevation(f10);
        this.f10582m = true;
        this.mShowShadow = false;
        updateBackground();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        Label label = (Label) getTag(2131363344);
        if (label != null) {
            label.setEnabled(z10);
        }
    }

    public void setHideAnimation(Animation animation) {
        this.f10577h = animation;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f10574e != drawable) {
            this.f10574e = drawable;
            updateBackground();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        Drawable drawable = getResources().getDrawable(i10);
        if (this.f10574e != drawable) {
            this.f10574e = drawable;
            updateBackground();
        }
    }

    public synchronized void setIndeterminate(boolean z10) {
        if (!z10) {
            try {
                this.G = 0.0f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f10583n = z10;
        this.f10587r = true;
        this.f10594y = z10;
        this.f10595z = SystemClock.uptimeMillis();
        g();
        f();
        updateBackground();
    }

    public void setLabelText(String str) {
        this.f10578i = str;
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setText(str);
        }
    }

    public void setLabelVisibility(int i10) {
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setVisibility(i10);
            labelView.setHandleVisibilityChanges(i10 == 0);
        }
    }

    @Override // android.view.View
    @TargetApi(JSONToken.SET)
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && this.f10582m) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin += getShadowX();
            marginLayoutParams.topMargin += getShadowY();
            marginLayoutParams.rightMargin += getShadowX();
            marginLayoutParams.bottomMargin += getShadowY();
        }
        super.setLayoutParams(layoutParams);
    }

    public synchronized void setMax(int i10) {
        this.M = i10;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f10579j = onClickListener;
        View view = (View) getTag(2131363344);
        if (view != null) {
            view.setOnClickListener(new b());
        }
    }

    public synchronized void setProgress(int i10, boolean z10) {
        if (this.f10594y) {
            return;
        }
        this.I = i10;
        this.J = z10;
        if (!this.f10590u) {
            this.L = true;
            return;
        }
        this.f10583n = true;
        this.f10587r = true;
        g();
        f();
        updateBackground();
        if (i10 < 0) {
            i10 = 0;
        } else {
            int i11 = this.M;
            if (i10 > i11) {
                i10 = i11;
            }
        }
        float f10 = i10;
        if (f10 == this.H) {
            return;
        }
        int i12 = this.M;
        this.H = i12 > 0 ? (f10 / i12) * 360.0f : 0.0f;
        this.f10595z = SystemClock.uptimeMillis();
        if (!z10) {
            this.G = this.H;
        }
        invalidate();
    }

    public void setShadowColor(int i10) {
        if (this.mShadowColor != i10) {
            this.mShadowColor = i10;
            updateBackground();
        }
    }

    public void setShadowColorResource(int i10) {
        int color = getResources().getColor(i10);
        if (this.mShadowColor != color) {
            this.mShadowColor = color;
            updateBackground();
        }
    }

    public void setShadowRadius(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        if (this.mShadowRadius != dimensionPixelSize) {
            this.mShadowRadius = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShadowXOffset(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        if (this.mShadowXOffset != dimensionPixelSize) {
            this.mShadowXOffset = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShadowYOffset(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        if (this.mShadowYOffset != dimensionPixelSize) {
            this.mShadowYOffset = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShowAnimation(Animation animation) {
        this.f10576g = animation;
    }

    public synchronized void setShowProgressBackground(boolean z10) {
        this.N = z10;
    }

    public void setShowShadow(boolean z10) {
        if (this.mShowShadow != z10) {
            this.mShowShadow = z10;
            updateBackground();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        Label label = (Label) getTag(2131363344);
        if (label != null) {
            label.setVisibility(i10);
        }
    }

    public void show(boolean z10) {
        if (isHidden()) {
            if (z10) {
                playShowAnimation();
            }
            super.setVisibility(0);
        }
    }

    public void showButtonInMenu(boolean z10) {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(4);
        show(z10);
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.show(z10);
        }
    }

    public void toggle(boolean z10) {
        if (isHidden()) {
            show(z10);
        } else {
            hide(z10);
        }
    }

    public void updateBackground() {
        int iMax;
        int iMax2;
        LayerDrawable layerDrawable = hasShadow() ? new LayerDrawable(new Drawable[]{new e(), d(), getIconDrawable()}) : new LayerDrawable(new Drawable[]{d(), getIconDrawable()});
        Drawable iconDrawable = getIconDrawable();
        int i10 = this.f10575f;
        if (iconDrawable != null) {
            float intrinsicWidth = getIconDrawable().getIntrinsicWidth() * 1.0f;
            float f10 = i10;
            float f11 = intrinsicWidth / f10;
            float intrinsicHeight = getIconDrawable().getIntrinsicHeight() * 1.0f;
            float f12 = intrinsicHeight / f10;
            iMax = (int) (intrinsicWidth / Math.max(f11, f12));
            iMax2 = (int) (intrinsicHeight / Math.max(f11, f12));
        } else {
            iMax = -1;
            iMax2 = -1;
        }
        int circleSize = getCircleSize();
        if (iMax <= 0) {
            iMax = i10;
        }
        int i11 = (circleSize - iMax) / 2;
        int circleSize2 = getCircleSize();
        if (iMax2 > 0) {
            i10 = iMax2;
        }
        int i12 = (circleSize2 - i10) / 2;
        int iAbs = hasShadow() ? Math.abs(this.mShadowXOffset) + this.mShadowRadius : 0;
        int iAbs2 = hasShadow() ? this.mShadowRadius + Math.abs(this.mShadowYOffset) : 0;
        if (this.f10583n) {
            int i13 = this.f10584o;
            iAbs += i13;
            iAbs2 += i13;
        }
        int i14 = iAbs + i11;
        int i15 = iAbs2 + i12;
        layerDrawable.setLayerInset(hasShadow() ? 2 : 1, i14, i15, i14, i15);
        setBackgroundCompat(layerDrawable);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(1.0f, getContext());
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.f10575f = com.alibaba.felin.optional.fab.d.a(24.0f, getContext());
        this.f10584o = com.alibaba.felin.optional.fab.d.a(6.0f, getContext());
        this.f10588s = -1.0f;
        this.f10589t = -1.0f;
        this.f10591v = new RectF();
        this.f10592w = new Paint(1);
        this.f10593x = new Paint(1);
        this.A = 195.0f;
        this.B = 0L;
        this.D = true;
        this.E = 16;
        this.M = 100;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
        e(context, attributeSet, i10);
    }

    public void setShadowRadius(float f10) {
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(f10, getContext());
        requestLayout();
        updateBackground();
    }

    public void setShadowXOffset(float f10) {
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(f10, getContext());
        requestLayout();
        updateBackground();
    }

    public void setShadowYOffset(float f10) {
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(f10, getContext());
        requestLayout();
        updateBackground();
    }

    @TargetApi(JSONToken.SET)
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(1.0f, getContext());
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.f10575f = com.alibaba.felin.optional.fab.d.a(24.0f, getContext());
        this.f10584o = com.alibaba.felin.optional.fab.d.a(6.0f, getContext());
        this.f10588s = -1.0f;
        this.f10589t = -1.0f;
        this.f10591v = new RectF();
        this.f10592w = new Paint(1);
        this.f10593x = new Paint(1);
        this.A = 195.0f;
        this.B = 0L;
        this.D = true;
        this.E = 16;
        this.M = 100;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
        e(context, attributeSet, i10);
    }
}
