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
    public final LinearLayout f12893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout.LayoutParams f12894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout.LayoutParams f12895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f12896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f12897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPager f12898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12905m;
    public ViewPager.h mDelegatePageListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12906n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12907o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12909q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12910r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f12911s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12912t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12913u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12914v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12915w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f12916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12917y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12918z;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            View childAt = pagerSlidingImageTabStripVertical.f12893a.getChildAt(0);
            pagerSlidingImageTabStripVertical.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (pagerSlidingImageTabStripVertical.f12916x) {
                pagerSlidingImageTabStripVertical.f12912t = pagerSlidingImageTabStripVertical.f12913u = (pagerSlidingImageTabStripVertical.getWidth() / 2) - (childAt.getWidth() / 2);
            }
            pagerSlidingImageTabStripVertical.setPadding(pagerSlidingImageTabStripVertical.f12912t, pagerSlidingImageTabStripVertical.getPaddingTop(), pagerSlidingImageTabStripVertical.f12913u, pagerSlidingImageTabStripVertical.getPaddingBottom());
            if (pagerSlidingImageTabStripVertical.f12918z == 0) {
                pagerSlidingImageTabStripVertical.f12918z = (pagerSlidingImageTabStripVertical.getWidth() / 2) - pagerSlidingImageTabStripVertical.f12912t;
            }
            pagerSlidingImageTabStripVertical.f12900h = pagerSlidingImageTabStripVertical.f12898f.getCurrentItem();
            pagerSlidingImageTabStripVertical.f12901i = 0.0f;
            pagerSlidingImageTabStripVertical.a(pagerSlidingImageTabStripVertical.f12900h, 0);
            PagerSlidingImageTabStripVertical.access$1400(pagerSlidingImageTabStripVertical, pagerSlidingImageTabStripVertical.f12900h);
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
        public final void onPageScrollStateChanged(int i12) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            if (i12 == 0) {
                pagerSlidingImageTabStripVertical.a(pagerSlidingImageTabStripVertical.f12898f.getCurrentItem(), 0);
            }
            pagerSlidingImageTabStripVertical.b(pagerSlidingImageTabStripVertical.f12893a.getChildAt(pagerSlidingImageTabStripVertical.f12898f.getCurrentItem()));
            if (pagerSlidingImageTabStripVertical.f12898f.getCurrentItem() - 1 >= 0) {
                pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f12893a.getChildAt(pagerSlidingImageTabStripVertical.f12898f.getCurrentItem() - 1));
            }
            if (pagerSlidingImageTabStripVertical.f12898f.getCurrentItem() + 1 <= pagerSlidingImageTabStripVertical.f12898f.getAdapter().getCount() - 1) {
                pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f12893a.getChildAt(pagerSlidingImageTabStripVertical.f12898f.getCurrentItem() + 1));
            }
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical.f12900h = i12;
            pagerSlidingImageTabStripVertical.f12901i = f12;
            pagerSlidingImageTabStripVertical.a(i12, pagerSlidingImageTabStripVertical.f12899g > 0 ? (int) (pagerSlidingImageTabStripVertical.f12893a.getChildAt(i12).getWidth() * f12) : 0);
            pagerSlidingImageTabStripVertical.invalidate();
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageScrolled(i12, f12, i13);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
            PagerSlidingImageTabStripVertical.access$1400(pagerSlidingImageTabStripVertical, i12);
            ViewPager.h hVar = pagerSlidingImageTabStripVertical.mDelegatePageListener;
            if (hVar != null) {
                hVar.onPageSelected(i12);
            }
        }
    }

    public class e extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12921a = false;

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

    public static void access$1400(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, int i12) {
        for (int i13 = 0; i13 < pagerSlidingImageTabStripVertical.f12899g; i13++) {
            View childAt = pagerSlidingImageTabStripVertical.f12893a.getChildAt(i13);
            if (i13 == i12) {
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
        int i12;
        LinearLayout linearLayout = this.f12893a;
        View childAt = linearLayout.getChildAt(this.f12900h);
        if (childAt == null) {
            childAt = linearLayout.getChildAt(0);
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f12901i > 0.0f && (i12 = this.f12900h) < this.f12899g - 1) {
            View childAt2 = linearLayout.getChildAt(i12 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f12 = this.f12901i;
            left = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, left, left2 * f12);
            right = androidx.appcompat.graphics.drawable.a.a(1.0f, f12, right, right2 * f12);
        }
        return new Pair<>(Float.valueOf(left), Float.valueOf(right));
    }

    public final void a(int i12, int i13) {
        if (this.f12899g == 0) {
            return;
        }
        int top = this.f12893a.getChildAt(i12).getTop() + i13;
        if (i12 > 0 || i13 > 0) {
            int i14 = top - this.f12918z;
            Pair<Float, Float> indicatorCoordinates = getIndicatorCoordinates();
            top = (int) (((indicatorCoordinates.f2397b.floatValue() - indicatorCoordinates.f2396a.floatValue()) / 2.0f) + i14);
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
            if (this.f12915w) {
                ((PagerSlidingImageTabStrip.b) this.f12898f.getAdapter()).d(view);
            }
        }
    }

    public final void c(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131365577);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f12915w) {
                ((PagerSlidingImageTabStrip.b) this.f12898f.getAdapter()).c(view);
            }
        }
    }

    public final void d() {
        for (int i12 = 0; i12 < this.f12899g; i12++) {
            View childAt = this.f12893a.getChildAt(i12);
            childAt.setBackgroundResource(this.B);
            int i13 = this.f12909q;
            childAt.setPadding(i13, i13, i13, i13);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f12900h;
    }

    public int getDividerColor() {
        return this.f12908p;
    }

    public int getDividerPadding() {
        return this.f12907o;
    }

    public int getDividerWidth() {
        return this.f12906n;
    }

    public int getIndicatorColor() {
        return this.f12902j;
    }

    public int getIndicatorHeight() {
        return this.f12903k;
    }

    public int getScrollOffset() {
        return this.f12918z;
    }

    public boolean getShouldExpand() {
        return this.f12914v;
    }

    public int getTabBackground() {
        return this.B;
    }

    public int getTabPaddingLeftRight() {
        return this.f12909q;
    }

    public ColorStateList getTextColor() {
        return this.f12911s;
    }

    public int getTextSize() {
        return this.f12910r;
    }

    public int getUnderlineColor() {
        return this.f12905m;
    }

    public int getUnderlineHeight() {
        return this.f12904l;
    }

    public boolean isTextAllCaps() {
        return this.f12917y;
    }

    public void notifyDataSetChanged() {
        LinearLayout linearLayout = this.f12893a;
        linearLayout.removeAllViews();
        this.f12899g = this.f12898f.getAdapter().getCount();
        for (int i12 = 0; i12 < this.f12899g; i12++) {
            View viewB = this.f12915w ? ((PagerSlidingImageTabStrip.b) this.f12898f.getAdapter()).b(this, i12) : LayoutInflater.from(getContext()).inflate(2131560563, (ViewGroup) this, false);
            CharSequence pageTitle = this.f12898f.getAdapter().getPageTitle(i12);
            TextView textView = (TextView) viewB.findViewById(2131365577);
            if (textView != null && pageTitle != null) {
                textView.setText(pageTitle);
            }
            viewB.setFocusable(true);
            viewB.setOnClickListener(new com.alibaba.felin.optional.pager.b(this, i12));
            if (((Integer) viewB.getTag()).intValue() == 1) {
                linearLayout.addView(viewB, i12, this.f12895c);
            } else {
                linearLayout.addView(viewB, i12, this.f12894b);
            }
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f12898f;
        if (viewPager != null) {
            e eVar = this.f12896d;
            if (eVar.f12921a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(eVar);
            eVar.f12921a = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f12898f;
        if (viewPager != null) {
            e eVar = this.f12896d;
            if (eVar.f12921a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(eVar);
                } catch (IllegalArgumentException e12) {
                    e12.getMessage();
                } catch (IllegalStateException e13) {
                    e13.getMessage();
                }
                eVar.f12921a = false;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        LinearLayout linearLayout = this.f12893a;
        boolean z13 = this.f12916x;
        if ((z13 || this.f12912t > 0 || this.f12913u > 0) && z13) {
            linearLayout.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.C);
        }
        super.onLayout(z12, i12, i13, i14, i15);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        PagerSlidingImageTabStrip.SavedState savedState = (PagerSlidingImageTabStrip.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i12 = savedState.currentPosition;
        this.f12900h = i12;
        if (i12 != 0) {
            LinearLayout linearLayout = this.f12893a;
            if (linearLayout.getChildCount() > 0) {
                c(linearLayout.getChildAt(0));
                b(linearLayout.getChildAt(this.f12900h));
            }
        }
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        PagerSlidingImageTabStrip.SavedState savedState = new PagerSlidingImageTabStrip.SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f12900h;
        return savedState;
    }

    public void setAllCaps(boolean z12) {
        this.f12917y = z12;
    }

    public void setCurrentItem(int i12) {
        a(i12, 0);
    }

    public void setDividerColor(int i12) {
        this.f12908p = i12;
        invalidate();
    }

    public void setDividerColorResource(int i12) {
        this.f12908p = getResources().getColor(i12);
        invalidate();
    }

    public void setDividerPadding(int i12) {
        this.f12907o = i12;
        invalidate();
    }

    public void setDividerWidth(int i12) {
        this.f12906n = i12;
        invalidate();
    }

    public void setIndicatorColor(int i12) {
        this.f12902j = i12;
        invalidate();
    }

    public void setIndicatorColorResource(int i12) {
        this.f12902j = getResources().getColor(i12);
        invalidate();
    }

    public void setIndicatorHeight(int i12) {
        this.f12903k = i12;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mDelegatePageListener = hVar;
    }

    public void setOnTabReselectedListener(b bVar) {
    }

    public void setScrollOffset(int i12) {
        this.f12918z = i12;
        invalidate();
    }

    public void setShouldExpand(boolean z12) {
        this.f12914v = z12;
        if (this.f12898f != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i12) {
        this.B = i12;
    }

    public void setTabPaddingLeftRight(int i12) {
        this.f12909q = i12;
        d();
    }

    public void setTabViewClickListener(c cVar) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f12911s = colorStateList;
        d();
    }

    public void setTextColorResource(int i12) {
        setTextColor(getResources().getColor(i12));
    }

    public void setTextColorStateListResource(int i12) {
        setTextColor(getResources().getColorStateList(i12));
    }

    public void setTextSize(int i12) {
        this.f12910r = i12;
        d();
    }

    public void setUnderlineColor(int i12) {
        this.f12905m = i12;
        invalidate();
    }

    public void setUnderlineColorResource(int i12) {
        this.f12905m = getResources().getColor(i12);
        invalidate();
    }

    public void setUnderlineHeight(int i12) {
        this.f12904l = i12;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f12898f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f12915w = viewPager.getAdapter() instanceof PagerSlidingImageTabStrip.b;
        viewPager.setOnPageChangeListener(this.f12897e);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        e eVar = this.f12896d;
        adapter.registerDataSetObserver(eVar);
        eVar.f12921a = true;
        notifyDataSetChanged();
    }

    public void unregisterDataSetObserver() {
        e eVar;
        ViewPager viewPager = this.f12898f;
        if (viewPager == null || viewPager.getAdapter() == null || (eVar = this.f12896d) == null) {
            return;
        }
        try {
            this.f12898f.getAdapter().unregisterDataSetObserver(eVar);
        } catch (IllegalArgumentException e12) {
            e12.getMessage();
        } catch (IllegalStateException e13) {
            e13.getMessage();
        }
        eVar.f12921a = false;
    }

    public void updateTabTextContent(String... strArr) {
        if (strArr == null || strArr.length != this.f12899g) {
            return;
        }
        for (int i12 = 0; i12 < this.f12899g; i12++) {
            View childAt = this.f12893a.getChildAt(i12);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(strArr[i12]);
            }
        }
    }

    public PagerSlidingImageTabStripVertical(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingImageTabStripVertical(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12896d = new e();
        this.f12897e = new d();
        this.f12900h = 0;
        this.f12901i = 0.0f;
        this.f12903k = 2;
        this.f12904l = 0;
        this.f12906n = 0;
        this.f12907o = 0;
        this.f12909q = 3;
        this.f12910r = 14;
        this.f12911s = null;
        this.f12912t = 0;
        this.f12913u = 0;
        this.f12914v = false;
        this.f12916x = false;
        this.f12917y = true;
        this.A = 0;
        this.C = new a();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f12893a = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.B = 2131233792;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f12918z = (int) TypedValue.applyDimension(1, this.f12918z, displayMetrics);
        this.f12903k = (int) TypedValue.applyDimension(1, this.f12903k, displayMetrics);
        this.f12904l = (int) TypedValue.applyDimension(1, this.f12904l, displayMetrics);
        this.f12907o = (int) TypedValue.applyDimension(1, this.f12907o, displayMetrics);
        this.f12909q = (int) TypedValue.applyDimension(1, this.f12909q, displayMetrics);
        this.f12906n = (int) TypedValue.applyDimension(1, this.f12906n, displayMetrics);
        this.f12910r = (int) TypedValue.applyDimension(2, this.f12910r, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 73, displayMetrics);
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 8, displayMetrics);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f12906n);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f12905m = color;
        this.f12908p = color;
        this.f12902j = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f12912t = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f12913u = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L2);
        this.f12902j = typedArrayObtainStyledAttributes2.getColor(3, this.f12902j);
        this.f12903k = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.f12903k);
        this.f12905m = typedArrayObtainStyledAttributes2.getColor(16, this.f12905m);
        this.f12904l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.f12904l);
        this.f12908p = typedArrayObtainStyledAttributes2.getColor(0, this.f12908p);
        this.f12906n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.f12906n);
        this.f12907o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, this.f12907o);
        this.f12914v = typedArrayObtainStyledAttributes2.getBoolean(7, this.f12914v);
        this.f12918z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.f12918z);
        this.f12916x = typedArrayObtainStyledAttributes2.getBoolean(5, false);
        this.f12909q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.f12909q);
        this.B = typedArrayObtainStyledAttributes2.getResourceId(8, this.B);
        this.f12910r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.f12910r);
        this.f12911s = typedArrayObtainStyledAttributes2.hasValue(12) ? typedArrayObtainStyledAttributes2.getColorStateList(12) : null;
        this.f12917y = typedArrayObtainStyledAttributes2.getBoolean(10, this.f12917y);
        int i13 = typedArrayObtainStyledAttributes2.getInt(11, 150);
        typedArrayObtainStyledAttributes2.getString(13);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f12911s == null) {
            this.f12911s = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{color, color, Color.argb(i13, Color.red(color), Color.green(color), Color.blue(color))});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.f12894b = layoutParams;
        this.f12895c = new LinearLayout.LayoutParams(0, 0);
        layoutParams.setMargins(0, 0, iApplyDimension2, 0);
    }

    public void setTextColor(int i12) {
        setTextColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i12}));
    }
}
