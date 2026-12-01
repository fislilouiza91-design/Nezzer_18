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
    public final LinearLayout f12923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f12924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f12925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f12926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPager f12927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f12931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f12932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12935m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f12942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12944v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12945w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f12947y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f12948z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12949a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f12949a = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f12949a);
        }
    }

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            View childAt = pagerSlidingTabStrip.f12923a.getChildAt(0);
            pagerSlidingTabStrip.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingTabStrip.f12947y) {
                pagerSlidingTabStrip.f12943u = pagerSlidingTabStrip.f12944v = (pagerSlidingTabStrip.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingTabStrip.setPadding(pagerSlidingTabStrip.f12943u, pagerSlidingTabStrip.getPaddingTop(), pagerSlidingTabStrip.f12944v, pagerSlidingTabStrip.getPaddingBottom());
            if (pagerSlidingTabStrip.C == 0) {
                pagerSlidingTabStrip.C = (pagerSlidingTabStrip.getWidth() / 2) - pagerSlidingTabStrip.f12943u;
            }
            pagerSlidingTabStrip.f12929g = pagerSlidingTabStrip.f12927e.getCurrentItem();
            pagerSlidingTabStrip.f12930h = 0.0f;
            pagerSlidingTabStrip.a(pagerSlidingTabStrip.f12929g, 0);
            PagerSlidingTabStrip.access$1400(pagerSlidingTabStrip, pagerSlidingTabStrip.f12929g);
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
        public final void onPageScrollStateChanged(int i12) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            if (i12 == 0) {
                pagerSlidingTabStrip.a(pagerSlidingTabStrip.f12927e.getCurrentItem(), 0);
            }
            pagerSlidingTabStrip.b(pagerSlidingTabStrip.f12923a.getChildAt(pagerSlidingTabStrip.f12927e.getCurrentItem()));
            if (pagerSlidingTabStrip.f12927e.getCurrentItem() - 1 >= 0) {
                pagerSlidingTabStrip.c(pagerSlidingTabStrip.f12923a.getChildAt(pagerSlidingTabStrip.f12927e.getCurrentItem() - 1));
            }
            if (pagerSlidingTabStrip.f12927e.getCurrentItem() + 1 <= pagerSlidingTabStrip.f12927e.getAdapter().getCount() - 1) {
                pagerSlidingTabStrip.c(pagerSlidingTabStrip.f12923a.getChildAt(pagerSlidingTabStrip.f12927e.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.f12929g = i12;
            pagerSlidingTabStrip.f12930h = f12;
            pagerSlidingTabStrip.a(i12, pagerSlidingTabStrip.f12928f > 0 ? (int) (pagerSlidingTabStrip.f12923a.getChildAt(i12).getWidth() * f12) : 0);
            pagerSlidingTabStrip.invalidate();
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i12, f12, i13);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            PagerSlidingTabStrip.access$1400(pagerSlidingTabStrip, i12);
            ViewPager.h hVar = pagerSlidingTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i12);
            }
        }
    }

    public class f extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12952a = false;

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

    public static void access$1400(PagerSlidingTabStrip pagerSlidingTabStrip, int i12) {
        for (int i13 = 0; i13 < pagerSlidingTabStrip.f12928f; i13++) {
            View childAt = pagerSlidingTabStrip.f12923a.getChildAt(i13);
            if (i13 == i12) {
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
        int i12;
        LinearLayout linearLayout = this.f12923a;
        View childAt = linearLayout.getChildAt(this.f12929g);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f12930h > 0.0f && (i12 = this.f12929g) < this.f12928f - 1) {
            View childAt2 = linearLayout.getChildAt(i12 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f12 = this.f12930h;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, left, left2 * f12);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, right, right2 * f12);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i12, int i13) {
        if (this.f12928f == 0) {
            return;
        }
        int left = this.f12923a.getChildAt(i12).getLeft() + i13;
        if (i12 > 0 || i13 > 0) {
            int i14 = left - this.C;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (((indicatorCoordinates.f2397b.floatValue() - indicatorCoordinates.f2396a.floatValue()) / 2.0f) + i14);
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
            if (this.f12946x) {
                ((b) this.f12927e.getAdapter()).b();
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f12946x) {
                ((b) this.f12927e.getAdapter()).a();
            }
        }
    }

    public final void d() {
        for (int i12 = 0; i12 < this.f12928f; i12++) {
            View childAt = this.f12923a.getChildAt(i12);
            childAt.setBackgroundResource(this.E);
            childAt.setPadding(this.f12940r, childAt.getPaddingTop(), this.f12940r, childAt.getPaddingBottom());
            TextView textView = (TextView) childAt.findViewById(2131365577);
            if (textView != null) {
                textView.setTextColor(this.f12942t);
                textView.setTypeface(this.A, this.B);
                textView.setTextSize(0, this.f12941s);
                if (this.f12948z) {
                    textView.setAllCaps(true);
                }
            }
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f12929g;
    }

    public int getDividerColor() {
        return this.f12939q;
    }

    public int getDividerPadding() {
        return this.f12938p;
    }

    public int getDividerWidth() {
        return this.f12937o;
    }

    public int getIndicatorColor() {
        return this.f12933k;
    }

    public int getIndicatorHeight() {
        return this.f12934l;
    }

    public int getScrollOffset() {
        return this.C;
    }

    public boolean getShouldExpand() {
        return this.f12945w;
    }

    public int getTabBackground() {
        return this.E;
    }

    public int getTabPaddingLeftRight() {
        return this.f12940r;
    }

    public ColorStateList getTextColor() {
        return this.f12942t;
    }

    public int getTextSize() {
        return this.f12941s;
    }

    public int getUnderlineColor() {
        return this.f12936n;
    }

    public int getUnderlineHeight() {
        return this.f12935m;
    }

    public View getmTabChild(int i12) {
        LinearLayout linearLayout = this.f12923a;
        if (linearLayout != null) {
            return linearLayout.getChildAt(i12);
        }
        return null;
    }

    public int getmTabCount() {
        LinearLayout linearLayout = this.f12923a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    public boolean isTextAllCaps() {
        return this.f12948z;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f12923a;
        linearLayout.removeAllViews();
        this.f12928f = this.f12927e.getAdapter().getCount();
        for (int i12 = 0; i12 < this.f12928f; i12++) {
            View viewC = this.f12946x ? ((b) this.f12927e.getAdapter()).c() : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f12927e.getAdapter().getPageTitle(i12);
            TextView textView = (TextView) viewC.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewC.setFocusable(true);
            viewC.setOnClickListener(new com.alibaba.felin.optional.pager.c(this, i12));
            linearLayout.addView(viewC, i12, this.f12924b);
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f12927e;
        if (viewPager != null) {
            f fVar = this.f12925c;
            if (fVar.f12952a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(fVar);
            fVar.f12952a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f12927e;
        if (viewPager != null) {
            f fVar = this.f12925c;
            if (fVar.f12952a) {
                viewPager.getAdapter().unregisterDataSetObserver(fVar);
                fVar.f12952a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f12928f == 0) {
            return;
        }
        int height = getHeight();
        int i12 = this.f12937o;
        LinearLayout linearLayout = this.f12923a;
        if (i12 > 0) {
            Paint paint = this.f12932j;
            paint.setStrokeWidth(i12);
            paint.setColor(this.f12939q);
            for (int i13 = 0; i13 < this.f12928f - 1; i13++) {
                View childAt = linearLayout.getChildAt(i13);
                canvas.drawLine(childAt.getRight(), this.f12938p, childAt.getRight(), height - this.f12938p, paint);
            }
        }
        int i14 = this.f12935m;
        Paint paint2 = this.f12931i;
        if (i14 > 0) {
            paint2.setColor(this.f12936n);
            canvas.drawRect(this.f12943u, height - this.f12935m, linearLayout.getWidth() + this.f12944v, height, paint2);
        }
        if (this.f12934l > 0) {
            paint2.setColor(this.f12933k);
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            canvas.drawRect(indicatorCoordinates.f2396a.floatValue() + this.f12943u, height - this.f12934l, indicatorCoordinates.f2397b.floatValue() + this.f12943u, height, paint2);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        LinearLayout linearLayout = this.f12923a;
        boolean z13 = this.f12947y;
        if ((z13 || this.f12943u > 0 || this.f12944v > 0) && z13) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.F);
        }
        super.onLayout(z12, i12, i13, i14, i15);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i12 = savedState.f12949a;
        this.f12929g = i12;
        if (i12 != 0) {
            LinearLayout linearLayout = this.f12923a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f12929g));
            }
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12949a = this.f12929g;
        return savedState;
    }

    public void setAllCaps(boolean z12) {
        this.f12948z = z12;
    }

    public void setCurrentItem(int i12) {
        a(i12, 0);
    }

    public void setDividerColor(int i12) {
        this.f12939q = i12;
        invalidate();
    }

    public void setDividerColorResource(int i12) {
        this.f12939q = getResources().getColor(i12);
        invalidate();
    }

    public void setDividerPadding(int i12) {
        this.f12938p = i12;
        invalidate();
    }

    public void setDividerWidth(int i12) {
        this.f12937o = i12;
        invalidate();
    }

    public void setIndicatorColor(int i12) {
        this.f12933k = i12;
        invalidate();
    }

    public void setIndicatorColorResource(int i12) {
        this.f12933k = getResources().getColor(i12);
        invalidate();
    }

    public void setIndicatorHeight(int i12) {
        this.f12934l = i12;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(c cVar) {
    }

    public void setScrollOffset(int i12) {
        this.C = i12;
        invalidate();
    }

    public void setShouldExpand(boolean z12) {
        this.f12945w = z12;
        if (this.f12927e != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i12) {
        this.E = i12;
    }

    public void setTabPaddingLeftRight(int i12) {
        this.f12940r = i12;
        d();
    }

    public void setTabViewClickListener(d dVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f12942t = colorStateList;
        d();
    }

    public void setTextColorResource(int i12) {
        setTextColor(getResources().getColor(i12));
    }

    public void setTextColorStateListResource(int i12) {
        setTextColor(getResources().getColorStateList(i12));
    }

    public void setTextSize(int i12) {
        this.f12941s = i12;
        d();
    }

    public void setTypeface(Typeface typeface, int i12) {
        this.A = typeface;
        this.B = i12;
        d();
    }

    public void setUnderlineColor(int i12) {
        this.f12936n = i12;
        invalidate();
    }

    public void setUnderlineColorResource(int i12) {
        this.f12936n = getResources().getColor(i12);
        invalidate();
    }

    public void setUnderlineHeight(int i12) {
        this.f12935m = i12;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f12927e = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f12946x = viewPager.getAdapter() instanceof b;
        viewPager.setOnPageChangeListener(this.f12926d);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        f fVar = this.f12925c;
        adapter.registerDataSetObserver(fVar);
        fVar.f12952a = true;
        notifyDataSetChanged();
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f12928f) {
            return;
        }
        for (int i12 = 0; i12 < this.f12928f; i12++) {
            View childAt = this.f12923a.getChildAt(i12);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i12]);
            }
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12925c = new f();
        this.f12926d = new e();
        this.f12929g = 0;
        this.f12930h = 0.0f;
        this.f12934l = 2;
        this.f12935m = 0;
        this.f12937o = 0;
        this.f12938p = 0;
        this.f12940r = 12;
        this.f12941s = 14;
        this.f12942t = null;
        this.f12943u = 0;
        this.f12944v = 0;
        this.f12945w = false;
        this.f12947y = false;
        this.f12948z = true;
        this.A = null;
        this.B = 1;
        this.D = 0;
        this.F = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f12923a = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout);
        Paint paint = new Paint();
        this.f12931i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.E = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.C = (int) TypedValue.applyDimension(1, this.C, displayMetrics);
        this.f12934l = (int) TypedValue.applyDimension(1, this.f12934l, displayMetrics);
        this.f12935m = (int) TypedValue.applyDimension(1, this.f12935m, displayMetrics);
        this.f12938p = (int) TypedValue.applyDimension(1, this.f12938p, displayMetrics);
        this.f12940r = (int) TypedValue.applyDimension(1, this.f12940r, displayMetrics);
        this.f12937o = (int) TypedValue.applyDimension(1, this.f12937o, displayMetrics);
        this.f12941s = (int) TypedValue.applyDimension(2, this.f12941s, displayMetrics);
        Paint paint2 = new Paint();
        this.f12932j = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f12937o);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, G);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f12936n = color;
        this.f12939q = color;
        this.f12933k = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f12943u = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f12944v = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        this.B = 0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f12933k = typedArrayObtainStyledAttributes2.getColor(3, this.f12933k);
        this.f12934l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f12934l);
        this.f12936n = typedArrayObtainStyledAttributes2.getColor(16, this.f12936n);
        this.f12935m = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f12935m);
        this.f12939q = typedArrayObtainStyledAttributes2.getColor(0, this.f12939q);
        this.f12937o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f12937o);
        this.f12938p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f12938p);
        this.f12945w = typedArrayObtainStyledAttributes2.getBoolean(7, this.f12945w);
        this.C = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.C);
        this.f12947y = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f12940r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f12940r);
        this.E = typedArrayObtainStyledAttributes2.getResourceId(8, this.E);
        this.f12941s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f12941s);
        this.f12942t = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.B = typedArrayObtainStyledAttributes2.getInt(15, this.B);
        this.f12948z = typedArrayObtainStyledAttributes2.getBoolean(10, this.f12948z);
        int i13 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        String string = typedArrayObtainStyledAttributes2.getString(13);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f12942t == null) {
            this.f12942t = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i13, Color.red(color), Color.green(color), Color.blue(color))});
        }
        this.A = Typeface.create(string == null ? "sans-serif-medium" : string, this.B);
        int i14 = this.f12934l;
        int i15 = this.f12935m;
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i14 < i15 ? i15 : i14);
        this.f12924b = this.f12945w ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
    }

    public void setTextColor(int i12) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i12}));
    }

    public void updateTabTextContent(int i12, String str) {
        if (str == null || i12 >= this.f12928f) {
            return;
        }
        View childAt = this.f12923a.getChildAt(i12);
        if (childAt instanceof TextView) {
            TextView textView = (TextView) childAt;
            if (this.f12948z) {
                textView.setText(str);
            }
        }
    }
}
