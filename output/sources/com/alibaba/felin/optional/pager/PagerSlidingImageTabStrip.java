package com.alibaba.felin.optional.pager;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PagerSlidingImageTabStrip extends HorizontalScrollView {
    public static final int[] D = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};
    public static final int DEF_VALUE_TAB_TEXT_ALPHA = 150;
    public int A;
    public int B;
    public final a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f12863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f12864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout.LayoutParams f12865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f12866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f12867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPager f12868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12875m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12878p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f12881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12883u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12884v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12885w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f12886x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12887y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12888z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int currentPosition;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, com.alibaba.felin.optional.pager.a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.currentPosition);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.currentPosition = parcel.readInt();
        }
    }

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            View childAt = pagerSlidingImageTabStrip.f12863a.getChildAt(0);
            pagerSlidingImageTabStrip.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingImageTabStrip.f12886x) {
                pagerSlidingImageTabStrip.f12882t = pagerSlidingImageTabStrip.f12883u = (pagerSlidingImageTabStrip.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingImageTabStrip.setPadding(pagerSlidingImageTabStrip.f12882t, pagerSlidingImageTabStrip.getPaddingTop(), pagerSlidingImageTabStrip.f12883u, pagerSlidingImageTabStrip.getPaddingBottom());
            if (pagerSlidingImageTabStrip.f12888z == 0) {
                pagerSlidingImageTabStrip.f12888z = (pagerSlidingImageTabStrip.getWidth() / 2) - pagerSlidingImageTabStrip.f12882t;
            }
            pagerSlidingImageTabStrip.f12870h = pagerSlidingImageTabStrip.f12868f.getCurrentItem();
            pagerSlidingImageTabStrip.f12871i = 0.0f;
            pagerSlidingImageTabStrip.a(pagerSlidingImageTabStrip.f12870h, 0);
            PagerSlidingImageTabStrip.access$1400(pagerSlidingImageTabStrip, pagerSlidingImageTabStrip.f12870h);
        }
    }

    public interface b {
        View b(FrameLayout frameLayout, int i12);

        void c(View view);

        void d(View view);
    }

    public interface c {
    }

    public interface d {
    }

    public class e implements ViewPager.h {
        public e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            if (i12 == 0) {
                pagerSlidingImageTabStrip.a(pagerSlidingImageTabStrip.f12868f.getCurrentItem(), 0);
            }
            pagerSlidingImageTabStrip.b(pagerSlidingImageTabStrip.f12863a.getChildAt(pagerSlidingImageTabStrip.f12868f.getCurrentItem()));
            if (pagerSlidingImageTabStrip.f12868f.getCurrentItem() - 1 >= 0) {
                pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f12863a.getChildAt(pagerSlidingImageTabStrip.f12868f.getCurrentItem() - 1));
            }
            if (pagerSlidingImageTabStrip.f12868f.getCurrentItem() + 1 <= pagerSlidingImageTabStrip.f12868f.getAdapter().getCount() - 1) {
                pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f12863a.getChildAt(pagerSlidingImageTabStrip.f12868f.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip.f12870h = i12;
            pagerSlidingImageTabStrip.f12871i = f12;
            pagerSlidingImageTabStrip.a(i12, pagerSlidingImageTabStrip.f12869g > 0 ? (int) (pagerSlidingImageTabStrip.f12863a.getChildAt(i12).getWidth() * f12) : 0);
            pagerSlidingImageTabStrip.invalidate();
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i12, f12, i13);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            PagerSlidingImageTabStrip.access$1400(pagerSlidingImageTabStrip, i12);
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i12);
            }
        }
    }

    public class f extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12891a = false;

        public f() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            PagerSlidingImageTabStrip.this.notifyDataSetChanged();
        }
    }

    public PagerSlidingImageTabStrip(Context context) {
        this(context, null);
    }

    public static void access$1400(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, int i12) {
        for (int i13 = 0; i13 < pagerSlidingImageTabStrip.f12869g; i13++) {
            View childAt = pagerSlidingImageTabStrip.f12863a.getChildAt(i13);
            if (i13 == i12) {
                pagerSlidingImageTabStrip.b(childAt);
            } else {
                pagerSlidingImageTabStrip.c(childAt);
            }
        }
    }

    public static /* synthetic */ d access$300(PagerSlidingImageTabStrip pagerSlidingImageTabStrip) {
        pagerSlidingImageTabStrip.getClass();
        return null;
    }

    public static /* synthetic */ c access$600(PagerSlidingImageTabStrip pagerSlidingImageTabStrip) {
        pagerSlidingImageTabStrip.getClass();
        return null;
    }

    private Pair<Float, Float> getIndicatorCoordinates() {
        int i12;
        LinearLayout linearLayout = this.f12863a;
        View childAt = linearLayout.getChildAt(this.f12870h);
        if (childAt == null) {
            childAt = linearLayout.getChildAt(this.f12868f.getCurrentItem());
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f12871i > 0.0f && (i12 = this.f12870h) < this.f12869g - 1) {
            View childAt2 = linearLayout.getChildAt(i12 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f12 = this.f12871i;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, left, left2 * f12);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, right, right2 * f12);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i12, int i13) {
        if (this.f12869g == 0) {
            return;
        }
        int left = this.f12863a.getChildAt(i12).getLeft() + i13;
        if (i12 > 0 || i13 > 0) {
            int i14 = left - this.f12888z;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (((indicatorCoordinates.f2397b.floatValue() - indicatorCoordinates.f2396a.floatValue()) / 2.0f) + i14);
        }
        if (left != this.A) {
            this.A = left;
            scrollTo(left, 0);
        }
    }

    public final void b(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f12885w) {
                ((b) this.f12868f.getAdapter()).d(view);
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f12885w) {
                ((b) this.f12868f.getAdapter()).c(view);
            }
        }
    }

    public final void d() {
        for (int i12 = 0; i12 < this.f12869g; i12++) {
            View childAt = this.f12863a.getChildAt(i12);
            childAt.setBackgroundResource(this.B);
            int i13 = this.f12879q;
            childAt.setPadding(i13, i13, i13, i13);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f12870h;
    }

    public int getDividerColor() {
        return this.f12878p;
    }

    public int getDividerPadding() {
        return this.f12877o;
    }

    public int getDividerWidth() {
        return this.f12876n;
    }

    public int getIndicatorColor() {
        return this.f12872j;
    }

    public int getIndicatorHeight() {
        return this.f12873k;
    }

    public int getScrollOffset() {
        return this.f12888z;
    }

    public boolean getShouldExpand() {
        return this.f12884v;
    }

    public int getTabBackground() {
        return this.B;
    }

    public int getTabPaddingLeftRight() {
        return this.f12879q;
    }

    public ColorStateList getTextColor() {
        return this.f12881s;
    }

    public int getTextSize() {
        return this.f12880r;
    }

    public int getUnderlineColor() {
        return this.f12875m;
    }

    public int getUnderlineHeight() {
        return this.f12874l;
    }

    public boolean isTextAllCaps() {
        return this.f12887y;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f12863a;
        linearLayout.removeAllViews();
        this.f12869g = this.f12868f.getAdapter().getCount();
        for (int i12 = 0; i12 < this.f12869g; i12++) {
            View viewB = this.f12885w ? ((b) this.f12868f.getAdapter()).b(this, i12) : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f12868f.getAdapter().getPageTitle(i12);
            TextView textView = (TextView) viewB.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewB.setFocusable(true);
            viewB.setOnClickListener(new com.alibaba.felin.optional.pager.a(this, i12));
            if (((Integer) viewB.getTag()).intValue() == 1) {
                linearLayout.addView(viewB, i12, this.f12865c);
            } else {
                linearLayout.addView(viewB, i12, this.f12864b);
            }
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f12868f;
        if (viewPager != null) {
            f fVar = this.f12866d;
            if (fVar.f12891a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(fVar);
            fVar.f12891a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f12868f;
        if (viewPager != null) {
            f fVar = this.f12866d;
            if (fVar.f12891a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(fVar);
                } catch (IllegalArgumentException e12) {
                    e12.getMessage();
                } catch (IllegalStateException e13) {
                    e13.getMessage();
                }
                fVar.f12891a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        LinearLayout linearLayout = this.f12863a;
        boolean z13 = this.f12886x;
        if ((z13 || this.f12882t > 0 || this.f12883u > 0) && z13) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.C);
        }
        super.onLayout(z12, i12, i13, i14, i15);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        try {
            super.onRestoreInstanceState(savedState.getSuperState());
        } catch (Exception unused) {
        }
        int i12 = savedState.currentPosition;
        this.f12870h = i12;
        if (i12 != 0) {
            LinearLayout linearLayout = this.f12863a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f12870h));
            }
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f12870h;
        return savedState;
    }

    public void setAllCaps(boolean z12) {
        this.f12887y = z12;
    }

    public void setCurrentItem(int i12) {
        a(i12, 0);
    }

    public void setDividerColor(int i12) {
        this.f12878p = i12;
        invalidate();
    }

    public void setDividerColorResource(int i12) {
        this.f12878p = getResources().getColor(i12);
        invalidate();
    }

    public void setDividerPadding(int i12) {
        this.f12877o = i12;
        invalidate();
    }

    public void setDividerWidth(int i12) {
        this.f12876n = i12;
        invalidate();
    }

    public void setIndicatorColor(int i12) {
        this.f12872j = i12;
        invalidate();
    }

    public void setIndicatorColorResource(int i12) {
        this.f12872j = getResources().getColor(i12);
        invalidate();
    }

    public void setIndicatorHeight(int i12) {
        this.f12873k = i12;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(c cVar) {
    }

    public void setScrollOffset(int i12) {
        this.f12888z = i12;
        invalidate();
    }

    public void setShouldExpand(boolean z12) {
        this.f12884v = z12;
        if (this.f12868f != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i12) {
        this.B = i12;
    }

    public void setTabPaddingLeftRight(int i12) {
        this.f12879q = i12;
        d();
    }

    public void setTabViewClickListener(d dVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f12881s = colorStateList;
        d();
    }

    public void setTextColorResource(int i12) {
        setTextColor(getResources().getColor(i12));
    }

    public void setTextColorStateListResource(int i12) {
        setTextColor(getResources().getColorStateList(i12));
    }

    public void setTextSize(int i12) {
        this.f12880r = i12;
        d();
    }

    public void setUnderlineColor(int i12) {
        this.f12875m = i12;
        invalidate();
    }

    public void setUnderlineColorResource(int i12) {
        this.f12875m = getResources().getColor(i12);
        invalidate();
    }

    public void setUnderlineHeight(int i12) {
        this.f12874l = i12;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f12868f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f12885w = viewPager.getAdapter() instanceof b;
        viewPager.setOnPageChangeListener(this.f12867e);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        f fVar = this.f12866d;
        adapter.registerDataSetObserver(fVar);
        fVar.f12891a = true;
        notifyDataSetChanged();
    }

    public void unregisterDataSetObserver() {
        f fVar;
        ViewPager viewPager = this.f12868f;
        if (viewPager == null || viewPager.getAdapter() == null || (fVar = this.f12866d) == null) {
            return;
        }
        try {
            this.f12868f.getAdapter().unregisterDataSetObserver(fVar);
        } catch (IllegalArgumentException e12) {
            e12.getMessage();
        } catch (IllegalStateException e13) {
            e13.getMessage();
        }
        fVar.f12891a = false;
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f12869g) {
            return;
        }
        for (int i12 = 0; i12 < this.f12869g; i12++) {
            View childAt = this.f12863a.getChildAt(i12);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i12]);
            }
        }
    }

    public PagerSlidingImageTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingImageTabStrip(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12866d = new f();
        this.f12867e = new e();
        this.f12870h = 0;
        this.f12871i = 0.0f;
        this.f12873k = 2;
        this.f12874l = 0;
        this.f12876n = 0;
        this.f12877o = 0;
        this.f12879q = 3;
        this.f12880r = 14;
        this.f12881s = null;
        this.f12882t = 0;
        this.f12883u = 0;
        this.f12884v = false;
        this.f12886x = false;
        this.f12887y = true;
        this.A = 0;
        this.C = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f12863a = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.B = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f12888z = (int) TypedValue.applyDimension(1, this.f12888z, displayMetrics);
        this.f12873k = (int) TypedValue.applyDimension(1, this.f12873k, displayMetrics);
        this.f12874l = (int) TypedValue.applyDimension(1, this.f12874l, displayMetrics);
        this.f12877o = (int) TypedValue.applyDimension(1, this.f12877o, displayMetrics);
        this.f12879q = (int) TypedValue.applyDimension(1, this.f12879q, displayMetrics);
        this.f12876n = (int) TypedValue.applyDimension(1, this.f12876n, displayMetrics);
        this.f12880r = (int) TypedValue.applyDimension(2, this.f12880r, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 73, displayMetrics);
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 4, displayMetrics);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f12876n);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f12875m = color;
        this.f12878p = color;
        this.f12872j = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f12882t = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f12883u = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f12872j = typedArrayObtainStyledAttributes2.getColor(3, this.f12872j);
        this.f12873k = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f12873k);
        this.f12875m = typedArrayObtainStyledAttributes2.getColor(16, this.f12875m);
        this.f12874l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f12874l);
        this.f12878p = typedArrayObtainStyledAttributes2.getColor(0, this.f12878p);
        this.f12876n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f12876n);
        this.f12877o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f12877o);
        this.f12884v = typedArrayObtainStyledAttributes2.getBoolean(7, this.f12884v);
        this.f12888z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.f12888z);
        this.f12886x = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f12879q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f12879q);
        this.B = typedArrayObtainStyledAttributes2.getResourceId(8, this.B);
        this.f12880r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f12880r);
        this.f12881s = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.f12887y = typedArrayObtainStyledAttributes2.getBoolean(10, this.f12887y);
        int i13 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f12881s == null) {
            this.f12881s = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i13, Color.red(color), Color.green(color), Color.blue(color))});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.f12864b = layoutParams;
        this.f12865c = new LinearLayout.LayoutParams(0, 0);
        layoutParams.setMargins(0, 0, iApplyDimension2, 0);
    }

    public void setTextColor(int i12) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i12}));
    }
}
