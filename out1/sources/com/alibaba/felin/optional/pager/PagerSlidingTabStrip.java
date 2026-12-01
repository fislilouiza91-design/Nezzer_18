package com.alibaba.felin.optional.pager;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class PagerSlidingTabStrip extends HorizontalScrollView {
    public static final int DEF_VALUE_TAB_TEXT_ALPHA = 150;
    public static final int[] G = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};
    public Typeface A;
    public int B;
    public int C;
    public int D;
    public int E;
    public final a F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f10814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f10815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f10816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPager f10818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f10822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f10823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10826m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10827n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10828o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10829p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f10833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f10838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f10839z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10840a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f10840a = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10840a);
        }
    }

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            View childAt = pagerSlidingTabStrip.f10814a.getChildAt(0);
            pagerSlidingTabStrip.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingTabStrip.f10838y) {
                pagerSlidingTabStrip.f10834u = pagerSlidingTabStrip.f10835v = (pagerSlidingTabStrip.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingTabStrip.setPadding(pagerSlidingTabStrip.f10834u, pagerSlidingTabStrip.getPaddingTop(), pagerSlidingTabStrip.f10835v, pagerSlidingTabStrip.getPaddingBottom());
            if (pagerSlidingTabStrip.C == 0) {
                pagerSlidingTabStrip.C = (pagerSlidingTabStrip.getWidth() / 2) - pagerSlidingTabStrip.f10834u;
            }
            pagerSlidingTabStrip.f10820g = pagerSlidingTabStrip.f10818e.getCurrentItem();
            pagerSlidingTabStrip.f10821h = 0.0f;
            pagerSlidingTabStrip.a(pagerSlidingTabStrip.f10820g, 0);
            PagerSlidingTabStrip.access$1400(pagerSlidingTabStrip, pagerSlidingTabStrip.f10820g);
        }
    }

    public interface b {
        void a();

        void b();

        View c();
    }

    public interface c {
    }

    public interface d {
    }

    public class e implements ViewPager.h {
        public e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            if (i10 == 0) {
                pagerSlidingTabStrip.a(pagerSlidingTabStrip.f10818e.getCurrentItem(), 0);
            }
            pagerSlidingTabStrip.b(pagerSlidingTabStrip.f10814a.getChildAt(pagerSlidingTabStrip.f10818e.getCurrentItem()));
            if (pagerSlidingTabStrip.f10818e.getCurrentItem() - 1 >= 0) {
                pagerSlidingTabStrip.c(pagerSlidingTabStrip.f10814a.getChildAt(pagerSlidingTabStrip.f10818e.getCurrentItem() - 1));
            }
            if (pagerSlidingTabStrip.f10818e.getCurrentItem() + 1 <= pagerSlidingTabStrip.f10818e.getAdapter().getCount() - 1) {
                pagerSlidingTabStrip.c(pagerSlidingTabStrip.f10814a.getChildAt(pagerSlidingTabStrip.f10818e.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.f10820g = i10;
            pagerSlidingTabStrip.f10821h = f10;
            pagerSlidingTabStrip.a(i10, pagerSlidingTabStrip.f10819f > 0 ? (int) (pagerSlidingTabStrip.f10814a.getChildAt(i10).getWidth() * f10) : 0);
            pagerSlidingTabStrip.invalidate();
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i10, f10, i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            PagerSlidingTabStrip.access$1400(pagerSlidingTabStrip, i10);
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i10);
            }
        }
    }

    public class f extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10843a = false;

        public f() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            PagerSlidingTabStrip.this.notifyDataSetChanged();
        }
    }

    public PagerSlidingTabStrip(Context context) {
        this(context, null);
    }

    public static void access$1400(PagerSlidingTabStrip pagerSlidingTabStrip, int i10) {
        for (int i11 = 0; i11 < pagerSlidingTabStrip.f10819f; i11++) {
            View childAt = pagerSlidingTabStrip.f10814a.getChildAt(i11);
            if (i11 == i10) {
                pagerSlidingTabStrip.b(childAt);
            } else {
                pagerSlidingTabStrip.c(childAt);
            }
        }
    }

    public static /* synthetic */ d access$300(PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.getClass();
        return null;
    }

    public static /* synthetic */ c access$600(PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.getClass();
        return null;
    }

    private Pair<Float, Float> getIndicatorCoordinates() {
        int i10;
        LinearLayout linearLayout = this.f10814a;
        View childAt = linearLayout.getChildAt(this.f10820g);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f10821h > 0.0f && (i10 = this.f10820g) < this.f10819f - 1) {
            View childAt2 = linearLayout.getChildAt(i10 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f10 = this.f10821h;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, left, left2 * f10);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, right, right2 * f10);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i10, int i11) {
        if (this.f10819f == 0) {
            return;
        }
        int left = this.f10814a.getChildAt(i10).getLeft() + i11;
        if (i10 > 0 || i11 > 0) {
            int i12 = left - this.C;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (((indicatorCoordinates.f1869b.floatValue() - indicatorCoordinates.f1868a.floatValue()) / 2.0f) + i12);
        }
        if (left != this.D) {
            this.D = left;
            scrollTo(left, 0);
        }
    }

    public final void b(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f10837x) {
                ((b) this.f10818e.getAdapter()).b();
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f10837x) {
                ((b) this.f10818e.getAdapter()).a();
            }
        }
    }

    public final void d() {
        for (int i10 = 0; i10 < this.f10819f; i10++) {
            View childAt = this.f10814a.getChildAt(i10);
            childAt.setBackgroundResource(this.E);
            childAt.setPadding(this.f10831r, childAt.getPaddingTop(), this.f10831r, childAt.getPaddingBottom());
            TextView textView = (TextView) childAt.findViewById(2131365577);
            if (textView != null) {
                textView.setTextColor(this.f10833t);
                textView.setTypeface(this.A, this.B);
                textView.setTextSize(0, this.f10832s);
                if (this.f10839z) {
                    textView.setAllCaps(true);
                }
            }
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f10820g;
    }

    public int getDividerColor() {
        return this.f10830q;
    }

    public int getDividerPadding() {
        return this.f10829p;
    }

    public int getDividerWidth() {
        return this.f10828o;
    }

    public int getIndicatorColor() {
        return this.f10824k;
    }

    public int getIndicatorHeight() {
        return this.f10825l;
    }

    public int getScrollOffset() {
        return this.C;
    }

    public boolean getShouldExpand() {
        return this.f10836w;
    }

    public int getTabBackground() {
        return this.E;
    }

    public int getTabPaddingLeftRight() {
        return this.f10831r;
    }

    public ColorStateList getTextColor() {
        return this.f10833t;
    }

    public int getTextSize() {
        return this.f10832s;
    }

    public int getUnderlineColor() {
        return this.f10827n;
    }

    public int getUnderlineHeight() {
        return this.f10826m;
    }

    public View getmTabChild(int i10) {
        LinearLayout linearLayout = this.f10814a;
        if (linearLayout != null) {
            return linearLayout.getChildAt(i10);
        }
        return null;
    }

    public int getmTabCount() {
        LinearLayout linearLayout = this.f10814a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    public boolean isTextAllCaps() {
        return this.f10839z;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f10814a;
        linearLayout.removeAllViews();
        this.f10819f = this.f10818e.getAdapter().getCount();
        for (int i10 = 0; i10 < this.f10819f; i10++) {
            View viewC = this.f10837x ? ((b) this.f10818e.getAdapter()).c() : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f10818e.getAdapter().getPageTitle(i10);
            TextView textView = (TextView) viewC.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewC.setFocusable(true);
            viewC.setOnClickListener(new com.alibaba.felin.optional.pager.c(this, i10));
            linearLayout.addView(viewC, i10, this.f10815b);
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f10818e;
        if (viewPager != null) {
            f fVar = this.f10816c;
            if (fVar.f10843a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(fVar);
            fVar.f10843a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f10818e;
        if (viewPager != null) {
            f fVar = this.f10816c;
            if (fVar.f10843a) {
                viewPager.getAdapter().unregisterDataSetObserver(fVar);
                fVar.f10843a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f10819f == 0) {
            return;
        }
        int height = getHeight();
        int i10 = this.f10828o;
        LinearLayout linearLayout = this.f10814a;
        if (i10 > 0) {
            Paint paint = this.f10823j;
            paint.setStrokeWidth(i10);
            paint.setColor(this.f10830q);
            for (int i11 = 0; i11 < this.f10819f - 1; i11++) {
                View childAt = linearLayout.getChildAt(i11);
                canvas.drawLine(childAt.getRight(), this.f10829p, childAt.getRight(), height - this.f10829p, paint);
            }
        }
        int i12 = this.f10826m;
        Paint paint2 = this.f10822i;
        if (i12 > 0) {
            paint2.setColor(this.f10827n);
            canvas.drawRect(this.f10834u, height - this.f10826m, linearLayout.getWidth() + this.f10835v, height, paint2);
        }
        if (this.f10825l > 0) {
            paint2.setColor(this.f10824k);
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            canvas.drawRect(indicatorCoordinates.f1868a.floatValue() + this.f10834u, height - this.f10825l, indicatorCoordinates.f1869b.floatValue() + this.f10834u, height, paint2);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        LinearLayout linearLayout = this.f10814a;
        boolean z11 = this.f10838y;
        if ((z11 || this.f10834u > 0 || this.f10835v > 0) && z11) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.F);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.f10840a;
        this.f10820g = i10;
        if (i10 != 0) {
            LinearLayout linearLayout = this.f10814a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f10820g));
            }
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10840a = this.f10820g;
        return savedState;
    }

    public void setAllCaps(boolean z10) {
        this.f10839z = z10;
    }

    public void setCurrentItem(int i10) {
        a(i10, 0);
    }

    public void setDividerColor(int i10) {
        this.f10830q = i10;
        invalidate();
    }

    public void setDividerColorResource(int i10) {
        this.f10830q = getResources().getColor(i10);
        invalidate();
    }

    public void setDividerPadding(int i10) {
        this.f10829p = i10;
        invalidate();
    }

    public void setDividerWidth(int i10) {
        this.f10828o = i10;
        invalidate();
    }

    public void setIndicatorColor(int i10) {
        this.f10824k = i10;
        invalidate();
    }

    public void setIndicatorColorResource(int i10) {
        this.f10824k = getResources().getColor(i10);
        invalidate();
    }

    public void setIndicatorHeight(int i10) {
        this.f10825l = i10;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(c cVar) {
    }

    public void setScrollOffset(int i10) {
        this.C = i10;
        invalidate();
    }

    public void setShouldExpand(boolean z10) {
        this.f10836w = z10;
        if (this.f10818e != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i10) {
        this.E = i10;
    }

    public void setTabPaddingLeftRight(int i10) {
        this.f10831r = i10;
        d();
    }

    public void setTabViewClickListener(d dVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f10833t = colorStateList;
        d();
    }

    public void setTextColorResource(int i10) {
        setTextColor(getResources().getColor(i10));
    }

    public void setTextColorStateListResource(int i10) {
        setTextColor(getResources().getColorStateList(i10));
    }

    public void setTextSize(int i10) {
        this.f10832s = i10;
        d();
    }

    public void setTypeface(Typeface typeface, int i10) {
        this.A = typeface;
        this.B = i10;
        d();
    }

    public void setUnderlineColor(int i10) {
        this.f10827n = i10;
        invalidate();
    }

    public void setUnderlineColorResource(int i10) {
        this.f10827n = getResources().getColor(i10);
        invalidate();
    }

    public void setUnderlineHeight(int i10) {
        this.f10826m = i10;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f10818e = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f10837x = viewPager.getAdapter() instanceof b;
        viewPager.setOnPageChangeListener(this.f10817d);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        f fVar = this.f10816c;
        adapter.registerDataSetObserver(fVar);
        fVar.f10843a = true;
        notifyDataSetChanged();
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f10819f) {
            return;
        }
        for (int i10 = 0; i10 < this.f10819f; i10++) {
            View childAt = this.f10814a.getChildAt(i10);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i10]);
            }
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10816c = new f();
        this.f10817d = new e();
        this.f10820g = 0;
        this.f10821h = 0.0f;
        this.f10825l = 2;
        this.f10826m = 0;
        this.f10828o = 0;
        this.f10829p = 0;
        this.f10831r = 12;
        this.f10832s = 14;
        this.f10833t = null;
        this.f10834u = 0;
        this.f10835v = 0;
        this.f10836w = false;
        this.f10838y = false;
        this.f10839z = true;
        this.A = null;
        this.B = 1;
        this.D = 0;
        this.F = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f10814a = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout);
        Paint paint = new Paint();
        this.f10822i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.E = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.C = (int) TypedValue.applyDimension(1, this.C, displayMetrics);
        this.f10825l = (int) TypedValue.applyDimension(1, this.f10825l, displayMetrics);
        this.f10826m = (int) TypedValue.applyDimension(1, this.f10826m, displayMetrics);
        this.f10829p = (int) TypedValue.applyDimension(1, this.f10829p, displayMetrics);
        this.f10831r = (int) TypedValue.applyDimension(1, this.f10831r, displayMetrics);
        this.f10828o = (int) TypedValue.applyDimension(1, this.f10828o, displayMetrics);
        this.f10832s = (int) TypedValue.applyDimension(2, this.f10832s, displayMetrics);
        Paint paint2 = new Paint();
        this.f10823j = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f10828o);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, G);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f10827n = color;
        this.f10830q = color;
        this.f10824k = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f10834u = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f10835v = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        this.B = 0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f10824k = typedArrayObtainStyledAttributes2.getColor(3, this.f10824k);
        this.f10825l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f10825l);
        this.f10827n = typedArrayObtainStyledAttributes2.getColor(16, this.f10827n);
        this.f10826m = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f10826m);
        this.f10830q = typedArrayObtainStyledAttributes2.getColor(0, this.f10830q);
        this.f10828o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f10828o);
        this.f10829p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f10829p);
        this.f10836w = typedArrayObtainStyledAttributes2.getBoolean(7, this.f10836w);
        this.C = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.C);
        this.f10838y = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f10831r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f10831r);
        this.E = typedArrayObtainStyledAttributes2.getResourceId(8, this.E);
        this.f10832s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f10832s);
        this.f10833t = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.B = typedArrayObtainStyledAttributes2.getInt(15, this.B);
        this.f10839z = typedArrayObtainStyledAttributes2.getBoolean(10, this.f10839z);
        int i11 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        String string = typedArrayObtainStyledAttributes2.getString(13);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f10833t == null) {
            this.f10833t = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i11, Color.red(color), Color.green(color), Color.blue(color))});
        }
        this.A = Typeface.create(string == null ? "sans-serif-medium" : string, this.B);
        int i12 = this.f10825l;
        int i13 = this.f10826m;
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i12 < i13 ? i13 : i12);
        this.f10815b = this.f10836w ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
    }

    public void setTextColor(int i10) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i10}));
    }

    public void updateTabTextContent(int i10, String str) {
        if (str == null || i10 >= this.f10819f) {
            return;
        }
        View childAt = this.f10814a.getChildAt(i10);
        if (childAt instanceof TextView) {
            TextView textView = (TextView) childAt;
            if (this.f10839z) {
                textView.setText(str);
            }
        }
    }
}
