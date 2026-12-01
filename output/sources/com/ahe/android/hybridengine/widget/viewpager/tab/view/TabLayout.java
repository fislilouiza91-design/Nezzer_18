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
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.view.k0;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCCore;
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
    public final ArrayList<f> f8208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f8209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SlidingTabStrip f8210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<c> f8214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<d> f8215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f8216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f8217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.viewpager.widget.a f8218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f8219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f8220m;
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
    public b f8221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.core.util.e f8223p;
    static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    static final Interpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new h2.b();
    static final Interpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new h2.a();
    static final Interpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR = new h2.c();
    static final Interpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.core.util.f f8207q = new androidx.core.util.f(16);

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Mode {
    }

    public class SlidingTabStrip extends LinearLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8228e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f8229f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8230g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8231h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f8232i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ValueAnimator f8233j;
        int mSelectedPosition;
        float mSelectionOffset;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f8234a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f8235b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f8236c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f8237d;

            public a(int i12, int i13, int i14, int i15) {
                this.f8234a = i12;
                this.f8235b = i13;
                this.f8236c = i14;
                this.f8237d = i15;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2095138483")) {
                    iSurgeon.surgeon$dispatch("-2095138483", new Object[]{this, valueAnimator});
                } else {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    SlidingTabStrip.this.setIndicatorPosition(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.a(animatedFraction, this.f8234a, this.f8235b), com.ahe.android.hybridengine.widget.viewpager.tab.view.a.a(animatedFraction, this.f8236c, this.f8237d));
                }
            }
        }

        public class b extends AnimatorListenerAdapter {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f8239a;

            public b(int i12) {
                this.f8239a = i12;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-223681957")) {
                    iSurgeon.surgeon$dispatch("-223681957", new Object[]{this, animator});
                    return;
                }
                int i12 = this.f8239a;
                SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                slidingTabStrip.mSelectedPosition = i12;
                slidingTabStrip.mSelectionOffset = 0.0f;
            }
        }

        public SlidingTabStrip(Context context) {
            super(context);
            this.f8228e = 1;
            this.mSelectedPosition = -1;
            this.f8230g = -1;
            this.f8231h = -1;
            this.f8232i = -1;
            setWillNotDraw(false);
            this.f8229f = new Paint();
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
                    float f12 = this.mSelectionOffset;
                    left = (int) (((1.0f - f12) * left) + left2);
                    right = (int) (((1.0f - this.mSelectionOffset) * right) + (f12 * childAt2.getRight()));
                }
            }
            setIndicatorPosition(left, right);
        }

        public void animateIndicatorToPosition(int i12, int i13) {
            int i14;
            int i15;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "29756432")) {
                iSurgeon.surgeon$dispatch("29756432", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            ValueAnimator valueAnimator = this.f8233j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f8233j.cancel();
            }
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            boolean z12 = ViewCompat.e.d(this) == 1;
            View childAt = getChildAt(i12);
            if (childAt == null) {
                a();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (Math.abs(i12 - this.mSelectedPosition) <= 1) {
                i14 = this.f8231h;
                i15 = this.f8232i;
            } else {
                int iDpToPx = TabLayout.this.dpToPx(24);
                i14 = (i12 >= this.mSelectedPosition ? !z12 : z12) ? left - iDpToPx : iDpToPx + right;
                i15 = i14;
            }
            if (i14 == left && i15 == right) {
                return;
            }
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f8233j = valueAnimator2;
            valueAnimator2.setInterpolator(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.f8265b);
            valueAnimator2.setDuration(i13);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new a(i14, left, i15, right));
            valueAnimator2.addListener(new b(i12));
            valueAnimator2.start();
        }

        public boolean childrenNeedLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439321703")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1439321703", new Object[]{this})).booleanValue();
            }
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).getWidth() <= 0) {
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
            if (this.f8228e < 1) {
                drawIndicator(canvas);
            }
            super.draw(canvas);
            if (this.f8228e >= 1) {
                drawIndicator(canvas);
            }
        }

        public void drawIndicator(Canvas canvas) {
            int i12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "47841224")) {
                iSurgeon.surgeon$dispatch("47841224", new Object[]{this, canvas});
                return;
            }
            int i13 = this.f8231h;
            if (i13 < 0 || (i12 = this.f8232i) <= i13) {
                return;
            }
            int i14 = this.f8225b;
            if (i14 > 0 && i12 - i13 > i14) {
                int i15 = ((i12 - i13) - i14) / 2;
                this.f8231h = i13 + i15;
                this.f8232i = i12 - i15;
            }
            RectF rectF = new RectF();
            rectF.left = this.f8231h;
            rectF.right = this.f8232i;
            if (this.f8227d > 0) {
                rectF.top = (getHeight() - this.f8224a) - this.f8227d;
                rectF.bottom = getHeight() - this.f8227d;
            } else {
                rectF.top = getHeight() - this.f8224a;
                rectF.bottom = getHeight();
            }
            int i16 = this.f8226c;
            Paint paint = this.f8229f;
            if (i16 > 0) {
                canvas.drawRoundRect(rectF, i16, i16, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
        }

        public float getIndicatorPosition() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2108286128") ? ((Float) iSurgeon.surgeon$dispatch("-2108286128", new Object[]{this})).floatValue() : this.mSelectedPosition + this.mSelectionOffset;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "617172475")) {
                iSurgeon.surgeon$dispatch("617172475", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
                return;
            }
            super.onLayout(z12, i12, i13, i14, i15);
            ValueAnimator valueAnimator = this.f8233j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            } else {
                this.f8233j.cancel();
                animateIndicatorToPosition(this.mSelectedPosition, Math.round((1.0f - this.f8233j.getAnimatedFraction()) * this.f8233j.getDuration()));
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i12, int i13) {
            boolean z12 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2000534025")) {
                iSurgeon.surgeon$dispatch("2000534025", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            super.onMeasure(i12, i13);
            if (View.MeasureSpec.getMode(i12) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.mMode == 1 && tabLayout.mTabGravity == 1) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = getChildAt(i14);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (TabLayout.this.dpToPx(16) * 2)) {
                    boolean z13 = false;
                    for (int i15 = 0; i15 < childCount; i15++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i15).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z13 = true;
                        }
                    }
                    z12 = z13;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.mTabGravity = 0;
                    tabLayout2.updateTabViews(false);
                }
                if (z12) {
                    super.onMeasure(i12, i13);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "382037623")) {
                iSurgeon.surgeon$dispatch("382037623", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            super.onRtlPropertiesChanged(i12);
            if (Build.VERSION.SDK_INT >= 23 || this.f8230g == i12) {
                return;
            }
            requestLayout();
            this.f8230g = i12;
        }

        public void setIndicatorPosition(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2005843916")) {
                iSurgeon.surgeon$dispatch("2005843916", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            if (i12 == this.f8231h && i13 == this.f8232i) {
                return;
            }
            this.f8231h = i12;
            this.f8232i = i13;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }

        public void setIndicatorPositionFromTabPosition(int i12, float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "729220103")) {
                iSurgeon.surgeon$dispatch("729220103", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12)});
                return;
            }
            ValueAnimator valueAnimator = this.f8233j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f8233j.cancel();
            }
            this.mSelectedPosition = i12;
            this.mSelectionOffset = f12;
            a();
        }

        public void setSelectedIndicatorColor(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-391225396")) {
                iSurgeon.surgeon$dispatch("-391225396", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            Paint paint = this.f8229f;
            if (paint.getColor() != i12) {
                paint.setColor(i12);
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedIndicatorHeight(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1008406394")) {
                iSurgeon.surgeon$dispatch("1008406394", new Object[]{this, Integer.valueOf(i12)});
            } else if (this.f8224a != i12) {
                this.f8224a = i12;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedIndicatorWidth(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1871279279")) {
                iSurgeon.surgeon$dispatch("1871279279", new Object[]{this, Integer.valueOf(i12)});
            } else if (this.f8225b != i12) {
                this.f8225b = i12;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorBottomGap(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744501557")) {
                iSurgeon.surgeon$dispatch("744501557", new Object[]{this, Integer.valueOf(i12)});
            } else if (this.f8227d != i12) {
                this.f8227d = i12;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorRadius(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1552160612")) {
                iSurgeon.surgeon$dispatch("1552160612", new Object[]{this, Integer.valueOf(i12)});
            } else if (this.f8226c != i12) {
                this.f8226c = i12;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }

        public void setSelectedTabIndicatorZIndex(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "61520970")) {
                iSurgeon.surgeon$dispatch("61520970", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.f8228e = i12;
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
        public f f8241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f8242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f8243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f8244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public TextView f8245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ImageView f8246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8247g;

        public TabView(Context context) {
            super(context);
            this.f8247g = 2;
            int i12 = TabLayout.this.mTabPaddingStart;
            int i13 = TabLayout.this.mTabPaddingTop;
            int i14 = TabLayout.this.mTabPaddingEnd;
            int i15 = TabLayout.this.mTabPaddingBottom;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.e.k(this, i12, i13, i14, i15);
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
            f fVar = this.f8241a;
            Drawable drawableC = fVar != null ? fVar.c() : null;
            f fVar2 = this.f8241a;
            CharSequence charSequenceE = fVar2 != null ? fVar2.e() : null;
            f fVar3 = this.f8241a;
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
            return InstrumentAPI.support(iSurgeon, "917165185") ? (f) iSurgeon.surgeon$dispatch("917165185", new Object[]{this}) : this.f8241a;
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
        public void onMeasure(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-150359022")) {
                iSurgeon.surgeon$dispatch("-150359022", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            int size = View.MeasureSpec.getSize(i12);
            int mode = View.MeasureSpec.getMode(i12);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i12 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.mTabMaxWidth, Integer.MIN_VALUE);
            }
            super.onMeasure(i12, i13);
            if (this.f8242b != null) {
                getResources();
                float f12 = TabLayout.this.mTabTextSize;
                int i14 = this.f8247g;
                ImageView imageView = this.f8243c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f8242b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f12 = TabLayout.this.mTabTextMultiLineSize;
                    }
                } else {
                    i14 = 1;
                }
                float textSize = this.f8242b.getTextSize();
                int lineCount = this.f8242b.getLineCount();
                int iB = TextViewCompat.a.b(this.f8242b);
                if (f12 != textSize || (iB >= 0 && i14 != iB)) {
                    if (TabLayout.this.mMode == 1 && f12 > textSize && lineCount == 1) {
                        Layout layout = this.f8242b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon2, "-459406265") ? ((Float) iSurgeon2.surgeon$dispatch("-459406265", new Object[]{this, layout, 0, Float.valueOf(f12)})).floatValue() : layout.getLineWidth(0) * (f12 / layout.getPaint().getTextSize())) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f8242b.setTextSize(0, f12);
                    this.f8242b.setMaxLines(i14);
                    super.onMeasure(i12, i13);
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
            if (this.f8241a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f8241a.j(true);
            this.f8241a.h();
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
        public void setSelected(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-94231680")) {
                iSurgeon.surgeon$dispatch("-94231680", new Object[]{this, Boolean.valueOf(z12)});
                return;
            }
            isSelected();
            super.setSelected(z12);
            TextView textView = this.f8242b;
            if (textView != null) {
                textView.setSelected(z12);
            }
            ImageView imageView = this.f8243c;
            if (imageView != null) {
                imageView.setSelected(z12);
            }
            View view = this.f8244d;
            if (view != null) {
                view.setSelected(z12);
            }
        }

        public void setTab(@Nullable f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1527487765")) {
                iSurgeon.surgeon$dispatch("-1527487765", new Object[]{this, fVar});
            } else if (fVar != this.f8241a) {
                this.f8241a = fVar;
                update();
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void update() {
            boolean z12 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "887857136")) {
                iSurgeon.surgeon$dispatch("887857136", new Object[]{this});
                return;
            }
            f fVar = this.f8241a;
            View viewB = fVar != null ? fVar.b() : null;
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f8244d = viewB;
                TextView textView = this.f8242b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f8243c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f8243c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewB.findViewById(R.id.text1);
                this.f8245e = textView2;
                if (textView2 != null) {
                    this.f8247g = TextViewCompat.a.b(textView2);
                }
                this.f8246f = (ImageView) viewB.findViewById(R.id.icon);
            } else {
                View view = this.f8244d;
                if (view != null) {
                    removeView(view);
                    this.f8244d = null;
                }
                this.f8245e = null;
                this.f8246f = null;
            }
            if (this.f8244d == null) {
                if (this.f8243c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(2131559060, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f8243c = imageView2;
                }
                if (this.f8242b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(2131559061, (ViewGroup) this, false);
                    addView(textView3);
                    this.f8242b = textView3;
                    this.f8247g = TextViewCompat.a.b(textView3);
                }
                TextViewCompat.f(this.f8242b, TabLayout.this.mTabTextAppearance);
                ColorStateList colorStateList = TabLayout.this.mTabTextColors;
                if (colorStateList != null) {
                    this.f8242b.setTextColor(colorStateList);
                }
                a(this.f8242b, this.f8243c);
            } else {
                TextView textView4 = this.f8245e;
                if (textView4 != null || this.f8246f != null) {
                    a(textView4, this.f8246f);
                }
            }
            if (fVar != null && fVar.f()) {
                z12 = true;
            }
            setSelected(z12);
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
        public boolean f8249a;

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
                tabLayout.setPagerAdapter(aVar2, this.f8249a);
            }
        }

        public final void b(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "817363358")) {
                iSurgeon.surgeon$dispatch("817363358", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.f8249a = z12;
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
        public Drawable f8252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f8253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f8254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8255d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f8256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f8257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TabLayout f8258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TabView f8259h;

        @Nullable
        public final CharSequence a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "993967911") ? (CharSequence) iSurgeon.surgeon$dispatch("993967911", new Object[]{this}) : this.f8254c;
        }

        @Nullable
        public final View b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "439291810") ? (View) iSurgeon.surgeon$dispatch("439291810", new Object[]{this}) : this.f8256e;
        }

        @Nullable
        public final Drawable c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "105988637") ? (Drawable) iSurgeon.surgeon$dispatch("105988637", new Object[]{this}) : this.f8252a;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1364731072") ? ((Integer) iSurgeon.surgeon$dispatch("-1364731072", new Object[]{this})).intValue() : this.f8255d;
        }

        @Nullable
        public final CharSequence e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1427524689") ? (CharSequence) iSurgeon.surgeon$dispatch("1427524689", new Object[]{this}) : this.f8253b;
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "176960957")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("176960957", new Object[]{this})).booleanValue();
            }
            TabLayout tabLayout = this.f8258g;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f8255d;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-147123679") ? ((Boolean) iSurgeon.surgeon$dispatch("-147123679", new Object[]{this})).booleanValue() : this.f8257f;
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1904904844")) {
                iSurgeon.surgeon$dispatch("1904904844", new Object[]{this});
                return;
            }
            TabLayout tabLayout = this.f8258g;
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
            this.f8258g = null;
            this.f8259h = null;
            this.f8252a = null;
            this.f8253b = null;
            this.f8254c = null;
            this.f8255d = -1;
            this.f8256e = null;
        }

        public final void j(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1526042798")) {
                iSurgeon.surgeon$dispatch("-1526042798", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                if (this.f8258g == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                p(z12);
                this.f8258g.selectTab(this);
            }
        }

        @NonNull
        public final void k(@Nullable CharSequence charSequence) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1587546736")) {
            } else {
                this.f8254c = charSequence;
                r();
            }
        }

        @NonNull
        public final f l(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1962512669")) {
                return (f) iSurgeon.surgeon$dispatch("1962512669", new Object[]{this, view});
            }
            this.f8256e = view;
            r();
            return this;
        }

        @NonNull
        public final void m(@LayoutRes int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1392303476")) {
            } else {
                l(LayoutInflater.from(this.f8259h.getContext()).inflate(i12, (ViewGroup) this.f8259h, false));
            }
        }

        @NonNull
        public final void n(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1210536090")) {
            } else {
                this.f8252a = drawable;
                r();
            }
        }

        public final void o(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1553792098")) {
                iSurgeon.surgeon$dispatch("1553792098", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.f8255d = i12;
            }
        }

        public final void p(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1691403071")) {
                iSurgeon.surgeon$dispatch("-1691403071", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.f8257f = z12;
            }
        }

        @NonNull
        public final f q(@Nullable CharSequence charSequence) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "717260058")) {
                return (f) iSurgeon.surgeon$dispatch("717260058", new Object[]{this, charSequence});
            }
            this.f8253b = charSequence;
            r();
            return this;
        }

        public final void r() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "324761584")) {
                iSurgeon.surgeon$dispatch("324761584", new Object[]{this});
                return;
            }
            TabView tabView = this.f8259h;
            if (tabView != null) {
                tabView.update();
            }
        }
    }

    public static class g implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f8260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8262c;

        public g(TabLayout tabLayout) {
            this.f8260a = new WeakReference<>(tabLayout);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-801606407")) {
                iSurgeon.surgeon$dispatch("-801606407", new Object[]{this});
            } else {
                this.f8262c = 0;
                this.f8261b = 0;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1609232095")) {
                iSurgeon.surgeon$dispatch("1609232095", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.f8261b = this.f8262c;
                this.f8262c = i12;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            boolean z12;
            boolean z13;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1605252482")) {
                iSurgeon.surgeon$dispatch("-1605252482", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Integer.valueOf(i13)});
                return;
            }
            TabLayout tabLayout = this.f8260a.get();
            if (tabLayout != null) {
                int i14 = this.f8262c;
                boolean z14 = i14 != 2 || this.f8261b == 1;
                boolean z15 = (i14 == 2 && this.f8261b == 0) ? false : true;
                boolean z16 = i14 == 2;
                if (this.f8261b == 0 && i14 == 0) {
                    z12 = false;
                    z13 = false;
                } else {
                    z12 = z14;
                    z13 = z15;
                }
                tabLayout.setScrollPosition(i12, f12, z12, z13, z16);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            boolean z12 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700727018")) {
                iSurgeon.surgeon$dispatch("1700727018", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            TabLayout tabLayout = this.f8260a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i12 || i12 >= tabLayout.getTabCount()) {
                return;
            }
            int i13 = this.f8262c;
            if (i13 != 0 && (i13 != 2 || this.f8261b != 0)) {
                z12 = false;
            }
            f tabAt = tabLayout.getTabAt(i12);
            if (tabAt != null) {
                tabAt.p(false);
            }
            tabLayout.selectTab(tabAt, z12);
        }
    }

    public static class h implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager f8263a;

        public h(ViewPager viewPager) {
            this.f8263a = viewPager;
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
                this.f8263a.setCurrentItem(fVar.d());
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
        ArrayList<f> arrayList = this.f8208a;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            f fVar = arrayList.get(i12);
            if (fVar != null && fVar.c() != null && !TextUtils.isEmpty(fVar.e())) {
                return 72;
            }
        }
        return 48;
    }

    private float getScrollPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1328448033") ? ((Float) iSurgeon.surgeon$dispatch("-1328448033", new Object[]{this})).floatValue() : this.f8210c.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950381103")) {
            return ((Integer) iSurgeon.surgeon$dispatch("950381103", new Object[]{this})).intValue();
        }
        int i12 = this.f8211d;
        if (i12 != -1) {
            return i12;
        }
        if (this.mMode == 0) {
            return this.f8213f;
        }
        return 0;
    }

    private int getTabScrollRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1700407491") ? ((Integer) iSurgeon.surgeon$dispatch("-1700407491", new Object[]{this})).intValue() : Math.max(0, ((this.f8210c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208818127")) {
            iSurgeon.surgeon$dispatch("-208818127", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        SlidingTabStrip slidingTabStrip = this.f8210c;
        int childCount = slidingTabStrip.getChildCount();
        if (i12 < childCount) {
            int i13 = 0;
            while (i13 < childCount) {
                slidingTabStrip.getChildAt(i13).setSelected(i13 == i12);
                i13++;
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
        int i12 = tabItem.mCustomLayout;
        if (i12 != 0) {
            fVarNewTab.m(i12);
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
        ArrayList<c> arrayList = this.f8214g;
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
        ArrayList<d> arrayList = this.f8215h;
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
            addTab(fVar, this.f8208a.isEmpty());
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

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025729683")) {
            iSurgeon.surgeon$dispatch("-1025729683", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            if (ViewCompat.g.c(this)) {
                SlidingTabStrip slidingTabStrip = this.f8210c;
                if (!slidingTabStrip.childrenNeedLayout()) {
                    int scrollX = getScrollX();
                    int iD = d(0.0f, i12);
                    if (scrollX != iD) {
                        e();
                        this.f8217j.setIntValues(scrollX, iD);
                        this.f8217j.start();
                    }
                    slidingTabStrip.animateIndicatorToPosition(i12, 300);
                    return;
                }
            }
        }
        setScrollPosition(i12, 0.0f, true);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224480397")) {
            iSurgeon.surgeon$dispatch("-1224480397", new Object[]{this});
            return;
        }
        int iMax = this.mMode == 0 ? Math.max(0, 0 - this.mTabPaddingStart) : 0;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        SlidingTabStrip slidingTabStrip = this.f8210c;
        ViewCompat.e.k(slidingTabStrip, iMax, 0, 0, 0);
        int i12 = this.mMode;
        if (i12 == 0) {
            slidingTabStrip.setGravity(8388611);
        } else if (i12 == 1) {
            slidingTabStrip.setGravity(1);
        }
        updateTabViews(true);
    }

    public void clearOnTabClickListeners() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563878961")) {
            iSurgeon.surgeon$dispatch("-1563878961", new Object[]{this});
        } else {
            this.f8214g.clear();
        }
    }

    public void clearOnTabSelectedListeners() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132543968")) {
            iSurgeon.surgeon$dispatch("-2132543968", new Object[]{this});
        } else {
            this.f8215h.clear();
        }
    }

    public final int d(float f12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61377998")) {
            return ((Integer) iSurgeon.surgeon$dispatch("61377998", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12)})).intValue();
        }
        if (this.mMode != 0) {
            return 0;
        }
        SlidingTabStrip slidingTabStrip = this.f8210c;
        View childAt = slidingTabStrip.getChildAt(i12);
        int i13 = i12 + 1;
        View childAt2 = i13 < slidingTabStrip.getChildCount() ? slidingTabStrip.getChildAt(i13) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i14 = (int) ((width + width2) * 0.5f * f12);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return ViewCompat.e.d(this) == 0 ? left + i14 : left - i14;
    }

    public int dpToPx(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1301129034") ? ((Integer) iSurgeon.surgeon$dispatch("-1301129034", new Object[]{this, Integer.valueOf(i12)})).intValue() : Math.round(getResources().getDisplayMetrics().density * i12);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892174781")) {
            iSurgeon.surgeon$dispatch("892174781", new Object[]{this});
            return;
        }
        if (this.f8217j == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f8217j = valueAnimator;
            valueAnimator.setInterpolator(com.ahe.android.hybridengine.widget.viewpager.tab.view.a.f8264a);
            this.f8217j.setDuration(300L);
            this.f8217j.addUpdateListener(new a());
        }
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935858289")) {
            iSurgeon.surgeon$dispatch("935858289", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        SlidingTabStrip slidingTabStrip = this.f8210c;
        TabView tabView = (TabView) slidingTabStrip.getChildAt(i12);
        slidingTabStrip.removeViewAt(i12);
        if (tabView != null) {
            tabView.reset();
            this.f8223p.a(tabView);
        }
        requestLayout();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(@Nullable ViewPager viewPager, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796690973")) {
            iSurgeon.surgeon$dispatch("-796690973", new Object[]{this, viewPager, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            g gVar = this.f8220m;
            if (gVar != null) {
                viewPager2.removeOnPageChangeListener(gVar);
            }
            b bVar = this.f8221n;
            if (bVar != null) {
                this.mViewPager.removeOnAdapterChangeListener(bVar);
            }
        }
        h hVar = this.f8216i;
        if (hVar != null) {
            removeOnTabSelectedListener(hVar);
            this.f8216i = null;
        }
        if (viewPager != null) {
            this.mViewPager = viewPager;
            if (this.f8220m == null) {
                this.f8220m = new g(this);
            }
            this.f8220m.a();
            viewPager.addOnPageChangeListener(this.f8220m);
            h hVar2 = new h(viewPager);
            this.f8216i = hVar2;
            addOnTabSelectedListener(hVar2);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                setPagerAdapter(adapter, z12);
            }
            if (this.f8221n == null) {
                this.f8221n = new b();
            }
            this.f8221n.b(z12);
            viewPager.addOnAdapterChangeListener(this.f8221n);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.mViewPager = null;
            setPagerAdapter(null, false);
        }
        this.f8222o = z13;
    }

    public int getSelectedTabPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70538507")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-70538507", new Object[]{this})).intValue();
        }
        f fVar = this.f8209b;
        if (fVar != null) {
            return fVar.d();
        }
        return -1;
    }

    @Nullable
    public f getTabAt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866120587")) {
            return (f) iSurgeon.surgeon$dispatch("-1866120587", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 < 0 || i12 >= getTabCount()) {
            return null;
        }
        return this.f8208a.get(i12);
    }

    public int getTabCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2123137026") ? ((Integer) iSurgeon.surgeon$dispatch("-2123137026", new Object[]{this})).intValue() : this.f8208a.size();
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
        f fVar = (f) f8207q.acquire();
        if (fVar == null) {
            fVar = new f();
        }
        fVar.f8258g = this;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "133760884")) {
            tabView = (TabView) iSurgeon2.surgeon$dispatch("133760884", new Object[]{this, fVar});
        } else {
            androidx.core.util.e eVar = this.f8223p;
            tabView = eVar != null ? (TabView) eVar.acquire() : null;
            if (tabView == null) {
                tabView = new TabView(getContext());
            }
            tabView.setTab(fVar);
            tabView.setFocusable(true);
        }
        fVar.f8259h = tabView;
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
        if (this.f8222o) {
            setupWithViewPager(null);
            this.f8222o = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898884910")) {
            iSurgeon.surgeon$dispatch("898884910", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (this.mMode != 0 || (fVar = this.f8209b) == null || fVar.d() <= 0) {
            return;
        }
        selectTab(this.f8209b);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276805628")) {
            iSurgeon.surgeon$dispatch("1276805628", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + dpToPx(getDefaultHeight());
        int mode = View.MeasureSpec.getMode(i13);
        if (mode == Integer.MIN_VALUE) {
            i13 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingBottom, View.MeasureSpec.getSize(i13)), UCCore.VERIFY_POLICY_QUICK);
        } else if (mode == 0) {
            i13 = View.MeasureSpec.makeMeasureSpec(paddingBottom, UCCore.VERIFY_POLICY_QUICK);
        }
        int size = View.MeasureSpec.getSize(i12);
        if (View.MeasureSpec.getMode(i12) != 0) {
            int iDpToPx = this.f8212e;
            if (iDpToPx <= 0) {
                iDpToPx = size - dpToPx(56);
            }
            this.mTabMaxWidth = iDpToPx;
        }
        super.onMeasure(i12, i13);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i14 = this.mMode;
            if (i14 != 0) {
                if (i14 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), UCCore.VERIFY_POLICY_QUICK), ViewGroup.getChildMeasureSpec(i13, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    public void onTabClick(f fVar) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073348610")) {
            iSurgeon.surgeon$dispatch("2073348610", new Object[]{this, fVar});
            return;
        }
        while (true) {
            ArrayList<c> arrayList = this.f8214g;
            if (i12 >= arrayList.size()) {
                return;
            }
            arrayList.get(i12).a(fVar);
            i12++;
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
        androidx.viewpager.widget.a aVar = this.f8218k;
        if (aVar != null) {
            int count = aVar.getCount();
            for (int i12 = 0; i12 < count; i12++) {
                addTab(newTab().q(this.f8218k.getPageTitle(i12)), false);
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
        for (int childCount = this.f8210c.getChildCount() - 1; childCount >= 0; childCount--) {
            f(childCount);
        }
        Iterator<f> it = this.f8208a.iterator();
        while (it.hasNext()) {
            f next = it.next();
            it.remove();
            next.i();
            f8207q.a(next);
        }
        this.f8209b = null;
    }

    public void removeOnTabClickListener(@NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420239211")) {
            iSurgeon.surgeon$dispatch("1420239211", new Object[]{this, cVar});
        } else {
            this.f8214g.remove(cVar);
        }
    }

    public void removeOnTabSelectedListener(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936718031")) {
            iSurgeon.surgeon$dispatch("936718031", new Object[]{this, dVar});
        } else {
            this.f8215h.remove(dVar);
        }
    }

    public void removeTab(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608959151")) {
            iSurgeon.surgeon$dispatch("1608959151", new Object[]{this, fVar});
        } else {
            if (fVar.f8258g != this) {
                throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
            }
            removeTabAt(fVar.d());
        }
    }

    public void removeTabAt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678742292")) {
            iSurgeon.surgeon$dispatch("-678742292", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        f fVar = this.f8209b;
        int iD = fVar != null ? fVar.d() : 0;
        f(i12);
        ArrayList<f> arrayList = this.f8208a;
        f fVarRemove = arrayList.remove(i12);
        if (fVarRemove != null) {
            fVarRemove.i();
            f8207q.a(fVarRemove);
        }
        int size = arrayList.size();
        for (int i13 = i12; i13 < size; i13++) {
            arrayList.get(i13).o(i13);
        }
        if (iD == i12) {
            f fVar2 = arrayList.isEmpty() ? null : arrayList.get(Math.max(0, i12 - 1));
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

    public void setPagerAdapter(@Nullable androidx.viewpager.widget.a aVar, boolean z12) {
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517128680")) {
            iSurgeon.surgeon$dispatch("-1517128680", new Object[]{this, aVar, Boolean.valueOf(z12)});
            return;
        }
        androidx.viewpager.widget.a aVar2 = this.f8218k;
        if (aVar2 != null && (eVar = this.f8219l) != null) {
            aVar2.unregisterDataSetObserver(eVar);
        }
        this.f8218k = aVar;
        if (z12 && aVar != null) {
            if (this.f8219l == null) {
                this.f8219l = new e();
            }
            aVar.registerDataSetObserver(this.f8219l);
        }
        populateFromPagerAdapter();
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991768125")) {
            iSurgeon.surgeon$dispatch("-991768125", new Object[]{this, animatorListener});
        } else {
            e();
            this.f8217j.addListener(animatorListener);
        }
    }

    public void setScrollPosition(int i12, float f12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115226644")) {
            iSurgeon.surgeon$dispatch("115226644", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Boolean.valueOf(z12)});
        } else {
            setScrollPosition(i12, f12, z12, true);
        }
    }

    public void setSelectedTab(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112226428")) {
            iSurgeon.surgeon$dispatch("2112226428", new Object[]{this, fVar});
        } else {
            this.f8209b = fVar;
        }
    }

    public void setSelectedTabIndicatorBottomGap(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351470872")) {
            iSurgeon.surgeon$dispatch("-1351470872", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedTabIndicatorBottomGap(i12);
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440048416")) {
            iSurgeon.surgeon$dispatch("440048416", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedIndicatorColor(i12);
        }
    }

    public void setSelectedTabIndicatorHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008090790")) {
            iSurgeon.surgeon$dispatch("1008090790", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedIndicatorHeight(i12);
        }
    }

    public void setSelectedTabIndicatorRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295015279")) {
            iSurgeon.surgeon$dispatch("-295015279", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedTabIndicatorRadius(i12);
        }
    }

    public void setSelectedTabIndicatorWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592414205")) {
            iSurgeon.surgeon$dispatch("-1592414205", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedIndicatorWidth(i12);
        }
    }

    public void setSelectedTabIndicatorZIndex(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785654921")) {
            iSurgeon.surgeon$dispatch("-1785654921", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8210c.setSelectedTabIndicatorZIndex(i12);
        }
    }

    public void setTabGravity(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108806499")) {
            iSurgeon.surgeon$dispatch("1108806499", new Object[]{this, Integer.valueOf(i12)});
        } else if (this.mTabGravity != i12) {
            this.mTabGravity = i12;
            c();
        }
    }

    public void setTabMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151088586")) {
            iSurgeon.surgeon$dispatch("151088586", new Object[]{this, Integer.valueOf(i12)});
        } else if (i12 != this.mMode) {
            this.mMode = i12;
            c();
        }
    }

    public void setTabTextColors(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760721889")) {
            iSurgeon.surgeon$dispatch("-760721889", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            setTabTextColors(InstrumentAPI.support(iSurgeon2, "-269301331") ? (ColorStateList) iSurgeon2.surgeon$dispatch("-269301331", new Object[]{Integer.valueOf(i12), Integer.valueOf(i13)}) : new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i13, i12}));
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

    public void updateTabViews(boolean z12) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620968889")) {
            iSurgeon.surgeon$dispatch("-620968889", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        while (true) {
            SlidingTabStrip slidingTabStrip = this.f8210c;
            if (i12 >= slidingTabStrip.getChildCount()) {
                return;
            }
            View childAt = slidingTabStrip.getChildAt(i12);
            childAt.setMinimumWidth(getTabMinWidth());
            h((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z12) {
                childAt.requestLayout();
            }
            i12++;
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addTab(@NonNull f fVar, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732375299")) {
            iSurgeon.surgeon$dispatch("1732375299", new Object[]{this, fVar, Integer.valueOf(i12)});
        } else {
            addTab(fVar, i12, this.f8208a.isEmpty());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785920442")) {
            iSurgeon.surgeon$dispatch("-1785920442", new Object[]{this, view, Integer.valueOf(i12)});
        } else {
            a(view);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-814304531") ? (FrameLayout.LayoutParams) iSurgeon.surgeon$dispatch("-814304531", new Object[]{this, attributeSet}) : generateDefaultLayoutParams();
    }

    public void selectTab(f fVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484911987")) {
            iSurgeon.surgeon$dispatch("-1484911987", new Object[]{this, fVar, Boolean.valueOf(z12)});
            return;
        }
        f fVar2 = this.f8209b;
        ArrayList<d> arrayList = this.f8215h;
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
        if (z12) {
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
        this.f8209b = fVar;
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

    public void setScrollPosition(int i12, float f12, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722895552")) {
            iSurgeon.surgeon$dispatch("-722895552", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Boolean.valueOf(z12), Boolean.valueOf(z13)});
        } else {
            setScrollPosition(i12, f12, z12, z13, false);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549721839")) {
            iSurgeon.surgeon$dispatch("-1549721839", new Object[]{this, viewPager, Boolean.valueOf(z12)});
        } else {
            g(viewPager, z12, false);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f8208a = new ArrayList<>();
        this.mTabMaxWidth = Integer.MAX_VALUE;
        this.f8211d = -1;
        this.f8212e = -1;
        this.mTabGravity = 0;
        this.mMode = 1;
        this.f8214g = new ArrayList<>();
        this.f8215h = new ArrayList<>();
        this.f8223p = new androidx.core.util.e(12);
        com.ahe.android.hybridengine.widget.viewpager.tab.view.b.a(context);
        setHorizontalScrollBarEnabled(false);
        SlidingTabStrip slidingTabStrip = new SlidingTabStrip(context);
        this.f8210c = slidingTabStrip;
        super.addView(slidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        Resources resources = getResources();
        this.mTabTextMultiLineSize = resources.getDimensionPixelSize(2131165576);
        this.f8213f = resources.getDimensionPixelSize(2131165574);
        c();
    }

    public void addTab(@NonNull f fVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732391636")) {
            iSurgeon.surgeon$dispatch("1732391636", new Object[]{this, fVar, Boolean.valueOf(z12)});
        } else {
            addTab(fVar, this.f8208a.size(), z12);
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

    public void setScrollPosition(int i12, float f12, boolean z12, boolean z13, boolean z14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934879852")) {
            iSurgeon.surgeon$dispatch("-934879852", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14)});
            return;
        }
        int iRound = Math.round(i12 + f12);
        if (z14 && iRound != getSelectedTabPosition()) {
            iRound = getSelectedTabPosition();
        }
        if (iRound >= 0) {
            SlidingTabStrip slidingTabStrip = this.f8210c;
            if (iRound >= slidingTabStrip.getChildCount()) {
                return;
            }
            if (z13) {
                slidingTabStrip.setIndicatorPositionFromTabPosition(i12, f12);
            }
            ValueAnimator valueAnimator = this.f8217j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f8217j.cancel();
            }
            scrollTo(d(f12, i12), 0);
            if (z12) {
                setSelectedTabView(iRound);
            }
        }
    }

    public void addTab(@NonNull f fVar, int i12, boolean z12) {
        LinearLayout.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130894799")) {
            iSurgeon.surgeon$dispatch("-2130894799", new Object[]{this, fVar, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        if (fVar.f8258g == this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "879422558")) {
                fVar.o(i12);
                ArrayList<f> arrayList = this.f8208a;
                arrayList.add(i12, fVar);
                int size = arrayList.size();
                while (true) {
                    i12++;
                    if (i12 >= size) {
                        break;
                    } else {
                        arrayList.get(i12).o(i12);
                    }
                }
            } else {
                iSurgeon2.surgeon$dispatch("879422558", new Object[]{this, fVar, Integer.valueOf(i12)});
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-721218597")) {
                iSurgeon3.surgeon$dispatch("-721218597", new Object[]{this, fVar});
            } else {
                TabView tabView = fVar.f8259h;
                int iD = fVar.d();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "943563723")) {
                    layoutParams = (LinearLayout.LayoutParams) iSurgeon4.surgeon$dispatch("943563723", new Object[]{this});
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                    h(layoutParams);
                }
                this.f8210c.addView(tabView, iD, layoutParams);
            }
            if (z12) {
                fVar.j(false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455681001")) {
            iSurgeon.surgeon$dispatch("-1455681001", new Object[]{this, view, Integer.valueOf(i12), layoutParams});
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
            ArrayList<f> arrayList = this.f8208a;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.get(i12).r();
            }
        }
    }
}
