package com.aliexpress.android.home.base.ui.widget.badgeview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"RestrictedApi"})
public class QBadgeView extends View implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected ViewGroup mActivityRoot;
    protected b mAnimator;
    protected float mBackgroundBorderWidth;
    protected Paint mBadgeBackgroundBorderPaint;
    protected Paint mBadgeBackgroundPaint;
    protected RectF mBadgeBackgroundRect;
    protected PointF mBadgeCenter;
    protected int mBadgeGravity;
    protected int mBadgeNumber;
    protected float mBadgePadding;
    protected String mBadgeText;
    protected Paint.FontMetrics mBadgeTextFontMetrics;
    protected TextPaint mBadgeTextPaint;
    protected RectF mBadgeTextRect;
    protected float mBadgeTextSize;
    protected Bitmap mBitmapClip;
    protected int mColorBackground;
    protected int mColorBackgroundBorder;
    protected int mColorBadgeText;
    protected PointF mControlPoint;
    protected float mDefalutRadius;
    protected PointF mDragCenter;
    protected boolean mDragOutOfRange;
    protected Path mDragPath;
    protected int mDragQuadrant;
    protected a.InterfaceC0058a mDragStateChangedListener;
    protected boolean mDraggable;
    protected boolean mDragging;
    protected Drawable mDrawableBackground;
    protected boolean mDrawableBackgroundClip;
    protected boolean mExact;
    protected float mFinalDragDistance;
    protected float mGravityOffsetX;
    protected float mGravityOffsetY;
    protected int mHeight;
    protected List<PointF> mInnertangentPoints;
    protected PointF mRowBadgeCenter;
    protected boolean mShowShadow;
    protected View mTargetView;
    protected int mWidth;

    public class BadgeContainer extends ViewGroup {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public BadgeContainer(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1788673862")) {
                iSurgeon.surgeon$dispatch("1788673862", new Object[]{this, sparseArray});
            } else {
                if (getParent() instanceof RelativeLayout) {
                    return;
                }
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-756418798")) {
                iSurgeon.surgeon$dispatch("-756418798", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
                return;
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1294746400")) {
                iSurgeon.surgeon$dispatch("-1294746400", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            View view = null;
            View view2 = null;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof QBadgeView) {
                    view2 = childAt;
                } else {
                    view = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i, i2);
                return;
            }
            view.measure(i, i2);
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public QBadgeView(Context context) {
        super(context, null, 0);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916635925")) {
            iSurgeon.surgeon$dispatch("-1916635925", new Object[]{this});
            return;
        }
        setLayerType(1, null);
        this.mBadgeTextRect = new RectF();
        this.mBadgeBackgroundRect = new RectF();
        this.mDragPath = new Path();
        this.mBadgeCenter = new PointF();
        this.mDragCenter = new PointF();
        this.mRowBadgeCenter = new PointF();
        this.mControlPoint = new PointF();
        this.mInnertangentPoints = new ArrayList();
        TextPaint textPaint = new TextPaint();
        this.mBadgeTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.mBadgeTextPaint.setSubpixelText(true);
        this.mBadgeTextPaint.setFakeBoldText(true);
        this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Paint paint = new Paint();
        this.mBadgeBackgroundPaint = paint;
        paint.setAntiAlias(true);
        this.mBadgeBackgroundPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.mBadgeBackgroundBorderPaint = paint2;
        paint2.setAntiAlias(true);
        this.mBadgeBackgroundBorderPaint.setStyle(Paint.Style.STROKE);
        this.mColorBackground = -1552832;
        this.mColorBadgeText = -1;
        this.mBadgeTextSize = c.a(getContext(), 11.0f);
        this.mBadgePadding = c.a(getContext(), 4.0f);
        this.mBadgeNumber = 0;
        this.mBadgeGravity = 8388661;
        this.mGravityOffsetX = c.a(getContext(), 1.0f);
        this.mGravityOffsetY = c.a(getContext(), 1.0f);
        this.mFinalDragDistance = c.a(getContext(), 90.0f);
        this.mShowShadow = true;
        this.mDrawableBackgroundClip = false;
        setTranslationZ(1000.0f);
    }

    private float getBadgeCircleRadius() {
        float fWidth;
        float f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108062076")) {
            return ((Float) iSurgeon.surgeon$dispatch("108062076", new Object[]{this})).floatValue();
        }
        if (this.mBadgeText.isEmpty()) {
            return this.mBadgePadding;
        }
        if (this.mBadgeText.length() != 1) {
            return this.mBadgeBackgroundRect.height() / 2.0f;
        }
        if (this.mBadgeTextRect.height() > this.mBadgeTextRect.width()) {
            fWidth = this.mBadgeTextRect.height() / 2.0f;
            f = this.mBadgePadding;
        } else {
            fWidth = this.mBadgeTextRect.width() / 2.0f;
            f = this.mBadgePadding;
        }
        return (f * 0.5f) + fWidth;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561787702")) {
            iSurgeon.surgeon$dispatch("-1561787702", new Object[]{this});
            return;
        }
        if (this.mBadgeText != null && this.mDrawableBackgroundClip) {
            Bitmap bitmap = this.mBitmapClip;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.mBitmapClip.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (!this.mBadgeText.isEmpty() && this.mBadgeText.length() != 1) {
                this.mBitmapClip = Bitmap.createBitmap((int) ((this.mBadgePadding * 2.0f) + this.mBadgeTextRect.width()), (int) (this.mBadgeTextRect.height() + this.mBadgePadding), Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(this.mBitmapClip);
                canvas.drawRoundRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, canvas.getWidth(), canvas.getHeight(), canvas.getHeight() / 2.0f, canvas.getHeight() / 2.0f, this.mBadgeBackgroundPaint);
            } else {
                int i = ((int) badgeCircleRadius) * 2;
                this.mBitmapClip = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_4444);
                Canvas canvas2 = new Canvas(this.mBitmapClip);
                canvas2.drawCircle(canvas2.getWidth() / 2.0f, canvas2.getHeight() / 2.0f, canvas2.getWidth() / 2.0f, this.mBadgeBackgroundPaint);
            }
        }
    }

    public void animateHide(PointF pointF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137039045")) {
            iSurgeon.surgeon$dispatch("-1137039045", new Object[]{this, pointF});
            return;
        }
        if (this.mBadgeText == null) {
            return;
        }
        b bVar = this.mAnimator;
        if (bVar == null || !bVar.isRunning()) {
            screenFromWindow(true);
            b bVar2 = new b(createBadgeBitmap(), pointF, this);
            this.mAnimator = bVar2;
            bVar2.start();
            setBadgeNumber(0);
        }
    }

    public final void b(Canvas canvas, PointF pointF, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298425582")) {
            iSurgeon.surgeon$dispatch("298425582", new Object[]{this, canvas, pointF, Float.valueOf(f)});
            return;
        }
        if (pointF.x == -1000.0f && pointF.y == -1000.0f) {
            return;
        }
        if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
            RectF rectF = this.mBadgeBackgroundRect;
            float f2 = pointF.x;
            float f3 = (int) f;
            rectF.left = f2 - f3;
            float f4 = pointF.y;
            rectF.top = f4 - f3;
            rectF.right = f2 + f3;
            rectF.bottom = f3 + f4;
            if (this.mDrawableBackground != null) {
                c(canvas);
            } else {
                canvas.drawCircle(f2, f4, f, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    canvas.drawCircle(pointF.x, pointF.y, f, this.mBadgeBackgroundBorderPaint);
                }
            }
        } else {
            this.mBadgeBackgroundRect.left = pointF.x - ((this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding);
            this.mBadgeBackgroundRect.top = pointF.y - ((this.mBadgePadding * 0.5f) + (this.mBadgeTextRect.height() / 2.0f));
            this.mBadgeBackgroundRect.right = (this.mBadgeTextRect.width() / 2.0f) + this.mBadgePadding + pointF.x;
            this.mBadgeBackgroundRect.bottom = (this.mBadgePadding * 0.5f) + (this.mBadgeTextRect.height() / 2.0f) + pointF.y;
            float fHeight = this.mBadgeBackgroundRect.height() / 2.0f;
            if (this.mDrawableBackground != null) {
                c(canvas);
            } else {
                canvas.drawRoundRect(this.mBadgeBackgroundRect, fHeight, fHeight, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    canvas.drawRoundRect(this.mBadgeBackgroundRect, fHeight, fHeight, this.mBadgeBackgroundBorderPaint);
                }
            }
        }
        if (this.mBadgeText.isEmpty()) {
            return;
        }
        String str = this.mBadgeText;
        float f5 = pointF.x;
        RectF rectF2 = this.mBadgeBackgroundRect;
        float f6 = rectF2.bottom + rectF2.top;
        Paint.FontMetrics fontMetrics = this.mBadgeTextFontMetrics;
        canvas.drawText(str, f5, ((f6 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.mBadgeTextPaint);
    }

    public a bindTarget(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481541361")) {
            return (a) iSurgeon.surgeon$dispatch("1481541361", new Object[]{this, view});
        }
        if (view == null) {
            throw new IllegalStateException("targetView can not be null");
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        ViewParent parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new IllegalStateException("targetView must have a parent");
        }
        this.mTargetView = view;
        if (parent instanceof BadgeContainer) {
            BadgeContainer badgeContainer = (BadgeContainer) parent;
            badgeContainer.setDuplicateParentStateEnabled(true);
            badgeContainer.addView(this);
            return this;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        viewGroup.removeView(view);
        BadgeContainer badgeContainer2 = new BadgeContainer(getContext());
        badgeContainer2.setDuplicateParentStateEnabled(true);
        if (viewGroup instanceof RelativeLayout) {
            badgeContainer2.setId(view.getId());
        }
        viewGroup.setDuplicateParentStateEnabled(true);
        view.setDuplicateParentStateEnabled(true);
        viewGroup.addView(badgeContainer2, iIndexOfChild, layoutParams);
        badgeContainer2.addView(view);
        badgeContainer2.addView(this);
        return this;
    }

    public final void c(Canvas canvas) {
        Canvas canvas2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438503395")) {
            iSurgeon.surgeon$dispatch("438503395", new Object[]{this, canvas});
            return;
        }
        this.mBadgeBackgroundPaint.setShadowLayer(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 0);
        RectF rectF = this.mBadgeBackgroundRect;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int width = (int) rectF.right;
        int height = (int) rectF.bottom;
        if (this.mDrawableBackgroundClip) {
            width = this.mBitmapClip.getWidth() + i;
            height = this.mBitmapClip.getHeight() + i2;
            canvas2 = canvas;
            canvas2.saveLayer(i, i2, width, height, null, 31);
        } else {
            canvas2 = canvas;
        }
        this.mDrawableBackground.setBounds(i, i2, width, height);
        this.mDrawableBackground.draw(canvas2);
        if (!this.mDrawableBackgroundClip) {
            canvas2.drawRect(this.mBadgeBackgroundRect, this.mBadgeBackgroundBorderPaint);
            return;
        }
        this.mBadgeBackgroundPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas2.drawBitmap(this.mBitmapClip, i, i2, this.mBadgeBackgroundPaint);
        canvas2.restore();
        this.mBadgeBackgroundPaint.setXfermode(null);
        if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
            canvas2.drawCircle(this.mBadgeBackgroundRect.centerX(), this.mBadgeBackgroundRect.centerY(), this.mBadgeBackgroundRect.width() / 2.0f, this.mBadgeBackgroundBorderPaint);
        } else {
            RectF rectF2 = this.mBadgeBackgroundRect;
            canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.mBadgeBackgroundRect.height() / 2.0f, this.mBadgeBackgroundBorderPaint);
        }
    }

    public Bitmap createBadgeBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448748727")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("448748727", new Object[]{this});
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c.a(getContext(), 3.0f) + ((int) this.mBadgeBackgroundRect.width()), c.a(getContext(), 3.0f) + ((int) this.mBadgeBackgroundRect.height()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        b(canvas, new PointF(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f), getBadgeCircleRadius());
        return bitmapCreateBitmap;
    }

    public final void d(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002839393")) {
            iSurgeon.surgeon$dispatch("2002839393", new Object[]{this, view});
            return;
        }
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            d((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.mActivityRoot = (ViewGroup) view;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277581331")) {
            iSurgeon.surgeon$dispatch("-277581331", new Object[]{this});
            return;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        PointF pointF = this.mRowBadgeCenter;
        PointF pointF2 = this.mBadgeCenter;
        pointF.x = pointF2.x + iArr[0];
        pointF.y = pointF2.y + iArr[1];
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894964388")) {
            iSurgeon.surgeon$dispatch("1894964388", new Object[]{this});
            return;
        }
        RectF rectF = this.mBadgeTextRect;
        rectF.left = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        rectF.top = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        if (TextUtils.isEmpty(this.mBadgeText)) {
            RectF rectF2 = this.mBadgeTextRect;
            rectF2.right = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            rectF2.bottom = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        } else {
            this.mBadgeTextPaint.setTextSize(this.mBadgeTextSize);
            this.mBadgeTextRect.right = this.mBadgeTextPaint.measureText(this.mBadgeText);
            Paint.FontMetrics fontMetrics = this.mBadgeTextPaint.getFontMetrics();
            this.mBadgeTextFontMetrics = fontMetrics;
            this.mBadgeTextRect.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        a();
    }

    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926233974")) {
            iSurgeon.surgeon$dispatch("926233974", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        int iA = c.a(getContext(), 1.0f);
        int iA2 = c.a(getContext(), 1.5f);
        int i = this.mDragQuadrant;
        if (i == 1) {
            iA = c.a(getContext(), 1.0f);
            iA2 = c.a(getContext(), -1.5f);
        } else if (i == 2) {
            iA = c.a(getContext(), -1.0f);
            iA2 = c.a(getContext(), -1.5f);
        } else if (i == 3) {
            iA = c.a(getContext(), -1.0f);
            iA2 = c.a(getContext(), 1.5f);
        } else if (i == 4) {
            iA = c.a(getContext(), 1.0f);
            iA2 = c.a(getContext(), 1.5f);
        }
        this.mBadgeBackgroundPaint.setShadowLayer(z ? c.a(getContext(), 2.0f) : CommonSearchBar.STYLE_ALPHA_TRANSPARENT, iA, iA2, 855638016);
    }

    public Drawable getBadgeBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388557082") ? (Drawable) iSurgeon.surgeon$dispatch("388557082", new Object[]{this}) : this.mDrawableBackground;
    }

    public int getBadgeBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "227349242") ? ((Integer) iSurgeon.surgeon$dispatch("227349242", new Object[]{this})).intValue() : this.mColorBackground;
    }

    public int getBadgeGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1141362719") ? ((Integer) iSurgeon.surgeon$dispatch("-1141362719", new Object[]{this})).intValue() : this.mBadgeGravity;
    }

    public int getBadgeNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1089040664") ? ((Integer) iSurgeon.surgeon$dispatch("1089040664", new Object[]{this})).intValue() : this.mBadgeNumber;
    }

    public float getBadgePadding(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703967449")) {
            return ((Float) iSurgeon.surgeon$dispatch("703967449", new Object[]{this, Boolean.valueOf(z)})).floatValue();
        }
        return z ? c.b(this.mBadgePadding, getContext()) : this.mBadgePadding;
    }

    public String getBadgeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367271489") ? (String) iSurgeon.surgeon$dispatch("-1367271489", new Object[]{this}) : this.mBadgeText;
    }

    public int getBadgeTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1223506631") ? ((Integer) iSurgeon.surgeon$dispatch("-1223506631", new Object[]{this})).intValue() : this.mColorBadgeText;
    }

    public float getBadgeTextSize(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251016580")) {
            return ((Float) iSurgeon.surgeon$dispatch("251016580", new Object[]{this, Boolean.valueOf(z)})).floatValue();
        }
        return z ? c.b(this.mBadgeTextSize, getContext()) : this.mBadgeTextSize;
    }

    public PointF getDragCenter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482202855")) {
            return (PointF) iSurgeon.surgeon$dispatch("1482202855", new Object[]{this});
        }
        if (this.mDraggable && this.mDragging) {
            return this.mDragCenter;
        }
        return null;
    }

    public float getGravityOffsetX(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860850786")) {
            return ((Float) iSurgeon.surgeon$dispatch("860850786", new Object[]{this, Boolean.valueOf(z)})).floatValue();
        }
        return z ? c.b(this.mGravityOffsetX, getContext()) : this.mGravityOffsetX;
    }

    public float getGravityOffsetY(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861774307")) {
            return ((Float) iSurgeon.surgeon$dispatch("861774307", new Object[]{this, Boolean.valueOf(z)})).floatValue();
        }
        return z ? c.b(this.mGravityOffsetY, getContext()) : this.mGravityOffsetY;
    }

    public View getTargetView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-921545755") ? (View) iSurgeon.surgeon$dispatch("-921545755", new Object[]{this}) : this.mTargetView;
    }

    public final void h(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306367489")) {
            iSurgeon.surgeon$dispatch("1306367489", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public void hide(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328485765")) {
            iSurgeon.surgeon$dispatch("-1328485765", new Object[]{this, Boolean.valueOf(z)});
        } else if (!z || this.mActivityRoot == null) {
            setBadgeNumber(0);
        } else {
            e();
            animateHide(this.mRowBadgeCenter);
        }
    }

    public boolean isDraggable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2053575216") ? ((Boolean) iSurgeon.surgeon$dispatch("-2053575216", new Object[]{this})).booleanValue() : this.mDraggable;
    }

    public boolean isExactMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-205131269") ? ((Boolean) iSurgeon.surgeon$dispatch("-205131269", new Object[]{this})).booleanValue() : this.mExact;
    }

    public boolean isShowShadow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1129179480") ? ((Boolean) iSurgeon.surgeon$dispatch("1129179480", new Object[]{this})).booleanValue() : this.mShowShadow;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289236141")) {
            iSurgeon.surgeon$dispatch("1289236141", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.mActivityRoot == null) {
            View view = this.mTargetView;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1591123721")) {
                iSurgeon2.surgeon$dispatch("-1591123721", new Object[]{this, view});
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getRootView();
            this.mActivityRoot = viewGroup;
            if (viewGroup == null) {
                d(view);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122464909")) {
            iSurgeon.surgeon$dispatch("1122464909", new Object[]{this, canvas});
            return;
        }
        b bVar = this.mAnimator;
        if (bVar != null && bVar.isRunning()) {
            this.mAnimator.a(canvas);
            return;
        }
        if (this.mBadgeText != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "701105238")) {
                iSurgeon2.surgeon$dispatch("701105238", new Object[]{this});
            } else {
                g(this.mShowShadow);
                this.mBadgeBackgroundPaint.setColor(this.mColorBackground);
                this.mBadgeBackgroundBorderPaint.setColor(this.mColorBackgroundBorder);
                this.mBadgeBackgroundBorderPaint.setStrokeWidth(this.mBackgroundBorderWidth);
                this.mBadgeTextPaint.setColor(this.mColorBadgeText);
                this.mBadgeTextPaint.setTextAlign(Paint.Align.CENTER);
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            float fB = (1.0f - (d.b(this.mRowBadgeCenter, this.mDragCenter) / this.mFinalDragDistance)) * this.mDefalutRadius;
            if (!this.mDraggable || !this.mDragging) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1063460976")) {
                    iSurgeon3.surgeon$dispatch("1063460976", new Object[]{this});
                } else {
                    float fHeight = this.mBadgeTextRect.height() > this.mBadgeTextRect.width() ? this.mBadgeTextRect.height() : this.mBadgeTextRect.width();
                    switch (this.mBadgeGravity) {
                        case 17:
                            PointF pointF = this.mBadgeCenter;
                            pointF.x = this.mWidth / 2.0f;
                            pointF.y = this.mHeight / 2.0f;
                            break;
                        case 49:
                            PointF pointF2 = this.mBadgeCenter;
                            pointF2.x = this.mWidth / 2.0f;
                            pointF2.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + this.mBadgePadding;
                            break;
                        case 81:
                            PointF pointF3 = this.mBadgeCenter;
                            pointF3.x = this.mWidth / 2.0f;
                            pointF3.y = this.mHeight - ((this.mBadgeTextRect.height() / 2.0f) + (this.mGravityOffsetY + this.mBadgePadding));
                            break;
                        case 8388627:
                            PointF pointF4 = this.mBadgeCenter;
                            pointF4.x = (fHeight / 2.0f) + this.mGravityOffsetX + this.mBadgePadding;
                            pointF4.y = this.mHeight / 2.0f;
                            break;
                        case 8388629:
                            PointF pointF5 = this.mBadgeCenter;
                            pointF5.x = this.mWidth - ((fHeight / 2.0f) + (this.mGravityOffsetX + this.mBadgePadding));
                            pointF5.y = this.mHeight / 2.0f;
                            break;
                        case 8388659:
                            PointF pointF6 = this.mBadgeCenter;
                            float f3 = this.mGravityOffsetX;
                            float f4 = this.mBadgePadding;
                            pointF6.x = (fHeight / 2.0f) + f3 + f4;
                            pointF6.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + f4;
                            break;
                        case 8388661:
                            PointF pointF7 = this.mBadgeCenter;
                            float f5 = this.mWidth;
                            float f6 = this.mGravityOffsetX;
                            float f7 = this.mBadgePadding;
                            pointF7.x = f5 - ((fHeight / 2.0f) + (f6 + f7));
                            pointF7.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + f7;
                            break;
                        case 8388691:
                            PointF pointF8 = this.mBadgeCenter;
                            float f8 = this.mGravityOffsetX;
                            float f9 = this.mBadgePadding;
                            pointF8.x = (fHeight / 2.0f) + f8 + f9;
                            pointF8.y = this.mHeight - ((this.mBadgeTextRect.height() / 2.0f) + (this.mGravityOffsetY + f9));
                            break;
                        case 8388693:
                            PointF pointF9 = this.mBadgeCenter;
                            float f11 = this.mWidth;
                            float f12 = this.mGravityOffsetX;
                            float f13 = this.mBadgePadding;
                            pointF9.x = f11 - ((fHeight / 2.0f) + (f12 + f13));
                            pointF9.y = this.mHeight - ((this.mBadgeTextRect.height() / 2.0f) + (this.mGravityOffsetY + f13));
                            break;
                    }
                    e();
                }
                b(canvas, this.mBadgeCenter, badgeCircleRadius);
                return;
            }
            this.mDragQuadrant = d.c(this.mDragCenter, this.mRowBadgeCenter);
            g(this.mShowShadow);
            boolean z = fB < ((float) c.a(getContext(), 1.5f));
            this.mDragOutOfRange = z;
            if (z) {
                h(3);
                b(canvas, this.mDragCenter, badgeCircleRadius);
                return;
            }
            h(2);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "585935037")) {
                iSurgeon4.surgeon$dispatch("585935037", new Object[]{this, canvas, Float.valueOf(fB), Float.valueOf(badgeCircleRadius)});
            } else {
                PointF pointF10 = this.mDragCenter;
                float f14 = pointF10.y;
                PointF pointF11 = this.mRowBadgeCenter;
                float f15 = f14 - pointF11.y;
                float f16 = pointF10.x - pointF11.x;
                this.mInnertangentPoints.clear();
                if (f16 != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    double d = (-1.0d) / ((double) (f15 / f16));
                    d.a(this.mDragCenter, badgeCircleRadius, Double.valueOf(d), this.mInnertangentPoints);
                    d.a(this.mRowBadgeCenter, fB, Double.valueOf(d), this.mInnertangentPoints);
                } else {
                    d.a(this.mDragCenter, badgeCircleRadius, Double.valueOf(0.0d), this.mInnertangentPoints);
                    d.a(this.mRowBadgeCenter, fB, Double.valueOf(0.0d), this.mInnertangentPoints);
                }
                this.mDragPath.reset();
                Path path = this.mDragPath;
                PointF pointF12 = this.mRowBadgeCenter;
                float f17 = pointF12.x;
                float f18 = pointF12.y;
                int i = this.mDragQuadrant;
                path.addCircle(f17, f18, fB, (i == 1 || i == 2) ? Path.Direction.CCW : Path.Direction.CW);
                PointF pointF13 = this.mControlPoint;
                PointF pointF14 = this.mRowBadgeCenter;
                float f19 = pointF14.x;
                PointF pointF15 = this.mDragCenter;
                pointF13.x = (f19 + pointF15.x) / 2.0f;
                pointF13.y = (pointF14.y + pointF15.y) / 2.0f;
                this.mDragPath.moveTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
                Path path2 = this.mDragPath;
                PointF pointF16 = this.mControlPoint;
                path2.quadTo(pointF16.x, pointF16.y, this.mInnertangentPoints.get(0).x, this.mInnertangentPoints.get(0).y);
                this.mDragPath.lineTo(this.mInnertangentPoints.get(1).x, this.mInnertangentPoints.get(1).y);
                Path path3 = this.mDragPath;
                PointF pointF17 = this.mControlPoint;
                path3.quadTo(pointF17.x, pointF17.y, this.mInnertangentPoints.get(3).x, this.mInnertangentPoints.get(3).y);
                this.mDragPath.lineTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
                this.mDragPath.close();
                canvas.drawPath(this.mDragPath, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    this.mDragPath.reset();
                    this.mDragPath.moveTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
                    Path path4 = this.mDragPath;
                    PointF pointF18 = this.mControlPoint;
                    path4.quadTo(pointF18.x, pointF18.y, this.mInnertangentPoints.get(0).x, this.mInnertangentPoints.get(0).y);
                    this.mDragPath.moveTo(this.mInnertangentPoints.get(1).x, this.mInnertangentPoints.get(1).y);
                    Path path5 = this.mDragPath;
                    PointF pointF19 = this.mControlPoint;
                    path5.quadTo(pointF19.x, pointF19.y, this.mInnertangentPoints.get(3).x, this.mInnertangentPoints.get(3).y);
                    int i2 = this.mDragQuadrant;
                    if (i2 == 1 || i2 == 2) {
                        float f21 = this.mInnertangentPoints.get(2).x;
                        PointF pointF20 = this.mRowBadgeCenter;
                        float f22 = f21 - pointF20.x;
                        f = pointF20.y - this.mInnertangentPoints.get(2).y;
                        f2 = f22;
                    } else {
                        float f23 = this.mInnertangentPoints.get(3).x;
                        PointF pointF21 = this.mRowBadgeCenter;
                        f2 = f23 - pointF21.x;
                        f = pointF21.y - this.mInnertangentPoints.get(3).y;
                    }
                    double dAtan = Math.atan(f / f2);
                    int i3 = this.mDragQuadrant - 1;
                    float fE = 360.0f - ((float) d.e(d.d(i3 != 0 ? i3 : 4, dAtan)));
                    Path path6 = this.mDragPath;
                    PointF pointF22 = this.mRowBadgeCenter;
                    float f24 = pointF22.x;
                    float f25 = pointF22.y;
                    path6.addArc(f24 - fB, f25 - fB, f24 + fB, f25 + fB, fE, 180.0f);
                    canvas.drawPath(this.mDragPath, this.mBadgeBackgroundBorderPaint);
                }
            }
            b(canvas, this.mDragCenter, badgeCircleRadius);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122360229")) {
            iSurgeon.surgeon$dispatch("-1122360229", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x;
        RectF rectF;
        ISurgeon iSurgeon;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1954711738")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1954711738", new Object[]{this, motionEvent})).booleanValue();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.mDraggable && motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
                rectF = this.mBadgeBackgroundRect;
                if (x > rectF.left && x < rectF.right && y > rectF.top && y < rectF.bottom && this.mBadgeText != null) {
                    e();
                    this.mDragging = true;
                    h(1);
                    this.mDefalutRadius = c.a(getContext(), 7.0f);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    screenFromWindow(true);
                    this.mDragCenter.x = motionEvent.getRawX();
                    this.mDragCenter.y = motionEvent.getRawY();
                }
            }
        } else if (actionMasked == 1) {
            if (motionEvent.getPointerId(motionEvent.getActionIndex()) == 0 && this.mDragging) {
                this.mDragging = false;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1440521482")) {
                    iSurgeon.surgeon$dispatch("-1440521482", new Object[]{this});
                } else if (this.mDragOutOfRange) {
                    animateHide(this.mDragCenter);
                    h(5);
                } else {
                    reset();
                    h(4);
                }
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
                    this.mDragging = false;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1440521482")) {
                        iSurgeon.surgeon$dispatch("-1440521482", new Object[]{this});
                    } else if (this.mDragOutOfRange) {
                        animateHide(this.mDragCenter);
                        h(5);
                    } else {
                        reset();
                        h(4);
                    }
                }
            } else if (actionMasked == 5) {
                x = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (this.mDraggable) {
                    rectF = this.mBadgeBackgroundRect;
                    if (x > rectF.left) {
                        e();
                        this.mDragging = true;
                        h(1);
                        this.mDefalutRadius = c.a(getContext(), 7.0f);
                        getParent().requestDisallowInterceptTouchEvent(true);
                        screenFromWindow(true);
                        this.mDragCenter.x = motionEvent.getRawX();
                        this.mDragCenter.y = motionEvent.getRawY();
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
                    this.mDragging = false;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1440521482")) {
                        iSurgeon.surgeon$dispatch("-1440521482", new Object[]{this});
                    } else if (this.mDragOutOfRange) {
                        animateHide(this.mDragCenter);
                        h(5);
                    } else {
                        reset();
                        h(4);
                    }
                }
            }
        } else if (this.mDragging) {
            this.mDragCenter.x = motionEvent.getRawX();
            this.mDragCenter.y = motionEvent.getRawY();
            invalidate();
        }
        return this.mDragging || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722070403")) {
            iSurgeon.surgeon$dispatch("1722070403", new Object[]{this});
        } else {
            super.refreshDrawableState();
        }
    }

    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96354304")) {
            iSurgeon.surgeon$dispatch("96354304", new Object[]{this});
            return;
        }
        PointF pointF = this.mDragCenter;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.mDragQuadrant = 4;
        screenFromWindow(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    public void screenFromWindow(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244242431")) {
            iSurgeon.surgeon$dispatch("1244242431", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.mActivityRoot.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            bindTarget(this.mTargetView);
        }
    }

    public a setBadgeBackground(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1164210022") ? (a) iSurgeon.surgeon$dispatch("1164210022", new Object[]{this, drawable}) : setBadgeBackground(drawable, false);
    }

    public a setBadgeBackgroundColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583287730")) {
            return (a) iSurgeon.surgeon$dispatch("-1583287730", new Object[]{this, Integer.valueOf(i)});
        }
        this.mColorBackground = i;
        if (i == 0) {
            this.mBadgeTextPaint.setXfermode(null);
        } else {
            this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    public a setBadgeGravity(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807652533")) {
            return (a) iSurgeon.surgeon$dispatch("1807652533", new Object[]{this, Integer.valueOf(i)});
        }
        if (i != 8388659 && i != 8388661 && i != 8388691 && i != 8388693 && i != 17 && i != 49 && i != 81 && i != 8388627 && i != 8388629) {
            throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
        }
        this.mBadgeGravity = i;
        invalidate();
        return this;
    }

    public a setBadgeNumber(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741085692")) {
            return (a) iSurgeon.surgeon$dispatch("-741085692", new Object[]{this, Integer.valueOf(i)});
        }
        this.mBadgeNumber = i;
        if (i < 0) {
            this.mBadgeText = InitSecurityBridge.BLANK_STRING;
        } else if (i > 99) {
            this.mBadgeText = this.mExact ? String.valueOf(i) : "99+";
        } else if (i > 0 && i <= 99) {
            this.mBadgeText = String.valueOf(i);
        } else if (i == 0) {
            this.mBadgeText = null;
        }
        f();
        invalidate();
        return this;
    }

    public a setBadgePadding(float f, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801825981")) {
            return (a) iSurgeon.surgeon$dispatch("-1801825981", new Object[]{this, Float.valueOf(f), Boolean.valueOf(z)});
        }
        if (z) {
            f = c.a(getContext(), f);
        }
        this.mBadgePadding = f;
        a();
        invalidate();
        return this;
    }

    public a setBadgeText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269596609")) {
            return (a) iSurgeon.surgeon$dispatch("-269596609", new Object[]{this, str});
        }
        this.mBadgeText = str;
        this.mBadgeNumber = 1;
        f();
        invalidate();
        return this;
    }

    public a setBadgeTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32781555")) {
            return (a) iSurgeon.surgeon$dispatch("-32781555", new Object[]{this, Integer.valueOf(i)});
        }
        this.mColorBadgeText = i;
        invalidate();
        return this;
    }

    public a setBadgeTextSize(float f, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047344854")) {
            return (a) iSurgeon.surgeon$dispatch("1047344854", new Object[]{this, Float.valueOf(f), Boolean.valueOf(z)});
        }
        if (z) {
            f = c.a(getContext(), f);
        }
        this.mBadgeTextSize = f;
        f();
        invalidate();
        return this;
    }

    public a setExactMode(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824639907")) {
            return (a) iSurgeon.surgeon$dispatch("-824639907", new Object[]{this, Boolean.valueOf(z)});
        }
        this.mExact = z;
        int i = this.mBadgeNumber;
        if (i > 99) {
            setBadgeNumber(i);
        }
        return this;
    }

    public a setGravityOffset(float f, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2015961030") ? (a) iSurgeon.surgeon$dispatch("2015961030", new Object[]{this, Float.valueOf(f), Boolean.valueOf(z)}) : setGravityOffset(f, f, z);
    }

    public a setOnDragStateChangedListener(a.InterfaceC0058a interfaceC0058a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196465015")) {
            return (a) iSurgeon.surgeon$dispatch("196465015", new Object[]{this, interfaceC0058a});
        }
        this.mDraggable = interfaceC0058a != null;
        return this;
    }

    public a setShowShadow(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855748942")) {
            return (a) iSurgeon.surgeon$dispatch("-855748942", new Object[]{this, Boolean.valueOf(z)});
        }
        this.mShowShadow = z;
        invalidate();
        return this;
    }

    public a stroke(int i, float f, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577376130")) {
            return (a) iSurgeon.surgeon$dispatch("577376130", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Boolean.valueOf(z)});
        }
        this.mColorBackgroundBorder = i;
        if (z) {
            f = c.a(getContext(), f);
        }
        this.mBackgroundBorderWidth = f;
        invalidate();
        return this;
    }

    public a setBadgeBackground(Drawable drawable, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256855118")) {
            return (a) iSurgeon.surgeon$dispatch("-1256855118", new Object[]{this, drawable, Boolean.valueOf(z)});
        }
        this.mDrawableBackgroundClip = z;
        this.mDrawableBackground = drawable;
        a();
        invalidate();
        return this;
    }

    public a setGravityOffset(float f, float f2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743378882")) {
            return (a) iSurgeon.surgeon$dispatch("-743378882", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Boolean.valueOf(z)});
        }
        if (z) {
            f = c.a(getContext(), f);
        }
        this.mGravityOffsetX = f;
        if (z) {
            f2 = c.a(getContext(), f2);
        }
        this.mGravityOffsetY = f2;
        invalidate();
        return this;
    }
}
