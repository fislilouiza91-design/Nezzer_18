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
    public final LinearLayout f10754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f10755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout.LayoutParams f10756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f10757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f10758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPager f10759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10766m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f10772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10774u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10775v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10776w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f10777x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10779z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int currentPosition;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, com.alibaba.felin.optional.pager.a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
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
            View childAt = pagerSlidingImageTabStrip.f10754a.getChildAt(0);
            pagerSlidingImageTabStrip.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingImageTabStrip.f10777x) {
                pagerSlidingImageTabStrip.f10773t = pagerSlidingImageTabStrip.f10774u = (pagerSlidingImageTabStrip.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingImageTabStrip.setPadding(pagerSlidingImageTabStrip.f10773t, pagerSlidingImageTabStrip.getPaddingTop(), pagerSlidingImageTabStrip.f10774u, pagerSlidingImageTabStrip.getPaddingBottom());
            if (pagerSlidingImageTabStrip.f10779z == 0) {
                pagerSlidingImageTabStrip.f10779z = (pagerSlidingImageTabStrip.getWidth() / 2) - pagerSlidingImageTabStrip.f10773t;
            }
            pagerSlidingImageTabStrip.f10761h = pagerSlidingImageTabStrip.f10759f.getCurrentItem();
            pagerSlidingImageTabStrip.f10762i = 0.0f;
            pagerSlidingImageTabStrip.a(pagerSlidingImageTabStrip.f10761h, 0);
            PagerSlidingImageTabStrip.access$1400(pagerSlidingImageTabStrip, pagerSlidingImageTabStrip.f10761h);
        }
    }

    public interface b {
        View b(FrameLayout frameLayout, int i10);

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
        public final void onPageScrollStateChanged(int i10) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            if (i10 == 0) {
                pagerSlidingImageTabStrip.a(pagerSlidingImageTabStrip.f10759f.getCurrentItem(), 0);
            }
            pagerSlidingImageTabStrip.b(pagerSlidingImageTabStrip.f10754a.getChildAt(pagerSlidingImageTabStrip.f10759f.getCurrentItem()));
            if (pagerSlidingImageTabStrip.f10759f.getCurrentItem() - 1 >= 0) {
                pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f10754a.getChildAt(pagerSlidingImageTabStrip.f10759f.getCurrentItem() - 1));
            }
            if (pagerSlidingImageTabStrip.f10759f.getCurrentItem() + 1 <= pagerSlidingImageTabStrip.f10759f.getAdapter().getCount() - 1) {
                pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f10754a.getChildAt(pagerSlidingImageTabStrip.f10759f.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip.f10761h = i10;
            pagerSlidingImageTabStrip.f10762i = f10;
            pagerSlidingImageTabStrip.a(i10, pagerSlidingImageTabStrip.f10760g > 0 ? (int) (pagerSlidingImageTabStrip.f10754a.getChildAt(i10).getWidth() * f10) : 0);
            pagerSlidingImageTabStrip.invalidate();
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i10, f10, i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
            PagerSlidingImageTabStrip.access$1400(pagerSlidingImageTabStrip, i10);
            ViewPager.h hVar = pagerSlidingImageTabStrip.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i10);
            }
        }
    }

    public class f extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10782a = false;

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

    public static void access$1400(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, int i10) {
        for (int i11 = 0; i11 < pagerSlidingImageTabStrip.f10760g; i11++) {
            View childAt = pagerSlidingImageTabStrip.f10754a.getChildAt(i11);
            if (i11 == i10) {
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
        int i10;
        LinearLayout linearLayout = this.f10754a;
        View childAt = linearLayout.getChildAt(this.f10761h);
        if (childAt == null) {
            childAt = linearLayout.getChildAt(this.f10759f.getCurrentItem());
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f10762i > 0.0f && (i10 = this.f10761h) < this.f10760g - 1) {
            View childAt2 = linearLayout.getChildAt(i10 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f10 = this.f10762i;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, left, left2 * f10);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, right, right2 * f10);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i10, int i11) {
        if (this.f10760g == 0) {
            return;
        }
        int left = this.f10754a.getChildAt(i10).getLeft() + i11;
        if (i10 > 0 || i11 > 0) {
            int i12 = left - this.f10779z;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (((indicatorCoordinates.f1869b.floatValue() - indicatorCoordinates.f1868a.floatValue()) / 2.0f) + i12);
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
            if (this.f10776w) {
                ((b) this.f10759f.getAdapter()).d(view);
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f10776w) {
                ((b) this.f10759f.getAdapter()).c(view);
            }
        }
    }

    public final void d() {
        for (int i10 = 0; i10 < this.f10760g; i10++) {
            View childAt = this.f10754a.getChildAt(i10);
            childAt.setBackgroundResource(this.B);
            int i11 = this.f10770q;
            childAt.setPadding(i11, i11, i11, i11);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f10761h;
    }

    public int getDividerColor() {
        return this.f10769p;
    }

    public int getDividerPadding() {
        return this.f10768o;
    }

    public int getDividerWidth() {
        return this.f10767n;
    }

    public int getIndicatorColor() {
        return this.f10763j;
    }

    public int getIndicatorHeight() {
        return this.f10764k;
    }

    public int getScrollOffset() {
        return this.f10779z;
    }

    public boolean getShouldExpand() {
        return this.f10775v;
    }

    public int getTabBackground() {
        return this.B;
    }

    public int getTabPaddingLeftRight() {
        return this.f10770q;
    }

    public ColorStateList getTextColor() {
        return this.f10772s;
    }

    public int getTextSize() {
        return this.f10771r;
    }

    public int getUnderlineColor() {
        return this.f10766m;
    }

    public int getUnderlineHeight() {
        return this.f10765l;
    }

    public boolean isTextAllCaps() {
        return this.f10778y;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f10754a;
        linearLayout.removeAllViews();
        this.f10760g = this.f10759f.getAdapter().getCount();
        for (int i10 = 0; i10 < this.f10760g; i10++) {
            View viewB = this.f10776w ? ((b) this.f10759f.getAdapter()).b(this, i10) : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f10759f.getAdapter().getPageTitle(i10);
            TextView textView = (TextView) viewB.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewB.setFocusable(true);
            viewB.setOnClickListener(new com.alibaba.felin.optional.pager.a(this, i10));
            if (((Integer) viewB.getTag()).intValue() == 1) {
                linearLayout.addView(viewB, i10, this.f10756c);
            } else {
                linearLayout.addView(viewB, i10, this.f10755b);
            }
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f10759f;
        if (viewPager != null) {
            f fVar = this.f10757d;
            if (fVar.f10782a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(fVar);
            fVar.f10782a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f10759f;
        if (viewPager != null) {
            f fVar = this.f10757d;
            if (fVar.f10782a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(fVar);
                } catch (IllegalArgumentException e10) {
                    e10.getMessage();
                } catch (IllegalStateException e11) {
                    e11.getMessage();
                }
                fVar.f10782a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        LinearLayout linearLayout = this.f10754a;
        boolean z11 = this.f10777x;
        if ((z11 || this.f10773t > 0 || this.f10774u > 0) && z11) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.C);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        try {
            super.onRestoreInstanceState(savedState.getSuperState());
        } catch (Exception unused) {
        }
        int i10 = savedState.currentPosition;
        this.f10761h = i10;
        if (i10 != 0) {
            LinearLayout linearLayout = this.f10754a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f10761h));
            }
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f10761h;
        return savedState;
    }

    public void setAllCaps(boolean z10) {
        this.f10778y = z10;
    }

    public void setCurrentItem(int i10) {
        a(i10, 0);
    }

    public void setDividerColor(int i10) {
        this.f10769p = i10;
        invalidate();
    }

    public void setDividerColorResource(int i10) {
        this.f10769p = getResources().getColor(i10);
        invalidate();
    }

    public void setDividerPadding(int i10) {
        this.f10768o = i10;
        invalidate();
    }

    public void setDividerWidth(int i10) {
        this.f10767n = i10;
        invalidate();
    }

    public void setIndicatorColor(int i10) {
        this.f10763j = i10;
        invalidate();
    }

    public void setIndicatorColorResource(int i10) {
        this.f10763j = getResources().getColor(i10);
        invalidate();
    }

    public void setIndicatorHeight(int i10) {
        this.f10764k = i10;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(c cVar) {
    }

    public void setScrollOffset(int i10) {
        this.f10779z = i10;
        invalidate();
    }

    public void setShouldExpand(boolean z10) {
        this.f10775v = z10;
        if (this.f10759f != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i10) {
        this.B = i10;
    }

    public void setTabPaddingLeftRight(int i10) {
        this.f10770q = i10;
        d();
    }

    public void setTabViewClickListener(d dVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f10772s = colorStateList;
        d();
    }

    public void setTextColorResource(int i10) {
        setTextColor(getResources().getColor(i10));
    }

    public void setTextColorStateListResource(int i10) {
        setTextColor(getResources().getColorStateList(i10));
    }

    public void setTextSize(int i10) {
        this.f10771r = i10;
        d();
    }

    public void setUnderlineColor(int i10) {
        this.f10766m = i10;
        invalidate();
    }

    public void setUnderlineColorResource(int i10) {
        this.f10766m = getResources().getColor(i10);
        invalidate();
    }

    public void setUnderlineHeight(int i10) {
        this.f10765l = i10;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f10759f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f10776w = viewPager.getAdapter() instanceof b;
        viewPager.setOnPageChangeListener(this.f10758e);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        f fVar = this.f10757d;
        adapter.registerDataSetObserver(fVar);
        fVar.f10782a = true;
        notifyDataSetChanged();
    }

    public void unregisterDataSetObserver() {
        f fVar;
        ViewPager viewPager = this.f10759f;
        if (viewPager == null || viewPager.getAdapter() == null || (fVar = this.f10757d) == null) {
            return;
        }
        try {
            this.f10759f.getAdapter().unregisterDataSetObserver(fVar);
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        } catch (IllegalStateException e11) {
            e11.getMessage();
        }
        fVar.f10782a = false;
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f10760g) {
            return;
        }
        for (int i10 = 0; i10 < this.f10760g; i10++) {
            View childAt = this.f10754a.getChildAt(i10);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i10]);
            }
        }
    }

    public PagerSlidingImageTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingImageTabStrip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10757d = new f();
        this.f10758e = new e();
        this.f10761h = 0;
        this.f10762i = 0.0f;
        this.f10764k = 2;
        this.f10765l = 0;
        this.f10767n = 0;
        this.f10768o = 0;
        this.f10770q = 3;
        this.f10771r = 14;
        this.f10772s = null;
        this.f10773t = 0;
        this.f10774u = 0;
        this.f10775v = false;
        this.f10777x = false;
        this.f10778y = true;
        this.A = 0;
        this.C = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f10754a = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.B = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f10779z = (int) TypedValue.applyDimension(1, this.f10779z, displayMetrics);
        this.f10764k = (int) TypedValue.applyDimension(1, this.f10764k, displayMetrics);
        this.f10765l = (int) TypedValue.applyDimension(1, this.f10765l, displayMetrics);
        this.f10768o = (int) TypedValue.applyDimension(1, this.f10768o, displayMetrics);
        this.f10770q = (int) TypedValue.applyDimension(1, this.f10770q, displayMetrics);
        this.f10767n = (int) TypedValue.applyDimension(1, this.f10767n, displayMetrics);
        this.f10771r = (int) TypedValue.applyDimension(2, this.f10771r, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 73, displayMetrics);
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 4, displayMetrics);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f10767n);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f10766m = color;
        this.f10769p = color;
        this.f10763j = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f10773t = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f10774u = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f10763j = typedArrayObtainStyledAttributes2.getColor(3, this.f10763j);
        this.f10764k = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f10764k);
        this.f10766m = typedArrayObtainStyledAttributes2.getColor(16, this.f10766m);
        this.f10765l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f10765l);
        this.f10769p = typedArrayObtainStyledAttributes2.getColor(0, this.f10769p);
        this.f10767n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f10767n);
        this.f10768o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f10768o);
        this.f10775v = typedArrayObtainStyledAttributes2.getBoolean(7, this.f10775v);
        this.f10779z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.f10779z);
        this.f10777x = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f10770q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f10770q);
        this.B = typedArrayObtainStyledAttributes2.getResourceId(8, this.B);
        this.f10771r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f10771r);
        this.f10772s = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.f10778y = typedArrayObtainStyledAttributes2.getBoolean(10, this.f10778y);
        int i11 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f10772s == null) {
            this.f10772s = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i11, Color.red(color), Color.green(color), Color.blue(color))});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.f10755b = layoutParams;
        this.f10756c = new LinearLayout.LayoutParams(0, 0);
        layoutParams.setMargins(0, 0, iApplyDimension2, 0);
    }

    public void setTextColor(int i10) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i10}));
    }
}
