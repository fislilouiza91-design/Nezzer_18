package com.alibaba.felin.optional.pager;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PagerSlidingImageTabStripVertical extends ScrollView {
    public static final int[] D = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};
    public static final int DEF_VALUE_TAB_TEXT_ALPHA = 150;
    public int A;
    public int B;
    public final a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f10784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f10785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout.LayoutParams f10786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f10788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPager f10789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10796m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f10802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f10807x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10809z;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            View childAt = pagerSlidingImageTabStripVertical.f10784a.getChildAt(0);
            pagerSlidingImageTabStripVertical.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingImageTabStripVertical.f10807x) {
                pagerSlidingImageTabStripVertical.f10803t = pagerSlidingImageTabStripVertical.f10804u = (pagerSlidingImageTabStripVertical.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingImageTabStripVertical.setPadding(pagerSlidingImageTabStripVertical.f10803t, pagerSlidingImageTabStripVertical.getPaddingTop(), pagerSlidingImageTabStripVertical.f10804u, pagerSlidingImageTabStripVertical.getPaddingBottom());
            if (pagerSlidingImageTabStripVertical.f10809z == 0) {
                pagerSlidingImageTabStripVertical.f10809z = (pagerSlidingImageTabStripVertical.getWidth() / 2) - pagerSlidingImageTabStripVertical.f10803t;
            }
            pagerSlidingImageTabStripVertical.f10791h = pagerSlidingImageTabStripVertical.f10789f.getCurrentItem();
            pagerSlidingImageTabStripVertical.f10792i = 0.0f;
            pagerSlidingImageTabStripVertical.a(pagerSlidingImageTabStripVertical.f10791h, 0);
            PagerSlidingImageTabStripVertical.access$1400(pagerSlidingImageTabStripVertical, pagerSlidingImageTabStripVertical.f10791h);
        }
    }

    public interface b {
    }

    public interface c {
    }

    public class d implements ViewPager.h {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            if (i10 == 0) {
                pagerSlidingImageTabStripVertical.a(pagerSlidingImageTabStripVertical.f10789f.getCurrentItem(), 0);
            }
            pagerSlidingImageTabStripVertical.b(pagerSlidingImageTabStripVertical.f10784a.getChildAt(pagerSlidingImageTabStripVertical.f10789f.getCurrentItem()));
            if (pagerSlidingImageTabStripVertical.f10789f.getCurrentItem() - 1 >= 0) {
                pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f10784a.getChildAt(pagerSlidingImageTabStripVertical.f10789f.getCurrentItem() - 1));
            }
            if (pagerSlidingImageTabStripVertical.f10789f.getCurrentItem() + 1 <= pagerSlidingImageTabStripVertical.f10789f.getAdapter().getCount() - 1) {
                pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f10784a.getChildAt(pagerSlidingImageTabStripVertical.f10789f.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical.f10791h = i10;
            pagerSlidingImageTabStripVertical.f10792i = f10;
            pagerSlidingImageTabStripVertical.a(i10, pagerSlidingImageTabStripVertical.f10790g > 0 ? (int) (pagerSlidingImageTabStripVertical.f10784a.getChildAt(i10).getWidth() * f10) : 0);
            pagerSlidingImageTabStripVertical.invalidate();
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i10, f10, i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            PagerSlidingImageTabStripVertical.access$1400(pagerSlidingImageTabStripVertical, i10);
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i10);
            }
        }
    }

    public class e extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10812a = false;

        public e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            PagerSlidingImageTabStripVertical.this.notifyDataSetChanged();
        }
    }

    public PagerSlidingImageTabStripVertical(Context context) {
        this(context, null);
    }

    public static void access$1400(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, int i10) {
        for (int i11 = 0; i11 < pagerSlidingImageTabStripVertical.f10790g; i11++) {
            View childAt = pagerSlidingImageTabStripVertical.f10784a.getChildAt(i11);
            if (i11 == i10) {
                pagerSlidingImageTabStripVertical.b(childAt);
            } else {
                pagerSlidingImageTabStripVertical.c(childAt);
            }
        }
    }

    public static /* synthetic */ c access$300(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical) {
        pagerSlidingImageTabStripVertical.getClass();
        return null;
    }

    public static /* synthetic */ b access$600(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical) {
        pagerSlidingImageTabStripVertical.getClass();
        return null;
    }

    private Pair<Float, Float> getIndicatorCoordinates() {
        int i10;
        LinearLayout linearLayout = this.f10784a;
        View childAt = linearLayout.getChildAt(this.f10791h);
        if (childAt == null) {
            childAt = linearLayout.getChildAt(0);
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f10792i > 0.0f && (i10 = this.f10791h) < this.f10790g - 1) {
            View childAt2 = linearLayout.getChildAt(i10 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f10 = this.f10792i;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, left, left2 * f10);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f10, right, right2 * f10);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i10, int i11) {
        if (this.f10790g == 0) {
            return;
        }
        int top = this.f10784a.getChildAt(i10).getTop() + i11;
        if (i10 > 0 || i11 > 0) {
            int i12 = top - this.f10809z;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            top = (int) (((indicatorCoordinates.f1869b.floatValue() - indicatorCoordinates.f1868a.floatValue()) / 2.0f) + i12);
        }
        if (top != this.A) {
            this.A = top;
            scrollTo(0, top);
        }
    }

    public final void b(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f10806w) {
                ((PagerSlidingImageTabStrip.b) this.f10789f.getAdapter()).d(view);
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f10806w) {
                ((PagerSlidingImageTabStrip.b) this.f10789f.getAdapter()).c(view);
            }
        }
    }

    public final void d() {
        for (int i10 = 0; i10 < this.f10790g; i10++) {
            View childAt = this.f10784a.getChildAt(i10);
            childAt.setBackgroundResource(this.B);
            int i11 = this.f10800q;
            childAt.setPadding(i11, i11, i11, i11);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f10791h;
    }

    public int getDividerColor() {
        return this.f10799p;
    }

    public int getDividerPadding() {
        return this.f10798o;
    }

    public int getDividerWidth() {
        return this.f10797n;
    }

    public int getIndicatorColor() {
        return this.f10793j;
    }

    public int getIndicatorHeight() {
        return this.f10794k;
    }

    public int getScrollOffset() {
        return this.f10809z;
    }

    public boolean getShouldExpand() {
        return this.f10805v;
    }

    public int getTabBackground() {
        return this.B;
    }

    public int getTabPaddingLeftRight() {
        return this.f10800q;
    }

    public ColorStateList getTextColor() {
        return this.f10802s;
    }

    public int getTextSize() {
        return this.f10801r;
    }

    public int getUnderlineColor() {
        return this.f10796m;
    }

    public int getUnderlineHeight() {
        return this.f10795l;
    }

    public boolean isTextAllCaps() {
        return this.f10808y;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f10784a;
        linearLayout.removeAllViews();
        this.f10790g = this.f10789f.getAdapter().getCount();
        for (int i10 = 0; i10 < this.f10790g; i10++) {
            View viewB = this.f10806w ? ((PagerSlidingImageTabStrip.b) this.f10789f.getAdapter()).b(this, i10) : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f10789f.getAdapter().getPageTitle(i10);
            TextView textView = (TextView) viewB.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewB.setFocusable(true);
            viewB.setOnClickListener(new com.alibaba.felin.optional.pager.b(this, i10));
            if (((Integer) viewB.getTag()).intValue() == 1) {
                linearLayout.addView(viewB, i10, this.f10786c);
            } else {
                linearLayout.addView(viewB, i10, this.f10785b);
            }
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f10789f;
        if (viewPager != null) {
            e eVar = this.f10787d;
            if (eVar.f10812a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(eVar);
            eVar.f10812a = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f10789f;
        if (viewPager != null) {
            e eVar = this.f10787d;
            if (eVar.f10812a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(eVar);
                } catch (IllegalArgumentException e10) {
                    e10.getMessage();
                } catch (IllegalStateException e11) {
                    e11.getMessage();
                }
                eVar.f10812a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        LinearLayout linearLayout = this.f10784a;
        boolean z11 = this.f10807x;
        if ((z11 || this.f10803t > 0 || this.f10804u > 0) && z11) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.C);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        PagerSlidingImageTabStrip.SavedState savedState = (PagerSlidingImageTabStrip.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.currentPosition;
        this.f10791h = i10;
        if (i10 != 0) {
            LinearLayout linearLayout = this.f10784a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f10791h));
            }
        }
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        PagerSlidingImageTabStrip.SavedState savedState = new PagerSlidingImageTabStrip.SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f10791h;
        return savedState;
    }

    public void setAllCaps(boolean z10) {
        this.f10808y = z10;
    }

    public void setCurrentItem(int i10) {
        a(i10, 0);
    }

    public void setDividerColor(int i10) {
        this.f10799p = i10;
        invalidate();
    }

    public void setDividerColorResource(int i10) {
        this.f10799p = getResources().getColor(i10);
        invalidate();
    }

    public void setDividerPadding(int i10) {
        this.f10798o = i10;
        invalidate();
    }

    public void setDividerWidth(int i10) {
        this.f10797n = i10;
        invalidate();
    }

    public void setIndicatorColor(int i10) {
        this.f10793j = i10;
        invalidate();
    }

    public void setIndicatorColorResource(int i10) {
        this.f10793j = getResources().getColor(i10);
        invalidate();
    }

    public void setIndicatorHeight(int i10) {
        this.f10794k = i10;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(b bVar) {
    }

    public void setScrollOffset(int i10) {
        this.f10809z = i10;
        invalidate();
    }

    public void setShouldExpand(boolean z10) {
        this.f10805v = z10;
        if (this.f10789f != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i10) {
        this.B = i10;
    }

    public void setTabPaddingLeftRight(int i10) {
        this.f10800q = i10;
        d();
    }

    public void setTabViewClickListener(c cVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f10802s = colorStateList;
        d();
    }

    public void setTextColorResource(int i10) {
        setTextColor(getResources().getColor(i10));
    }

    public void setTextColorStateListResource(int i10) {
        setTextColor(getResources().getColorStateList(i10));
    }

    public void setTextSize(int i10) {
        this.f10801r = i10;
        d();
    }

    public void setUnderlineColor(int i10) {
        this.f10796m = i10;
        invalidate();
    }

    public void setUnderlineColorResource(int i10) {
        this.f10796m = getResources().getColor(i10);
        invalidate();
    }

    public void setUnderlineHeight(int i10) {
        this.f10795l = i10;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f10789f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f10806w = viewPager.getAdapter() instanceof PagerSlidingImageTabStrip.b;
        viewPager.setOnPageChangeListener(this.f10788e);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        e eVar = this.f10787d;
        adapter.registerDataSetObserver(eVar);
        eVar.f10812a = true;
        notifyDataSetChanged();
    }

    public void unregisterDataSetObserver() {
        e eVar;
        ViewPager viewPager = this.f10789f;
        if (viewPager == null || viewPager.getAdapter() == null || (eVar = this.f10787d) == null) {
            return;
        }
        try {
            this.f10789f.getAdapter().unregisterDataSetObserver(eVar);
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        } catch (IllegalStateException e11) {
            e11.getMessage();
        }
        eVar.f10812a = false;
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f10790g) {
            return;
        }
        for (int i10 = 0; i10 < this.f10790g; i10++) {
            View childAt = this.f10784a.getChildAt(i10);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i10]);
            }
        }
    }

    public PagerSlidingImageTabStripVertical(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingImageTabStripVertical(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10787d = new e();
        this.f10788e = new d();
        this.f10791h = 0;
        this.f10792i = 0.0f;
        this.f10794k = 2;
        this.f10795l = 0;
        this.f10797n = 0;
        this.f10798o = 0;
        this.f10800q = 3;
        this.f10801r = 14;
        this.f10802s = null;
        this.f10803t = 0;
        this.f10804u = 0;
        this.f10805v = false;
        this.f10807x = false;
        this.f10808y = true;
        this.A = 0;
        this.C = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f10784a = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.B = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f10809z = (int) TypedValue.applyDimension(1, this.f10809z, displayMetrics);
        this.f10794k = (int) TypedValue.applyDimension(1, this.f10794k, displayMetrics);
        this.f10795l = (int) TypedValue.applyDimension(1, this.f10795l, displayMetrics);
        this.f10798o = (int) TypedValue.applyDimension(1, this.f10798o, displayMetrics);
        this.f10800q = (int) TypedValue.applyDimension(1, this.f10800q, displayMetrics);
        this.f10797n = (int) TypedValue.applyDimension(1, this.f10797n, displayMetrics);
        this.f10801r = (int) TypedValue.applyDimension(2, this.f10801r, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 73, displayMetrics);
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 8, displayMetrics);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f10797n);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f10796m = color;
        this.f10799p = color;
        this.f10793j = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f10803t = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f10804u = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f10793j = typedArrayObtainStyledAttributes2.getColor(3, this.f10793j);
        this.f10794k = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f10794k);
        this.f10796m = typedArrayObtainStyledAttributes2.getColor(16, this.f10796m);
        this.f10795l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f10795l);
        this.f10799p = typedArrayObtainStyledAttributes2.getColor(0, this.f10799p);
        this.f10797n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f10797n);
        this.f10798o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f10798o);
        this.f10805v = typedArrayObtainStyledAttributes2.getBoolean(7, this.f10805v);
        this.f10809z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.f10809z);
        this.f10807x = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f10800q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f10800q);
        this.B = typedArrayObtainStyledAttributes2.getResourceId(8, this.B);
        this.f10801r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f10801r);
        this.f10802s = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.f10808y = typedArrayObtainStyledAttributes2.getBoolean(10, this.f10808y);
        int i11 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        typedArrayObtainStyledAttributes2.getString(13);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f10802s == null) {
            this.f10802s = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i11, Color.red(color), Color.green(color), Color.blue(color))});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.f10785b = layoutParams;
        this.f10786c = new LinearLayout.LayoutParams(0, 0);
        layoutParams.setMargins(0, 0, iApplyDimension2, 0);
    }

    public void setTextColor(int i10) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i10}));
    }
}
