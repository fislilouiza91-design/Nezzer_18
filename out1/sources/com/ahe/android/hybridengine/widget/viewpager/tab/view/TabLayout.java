package com.ahe.android.hybridengine.widget.viewpager.tab.view;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.view.k0;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TabLayout extends HorizontalScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int DEFAULT_GAP_TEXT_ICON = 8;
    public static final int DEFAULT_INDICATOR_Z_INDEX = 1;
    static final int FIXED_WRAP_GUTTER_MIN = 16;
    public static final int GRAVITY_CENTER = 1;
    public static final int GRAVITY_FILL = 0;
    public static final int MODE_FIXED = 1;
    public static final int MODE_SCROLLABLE = 0;
    static final int MOTION_NON_ADJACENT_OFFSET = 24;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<f> f6105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f6106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SlidingTabStrip f6107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<c> f6111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<d> f6112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f6113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f6114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.viewpager.widget.a f6115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f6116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f6117m;
    int mMode;
    int mTabGravity;
    int mTabMaxWidth;
    int mTabPaddingBottom;
    int mTabPaddingEnd;
    int mTabPaddingStart;
    int mTabPaddingTop;
    int mTabTextAppearance;
    ColorStateList mTabTextColors;
    float mTabTextMultiLineSize;
    float mTabTextSize;
    ViewPager mViewPager;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f6118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.core.util.e f6120p;
    static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    static final Interpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new h2.b();
    static final Interpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new h2.a();
    static final Interpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR = new h2.c();
    static final Interpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.core.util.f f6104q = new androidx.core.util.f(16);

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Mode {
    }

    public class SlidingTabStrip extends LinearLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6124d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6125e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f6126f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6127g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6128h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6129i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ValueAnimator f6130j;
        int mSelectedPosition;
        float mSelectionOffset;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f6131a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f6132b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f6133c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f6134d;

            public a(int i10, int i11, int i12, int i13) {
                this.f6131a = i10;
                this.f6132b = i11;
                this.f6133c = i12;
                this.f6134d = i13;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2095138483")) {
                    iSurgeon.surgeon$dispatch("-2095138483", new Object[]{this, valueAnimator});
                } else {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    SlidingTabStrip.this.setIndicatorPosition(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.a(animatedFraction, this.f6131a, this.f6132b), com.ahe.android.hybridengine.widget.viewpager.tab.view.a.a(animatedFraction, this.f6133c, this.f6134d));
                }
            }
        }

        public class b extends AnimatorListenerAdapter {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f6136a;

            public b(int i10) {
                this.f6136a = i10;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-223681957")) {
                    iSurgeon.surgeon$dispatch("-223681957", new Object[]{this, animator});
                    return;
                }
                int i10 = this.f6136a;
                SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                slidingTabStrip.mSelectedPosition = i10;
                slidingTabStrip.mSelectionOffset = 0.0f;
            }
        }

        public SlidingTabStrip(Context context) {
            super(context);
            this.f6125e = 1;
            this.mSelectedPosition = -1;
            this.f6127g = -1;
            this.f6128h = -1;
            this.f6129i = -1;
            setWillNotDraw(false);
            this.f6126f = new Paint();
        }

        public final void a() {
            int left;
            int right;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "940048537")) {
                iSurgeon.surgeon$dispatch("940048537", new Object[]{this});
                return;
            }
            View childAt = getChildAt(this.mSelectedPosition);
            if (childAt == null || childAt.getWidth() <= 0) {
                left = -1;
                right = -1;
            } else {
                left = childAt.getLeft();
                right = childAt.getRight();
                if (this.mSelectionOffset > 0.0f && this.mSelectedPosition < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.mSelectedPosition + 1);
                    float left2 = this.mSelectionOffset * childAt2.getLeft();
                    float f10 = this.mSelectionOffset;
                    left = (int) (((1.0f - f10) * left) + left2);
                    right = (int) (((1.0f - this.mSelectionOffset) * right) + (f10 * childAt2.getRight()));
                }
            }
            setIndicatorPosition(left, right);
        }

        public void animateIndicatorToPosition(int i10, int i11) {
            int i12;
            int i13;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "29756432")) {
                iSurgeon.surgeon$dispatch("29756432", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            ValueAnimator valueAnimator = this.f6130j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f6130j.cancel();
            }
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            boolean z10 = ViewCompat.e.d(this) == 1;
            View childAt = getChildAt(i10);
            if (childAt == null) {
                a();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (Math.abs(i10 - this.mSelectedPosition) <= 1) {
                i12 = this.f6128h;
                i13 = this.f6129i;
            } else {
                int iDpToPx = TabLayout.this.dpToPx(TabLayout.MOTION_NON_ADJACENT_OFFSET);
                i12 = (i10 >= this.mSelectedPosition ? !z10 : z10) ? left - iDpToPx : iDpToPx + right;
                i13 = i12;
            }
            if (i12 == left && i13 == right) {
                return;
            }
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f6130j = valueAnimator2;
            valueAnimator2.setInterpolator(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.f6162b);
            valueAnimator2.setDuration(i11);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new a(i12, left, i13, right));
            valueAnimator2.addListener(new b(i10));
            valueAnimator2.start();
        }

        public boolean childrenNeedLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439321703")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1439321703", new Object[]{this})).booleanValue();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1071730009")) {
                iSurgeon.surgeon$dispatch("-1071730009", new Object[]{this, canvas});
                return;
            }
            if (this.f6125e < 1) {
                drawIndicator(canvas);
            }
            super.draw(canvas);
            if (this.f6125e >= 1) {
                drawIndicator(canvas);
            }
        }

        public void drawIndicator(Canvas canvas) {
            int i10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "47841224")) {
                iSurgeon.surgeon$dispatch("47841224", new Object[]{this, canvas});
                return;
            }
            int i11 = this.f6128h;
            if (i11 < 0 || (i10 = this.f6129i) <= i11) {
                return;
            }
            int i12 = this.f6122b;
            if (i12 > 0 && i10 - i11 > i12) {
                int i13 = ((i10 - i11) - i12) / 2;
                this.f6128h = i11 + i13;
                this.f6129i = i10 - i13;
            }
            RectF rectF = new RectF();
            rectF.left = this.f6128h;
            rectF.right = this.f6129i;
            if (this.f6124d > 0) {
                rectF.top = (getHeight() - this.f6121a) - this.f6124d;
                rectF.bottom = getHeight() - this.f6124d;
            } else {
                rectF.top = getHeight() - this.f6121a;
                rectF.bottom = getHeight();
            }
            int i14 = this.f6123c;
            Paint paint = this.f6126f;
            if (i14 > 0) {
                canvas.drawRoundRect(rectF, i14, i14, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
        }

        public float getIndicatorPosition() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2108286128") ? ((Float) iSurgeon.surgeon$dispatch("-2108286128", new Object[]{this})).floatValue() : this.mSelectedPosition + this.mSelectionOffset;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "617172475")) {
                iSurgeon.surgeon$dispatch("617172475", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f6130j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            } else {
                this.f6130j.cancel();
                animateIndicatorToPosition(this.mSelectedPosition, Math.round((1.0f - this.f6130j.getAnimatedFraction()) * this.f6130j.getDuration()));
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            boolean z10 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2000534025")) {
                iSurgeon.surgeon$dispatch("2000534025", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.mMode == 1 && tabLayout.mTabGravity == 1) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (TabLayout.this.dpToPx(16) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.mTabGravity = 0;
                    tabLayout2.updateTabViews(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "382037623")) {
                iSurgeon.surgeon$dispatch("382037623", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            super.onRtlPropertiesChanged(i10);
            if (Build.VERSION.SDK_INT >= 23 || this.f6127g == i10) {
                return;
            }
            requestLayout();
            this.f6127g = i10;
        }

        public void setIndicatorPosition(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2005843916")) {
                iSurgeon.surgeon$dispatch("2005843916", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            if (i10 == this.f6128h && i11 == this.f6129i) {
                return;
            }
            this.f6128h = i10;
            this.f6129i = i11;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.k(this);
        }

        public void setIndicatorPositionFromTabPosition(int i10, float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "729220103")) {
                iSurgeon.surgeon$dispatch("729220103", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10)});
                return;
            }
            ValueAnimator valueAnimator = this.f6130j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f6130j.cancel();
            }
            this.mSelectedPosition = i10;
            this.mSelectionOffset = f10;
            a();
        }

        public void setSelectedIndicatorColor(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-391225396")) {
                iSurgeon.surgeon$dispatch("-391225396", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            Paint paint = this.f6126f;
            if (paint.getColor() != i10) {
                paint.setColor(i10);
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedIndicatorHeight(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1008406394")) {
                iSurgeon.surgeon$dispatch("1008406394", new Object[]{this, Integer.valueOf(i10)});
            } else if (this.f6121a != i10) {
                this.f6121a = i10;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedIndicatorWidth(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1871279279")) {
                iSurgeon.surgeon$dispatch("1871279279", new Object[]{this, Integer.valueOf(i10)});
            } else if (this.f6122b != i10) {
                this.f6122b = i10;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorBottomGap(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744501557")) {
                iSurgeon.surgeon$dispatch("744501557", new Object[]{this, Integer.valueOf(i10)});
            } else if (this.f6124d != i10) {
                this.f6124d = i10;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorRadius(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1552160612")) {
                iSurgeon.surgeon$dispatch("1552160612", new Object[]{this, Integer.valueOf(i10)});
            } else if (this.f6123c != i10) {
                this.f6123c = i10;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorZIndex(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "61520970")) {
                iSurgeon.surgeon$dispatch("61520970", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f6125e = i10;
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface TabGravity {
    }

    public class TabView extends LinearLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f6138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f6139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f6140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f6141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public TextView f6142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ImageView f6143f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6144g;

        public TabView(Context context) {
            super(context);
            this.f6144g = 2;
            int i10 = TabLayout.this.mTabPaddingStart;
            int i11 = TabLayout.this.mTabPaddingTop;
            int i12 = TabLayout.this.mTabPaddingEnd;
            int i13 = TabLayout.this.mTabPaddingBottom;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.e.k(this, i10, i11, i12, i13);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
            ViewCompat.t(this, k0.a(getContext()));
        }

        public final void a(@Nullable TextView textView, @Nullable ImageView imageView) {
            int iDpToPx = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1728527545")) {
                iSurgeon.surgeon$dispatch("-1728527545", new Object[]{this, textView, imageView});
                return;
            }
            f fVar = this.f6138a;
            Drawable drawableC = fVar != null ? fVar.c() : null;
            f fVar2 = this.f6138a;
            CharSequence charSequenceE = fVar2 != null ? fVar2.e() : null;
            f fVar3 = this.f6138a;
            CharSequence charSequenceA = fVar3 != null ? fVar3.a() : null;
            if (imageView != null) {
                if (drawableC != null) {
                    imageView.setImageDrawable(drawableC);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(charSequenceA);
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceE);
            if (textView != null) {
                if (zIsEmpty) {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                } else {
                    textView.setText(charSequenceE);
                    textView.setVisibility(0);
                    setVisibility(0);
                }
                textView.setContentDescription(charSequenceA);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (!zIsEmpty && imageView.getVisibility() == 0) {
                    iDpToPx = TabLayout.this.dpToPx(8);
                }
                if (iDpToPx != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDpToPx;
                    imageView.requestLayout();
                }
            }
            TooltipCompat.setTooltipText(this, zIsEmpty ? charSequenceA : null);
        }

        public f getTab() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "917165185") ? (f) iSurgeon.surgeon$dispatch("917165185", new Object[]{this}) : this.f6138a;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "631261580")) {
                iSurgeon.surgeon$dispatch("631261580", new Object[]{this, accessibilityEvent});
            } else {
                super.onInitializeAccessibilityEvent(accessibilityEvent);
                accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "921634878")) {
                iSurgeon.surgeon$dispatch("921634878", new Object[]{this, accessibilityNodeInfo});
            } else {
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-150359022")) {
                iSurgeon.surgeon$dispatch("-150359022", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.mTabMaxWidth, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f6139b != null) {
                getResources();
                float f10 = TabLayout.this.mTabTextSize;
                int i12 = this.f6144g;
                ImageView imageView = this.f6140c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f6139b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.mTabTextMultiLineSize;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f6139b.getTextSize();
                int lineCount = this.f6139b.getLineCount();
                int iB = TextViewCompat.a.b(this.f6139b);
                if (f10 != textSize || (iB >= 0 && i12 != iB)) {
                    if (TabLayout.this.mMode == 1 && f10 > textSize && lineCount == 1) {
                        Layout layout = this.f6139b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon2, "-459406265") ? ((Float) iSurgeon2.surgeon$dispatch("-459406265", new Object[]{this, layout, 0, Float.valueOf(f10)})).floatValue() : layout.getLineWidth(0) * (f10 / layout.getPaint().getTextSize())) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f6139b.setTextSize(0, f10);
                    this.f6139b.setMaxLines(i12);
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "844088918")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("844088918", new Object[]{this})).booleanValue();
            }
            boolean zPerformClick = super.performClick();
            if (this.f6138a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f6138a.j(true);
            this.f6138a.h();
            return true;
        }

        public void reset() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1644356254")) {
                iSurgeon.surgeon$dispatch("-1644356254", new Object[]{this});
            } else {
                setTab(null);
                setSelected(false);
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-94231680")) {
                iSurgeon.surgeon$dispatch("-94231680", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f6139b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f6140c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f6141d;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(@Nullable f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1527487765")) {
                iSurgeon.surgeon$dispatch("-1527487765", new Object[]{this, fVar});
            } else if (fVar != this.f6138a) {
                this.f6138a = fVar;
                update();
            }
        }

        public final void update() {
            boolean z10 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "887857136")) {
                iSurgeon.surgeon$dispatch("887857136", new Object[]{this});
                return;
            }
            f fVar = this.f6138a;
            View viewB = fVar != null ? fVar.b() : null;
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f6141d = viewB;
                TextView textView = this.f6139b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f6140c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f6140c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewB.findViewById(R.id.text1);
                this.f6142e = textView2;
                if (textView2 != null) {
                    this.f6144g = TextViewCompat.a.b(textView2);
                }
                this.f6143f = (ImageView) viewB.findViewById(R.id.icon);
            } else {
                View view = this.f6141d;
                if (view != null) {
                    removeView(view);
                    this.f6141d = null;
                }
                this.f6142e = null;
                this.f6143f = null;
            }
            if (this.f6141d == null) {
                if (this.f6140c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(2131559060, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f6140c = imageView2;
                }
                if (this.f6139b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(2131559061, (ViewGroup) this, false);
                    addView(textView3);
                    this.f6139b = textView3;
                    this.f6144g = TextViewCompat.a.b(textView3);
                }
                TextViewCompat.f(this.f6139b, TabLayout.this.mTabTextAppearance);
                ColorStateList colorStateList = TabLayout.this.mTabTextColors;
                if (colorStateList != null) {
                    this.f6139b.setTextColor(colorStateList);
                }
                a(this.f6139b, this.f6140c);
            } else {
                TextView textView4 = this.f6142e;
                if (textView4 != null || this.f6143f != null) {
                    a(textView4, this.f6143f);
                }
            }
            if (fVar != null && fVar.f()) {
                z10 = true;
            }
            setSelected(z10);
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2027995462")) {
                iSurgeon.surgeon$dispatch("-2027995462", new Object[]{this, valueAnimator});
            } else {
                TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
            }
        }
    }

    public class b implements ViewPager.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6146a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.g
        public final void a(@NonNull ViewPager viewPager, @Nullable androidx.viewpager.widget.a aVar, @Nullable androidx.viewpager.widget.a aVar2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2111231015")) {
                iSurgeon.surgeon$dispatch("-2111231015", new Object[]{this, viewPager, aVar, aVar2});
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.mViewPager == viewPager) {
                tabLayout.setPagerAdapter(aVar2, this.f6146a);
            }
        }

        public final void b(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "817363358")) {
                iSurgeon.surgeon$dispatch("817363358", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6146a = z10;
            }
        }
    }

    public interface c {
        void a(f fVar);
    }

    public interface d {
        void a(f fVar);

        void b(f fVar);

        void c(f fVar);
    }

    public class e extends DataSetObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1426030530")) {
                iSurgeon.surgeon$dispatch("1426030530", new Object[]{this});
            } else {
                TabLayout.this.populateFromPagerAdapter();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "416364365")) {
                iSurgeon.surgeon$dispatch("416364365", new Object[]{this});
            } else {
                TabLayout.this.populateFromPagerAdapter();
            }
        }
    }

    public static final class f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f6149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f6150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f6151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6152d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f6153e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f6154f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TabLayout f6155g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TabView f6156h;

        @Nullable
        public final CharSequence a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "993967911") ? (CharSequence) iSurgeon.surgeon$dispatch("993967911", new Object[]{this}) : this.f6151c;
        }

        @Nullable
        public final View b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "439291810") ? (View) iSurgeon.surgeon$dispatch("439291810", new Object[]{this}) : this.f6153e;
        }

        @Nullable
        public final Drawable c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "105988637") ? (Drawable) iSurgeon.surgeon$dispatch("105988637", new Object[]{this}) : this.f6149a;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1364731072") ? ((Integer) iSurgeon.surgeon$dispatch("-1364731072", new Object[]{this})).intValue() : this.f6152d;
        }

        @Nullable
        public final CharSequence e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1427524689") ? (CharSequence) iSurgeon.surgeon$dispatch("1427524689", new Object[]{this}) : this.f6150b;
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "176960957")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("176960957", new Object[]{this})).booleanValue();
            }
            TabLayout tabLayout = this.f6155g;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f6152d;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-147123679") ? ((Boolean) iSurgeon.surgeon$dispatch("-147123679", new Object[]{this})).booleanValue() : this.f6154f;
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1904904844")) {
                iSurgeon.surgeon$dispatch("1904904844", new Object[]{this});
                return;
            }
            TabLayout tabLayout = this.f6155g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.onTabClick(this);
        }

        public final void i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-95517731")) {
                iSurgeon.surgeon$dispatch("-95517731", new Object[]{this});
                return;
            }
            this.f6155g = null;
            this.f6156h = null;
            this.f6149a = null;
            this.f6150b = null;
            this.f6151c = null;
            this.f6152d = -1;
            this.f6153e = null;
        }

        public final void j(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1526042798")) {
                iSurgeon.surgeon$dispatch("-1526042798", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                if (this.f6155g == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                p(z10);
                this.f6155g.selectTab(this);
            }
        }

        @NonNull
        public final void k(@Nullable CharSequence charSequence) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1587546736")) {
            } else {
                this.f6151c = charSequence;
                r();
            }
        }

        @NonNull
        public final f l(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1962512669")) {
                return (f) iSurgeon.surgeon$dispatch("1962512669", new Object[]{this, view});
            }
            this.f6153e = view;
            r();
            return this;
        }

        @NonNull
        public final void m(@LayoutRes int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1392303476")) {
            } else {
                l(LayoutInflater.from(this.f6156h.getContext()).inflate(i10, (ViewGroup) this.f6156h, false));
            }
        }

        @NonNull
        public final void n(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1210536090")) {
            } else {
                this.f6149a = drawable;
                r();
            }
        }

        public final void o(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1553792098")) {
                iSurgeon.surgeon$dispatch("1553792098", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f6152d = i10;
            }
        }

        public final void p(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1691403071")) {
                iSurgeon.surgeon$dispatch("-1691403071", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6154f = z10;
            }
        }

        @NonNull
        public final f q(@Nullable CharSequence charSequence) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "717260058")) {
                return (f) iSurgeon.surgeon$dispatch("717260058", new Object[]{this, charSequence});
            }
            this.f6150b = charSequence;
            r();
            return this;
        }

        public final void r() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "324761584")) {
                iSurgeon.surgeon$dispatch("324761584", new Object[]{this});
                return;
            }
            TabView tabView = this.f6156h;
            if (tabView != null) {
                tabView.update();
            }
        }
    }

    public static class g implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f6157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6159c;

        public g(TabLayout tabLayout) {
            this.f6157a = new WeakReference<>(tabLayout);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-801606407")) {
                iSurgeon.surgeon$dispatch("-801606407", new Object[]{this});
            } else {
                this.f6159c = 0;
                this.f6158b = 0;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1609232095")) {
                iSurgeon.surgeon$dispatch("1609232095", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f6158b = this.f6159c;
                this.f6159c = i10;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            boolean z10;
            boolean z11;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1605252482")) {
                iSurgeon.surgeon$dispatch("-1605252482", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
                return;
            }
            TabLayout tabLayout = this.f6157a.get();
            if (tabLayout != null) {
                int i12 = this.f6159c;
                boolean z12 = i12 != 2 || this.f6158b == 1;
                boolean z13 = (i12 == 2 && this.f6158b == 0) ? false : true;
                boolean z14 = i12 == 2;
                if (this.f6158b == 0 && i12 == 0) {
                    z10 = false;
                    z11 = false;
                } else {
                    z10 = z12;
                    z11 = z13;
                }
                tabLayout.setScrollPosition(i10, f10, z10, z11, z14);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            boolean z10 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700727018")) {
                iSurgeon.surgeon$dispatch("1700727018", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            TabLayout tabLayout = this.f6157a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f6159c;
            if (i11 != 0 && (i11 != 2 || this.f6158b != 0)) {
                z10 = false;
            }
            f tabAt = tabLayout.getTabAt(i10);
            if (tabAt != null) {
                tabAt.p(false);
            }
            tabLayout.selectTab(tabAt, z10);
        }
    }

    public static class h implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager f6160a;

        public h(ViewPager viewPager) {
            this.f6160a = viewPager;
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void a(f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "115769565")) {
                iSurgeon.surgeon$dispatch("115769565", new Object[]{this, fVar});
            }
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void b(f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "189338352")) {
                iSurgeon.surgeon$dispatch("189338352", new Object[]{this, fVar});
            } else {
                this.f6160a.setCurrentItem(fVar.d());
            }
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void c(f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1583953609")) {
                iSurgeon.surgeon$dispatch("-1583953609", new Object[]{this, fVar});
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65041488")) {
            return ((Integer) iSurgeon.surgeon$dispatch("65041488", new Object[]{this})).intValue();
        }
        ArrayList<f> arrayList = this.f6105a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = arrayList.get(i10);
            if (fVar != null && fVar.c() != null && !TextUtils.isEmpty(fVar.e())) {
                return 72;
            }
        }
        return 48;
    }

    private float getScrollPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1328448033") ? ((Float) iSurgeon.surgeon$dispatch("-1328448033", new Object[]{this})).floatValue() : this.f6107c.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950381103")) {
            return ((Integer) iSurgeon.surgeon$dispatch("950381103", new Object[]{this})).intValue();
        }
        int i10 = this.f6108d;
        if (i10 != -1) {
            return i10;
        }
        if (this.mMode == 0) {
            return this.f6110f;
        }
        return 0;
    }

    private int getTabScrollRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700407491") ? ((Integer) iSurgeon.surgeon$dispatch("-1700407491", new Object[]{this})).intValue() : Math.max(0, ((this.f6107c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208818127")) {
            iSurgeon.surgeon$dispatch("-208818127", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        SlidingTabStrip slidingTabStrip = this.f6107c;
        int childCount = slidingTabStrip.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                slidingTabStrip.getChildAt(i11).setSelected(i11 == i10);
                i11++;
            }
        }
    }

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779456890")) {
            iSurgeon.surgeon$dispatch("779456890", new Object[]{this, view});
            return;
        }
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1958331226")) {
            iSurgeon2.surgeon$dispatch("-1958331226", new Object[]{this, tabItem});
            return;
        }
        f fVarNewTab = newTab();
        CharSequence charSequence = tabItem.mText;
        if (charSequence != null) {
            fVarNewTab.q(charSequence);
        }
        Drawable drawable = tabItem.mIcon;
        if (drawable != null) {
            fVarNewTab.n(drawable);
        }
        int i10 = tabItem.mCustomLayout;
        if (i10 != 0) {
            fVarNewTab.m(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            fVarNewTab.k(tabItem.getContentDescription());
        }
        addTab(fVarNewTab);
    }

    public void addOnTabClickListener(@NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459816196")) {
            iSurgeon.surgeon$dispatch("-1459816196", new Object[]{this, cVar});
            return;
        }
        ArrayList<c> arrayList = this.f6111g;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    public void addOnTabSelectedListener(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969924704")) {
            iSurgeon.surgeon$dispatch("-1969924704", new Object[]{this, dVar});
            return;
        }
        ArrayList<d> arrayList = this.f6112h;
        if (arrayList.contains(dVar)) {
            return;
        }
        arrayList.add(dVar);
    }

    public void addTab(@NonNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359759872")) {
            iSurgeon.surgeon$dispatch("-359759872", new Object[]{this, fVar});
        } else {
            addTab(fVar, this.f6105a.isEmpty());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473253283")) {
            iSurgeon.surgeon$dispatch("-473253283", new Object[]{this, view});
        } else {
            a(view);
        }
    }

    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025729683")) {
            iSurgeon.surgeon$dispatch("-1025729683", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (ViewCompat.g.c(this)) {
                SlidingTabStrip slidingTabStrip = this.f6107c;
                if (!slidingTabStrip.childrenNeedLayout()) {
                    int scrollX = getScrollX();
                    int iD = d(0.0f, i10);
                    if (scrollX != iD) {
                        e();
                        this.f6114j.setIntValues(scrollX, iD);
                        this.f6114j.start();
                    }
                    slidingTabStrip.animateIndicatorToPosition(i10, 300);
                    return;
                }
            }
        }
        setScrollPosition(i10, 0.0f, true);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224480397")) {
            iSurgeon.surgeon$dispatch("-1224480397", new Object[]{this});
            return;
        }
        int iMax = this.mMode == 0 ? Math.max(0, 0 - this.mTabPaddingStart) : 0;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        SlidingTabStrip slidingTabStrip = this.f6107c;
        ViewCompat.e.k(slidingTabStrip, iMax, 0, 0, 0);
        int i10 = this.mMode;
        if (i10 == 0) {
            slidingTabStrip.setGravity(8388611);
        } else if (i10 == 1) {
            slidingTabStrip.setGravity(1);
        }
        updateTabViews(true);
    }

    public void clearOnTabClickListeners() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563878961")) {
            iSurgeon.surgeon$dispatch("-1563878961", new Object[]{this});
        } else {
            this.f6111g.clear();
        }
    }

    public void clearOnTabSelectedListeners() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132543968")) {
            iSurgeon.surgeon$dispatch("-2132543968", new Object[]{this});
        } else {
            this.f6112h.clear();
        }
    }

    public final int d(float f10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61377998")) {
            return ((Integer) iSurgeon.surgeon$dispatch("61377998", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10)})).intValue();
        }
        if (this.mMode != 0) {
            return 0;
        }
        SlidingTabStrip slidingTabStrip = this.f6107c;
        View childAt = slidingTabStrip.getChildAt(i10);
        int i11 = i10 + 1;
        View childAt2 = i11 < slidingTabStrip.getChildCount() ? slidingTabStrip.getChildAt(i11) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i12 = (int) ((width + width2) * 0.5f * f10);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return ViewCompat.e.d(this) == 0 ? left + i12 : left - i12;
    }

    public int dpToPx(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1301129034") ? ((Integer) iSurgeon.surgeon$dispatch("-1301129034", new Object[]{this, Integer.valueOf(i10)})).intValue() : Math.round(getResources().getDisplayMetrics().density * i10);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892174781")) {
            iSurgeon.surgeon$dispatch("892174781", new Object[]{this});
            return;
        }
        if (this.f6114j == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f6114j = valueAnimator;
            valueAnimator.setInterpolator(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.f6161a);
            this.f6114j.setDuration(300L);
            this.f6114j.addUpdateListener(new a());
        }
    }

    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935858289")) {
            iSurgeon.surgeon$dispatch("935858289", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        SlidingTabStrip slidingTabStrip = this.f6107c;
        TabView tabView = (TabView) slidingTabStrip.getChildAt(i10);
        slidingTabStrip.removeViewAt(i10);
        if (tabView != null) {
            tabView.reset();
            this.f6120p.a(tabView);
        }
        requestLayout();
    }

    public final void g(@Nullable ViewPager viewPager, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796690973")) {
            iSurgeon.surgeon$dispatch("-796690973", new Object[]{this, viewPager, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            g gVar = this.f6117m;
            if (gVar != null) {
                viewPager2.removeOnPageChangeListener(gVar);
            }
            b bVar = this.f6118n;
            if (bVar != null) {
                this.mViewPager.removeOnAdapterChangeListener(bVar);
            }
        }
        h hVar = this.f6113i;
        if (hVar != null) {
            removeOnTabSelectedListener(hVar);
            this.f6113i = null;
        }
        if (viewPager != null) {
            this.mViewPager = viewPager;
            if (this.f6117m == null) {
                this.f6117m = new g(this);
            }
            this.f6117m.a();
            viewPager.addOnPageChangeListener(this.f6117m);
            h hVar2 = new h(viewPager);
            this.f6113i = hVar2;
            addOnTabSelectedListener(hVar2);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                setPagerAdapter(adapter, z10);
            }
            if (this.f6118n == null) {
                this.f6118n = new b();
            }
            this.f6118n.b(z10);
            viewPager.addOnAdapterChangeListener(this.f6118n);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.mViewPager = null;
            setPagerAdapter(null, false);
        }
        this.f6119o = z11;
    }

    public int getSelectedTabPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70538507")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-70538507", new Object[]{this})).intValue();
        }
        f fVar = this.f6106b;
        if (fVar != null) {
            return fVar.d();
        }
        return -1;
    }

    @Nullable
    public f getTabAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866120587")) {
            return (f) iSurgeon.surgeon$dispatch("-1866120587", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f6105a.get(i10);
    }

    public int getTabCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2123137026") ? ((Integer) iSurgeon.surgeon$dispatch("-2123137026", new Object[]{this})).intValue() : this.f6105a.size();
    }

    public int getTabGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72452833") ? ((Integer) iSurgeon.surgeon$dispatch("-72452833", new Object[]{this})).intValue() : this.mTabGravity;
    }

    public int getTabMaxWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1627813697") ? ((Integer) iSurgeon.surgeon$dispatch("1627813697", new Object[]{this})).intValue() : this.mTabMaxWidth;
    }

    public int getTabMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "754762304") ? ((Integer) iSurgeon.surgeon$dispatch("754762304", new Object[]{this})).intValue() : this.mMode;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881763775") ? (ColorStateList) iSurgeon.surgeon$dispatch("-881763775", new Object[]{this}) : this.mTabTextColors;
    }

    public final void h(LinearLayout.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042172017")) {
            iSurgeon.surgeon$dispatch("-1042172017", new Object[]{this, layoutParams});
            return;
        }
        if (this.mMode == 1 && this.mTabGravity == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    @NonNull
    public f newTab() {
        TabView tabView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450488863")) {
            return (f) iSurgeon.surgeon$dispatch("-450488863", new Object[]{this});
        }
        f fVar = (f) f6104q.acquire();
        if (fVar == null) {
            fVar = new f();
        }
        fVar.f6155g = this;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "133760884")) {
            tabView = (TabView) iSurgeon2.surgeon$dispatch("133760884", new Object[]{this, fVar});
        } else {
            androidx.core.util.e eVar = this.f6120p;
            tabView = eVar != null ? (TabView) eVar.acquire() : null;
            if (tabView == null) {
                tabView = new TabView(getContext());
            }
            tabView.setTab(fVar);
            tabView.setFocusable(true);
        }
        fVar.f6156h = tabView;
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795082399")) {
            iSurgeon.surgeon$dispatch("-1795082399", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.mViewPager == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                g((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593115716")) {
            iSurgeon.surgeon$dispatch("593115716", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        if (this.f6119o) {
            setupWithViewPager(null);
            this.f6119o = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898884910")) {
            iSurgeon.surgeon$dispatch("898884910", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.mMode != 0 || (fVar = this.f6106b) == null || fVar.d() <= 0) {
            return;
        }
        selectTab(this.f6106b);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276805628")) {
            iSurgeon.surgeon$dispatch("1276805628", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + dpToPx(getDefaultHeight());
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingBottom, View.MeasureSpec.getSize(i11)), 1073741824);
        } else if (mode == 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iDpToPx = this.f6109e;
            if (iDpToPx <= 0) {
                iDpToPx = size - dpToPx(56);
            }
            this.mTabMaxWidth = iDpToPx;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.mMode;
            if (i12 != 0) {
                if (i12 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    public void onTabClick(f fVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073348610")) {
            iSurgeon.surgeon$dispatch("2073348610", new Object[]{this, fVar});
            return;
        }
        while (true) {
            ArrayList<c> arrayList = this.f6111g;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).a(fVar);
            i10++;
        }
    }

    public void populateFromPagerAdapter() {
        int currentItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289349839")) {
            iSurgeon.surgeon$dispatch("1289349839", new Object[]{this});
            return;
        }
        removeAllTabs();
        androidx.viewpager.widget.a aVar = this.f6115k;
        if (aVar != null) {
            int count = aVar.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                addTab(newTab().q(this.f6115k.getPageTitle(i10)), false);
            }
            ViewPager viewPager = this.mViewPager;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            f tabAt = getTabAt(currentItem);
            if (tabAt != null) {
                tabAt.p(false);
            }
            selectTab(tabAt);
        }
    }

    public void removeAllTabs() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907246336")) {
            iSurgeon.surgeon$dispatch("907246336", new Object[]{this});
            return;
        }
        for (int childCount = this.f6107c.getChildCount() - 1; childCount >= 0; childCount--) {
            f(childCount);
        }
        Iterator<f> it = this.f6105a.iterator();
        while (it.hasNext()) {
            f next = it.next();
            it.remove();
            next.i();
            f6104q.a(next);
        }
        this.f6106b = null;
    }

    public void removeOnTabClickListener(@NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420239211")) {
            iSurgeon.surgeon$dispatch("1420239211", new Object[]{this, cVar});
        } else {
            this.f6111g.remove(cVar);
        }
    }

    public void removeOnTabSelectedListener(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936718031")) {
            iSurgeon.surgeon$dispatch("936718031", new Object[]{this, dVar});
        } else {
            this.f6112h.remove(dVar);
        }
    }

    public void removeTab(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608959151")) {
            iSurgeon.surgeon$dispatch("1608959151", new Object[]{this, fVar});
        } else {
            if (fVar.f6155g != this) {
                throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
            }
            removeTabAt(fVar.d());
        }
    }

    public void removeTabAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678742292")) {
            iSurgeon.surgeon$dispatch("-678742292", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        f fVar = this.f6106b;
        int iD = fVar != null ? fVar.d() : 0;
        f(i10);
        ArrayList<f> arrayList = this.f6105a;
        f fVarRemove = arrayList.remove(i10);
        if (fVarRemove != null) {
            fVarRemove.i();
            f6104q.a(fVarRemove);
        }
        int size = arrayList.size();
        for (int i11 = i10; i11 < size; i11++) {
            arrayList.get(i11).o(i11);
        }
        if (iD == i10) {
            f fVar2 = arrayList.isEmpty() ? null : arrayList.get(Math.max(0, i10 - 1));
            if (fVar2 != null) {
                fVar2.p(false);
            }
            selectTab(fVar2);
        }
    }

    public void selectTab(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710469849")) {
            iSurgeon.surgeon$dispatch("-1710469849", new Object[]{this, fVar});
        } else {
            selectTab(fVar, true);
        }
    }

    public void setPagerAdapter(@Nullable androidx.viewpager.widget.a aVar, boolean z10) {
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517128680")) {
            iSurgeon.surgeon$dispatch("-1517128680", new Object[]{this, aVar, Boolean.valueOf(z10)});
            return;
        }
        androidx.viewpager.widget.a aVar2 = this.f6115k;
        if (aVar2 != null && (eVar = this.f6116l) != null) {
            aVar2.unregisterDataSetObserver(eVar);
        }
        this.f6115k = aVar;
        if (z10 && aVar != null) {
            if (this.f6116l == null) {
                this.f6116l = new e();
            }
            aVar.registerDataSetObserver(this.f6116l);
        }
        populateFromPagerAdapter();
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991768125")) {
            iSurgeon.surgeon$dispatch("-991768125", new Object[]{this, animatorListener});
        } else {
            e();
            this.f6114j.addListener(animatorListener);
        }
    }

    public void setScrollPosition(int i10, float f10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115226644")) {
            iSurgeon.surgeon$dispatch("115226644", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Boolean.valueOf(z10)});
        } else {
            setScrollPosition(i10, f10, z10, true);
        }
    }

    public void setSelectedTab(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112226428")) {
            iSurgeon.surgeon$dispatch("2112226428", new Object[]{this, fVar});
        } else {
            this.f6106b = fVar;
        }
    }

    public void setSelectedTabIndicatorBottomGap(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351470872")) {
            iSurgeon.surgeon$dispatch("-1351470872", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedTabIndicatorBottomGap(i10);
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440048416")) {
            iSurgeon.surgeon$dispatch("440048416", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedIndicatorColor(i10);
        }
    }

    public void setSelectedTabIndicatorHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008090790")) {
            iSurgeon.surgeon$dispatch("1008090790", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedIndicatorHeight(i10);
        }
    }

    public void setSelectedTabIndicatorRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295015279")) {
            iSurgeon.surgeon$dispatch("-295015279", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedTabIndicatorRadius(i10);
        }
    }

    public void setSelectedTabIndicatorWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592414205")) {
            iSurgeon.surgeon$dispatch("-1592414205", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedIndicatorWidth(i10);
        }
    }

    public void setSelectedTabIndicatorZIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785654921")) {
            iSurgeon.surgeon$dispatch("-1785654921", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6107c.setSelectedTabIndicatorZIndex(i10);
        }
    }

    public void setTabGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108806499")) {
            iSurgeon.surgeon$dispatch("1108806499", new Object[]{this, Integer.valueOf(i10)});
        } else if (this.mTabGravity != i10) {
            this.mTabGravity = i10;
            c();
        }
    }

    public void setTabMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151088586")) {
            iSurgeon.surgeon$dispatch("151088586", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 != this.mMode) {
            this.mMode = i10;
            c();
        }
    }

    public void setTabTextColors(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760721889")) {
            iSurgeon.surgeon$dispatch("-760721889", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            setTabTextColors(InstrumentAPI.support(iSurgeon2, "-269301331") ? (ColorStateList) iSurgeon2.surgeon$dispatch("-269301331", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}) : new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10}));
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393140436")) {
            iSurgeon.surgeon$dispatch("393140436", new Object[]{this, aVar});
        } else {
            setPagerAdapter(aVar, false);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296918493")) {
            iSurgeon.surgeon$dispatch("-1296918493", new Object[]{this, viewPager});
        } else {
            setupWithViewPager(viewPager, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132375224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1132375224", new Object[]{this})).booleanValue();
        }
        return getTabScrollRange() > 0;
    }

    public void updateTabViews(boolean z10) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620968889")) {
            iSurgeon.surgeon$dispatch("-620968889", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        while (true) {
            SlidingTabStrip slidingTabStrip = this.f6107c;
            if (i10 >= slidingTabStrip.getChildCount()) {
                return;
            }
            View childAt = slidingTabStrip.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            h((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
            i10++;
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addTab(@NonNull f fVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732375299")) {
            iSurgeon.surgeon$dispatch("1732375299", new Object[]{this, fVar, Integer.valueOf(i10)});
        } else {
            addTab(fVar, i10, this.f6105a.isEmpty());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785920442")) {
            iSurgeon.surgeon$dispatch("-1785920442", new Object[]{this, view, Integer.valueOf(i10)});
        } else {
            a(view);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-814304531") ? (FrameLayout.LayoutParams) iSurgeon.surgeon$dispatch("-814304531", new Object[]{this, attributeSet}) : generateDefaultLayoutParams();
    }

    public void selectTab(f fVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484911987")) {
            iSurgeon.surgeon$dispatch("-1484911987", new Object[]{this, fVar, Boolean.valueOf(z10)});
            return;
        }
        f fVar2 = this.f6106b;
        ArrayList<d> arrayList = this.f6112h;
        if (fVar2 == fVar) {
            if (fVar2 != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2082258487")) {
                    iSurgeon2.surgeon$dispatch("2082258487", new Object[]{this, fVar});
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        arrayList.get(size).a(fVar);
                    }
                }
                b(fVar.d());
                return;
            }
            return;
        }
        int iD = fVar != null ? fVar.d() : -1;
        if (z10) {
            if ((fVar2 == null || fVar2.d() == -1) && iD != -1) {
                setScrollPosition(iD, 0.0f, true);
            } else {
                b(iD);
            }
            if (iD != -1) {
                setSelectedTabView(iD);
            }
        }
        if (fVar2 != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "382535313")) {
                iSurgeon3.surgeon$dispatch("382535313", new Object[]{this, fVar2});
            } else {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    arrayList.get(size2).c(fVar2);
                }
            }
        }
        this.f6106b = fVar;
        if (fVar != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1211965750")) {
                iSurgeon4.surgeon$dispatch("-1211965750", new Object[]{this, fVar});
                return;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                arrayList.get(size3).b(fVar);
            }
        }
    }

    public void setScrollPosition(int i10, float f10, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722895552")) {
            iSurgeon.surgeon$dispatch("-722895552", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Boolean.valueOf(z10), Boolean.valueOf(z11)});
        } else {
            setScrollPosition(i10, f10, z10, z11, false);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549721839")) {
            iSurgeon.surgeon$dispatch("-1549721839", new Object[]{this, viewPager, Boolean.valueOf(z10)});
        } else {
            g(viewPager, z10, false);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6105a = new ArrayList<>();
        this.mTabMaxWidth = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f6108d = -1;
        this.f6109e = -1;
        this.mTabGravity = 0;
        this.mMode = 1;
        this.f6111g = new ArrayList<>();
        this.f6112h = new ArrayList<>();
        this.f6120p = new androidx.core.util.e(12);
        com.ahe.android.hybridengine.widget.viewpager.tab.view.b.a(context);
        setHorizontalScrollBarEnabled(false);
        SlidingTabStrip slidingTabStrip = new SlidingTabStrip(context);
        this.f6107c = slidingTabStrip;
        super.addView(slidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        Resources resources = getResources();
        this.mTabTextMultiLineSize = resources.getDimensionPixelSize(2131165576);
        this.f6110f = resources.getDimensionPixelSize(2131165574);
        c();
    }

    public void addTab(@NonNull f fVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732391636")) {
            iSurgeon.surgeon$dispatch("1732391636", new Object[]{this, fVar, Boolean.valueOf(z10)});
        } else {
            addTab(fVar, this.f6105a.size(), z10);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421253536")) {
            iSurgeon.surgeon$dispatch("-421253536", new Object[]{this, view, layoutParams});
        } else {
            a(view);
        }
    }

    public void setScrollPosition(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934879852")) {
            iSurgeon.surgeon$dispatch("-934879852", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)});
            return;
        }
        int iRound = Math.round(i10 + f10);
        if (z12 && iRound != getSelectedTabPosition()) {
            iRound = getSelectedTabPosition();
        }
        if (iRound >= 0) {
            SlidingTabStrip slidingTabStrip = this.f6107c;
            if (iRound >= slidingTabStrip.getChildCount()) {
                return;
            }
            if (z11) {
                slidingTabStrip.setIndicatorPositionFromTabPosition(i10, f10);
            }
            ValueAnimator valueAnimator = this.f6114j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f6114j.cancel();
            }
            scrollTo(d(f10, i10), 0);
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public void addTab(@NonNull f fVar, int i10, boolean z10) {
        LinearLayout.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130894799")) {
            iSurgeon.surgeon$dispatch("-2130894799", new Object[]{this, fVar, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        if (fVar.f6155g == this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "879422558")) {
                fVar.o(i10);
                ArrayList<f> arrayList = this.f6105a;
                arrayList.add(i10, fVar);
                int size = arrayList.size();
                while (true) {
                    i10++;
                    if (i10 >= size) {
                        break;
                    } else {
                        arrayList.get(i10).o(i10);
                    }
                }
            } else {
                iSurgeon2.surgeon$dispatch("879422558", new Object[]{this, fVar, Integer.valueOf(i10)});
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-721218597")) {
                iSurgeon3.surgeon$dispatch("-721218597", new Object[]{this, fVar});
            } else {
                TabView tabView = fVar.f6156h;
                int iD = fVar.d();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "943563723")) {
                    layoutParams = (LinearLayout.LayoutParams) iSurgeon4.surgeon$dispatch("943563723", new Object[]{this});
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                    h(layoutParams);
                }
                this.f6107c.addView(tabView, iD, layoutParams);
            }
            if (z10) {
                fVar.j(false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455681001")) {
            iSurgeon.surgeon$dispatch("-1455681001", new Object[]{this, view, Integer.valueOf(i10), layoutParams});
        } else {
            a(view);
        }
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264063363")) {
            iSurgeon.surgeon$dispatch("-1264063363", new Object[]{this, colorStateList});
            return;
        }
        if (this.mTabTextColors != colorStateList) {
            this.mTabTextColors = colorStateList;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1411585787")) {
                iSurgeon2.surgeon$dispatch("-1411585787", new Object[]{this});
                return;
            }
            ArrayList<f> arrayList = this.f6105a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).r();
            }
        }
    }
}
