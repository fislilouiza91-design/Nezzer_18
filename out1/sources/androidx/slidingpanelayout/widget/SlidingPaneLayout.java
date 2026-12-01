package androidx.slidingpanelayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.customview.view.AbsSavedState;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f3374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f3382l;
    final c2.c mDragHelper;
    boolean mIsUnableToDrag;
    final ArrayList<b> mPostedRunnables;
    boolean mPreservedOpenState;
    float mSlideOffset;
    int mSlideRange;
    View mSlideableView;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3388a;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel, null);
            this.f3388a = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3388a ? 1 : 0);
        }
    }

    public class a extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f3389a = new Rect();

        public a() {
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(wVar.f16548a);
            w wVar2 = new w(accessibilityNodeInfoObtain);
            super.onInitializeAccessibilityNodeInfo(view, wVar2);
            Rect rect = this.f3389a;
            wVar2.e(rect);
            wVar.h(rect);
            accessibilityNodeInfoObtain.getBoundsInScreen(rect);
            AccessibilityNodeInfo accessibilityNodeInfo = wVar.f16548a;
            accessibilityNodeInfo.setBoundsInScreen(rect);
            accessibilityNodeInfo.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
            accessibilityNodeInfo.setPackageName(accessibilityNodeInfoObtain.getPackageName());
            wVar.j(accessibilityNodeInfoObtain.getClassName());
            wVar.n(accessibilityNodeInfoObtain.getContentDescription());
            wVar.o(accessibilityNodeInfoObtain.isEnabled());
            wVar.k(accessibilityNodeInfoObtain.isClickable());
            wVar.p(accessibilityNodeInfoObtain.isFocusable());
            accessibilityNodeInfo.setFocused(accessibilityNodeInfoObtain.isFocused());
            accessibilityNodeInfo.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
            accessibilityNodeInfo.setSelected(accessibilityNodeInfoObtain.isSelected());
            accessibilityNodeInfo.setLongClickable(accessibilityNodeInfoObtain.isLongClickable());
            wVar.a(accessibilityNodeInfoObtain.getActions());
            accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities());
            wVar.j(SlidingPaneLayout.class.getName());
            wVar.f16549b = -1;
            accessibilityNodeInfo.setSource(view);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            Object objF = ViewCompat.d.f(view);
            if (objF instanceof View) {
                accessibilityNodeInfo.setParent((View) objF);
            }
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            int childCount = slidingPaneLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = slidingPaneLayout.getChildAt(i10);
                if (!slidingPaneLayout.isDimmed(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.d.s(childAt, 1);
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (SlidingPaneLayout.this.isDimmed(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3391a;

        public b(View view) {
            this.f3391a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f3391a;
            ViewParent parent = view.getParent();
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (parent == slidingPaneLayout) {
                view.setLayerType(0, null);
                slidingPaneLayout.invalidateChildRegion(view);
            }
            slidingPaneLayout.mPostedRunnables.remove(this);
        }
    }

    public class c extends c2.c.AbstractC0048c {
        public c() {
        }

        @Override // c2.c.AbstractC0048c
        public final int a(int i10, int i11, View view) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            LayoutParams layoutParams = (LayoutParams) slidingPaneLayout.mSlideableView.getLayoutParams();
            if (!slidingPaneLayout.isLayoutRtlSupport()) {
                int paddingLeft = slidingPaneLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                return Math.min(Math.max(i10, paddingLeft), slidingPaneLayout.mSlideRange + paddingLeft);
            }
            int width = slidingPaneLayout.getWidth() - (slidingPaneLayout.mSlideableView.getWidth() + (slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
            return Math.max(Math.min(i10, width), width - slidingPaneLayout.mSlideRange);
        }

        @Override // c2.c.AbstractC0048c
        public final int b(int i10, int i11, View view) {
            return view.getTop();
        }

        @Override // c2.c.AbstractC0048c
        public final int c(View view) {
            return SlidingPaneLayout.this.mSlideRange;
        }

        @Override // c2.c.AbstractC0048c
        public final void e(int i10, int i11) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.mDragHelper.c(i11, slidingPaneLayout.mSlideableView);
        }

        @Override // c2.c.AbstractC0048c
        public final void g(int i10, View view) {
            SlidingPaneLayout.this.setAllChildrenVisible();
        }

        @Override // c2.c.AbstractC0048c
        public final void h(int i10) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.mDragHelper.f4612a == 0) {
                if (slidingPaneLayout.mSlideOffset != 0.0f) {
                    slidingPaneLayout.dispatchOnPanelOpened(slidingPaneLayout.mSlideableView);
                    slidingPaneLayout.mPreservedOpenState = true;
                } else {
                    slidingPaneLayout.updateObscuredViewsVisibility(slidingPaneLayout.mSlideableView);
                    slidingPaneLayout.dispatchOnPanelClosed(slidingPaneLayout.mSlideableView);
                    slidingPaneLayout.mPreservedOpenState = false;
                }
            }
        }

        @Override // c2.c.AbstractC0048c
        public final void i(int i10, int i11, View view) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.onPanelDragged(i10);
            slidingPaneLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final void j(View view, float f10, float f11) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.isLayoutRtlSupport()) {
                int paddingRight = slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f10 < 0.0f || (f10 == 0.0f && slidingPaneLayout.mSlideOffset > 0.5f)) {
                    paddingRight += slidingPaneLayout.mSlideRange;
                }
                paddingLeft = (slidingPaneLayout.getWidth() - paddingRight) - slidingPaneLayout.mSlideableView.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + slidingPaneLayout.getPaddingLeft();
                if (f10 > 0.0f || (f10 == 0.0f && slidingPaneLayout.mSlideOffset > 0.5f)) {
                    paddingLeft += slidingPaneLayout.mSlideRange;
                }
            }
            slidingPaneLayout.mDragHelper.s(paddingLeft, view.getTop());
            slidingPaneLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final boolean k(int i10, View view) {
            if (SlidingPaneLayout.this.mIsUnableToDrag) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).f3385b;
        }
    }

    public interface d {
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a(int i10, View view, float f10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f10 > 0.0f && i10 != 0) {
            int i11 = (i10 & AHEWidgetNode.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & i10) >>> 24) * f10)) << 24);
            if (layoutParams.f3387d == null) {
                layoutParams.f3387d = new Paint();
            }
            layoutParams.f3387d.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.f3387d);
            }
            invalidateChildRegion(view);
            return;
        }
        if (view.getLayerType() != 0) {
            Paint paint = layoutParams.f3387d;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            b bVar = new b(view);
            this.mPostedRunnables.add(bVar);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.m(this, bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void b(float f10) {
        boolean z10;
        boolean zIsLayoutRtlSupport = isLayoutRtlSupport();
        LayoutParams layoutParams = (LayoutParams) this.mSlideableView.getLayoutParams();
        if (!layoutParams.f3386c) {
            z10 = false;
        } else if ((zIsLayoutRtlSupport ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) <= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.mSlideableView) {
                float f11 = 1.0f - this.f3377g;
                int i11 = this.f3378h;
                this.f3377g = f10;
                int i12 = ((int) (f11 * i11)) - ((int) ((1.0f - f10) * i11));
                if (zIsLayoutRtlSupport) {
                    i12 = -i12;
                }
                childAt.offsetLeftAndRight(i12);
                if (z10) {
                    float f12 = this.f3377g;
                    a(this.f3372b, childAt, zIsLayoutRtlSupport ? f12 - 1.0f : 1.0f - f12);
                }
            }
        }
    }

    public boolean canScroll(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && canScroll(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (!z10) {
            return false;
        }
        if (!isLayoutRtlSupport()) {
            i10 = -i10;
        }
        return view.canScrollHorizontally(i10);
    }

    @Deprecated
    public boolean canSlide() {
        return this.f3376f;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public boolean closePane() {
        if (!this.f3381k && !smoothSlideTo(0.0f, 0)) {
            return false;
        }
        this.mPreservedOpenState = false;
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mDragHelper.h()) {
            if (!this.f3376f) {
                this.mDragHelper.a();
            } else {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }
    }

    public void dispatchOnPanelClosed(View view) {
        sendAccessibilityEvent(32);
    }

    public void dispatchOnPanelOpened(View view) {
        sendAccessibilityEvent(32);
    }

    public void dispatchOnPanelSlide(View view) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int right;
        super.draw(canvas);
        Drawable drawable = isLayoutRtlSupport() ? this.f3374d : this.f3373c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (isLayoutRtlSupport()) {
            right = childAt.getRight();
            i10 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i11 = left - intrinsicWidth;
            i10 = left;
            right = i11;
        }
        drawable.setBounds(right, top, i10, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f3376f && !layoutParams.f3385b && this.mSlideableView != null) {
            Rect rect = this.f3382l;
            canvas.getClipBounds(rect);
            if (isLayoutRtlSupport()) {
                rect.left = Math.max(rect.left, this.mSlideableView.getRight());
            } else {
                rect.right = Math.min(rect.right, this.mSlideableView.getLeft());
            }
            canvas.clipRect(rect);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams2 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams2.f3384a = 0.0f;
            return layoutParams2;
        }
        LayoutParams layoutParams3 = new LayoutParams(layoutParams);
        layoutParams3.f3384a = 0.0f;
        return layoutParams3;
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.f3372b;
    }

    @Px
    public int getParallaxDistance() {
        return this.f3378h;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.f3371a;
    }

    public void invalidateChildRegion(View view) {
        Paint paint = ((LayoutParams) view.getLayoutParams()).f3387d;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.e.i(view, paint);
    }

    public boolean isDimmed(View view) {
        if (view == null) {
            return false;
        }
        return this.f3376f && ((LayoutParams) view.getLayoutParams()).f3386c && this.mSlideOffset > 0.0f;
    }

    public boolean isLayoutRtlSupport() {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return ViewCompat.e.d(this) == 1;
    }

    public boolean isOpen() {
        return !this.f3376f || this.mSlideOffset == 1.0f;
    }

    public boolean isSlideable() {
        return this.f3376f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3381k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3381k = true;
        int size = this.mPostedRunnables.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mPostedRunnables.get(i10).run();
        }
        this.mPostedRunnables.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f3376f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            c2.c cVar = this.mDragHelper;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            cVar.getClass();
            this.mPreservedOpenState = !c2.c.l(x10, y10, childAt);
        }
        if (!this.f3376f || (this.mIsUnableToDrag && actionMasked != 0)) {
            this.mDragHelper.b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.mDragHelper.b();
            return false;
        }
        if (actionMasked == 0) {
            this.mIsUnableToDrag = false;
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f3379i = x11;
            this.f3380j = y11;
            c2.c cVar2 = this.mDragHelper;
            View view = this.mSlideableView;
            cVar2.getClass();
            if (c2.c.l((int) x11, (int) y11, view) && isDimmed(this.mSlideableView)) {
                z10 = true;
            }
            return !this.mDragHelper.t(motionEvent) || z10;
        }
        if (actionMasked == 2) {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            float fAbs = Math.abs(x12 - this.f3379i);
            float fAbs2 = Math.abs(y12 - this.f3380j);
            c2.c cVar3 = this.mDragHelper;
            if (fAbs > cVar3.f4613b && fAbs2 > fAbs) {
                cVar3.b();
                this.mIsUnableToDrag = true;
                return false;
            }
        }
        z10 = false;
        if (this.mDragHelper.t(motionEvent)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean zIsLayoutRtlSupport = isLayoutRtlSupport();
        if (zIsLayoutRtlSupport) {
            this.mDragHelper.f4627p = 2;
        } else {
            this.mDragHelper.f4627p = 1;
        }
        int i19 = i12 - i10;
        int paddingRight = zIsLayoutRtlSupport ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zIsLayoutRtlSupport ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f3381k) {
            this.mSlideOffset = (this.f3376f && this.mPreservedOpenState) ? 1.0f : 0.0f;
        }
        int i20 = paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f3385b) {
                    int i22 = i19 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i22 - this.f3375e) - i20) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.mSlideRange = iMin;
                    int i23 = zIsLayoutRtlSupport ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f3386c = (measuredWidth / 2) + ((i20 + i23) + iMin) > i22;
                    float f10 = iMin;
                    int i24 = (int) (this.mSlideOffset * f10);
                    i14 = i23 + i24 + i20;
                    this.mSlideOffset = i24 / f10;
                } else {
                    if (!this.f3376f || (i15 = this.f3378h) == 0) {
                        i14 = paddingRight;
                    } else {
                        i16 = (int) ((1.0f - this.mSlideOffset) * i15);
                        i14 = paddingRight;
                    }
                    if (zIsLayoutRtlSupport) {
                        i18 = (i19 - i14) + i16;
                        i17 = i18 - measuredWidth;
                    } else {
                        i17 = i14 - i16;
                        i18 = i17 + measuredWidth;
                    }
                    childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                    i20 = i14;
                    paddingRight = childAt.getWidth() + paddingRight;
                }
                i16 = 0;
                if (zIsLayoutRtlSupport) {
                    i18 = (i19 - i14) + i16;
                    i17 = i18 - measuredWidth;
                } else {
                    i17 = i14 - i16;
                    i18 = i17 + measuredWidth;
                }
                childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                i20 = i14;
                paddingRight = childAt.getWidth() + paddingRight;
            }
        }
        if (this.f3381k) {
            if (this.f3376f) {
                if (this.f3378h != 0) {
                    b(this.mSlideOffset);
                }
                if (((LayoutParams) this.mSlideableView.getLayoutParams()).f3386c) {
                    a(this.f3371a, this.mSlideableView, this.mSlideOffset);
                }
            } else {
                for (int i25 = 0; i25 < childCount; i25++) {
                    a(this.f3371a, getChildAt(i25), 0.0f);
                }
            }
            updateObscuredViewsVisibility(this.mSlideableView);
        }
        this.f3381k = false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[PHI: r13
      0x00a5: PHI (r13v2 float) = (r13v1 float), (r13v3 float) binds: [B:32:0x009d, B:34:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0103  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:69:0x012b  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingTop;
        int iMin;
        int i12;
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int i15;
        int iMakeMeasureSpec2;
        int i16;
        int i17;
        int iMakeMeasureSpec3;
        int i18;
        int iMakeMeasureSpec4;
        int measuredHeight;
        boolean z10;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            }
            if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = 300;
            }
        }
        boolean z11 = false;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        } else if (mode2 != 1073741824) {
            iMin = 0;
            paddingTop = 0;
        } else {
            iMin = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        this.mSlideableView = null;
        int i19 = paddingLeft;
        int i20 = 0;
        boolean z12 = false;
        float f10 = 0.0f;
        while (true) {
            i12 = 8;
            if (i20 >= childCount) {
                break;
            }
            View childAt = getChildAt(i20);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.f3386c = z11;
            } else {
                float f11 = layoutParams.f3384a;
                if (f11 > 0.0f) {
                    f10 += f11;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width != 0) {
                        i16 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        i17 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                        if (i17 == -2) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i16, Integer.MIN_VALUE);
                        } else if (i17 == -1) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i16, 1073741824);
                        } else {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
                        }
                        i18 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                        if (i18 == -2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                        } else if (i18 == -1) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                        }
                        childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                        int measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                        if (mode2 == Integer.MIN_VALUE && measuredHeight > iMin) {
                            iMin = Math.min(measuredHeight, paddingTop);
                        }
                        i19 -= measuredWidth;
                        if (i19 < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        layoutParams.f3385b = z10;
                        z12 |= z10;
                        if (z10) {
                            this.mSlideableView = childAt;
                        }
                    }
                } else {
                    i16 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    i17 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    if (i17 == -2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i16, Integer.MIN_VALUE);
                    } else if (i17 == -1) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i16, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
                    }
                    i18 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    if (i18 == -2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                    } else if (i18 == -1) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    }
                    i19 -= measuredWidth2;
                    if (i19 < 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    layoutParams.f3385b = z10;
                    z12 |= z10;
                    if (z10) {
                        this.mSlideableView = childAt;
                    }
                }
            }
            i20++;
            z11 = false;
        }
        if (z12 || f10 > 0.0f) {
            int i21 = paddingLeft - this.f3375e;
            int i22 = 0;
            while (i22 < childCount) {
                View childAt2 = getChildAt(i22);
                if (childAt2.getVisibility() == i12) {
                    i13 = i22;
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() == i12) {
                        i13 = i22;
                    } else {
                        int i23 = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
                        float f12 = layoutParams2.f3384a;
                        boolean z13 = i23 == 0 && f12 > 0.0f;
                        int measuredWidth3 = z13 ? 0 : childAt2.getMeasuredWidth();
                        i13 = i22;
                        if (!z12 || childAt2 == this.mSlideableView) {
                            if (f12 > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) layoutParams2).width == 0) {
                                    int i24 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                                    if (i24 == -2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                        i14 = 1073741824;
                                    } else if (i24 == -1) {
                                        i14 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    } else {
                                        i14 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i24, 1073741824);
                                    }
                                } else {
                                    i14 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                }
                                if (z12) {
                                    int i25 = paddingLeft - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                                    int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i25, i14);
                                    if (measuredWidth3 != i25) {
                                        childAt2.measure(iMakeMeasureSpec5, iMakeMeasureSpec);
                                    }
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 + ((int) ((f12 * Math.max(0, i19)) / f10)), 1073741824), iMakeMeasureSpec);
                                }
                            }
                        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width < 0 && (measuredWidth3 > i21 || f12 > 0.0f)) {
                            if (z13) {
                                int i26 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                                if (i26 == -2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    i15 = 1073741824;
                                } else if (i26 == -1) {
                                    i15 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                } else {
                                    i15 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i26, 1073741824);
                                }
                            } else {
                                i15 = 1073741824;
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i21, i15), iMakeMeasureSpec2);
                        }
                    }
                }
                i22 = i13 + 1;
                i12 = 8;
            }
        }
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + iMin);
        this.f3376f = z12;
        c2.c cVar = this.mDragHelper;
        if (cVar.f4612a == 0 || z12) {
            return;
        }
        cVar.a();
    }

    public void onPanelDragged(int i10) {
        if (this.mSlideableView == null) {
            this.mSlideOffset = 0.0f;
            return;
        }
        boolean zIsLayoutRtlSupport = isLayoutRtlSupport();
        LayoutParams layoutParams = (LayoutParams) this.mSlideableView.getLayoutParams();
        int width = this.mSlideableView.getWidth();
        if (zIsLayoutRtlSupport) {
            i10 = (getWidth() - i10) - width;
        }
        float paddingRight = (i10 - ((zIsLayoutRtlSupport ? getPaddingRight() : getPaddingLeft()) + (zIsLayoutRtlSupport ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.mSlideRange;
        this.mSlideOffset = paddingRight;
        if (this.f3378h != 0) {
            b(paddingRight);
        }
        if (layoutParams.f3386c) {
            a(this.f3371a, this.mSlideableView, this.mSlideOffset);
        }
        dispatchOnPanelSlide(this.mSlideableView);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f3388a) {
            openPane();
        } else {
            closePane();
        }
        this.mPreservedOpenState = savedState.f3388a;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3388a = isSlideable() ? isOpen() : this.mPreservedOpenState;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.f3381k = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3376f) {
            return super.onTouchEvent(motionEvent);
        }
        this.mDragHelper.m(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f3379i = x10;
            this.f3380j = y10;
            return true;
        }
        if (actionMasked == 1 && isDimmed(this.mSlideableView)) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float f10 = x11 - this.f3379i;
            float f11 = y11 - this.f3380j;
            int i10 = this.mDragHelper.f4613b;
            if ((f11 * f11) + (f10 * f10) < i10 * i10) {
                if (c2.c.l((int) x11, (int) y11, this.mSlideableView) && (this.f3381k || smoothSlideTo(0.0f, 0))) {
                    this.mPreservedOpenState = false;
                }
            }
        }
        return true;
    }

    public boolean openPane() {
        if (!this.f3381k && !smoothSlideTo(1.0f, 0)) {
            return false;
        }
        this.mPreservedOpenState = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f3376f) {
            return;
        }
        this.mPreservedOpenState = view == this.mSlideableView;
    }

    public void setAllChildrenVisible() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    public void setCoveredFadeColor(@ColorInt int i10) {
        this.f3372b = i10;
    }

    public void setPanelSlideListener(@Nullable d dVar) {
    }

    public void setParallaxDistance(@Px int i10) {
        this.f3378h = i10;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f3373c = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f3374d = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i10) {
        setShadowDrawable(getResources().getDrawable(i10));
    }

    public void setShadowResourceLeft(int i10) {
        setShadowDrawableLeft(ContextCompat.c.b(getContext(), i10));
    }

    public void setShadowResourceRight(int i10) {
        setShadowDrawableRight(ContextCompat.c.b(getContext(), i10));
    }

    public void setSliderFadeColor(@ColorInt int i10) {
        this.f3371a = i10;
    }

    @Deprecated
    public void smoothSlideClosed() {
        closePane();
    }

    @Deprecated
    public void smoothSlideOpen() {
        openPane();
    }

    public boolean smoothSlideTo(float f10, int i10) {
        int paddingLeft;
        if (!this.f3376f) {
            return false;
        }
        boolean zIsLayoutRtlSupport = isLayoutRtlSupport();
        LayoutParams layoutParams = (LayoutParams) this.mSlideableView.getLayoutParams();
        if (zIsLayoutRtlSupport) {
            int paddingRight = getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            paddingLeft = (int) (getWidth() - (((f10 * this.mSlideRange) + paddingRight) + this.mSlideableView.getWidth()));
        } else {
            paddingLeft = (int) ((f10 * this.mSlideRange) + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
        }
        c2.c cVar = this.mDragHelper;
        View view = this.mSlideableView;
        if (!cVar.u(paddingLeft, view.getTop(), view)) {
            return false;
        }
        setAllChildrenVisible();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(this);
        return true;
    }

    public void updateObscuredViewsVisibility(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        View view2 = view;
        boolean zIsLayoutRtlSupport = isLayoutRtlSupport();
        int width = zIsLayoutRtlSupport ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zIsLayoutRtlSupport ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view2.isOpaque()) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount && (childAt = getChildAt(i10)) != view2) {
            if (childAt.getVisibility() != 8) {
                childAt.setVisibility((Math.max(zIsLayoutRtlSupport ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zIsLayoutRtlSupport ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i10++;
            view2 = view;
            zIsLayoutRtlSupport = zIsLayoutRtlSupport;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int[] f3383e = {R.attr.layout_weight};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f3387d;

        public LayoutParams() {
            super(-1, -1);
            this.f3384a = 0.0f;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3384a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3383e);
            this.f3384a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3371a = -858993460;
        this.f3381k = true;
        this.f3382l = new Rect();
        this.mPostedRunnables = new ArrayList<>();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f3375e = (int) ((32.0f * f10) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.p(this, new a());
        ViewCompat.d.s(this, 1);
        c2.c cVarI = c2.c.i(this, 0.5f, new c());
        this.mDragHelper = cVarI;
        cVarI.f4625n = f10 * 400.0f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
