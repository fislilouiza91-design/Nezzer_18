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
import com.taobao.metrickit.event.EventCenter;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.export.extension.UCCore;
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
    protected a.InterfaceC0190a mDragStateChangedListener;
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
        public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-756418798")) {
                iSurgeon.surgeon$dispatch("-756418798", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
                return;
            }
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        public void onMeasure(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1294746400")) {
                iSurgeon.surgeon$dispatch("-1294746400", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            View view = null;
            View view2 = null;
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                if (childAt instanceof QBadgeView) {
                    view2 = childAt;
                } else {
                    view = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i12, i13);
                return;
            }
            view.measure(i12, i13);
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK));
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
        float f12;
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
            f12 = this.mBadgePadding;
        } else {
            fWidth = this.mBadgeTextRect.width() / 2.0f;
            f12 = this.mBadgePadding;
        }
        return (f12 * 0.5f) + fWidth;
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
                canvas.drawRoundRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), canvas.getHeight() / 2.0f, canvas.getHeight() / 2.0f, this.mBadgeBackgroundPaint);
            } else {
                int i12 = ((int) badgeCircleRadius) * 2;
                this.mBitmapClip = Bitmap.createBitmap(i12, i12, Bitmap.Config.ARGB_4444);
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

    public final void b(Canvas canvas, PointF pointF, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298425582")) {
            iSurgeon.surgeon$dispatch("298425582", new Object[]{this, canvas, pointF, Float.valueOf(f12)});
            return;
        }
        if (pointF.x == -1000.0f && pointF.y == -1000.0f) {
            return;
        }
        if (this.mBadgeText.isEmpty() || this.mBadgeText.length() == 1) {
            RectF rectF = this.mBadgeBackgroundRect;
            float f13 = pointF.x;
            float f14 = (int) f12;
            rectF.left = f13 - f14;
            float f15 = pointF.y;
            rectF.top = f15 - f14;
            rectF.right = f13 + f14;
            rectF.bottom = f14 + f15;
            if (this.mDrawableBackground != null) {
                c(canvas);
            } else {
                canvas.drawCircle(f13, f15, f12, this.mBadgeBackgroundPaint);
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    canvas.drawCircle(pointF.x, pointF.y, f12, this.mBadgeBackgroundBorderPaint);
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
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    canvas.drawRoundRect(this.mBadgeBackgroundRect, fHeight, fHeight, this.mBadgeBackgroundBorderPaint);
                }
            }
        }
        if (this.mBadgeText.isEmpty()) {
            return;
        }
        String str = this.mBadgeText;
        float f16 = pointF.x;
        RectF rectF2 = this.mBadgeBackgroundRect;
        float f17 = rectF2.bottom + rectF2.top;
        Paint.FontMetrics fontMetrics = this.mBadgeTextFontMetrics;
        canvas.drawText(str, f16, ((f17 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.mBadgeTextPaint);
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
        this.mBadgeBackgroundPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.mBadgeBackgroundRect;
        int i12 = (int) rectF.left;
        int i13 = (int) rectF.top;
        int width = (int) rectF.right;
        int height = (int) rectF.bottom;
        if (this.mDrawableBackgroundClip) {
            width = this.mBitmapClip.getWidth() + i12;
            height = this.mBitmapClip.getHeight() + i13;
            canvas2 = canvas;
            canvas2.saveLayer(i12, i13, width, height, null, 31);
        } else {
            canvas2 = canvas;
        }
        this.mDrawableBackground.setBounds(i12, i13, width, height);
        this.mDrawableBackground.draw(canvas2);
        if (!this.mDrawableBackgroundClip) {
            canvas2.drawRect(this.mBadgeBackgroundRect, this.mBadgeBackgroundBorderPaint);
            return;
        }
        this.mBadgeBackgroundPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas2.drawBitmap(this.mBitmapClip, i12, i13, this.mBadgeBackgroundPaint);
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
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.mBadgeText)) {
            RectF rectF2 = this.mBadgeTextRect;
            rectF2.right = 0.0f;
            rectF2.bottom = 0.0f;
        } else {
            this.mBadgeTextPaint.setTextSize(this.mBadgeTextSize);
            this.mBadgeTextRect.right = this.mBadgeTextPaint.measureText(this.mBadgeText);
            Paint.FontMetrics fontMetrics = this.mBadgeTextPaint.getFontMetrics();
            this.mBadgeTextFontMetrics = fontMetrics;
            this.mBadgeTextRect.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        a();
    }

    public final void g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926233974")) {
            iSurgeon.surgeon$dispatch("926233974", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        int iA = c.a(getContext(), 1.0f);
        int iA2 = c.a(getContext(), 1.5f);
        int i12 = this.mDragQuadrant;
        if (i12 == 1) {
            iA = c.a(getContext(), 1.0f);
            iA2 = c.a(getContext(), -1.5f);
        } else if (i12 == 2) {
            iA = c.a(getContext(), -1.0f);
            iA2 = c.a(getContext(), -1.5f);
        } else if (i12 == 3) {
            iA = c.a(getContext(), -1.0f);
            iA2 = c.a(getContext(), 1.5f);
        } else if (i12 == 4) {
            iA = c.a(getContext(), 1.0f);
            iA2 = c.a(getContext(), 1.5f);
        }
        this.mBadgeBackgroundPaint.setShadowLayer(z12 ? c.a(getContext(), 2.0f) : 0.0f, iA, iA2, 855638016);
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

    public float getBadgePadding(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703967449")) {
            return ((Float) iSurgeon.surgeon$dispatch("703967449", new Object[]{this, Boolean.valueOf(z12)})).floatValue();
        }
        return z12 ? c.b(this.mBadgePadding, getContext()) : this.mBadgePadding;
    }

    public String getBadgeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367271489") ? (String) iSurgeon.surgeon$dispatch("-1367271489", new Object[]{this}) : this.mBadgeText;
    }

    public int getBadgeTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1223506631") ? ((Integer) iSurgeon.surgeon$dispatch("-1223506631", new Object[]{this})).intValue() : this.mColorBadgeText;
    }

    public float getBadgeTextSize(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251016580")) {
            return ((Float) iSurgeon.surgeon$dispatch("251016580", new Object[]{this, Boolean.valueOf(z12)})).floatValue();
        }
        return z12 ? c.b(this.mBadgeTextSize, getContext()) : this.mBadgeTextSize;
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

    public float getGravityOffsetX(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860850786")) {
            return ((Float) iSurgeon.surgeon$dispatch("860850786", new Object[]{this, Boolean.valueOf(z12)})).floatValue();
        }
        return z12 ? c.b(this.mGravityOffsetX, getContext()) : this.mGravityOffsetX;
    }

    public float getGravityOffsetY(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861774307")) {
            return ((Float) iSurgeon.surgeon$dispatch("861774307", new Object[]{this, Boolean.valueOf(z12)})).floatValue();
        }
        return z12 ? c.b(this.mGravityOffsetY, getContext()) : this.mGravityOffsetY;
    }

    public View getTargetView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-921545755") ? (View) iSurgeon.surgeon$dispatch("-921545755", new Object[]{this}) : this.mTargetView;
    }

    public final void h(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306367489")) {
            iSurgeon.surgeon$dispatch("1306367489", new Object[]{this, Integer.valueOf(i12)});
        }
    }

    public void hide(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328485765")) {
            iSurgeon.surgeon$dispatch("-1328485765", new Object[]{this, Boolean.valueOf(z12)});
        } else if (!z12 || this.mActivityRoot == null) {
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
        float f12;
        float f13;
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
                        case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                            PointF pointF2 = this.mBadgeCenter;
                            pointF2.x = this.mWidth / 2.0f;
                            pointF2.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + this.mBadgePadding;
                            break;
                        case EventCenter.EVENT_CPU_LOAD /* 81 */:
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
                            float f14 = this.mGravityOffsetX;
                            float f15 = this.mBadgePadding;
                            pointF6.x = (fHeight / 2.0f) + f14 + f15;
                            pointF6.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + f15;
                            break;
                        case 8388661:
                            PointF pointF7 = this.mBadgeCenter;
                            float f16 = this.mWidth;
                            float f17 = this.mGravityOffsetX;
                            float f18 = this.mBadgePadding;
                            pointF7.x = f16 - ((fHeight / 2.0f) + (f17 + f18));
                            pointF7.y = (this.mBadgeTextRect.height() / 2.0f) + this.mGravityOffsetY + f18;
                            break;
                        case 8388691:
                            PointF pointF8 = this.mBadgeCenter;
                            float f19 = this.mGravityOffsetX;
                            float f22 = this.mBadgePadding;
                            pointF8.x = (fHeight / 2.0f) + f19 + f22;
                            pointF8.y = this.mHeight - ((this.mBadgeTextRect.height() / 2.0f) + (this.mGravityOffsetY + f22));
                            break;
                        case 8388693:
                            PointF pointF9 = this.mBadgeCenter;
                            float f23 = this.mWidth;
                            float f24 = this.mGravityOffsetX;
                            float f25 = this.mBadgePadding;
                            pointF9.x = f23 - ((fHeight / 2.0f) + (f24 + f25));
                            pointF9.y = this.mHeight - ((this.mBadgeTextRect.height() / 2.0f) + (this.mGravityOffsetY + f25));
                            break;
                    }
                    e();
                }
                b(canvas, this.mBadgeCenter, badgeCircleRadius);
                return;
            }
            this.mDragQuadrant = d.c(this.mDragCenter, this.mRowBadgeCenter);
            g(this.mShowShadow);
            boolean z12 = fB < ((float) c.a(getContext(), 1.5f));
            this.mDragOutOfRange = z12;
            if (z12) {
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
                float f26 = pointF10.y;
                PointF pointF11 = this.mRowBadgeCenter;
                float f27 = f26 - pointF11.y;
                float f28 = pointF10.x - pointF11.x;
                this.mInnertangentPoints.clear();
                if (f28 != 0.0f) {
                    double d12 = (-1.0d) / ((double) (f27 / f28));
                    d.a(this.mDragCenter, badgeCircleRadius, Double.valueOf(d12), this.mInnertangentPoints);
                    d.a(this.mRowBadgeCenter, fB, Double.valueOf(d12), this.mInnertangentPoints);
                } else {
                    d.a(this.mDragCenter, badgeCircleRadius, Double.valueOf(0.0d), this.mInnertangentPoints);
                    d.a(this.mRowBadgeCenter, fB, Double.valueOf(0.0d), this.mInnertangentPoints);
                }
                this.mDragPath.reset();
                Path path = this.mDragPath;
                PointF pointF12 = this.mRowBadgeCenter;
                float f29 = pointF12.x;
                float f32 = pointF12.y;
                int i12 = this.mDragQuadrant;
                path.addCircle(f29, f32, fB, (i12 == 1 || i12 == 2) ? Path.Direction.CCW : Path.Direction.CW);
                PointF pointF13 = this.mControlPoint;
                PointF pointF14 = this.mRowBadgeCenter;
                float f33 = pointF14.x;
                PointF pointF15 = this.mDragCenter;
                pointF13.x = (f33 + pointF15.x) / 2.0f;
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
                if (this.mColorBackgroundBorder != 0 && this.mBackgroundBorderWidth > 0.0f) {
                    this.mDragPath.reset();
                    this.mDragPath.moveTo(this.mInnertangentPoints.get(2).x, this.mInnertangentPoints.get(2).y);
                    Path path4 = this.mDragPath;
                    PointF pointF18 = this.mControlPoint;
                    path4.quadTo(pointF18.x, pointF18.y, this.mInnertangentPoints.get(0).x, this.mInnertangentPoints.get(0).y);
                    this.mDragPath.moveTo(this.mInnertangentPoints.get(1).x, this.mInnertangentPoints.get(1).y);
                    Path path5 = this.mDragPath;
                    PointF pointF19 = this.mControlPoint;
                    path5.quadTo(pointF19.x, pointF19.y, this.mInnertangentPoints.get(3).x, this.mInnertangentPoints.get(3).y);
                    int i13 = this.mDragQuadrant;
                    if (i13 == 1 || i13 == 2) {
                        float f34 = this.mInnertangentPoints.get(2).x;
                        PointF pointF20 = this.mRowBadgeCenter;
                        float f35 = f34 - pointF20.x;
                        f12 = pointF20.y - this.mInnertangentPoints.get(2).y;
                        f13 = f35;
                    } else {
                        float f36 = this.mInnertangentPoints.get(3).x;
                        PointF pointF21 = this.mRowBadgeCenter;
                        f13 = f36 - pointF21.x;
                        f12 = pointF21.y - this.mInnertangentPoints.get(3).y;
                    }
                    double dAtan = Math.atan(f12 / f13);
                    int i14 = this.mDragQuadrant - 1;
                    float fE = 360.0f - ((float) d.e(d.d(i14 != 0 ? i14 : 4, dAtan)));
                    Path path6 = this.mDragPath;
                    PointF pointF22 = this.mRowBadgeCenter;
                    float f37 = pointF22.x;
                    float f38 = pointF22.y;
                    path6.addArc(f37 - fB, f38 - fB, f37 + fB, f38 + fB, fE, 180.0f);
                    canvas.drawPath(this.mDragPath, this.mBadgeBackgroundBorderPaint);
                }
            }
            b(canvas, this.mDragCenter, badgeCircleRadius);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122360229")) {
            iSurgeon.surgeon$dispatch("-1122360229", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onSizeChanged(i12, i13, i14, i15);
        this.mWidth = i12;
        this.mHeight = i13;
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
        float x12;
        RectF rectF;
        ISurgeon iSurgeon;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1954711738")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1954711738", new Object[]{this, motionEvent})).booleanValue();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            if (this.mDraggable && motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
                rectF = this.mBadgeBackgroundRect;
                if (x12 > rectF.left && x12 < rectF.right && y12 > rectF.top && y12 < rectF.bottom && this.mBadgeText != null) {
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
                x12 = motionEvent.getX();
                float y13 = motionEvent.getY();
                if (this.mDraggable) {
                    rectF = this.mBadgeBackgroundRect;
                    if (x12 > rectF.left) {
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

    public void screenFromWindow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244242431")) {
            iSurgeon.surgeon$dispatch("1244242431", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z12) {
            this.mActivityRoot.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            bindTarget(this.mTargetView);
        }
    }

    public a setBadgeBackground(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1164210022") ? (a) iSurgeon.surgeon$dispatch("1164210022", new Object[]{this, drawable}) : setBadgeBackground(drawable, false);
    }

    public a setBadgeBackgroundColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583287730")) {
            return (a) iSurgeon.surgeon$dispatch("-1583287730", new Object[]{this, Integer.valueOf(i12)});
        }
        this.mColorBackground = i12;
        if (i12 == 0) {
            this.mBadgeTextPaint.setXfermode(null);
        } else {
            this.mBadgeTextPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    public a setBadgeGravity(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807652533")) {
            return (a) iSurgeon.surgeon$dispatch("1807652533", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 != 8388659 && i12 != 8388661 && i12 != 8388691 && i12 != 8388693 && i12 != 17 && i12 != 49 && i12 != 81 && i12 != 8388627 && i12 != 8388629) {
            throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
        }
        this.mBadgeGravity = i12;
        invalidate();
        return this;
    }

    public a setBadgeNumber(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741085692")) {
            return (a) iSurgeon.surgeon$dispatch("-741085692", new Object[]{this, Integer.valueOf(i12)});
        }
        this.mBadgeNumber = i12;
        if (i12 < 0) {
            this.mBadgeText = "";
        } else if (i12 > 99) {
            this.mBadgeText = this.mExact ? String.valueOf(i12) : "99+";
        } else if (i12 > 0 && i12 <= 99) {
            this.mBadgeText = String.valueOf(i12);
        } else if (i12 == 0) {
            this.mBadgeText = null;
        }
        f();
        invalidate();
        return this;
    }

    public a setBadgePadding(float f12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801825981")) {
            return (a) iSurgeon.surgeon$dispatch("-1801825981", new Object[]{this, Float.valueOf(f12), Boolean.valueOf(z12)});
        }
        if (z12) {
            f12 = c.a(getContext(), f12);
        }
        this.mBadgePadding = f12;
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

    public a setBadgeTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32781555")) {
            return (a) iSurgeon.surgeon$dispatch("-32781555", new Object[]{this, Integer.valueOf(i12)});
        }
        this.mColorBadgeText = i12;
        invalidate();
        return this;
    }

    public a setBadgeTextSize(float f12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047344854")) {
            return (a) iSurgeon.surgeon$dispatch("1047344854", new Object[]{this, Float.valueOf(f12), Boolean.valueOf(z12)});
        }
        if (z12) {
            f12 = c.a(getContext(), f12);
        }
        this.mBadgeTextSize = f12;
        f();
        invalidate();
        return this;
    }

    public a setExactMode(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824639907")) {
            return (a) iSurgeon.surgeon$dispatch("-824639907", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.mExact = z12;
        int i12 = this.mBadgeNumber;
        if (i12 > 99) {
            setBadgeNumber(i12);
        }
        return this;
    }

    public a setGravityOffset(float f12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2015961030") ? (a) iSurgeon.surgeon$dispatch("2015961030", new Object[]{this, Float.valueOf(f12), Boolean.valueOf(z12)}) : setGravityOffset(f12, f12, z12);
    }

    public a setOnDragStateChangedListener(a.InterfaceC0190a interfaceC0190a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196465015")) {
            return (a) iSurgeon.surgeon$dispatch("196465015", new Object[]{this, interfaceC0190a});
        }
        this.mDraggable = interfaceC0190a != null;
        return this;
    }

    public a setShowShadow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855748942")) {
            return (a) iSurgeon.surgeon$dispatch("-855748942", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.mShowShadow = z12;
        invalidate();
        return this;
    }

    public a stroke(int i12, float f12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577376130")) {
            return (a) iSurgeon.surgeon$dispatch("577376130", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Boolean.valueOf(z12)});
        }
        this.mColorBackgroundBorder = i12;
        if (z12) {
            f12 = c.a(getContext(), f12);
        }
        this.mBackgroundBorderWidth = f12;
        invalidate();
        return this;
    }

    public a setBadgeBackground(Drawable drawable, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256855118")) {
            return (a) iSurgeon.surgeon$dispatch("-1256855118", new Object[]{this, drawable, Boolean.valueOf(z12)});
        }
        this.mDrawableBackgroundClip = z12;
        this.mDrawableBackground = drawable;
        a();
        invalidate();
        return this;
    }

    public a setGravityOffset(float f12, float f13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743378882")) {
            return (a) iSurgeon.surgeon$dispatch("-743378882", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Boolean.valueOf(z12)});
        }
        if (z12) {
            f12 = c.a(getContext(), f12);
        }
        this.mGravityOffsetX = f12;
        if (z12) {
            f13 = c.a(getContext(), f13);
        }
        this.mGravityOffsetY = f13;
        invalidate();
        return this;
    }
}
