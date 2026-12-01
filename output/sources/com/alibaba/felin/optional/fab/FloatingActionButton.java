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
    public int f12679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f12683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Animation f12685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Animation f12686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnClickListener f12688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RippleDrawable f12689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12691m;
    int mFabSize;
    GestureDetector mGestureDetector;
    int mShadowColor;
    int mShadowRadius;
    int mShadowXOffset;
    int mShadowYOffset;
    boolean mShowShadow;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f12697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f12698t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12699u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RectF f12700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f12701w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f12702x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12703y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f12704z;

    public static class ProgressSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<ProgressSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f12705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f12706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12710f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12712h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12713i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12714j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12715k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f12716l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f12717m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f12718n;

        public static class a implements Parcelable.Creator<ProgressSavedState> {
            @Override // android.os.Parcelable.Creator
            public final ProgressSavedState createFromParcel(Parcel parcel) {
                ProgressSavedState progressSavedState = new ProgressSavedState(parcel);
                progressSavedState.f12705a = parcel.readFloat();
                progressSavedState.f12706b = parcel.readFloat();
                progressSavedState.f12712h = parcel.readInt() != 0;
                progressSavedState.f12707c = parcel.readFloat();
                progressSavedState.f12708d = parcel.readInt();
                progressSavedState.f12709e = parcel.readInt();
                progressSavedState.f12710f = parcel.readInt();
                progressSavedState.f12711g = parcel.readInt();
                progressSavedState.f12713i = parcel.readInt() != 0;
                progressSavedState.f12714j = parcel.readInt() != 0;
                progressSavedState.f12715k = parcel.readInt() != 0;
                progressSavedState.f12716l = parcel.readInt() != 0;
                progressSavedState.f12717m = parcel.readInt() != 0;
                progressSavedState.f12718n = parcel.readInt() != 0;
                return progressSavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final ProgressSavedState[] newArray(int i12) {
                return new ProgressSavedState[i12];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeFloat(this.f12705a);
            parcel.writeFloat(this.f12706b);
            parcel.writeInt(this.f12712h ? 1 : 0);
            parcel.writeFloat(this.f12707c);
            parcel.writeInt(this.f12708d);
            parcel.writeInt(this.f12709e);
            parcel.writeInt(this.f12710f);
            parcel.writeInt(this.f12711g);
            parcel.writeInt(this.f12713i ? 1 : 0);
            parcel.writeInt(this.f12714j ? 1 : 0);
            parcel.writeInt(this.f12715k ? 1 : 0);
            parcel.writeInt(this.f12716l ? 1 : 0);
            parcel.writeInt(this.f12717m ? 1 : 0);
            parcel.writeInt(this.f12718n ? 1 : 0);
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
            if (floatingActionButton.f12688j != null) {
                floatingActionButton.f12688j.onClick(floatingActionButton);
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
        public final int f12722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12723b;

        public d(OvalShape ovalShape) {
            int iAbs;
            super(ovalShape);
            int iAbs2 = 0;
            if (FloatingActionButton.this.hasShadow()) {
                iAbs = Math.abs(FloatingActionButton.this.mShadowXOffset) + FloatingActionButton.this.mShadowRadius;
            } else {
                iAbs = 0;
            }
            this.f12722a = iAbs;
            if (FloatingActionButton.this.hasShadow()) {
                iAbs2 = Math.abs(FloatingActionButton.this.mShadowYOffset) + FloatingActionButton.this.mShadowRadius;
            }
            this.f12723b = iAbs2;
            if (FloatingActionButton.this.f12692n) {
                this.f12722a = FloatingActionButton.this.f12693o + iAbs;
                this.f12723b = FloatingActionButton.this.f12693o + iAbs2;
            }
        }

        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            int iB = floatingActionButton.b();
            int i12 = this.f12722a;
            int iA = floatingActionButton.a();
            int i13 = this.f12723b;
            setBounds(i12, i13, iB - i12, iA - i13);
            super.draw(canvas);
        }
    }

    public class e extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f12725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f12726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f12727c;

        public e() {
            Paint paint = new Paint(1);
            this.f12725a = paint;
            Paint paint2 = new Paint(1);
            this.f12726b = paint2;
            FloatingActionButton.this.setLayerType(1, null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(FloatingActionButton.this.f12679a);
            paint2.setXfermode(FloatingActionButton.O);
            if (!FloatingActionButton.this.isInEditMode()) {
                paint.setShadowLayer(FloatingActionButton.this.mShadowRadius, FloatingActionButton.this.mShadowXOffset, FloatingActionButton.this.mShadowYOffset, FloatingActionButton.this.mShadowColor);
            }
            this.f12727c = FloatingActionButton.this.getCircleSize() / 2;
            if (FloatingActionButton.this.f12692n && FloatingActionButton.this.N) {
                this.f12727c += FloatingActionButton.this.f12693o;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            canvas.drawCircle(FloatingActionButton.access$900(floatingActionButton), FloatingActionButton.access$1000(floatingActionButton), this.f12727c, this.f12725a);
            canvas.drawCircle(FloatingActionButton.access$900(floatingActionButton), FloatingActionButton.access$1000(floatingActionButton), this.f12727c, this.f12726b);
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
        return this.f12692n ? (this.f12693o * 2) + iCalculateShadowHeight : iCalculateShadowHeight;
    }

    public final int b() {
        int iCalculateShadowWidth = calculateShadowWidth() + getCircleSize();
        return this.f12692n ? (this.f12693o * 2) + iCalculateShadowWidth : iCalculateShadowWidth;
    }

    public final d c(int i12) {
        d dVar = new d(new OvalShape());
        dVar.getPaint().setColor(i12);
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

    @TargetApi(21)
    public final RippleDrawable d() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, c(this.f12681c));
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, c(this.f12680b));
        stateListDrawable.addState(new int[0], c(this.f12679a));
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f12682d}), stateListDrawable, null);
        setOutlineProvider(new com.alibaba.felin.optional.fab.a());
        setClipToOutline(true);
        this.f12689k = rippleDrawable;
        return rippleDrawable;
    }

    public final void e(Context context, AttributeSet attributeSet, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25010e1, i12, 0);
        this.f12679a = typedArrayObtainStyledAttributes.getColor(9, -2473162);
        this.f12680b = typedArrayObtainStyledAttributes.getColor(10, -1617853);
        this.f12681c = typedArrayObtainStyledAttributes.getColor(8, -5592406);
        this.f12682d = typedArrayObtainStyledAttributes.getColor(11, -1711276033);
        this.mShowShadow = typedArrayObtainStyledAttributes.getBoolean(26, true);
        this.mShadowColor = typedArrayObtainStyledAttributes.getColor(21, 1711276032);
        this.mShadowRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.mShadowRadius);
        this.mShadowXOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.mShadowXOffset);
        this.mShadowYOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.mShadowYOffset);
        this.mFabSize = typedArrayObtainStyledAttributes.getInt(27, 0);
        this.f12687i = typedArrayObtainStyledAttributes.getString(14);
        this.K = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.f12694p = typedArrayObtainStyledAttributes.getColor(17, -16738680);
        this.f12695q = typedArrayObtainStyledAttributes.getColor(16, 1291845632);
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
        this.f12685g = AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(25, 2130772050));
        this.f12686h = AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(13, 2130772049));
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
        if (this.f12699u) {
            return;
        }
        if (this.f12697s == -1.0f) {
            this.f12697s = getX();
        }
        if (this.f12698t == -1.0f) {
            this.f12698t = getY();
        }
        this.f12699u = true;
    }

    public final void g() {
        int shadowX = hasShadow() ? getShadowX() : 0;
        int shadowY = hasShadow() ? getShadowY() : 0;
        int i12 = this.f12693o;
        this.f12700v = new RectF((i12 / 2) + shadowX, (i12 / 2) + shadowY, (b() - shadowX) - (this.f12693o / 2), (a() - shadowY) - (this.f12693o / 2));
    }

    public int getButtonSize() {
        return this.mFabSize;
    }

    public int getCircleSize() {
        return getResources().getDimensionPixelSize(this.mFabSize == 0 ? 2131165654 : 2131165653);
    }

    public int getColorDisabled() {
        return this.f12681c;
    }

    public int getColorNormal() {
        return this.f12679a;
    }

    public int getColorPressed() {
        return this.f12680b;
    }

    public int getColorRipple() {
        return this.f12682d;
    }

    public Animation getHideAnimation() {
        return this.f12686h;
    }

    public Drawable getIconDrawable() {
        Drawable drawable = this.f12683e;
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    public String getLabelText() {
        return this.f12687i;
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
        return this.f12688j;
    }

    public synchronized int getProgress() {
        return this.f12703y ? 0 : this.I;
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
        return this.f12685g;
    }

    public boolean hasShadow() {
        return !this.f12690l && this.mShowShadow;
    }

    public void hide(boolean z12) {
        if (isHidden()) {
            return;
        }
        if (z12) {
            playHideAnimation();
        }
        super.setVisibility(4);
    }

    public void hideButtonInMenu(boolean z12) {
        if (isHidden() || getVisibility() == 8) {
            return;
        }
        hide(z12);
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.hide(z12);
        }
        getHideAnimation().setAnimationListener(new c());
    }

    public synchronized void hideProgress() {
        this.f12692n = false;
        this.f12696r = true;
        updateBackground();
    }

    public boolean isHidden() {
        return getVisibility() == 4;
    }

    public synchronized boolean isProgressBackgroundShown() {
        return this.N;
    }

    @TargetApi(21)
    public void onActionDown() {
        RippleDrawable rippleDrawable = this.f12689k;
        rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        rippleDrawable.setVisible(true, true);
    }

    @TargetApi(21)
    public void onActionUp() {
        RippleDrawable rippleDrawable = this.f12689k;
        rippleDrawable.setState(new int[]{R.attr.state_enabled});
        rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        rippleDrawable.setVisible(true, true);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f12;
        float f13;
        super.onDraw(canvas);
        if (this.f12692n) {
            if (this.N) {
                canvas.drawArc(this.f12700v, 360.0f, 360.0f, false, this.f12701w);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            boolean z12 = this.f12703y;
            Paint paint = this.f12702x;
            boolean z13 = true;
            if (z12) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f12704z;
                float f14 = (jUptimeMillis * this.A) / 1000.0f;
                long j12 = this.B;
                int i12 = this.E;
                if (j12 >= 200) {
                    double d12 = this.C + jUptimeMillis;
                    this.C = d12;
                    if (d12 > 500.0d) {
                        this.C = d12 - 500.0d;
                        this.B = 0L;
                        this.D = !this.D;
                    }
                    float fCos = (((float) Math.cos(((this.C / 500.0d) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                    float f15 = 270 - i12;
                    if (this.D) {
                        this.F = fCos * f15;
                    } else {
                        float f16 = (1.0f - fCos) * f15;
                        this.G = (this.F - f16) + this.G;
                        this.F = f16;
                    }
                } else {
                    this.B = j12 + jUptimeMillis;
                }
                float f17 = this.G + f14;
                this.G = f17;
                if (f17 > 360.0f) {
                    this.G = f17 - 360.0f;
                }
                this.f12704z = SystemClock.uptimeMillis();
                float f18 = this.G - 90.0f;
                float f19 = i12 + this.F;
                if (isInEditMode()) {
                    f12 = 0.0f;
                    f13 = 135.0f;
                } else {
                    f12 = f18;
                    f13 = f19;
                }
                canvas2.drawArc(this.f12700v, f12, f13, false, paint);
            } else {
                if (this.G != this.H) {
                    float fUptimeMillis = ((SystemClock.uptimeMillis() - this.f12704z) / 1000.0f) * this.A;
                    float f22 = this.G;
                    float f23 = this.H;
                    if (f22 > f23) {
                        this.G = Math.max(f22 - fUptimeMillis, f23);
                    } else {
                        this.G = Math.min(f22 + fUptimeMillis, f23);
                    }
                    this.f12704z = SystemClock.uptimeMillis();
                } else {
                    z13 = false;
                }
                canvas2.drawArc(this.f12700v, -90.0f, this.G, false, paint);
            }
            if (z13) {
                invalidate();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i12, int i13) {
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
        this.G = progressSavedState.f12705a;
        this.H = progressSavedState.f12706b;
        this.A = progressSavedState.f12707c;
        this.f12693o = progressSavedState.f12709e;
        this.f12694p = progressSavedState.f12710f;
        this.f12695q = progressSavedState.f12711g;
        this.K = progressSavedState.f12715k;
        this.L = progressSavedState.f12716l;
        this.I = progressSavedState.f12708d;
        this.J = progressSavedState.f12717m;
        this.N = progressSavedState.f12718n;
        this.f12704z = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ProgressSavedState progressSavedState = new ProgressSavedState(super.onSaveInstanceState());
        progressSavedState.f12705a = this.G;
        progressSavedState.f12706b = this.H;
        progressSavedState.f12707c = this.A;
        progressSavedState.f12709e = this.f12693o;
        progressSavedState.f12710f = this.f12694p;
        progressSavedState.f12711g = this.f12695q;
        boolean z12 = this.f12703y;
        progressSavedState.f12715k = z12;
        progressSavedState.f12716l = this.f12692n && this.I > 0 && !z12;
        progressSavedState.f12708d = this.I;
        progressSavedState.f12717m = this.J;
        progressSavedState.f12718n = this.N;
        return progressSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        float x12;
        float y12;
        f();
        if (this.K) {
            setIndeterminate(true);
            this.K = false;
        } else if (this.L) {
            setProgress(this.I, this.J);
            this.L = false;
        } else if (this.f12696r) {
            if (this.f12692n) {
                x12 = this.f12697s > getX() ? getX() + this.f12693o : getX() - this.f12693o;
                y12 = this.f12698t > getY() ? getY() + this.f12693o : getY() - this.f12693o;
            } else {
                x12 = this.f12697s;
                y12 = this.f12698t;
            }
            setX(x12);
            setY(y12);
            this.f12696r = false;
        }
        super.onSizeChanged(i12, i13, i14, i15);
        g();
        int i16 = this.f12695q;
        Paint paint = this.f12701w;
        paint.setColor(i16);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f12693o);
        int i17 = this.f12694p;
        Paint paint2 = this.f12702x;
        paint2.setColor(i17);
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.f12693o);
        updateBackground();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f12688j != null && isEnabled()) {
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
        this.f12685g.cancel();
        startAnimation(this.f12686h);
    }

    public void playShowAnimation() {
        this.f12686h.cancel();
        startAnimation(this.f12685g);
    }

    public void setButtonSize(int i12) {
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("Use @FabSize constants only!");
        }
        if (this.mFabSize != i12) {
            this.mFabSize = i12;
            updateBackground();
        }
    }

    public void setColorDisabled(int i12) {
        if (i12 != this.f12681c) {
            this.f12681c = i12;
            updateBackground();
        }
    }

    public void setColorDisabledResId(int i12) {
        setColorDisabled(getResources().getColor(i12));
    }

    public void setColorNormal(int i12) {
        if (this.f12679a != i12) {
            this.f12679a = i12;
            updateBackground();
        }
    }

    public void setColorNormalResId(int i12) {
        setColorNormal(getResources().getColor(i12));
    }

    public void setColorPressed(int i12) {
        if (i12 != this.f12680b) {
            this.f12680b = i12;
            updateBackground();
        }
    }

    public void setColorPressedResId(int i12) {
        setColorPressed(getResources().getColor(i12));
    }

    public void setColorRipple(int i12) {
        if (i12 != this.f12682d) {
            this.f12682d = i12;
            updateBackground();
        }
    }

    public void setColorRippleResId(int i12) {
        setColorRipple(getResources().getColor(i12));
    }

    public void setColors(int i12, int i13, int i14) {
        this.f12679a = i12;
        this.f12680b = i13;
        this.f12682d = i14;
    }

    @Override // android.view.View
    public void setElevation(float f12) {
        if (f12 > 0.0f) {
            super.setElevation(f12);
            if (!isInEditMode()) {
                this.f12690l = true;
                this.mShowShadow = false;
            }
            updateBackground();
        }
    }

    @TargetApi(21)
    public void setElevationCompat(float f12) {
        this.mShadowColor = 637534208;
        float f13 = f12 / 2.0f;
        this.mShadowRadius = Math.round(f13);
        this.mShadowXOffset = 0;
        if (this.mFabSize == 0) {
            f13 = f12;
        }
        this.mShadowYOffset = Math.round(f13);
        super.setElevation(f12);
        this.f12691m = true;
        this.mShowShadow = false;
        updateBackground();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z12) {
        super.setEnabled(z12);
        Label label = (Label) getTag(2131363344);
        if (label != null) {
            label.setEnabled(z12);
        }
    }

    public void setHideAnimation(Animation animation) {
        this.f12686h = animation;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f12683e != drawable) {
            this.f12683e = drawable;
            updateBackground();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i12) {
        Drawable drawable = getResources().getDrawable(i12);
        if (this.f12683e != drawable) {
            this.f12683e = drawable;
            updateBackground();
        }
    }

    public synchronized void setIndeterminate(boolean z12) {
        if (!z12) {
            try {
                this.G = 0.0f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f12692n = z12;
        this.f12696r = true;
        this.f12703y = z12;
        this.f12704z = SystemClock.uptimeMillis();
        g();
        f();
        updateBackground();
    }

    public void setLabelText(String str) {
        this.f12687i = str;
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setText(str);
        }
    }

    public void setLabelVisibility(int i12) {
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setVisibility(i12);
            labelView.setHandleVisibilityChanges(i12 == 0);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && this.f12691m) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin += getShadowX();
            marginLayoutParams.topMargin += getShadowY();
            marginLayoutParams.rightMargin += getShadowX();
            marginLayoutParams.bottomMargin += getShadowY();
        }
        super.setLayoutParams(layoutParams);
    }

    public synchronized void setMax(int i12) {
        this.M = i12;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f12688j = onClickListener;
        View view = (View) getTag(2131363344);
        if (view != null) {
            view.setOnClickListener(new b());
        }
    }

    public synchronized void setProgress(int i12, boolean z12) {
        if (this.f12703y) {
            return;
        }
        this.I = i12;
        this.J = z12;
        if (!this.f12699u) {
            this.L = true;
            return;
        }
        this.f12692n = true;
        this.f12696r = true;
        g();
        f();
        updateBackground();
        if (i12 < 0) {
            i12 = 0;
        } else {
            int i13 = this.M;
            if (i12 > i13) {
                i12 = i13;
            }
        }
        float f12 = i12;
        if (f12 == this.H) {
            return;
        }
        int i14 = this.M;
        this.H = i14 > 0 ? (f12 / i14) * 360.0f : 0.0f;
        this.f12704z = SystemClock.uptimeMillis();
        if (!z12) {
            this.G = this.H;
        }
        invalidate();
    }

    public void setShadowColor(int i12) {
        if (this.mShadowColor != i12) {
            this.mShadowColor = i12;
            updateBackground();
        }
    }

    public void setShadowColorResource(int i12) {
        int color = getResources().getColor(i12);
        if (this.mShadowColor != color) {
            this.mShadowColor = color;
            updateBackground();
        }
    }

    public void setShadowRadius(int i12) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i12);
        if (this.mShadowRadius != dimensionPixelSize) {
            this.mShadowRadius = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShadowXOffset(int i12) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i12);
        if (this.mShadowXOffset != dimensionPixelSize) {
            this.mShadowXOffset = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShadowYOffset(int i12) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i12);
        if (this.mShadowYOffset != dimensionPixelSize) {
            this.mShadowYOffset = dimensionPixelSize;
            requestLayout();
            updateBackground();
        }
    }

    public void setShowAnimation(Animation animation) {
        this.f12685g = animation;
    }

    public synchronized void setShowProgressBackground(boolean z12) {
        this.N = z12;
    }

    public void setShowShadow(boolean z12) {
        if (this.mShowShadow != z12) {
            this.mShowShadow = z12;
            updateBackground();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i12) {
        super.setVisibility(i12);
        Label label = (Label) getTag(2131363344);
        if (label != null) {
            label.setVisibility(i12);
        }
    }

    public void show(boolean z12) {
        if (isHidden()) {
            if (z12) {
                playShowAnimation();
            }
            super.setVisibility(0);
        }
    }

    public void showButtonInMenu(boolean z12) {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(4);
        show(z12);
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.show(z12);
        }
    }

    public void toggle(boolean z12) {
        if (isHidden()) {
            show(z12);
        } else {
            hide(z12);
        }
    }

    public void updateBackground() {
        int iMax;
        int iMax2;
        LayerDrawable layerDrawable = hasShadow() ? new LayerDrawable(new Drawable[]{new e(), d(), getIconDrawable()}) : new LayerDrawable(new Drawable[]{d(), getIconDrawable()});
        Drawable iconDrawable = getIconDrawable();
        int i12 = this.f12684f;
        if (iconDrawable != null) {
            float intrinsicWidth = getIconDrawable().getIntrinsicWidth() * 1.0f;
            float f12 = i12;
            float f13 = intrinsicWidth / f12;
            float intrinsicHeight = getIconDrawable().getIntrinsicHeight() * 1.0f;
            float f14 = intrinsicHeight / f12;
            iMax = (int) (intrinsicWidth / Math.max(f13, f14));
            iMax2 = (int) (intrinsicHeight / Math.max(f13, f14));
        } else {
            iMax = -1;
            iMax2 = -1;
        }
        int circleSize = getCircleSize();
        if (iMax <= 0) {
            iMax = i12;
        }
        int i13 = (circleSize - iMax) / 2;
        int circleSize2 = getCircleSize();
        if (iMax2 > 0) {
            i12 = iMax2;
        }
        int i14 = (circleSize2 - i12) / 2;
        int iAbs = hasShadow() ? Math.abs(this.mShadowXOffset) + this.mShadowRadius : 0;
        int iAbs2 = hasShadow() ? this.mShadowRadius + Math.abs(this.mShadowYOffset) : 0;
        if (this.f12692n) {
            int i15 = this.f12693o;
            iAbs += i15;
            iAbs2 += i15;
        }
        int i16 = iAbs + i13;
        int i17 = iAbs2 + i14;
        layerDrawable.setLayerInset(hasShadow() ? 2 : 1, i16, i17, i16, i17);
        setBackgroundCompat(layerDrawable);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(1.0f, getContext());
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.f12684f = com.alibaba.felin.optional.fab.d.a(24.0f, getContext());
        this.f12693o = com.alibaba.felin.optional.fab.d.a(6.0f, getContext());
        this.f12697s = -1.0f;
        this.f12698t = -1.0f;
        this.f12700v = new RectF();
        this.f12701w = new Paint(1);
        this.f12702x = new Paint(1);
        this.A = 195.0f;
        this.B = 0L;
        this.D = true;
        this.E = 16;
        this.M = 100;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
        e(context, attributeSet, i12);
    }

    public void setShadowRadius(float f12) {
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(f12, getContext());
        requestLayout();
        updateBackground();
    }

    public void setShadowXOffset(float f12) {
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(f12, getContext());
        requestLayout();
        updateBackground();
    }

    public void setShadowYOffset(float f12) {
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(f12, getContext());
        requestLayout();
        updateBackground();
    }

    @TargetApi(21)
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.mShadowRadius = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(1.0f, getContext());
        this.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.f12684f = com.alibaba.felin.optional.fab.d.a(24.0f, getContext());
        this.f12693o = com.alibaba.felin.optional.fab.d.a(6.0f, getContext());
        this.f12697s = -1.0f;
        this.f12698t = -1.0f;
        this.f12700v = new RectF();
        this.f12701w = new Paint(1);
        this.f12702x = new Paint(1);
        this.A = 195.0f;
        this.B = 0L;
        this.D = true;
        this.E = 16;
        this.M = 100;
        this.mGestureDetector = new GestureDetector(getContext(), new a());
        e(context, attributeSet, i12);
    }
}
