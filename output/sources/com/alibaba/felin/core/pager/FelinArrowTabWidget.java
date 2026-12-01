package com.alibaba.felin.core.pager;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinArrowTabWidget extends TabWidget implements TabHost.TabContentFactory, TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f11865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TabHost f11866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f11867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f11874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11876m;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int currentPosition;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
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

    public interface b {
        void a();

        void b();

        View c();
    }

    public class c implements ViewPager.h {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            FelinArrowTabWidget felinArrowTabWidget = FelinArrowTabWidget.this;
            felinArrowTabWidget.f11876m = i12;
            if (felinArrowTabWidget.f11870g > 0) {
                felinArrowTabWidget.f11872i = (felinArrowTabWidget.f11871h * i12) + (i13 / felinArrowTabWidget.f11870g);
                felinArrowTabWidget.invalidate();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            FelinArrowTabWidget.access$600(FelinArrowTabWidget.this, i12);
        }
    }

    public class d extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11878a = false;

        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            FelinArrowTabWidget.this.notifyDataSetChanged(0);
        }
    }

    public FelinArrowTabWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11864a = new d();
        this.f11867d = new c();
        this.f11876m = 0;
        int i12 = context != null ? context.getResources().getDisplayMetrics().widthPixels : 0;
        this.f11868e = i12;
        this.f11869f = i12 * 2;
    }

    public static void access$600(FelinArrowTabWidget felinArrowTabWidget, int i12) {
        for (int i13 = 0; i13 < felinArrowTabWidget.f11870g; i13++) {
            View childAt = felinArrowTabWidget.getChildAt(i13);
            if (i13 == i12) {
                felinArrowTabWidget.a(childAt);
            } else {
                felinArrowTabWidget.b(childAt);
            }
        }
    }

    public final void a(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131363365);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f11875l) {
                ((b) this.f11865b.getAdapter()).b();
            }
        }
    }

    public final void b(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131363365);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f11875l) {
                ((b) this.f11865b.getAdapter()).a();
            }
        }
    }

    @Override // android.widget.TabHost.TabContentFactory
    public View createTabContent(String str) {
        View view = new View(getContext());
        view.setMinimumHeight(0);
        view.setMinimumWidth(0);
        return view;
    }

    @Override // android.widget.TabWidget, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f11870g > 0) {
            canvas.drawBitmap(this.f11874k, this.f11873j + this.f11872i, 0.0f, (Paint) null);
        }
    }

    public void notifyDataSetChanged(int i12) {
        View viewInflate;
        TabHost tabHost = this.f11866c;
        if (tabHost != null) {
            tabHost.clearAllTabs();
        }
        this.f11870g = this.f11865b.getAdapter().getCount();
        for (int i13 = 0; i13 < this.f11870g; i13++) {
            if (this.f11875l) {
                viewInflate = ((b) this.f11865b.getAdapter()).c();
            } else {
                viewInflate = LayoutInflater.from(getContext()).inflate(2131559158, (ViewGroup) null, false);
                ((TextView) viewInflate.findViewById(2131363365)).setText(this.f11865b.getAdapter().getPageTitle(i13));
            }
            TabHost.TabSpec tabSpecNewTabSpec = this.f11866c.newTabSpec("tab" + i13);
            tabSpecNewTabSpec.setContent(this);
            tabSpecNewTabSpec.setIndicator(viewInflate);
            this.f11866c.addTab(tabSpecNewTabSpec);
        }
        invalidate();
        if (i12 >= this.f11865b.getAdapter().getCount()) {
            i12 = 0;
        }
        this.f11866c.setCurrentTab(i12);
        for (int i14 = 0; i14 < this.f11870g; i14++) {
            View childAt = getChildAt(i14);
            if (i14 == i12) {
                a(childAt);
            } else {
                b(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f11865b;
        if (viewPager != null) {
            d dVar = this.f11864a;
            if (dVar.f11878a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(dVar);
            dVar.f11878a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f11865b;
        if (viewPager != null) {
            d dVar = this.f11864a;
            if (dVar.f11878a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(dVar);
                } catch (IllegalArgumentException e12) {
                    e12.getMessage();
                } catch (IllegalStateException e13) {
                    e13.getMessage();
                }
                dVar.f11878a = false;
                this.f11865b = null;
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i12 = savedState.currentPosition;
        this.f11876m = i12;
        if (i12 != 0 && getChildCount() > 0) {
            b(getChildAt(0));
            a(getChildAt(this.f11876m));
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f11876m;
        return savedState;
    }

    @Override // android.widget.TabWidget, android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        Bitmap bitmap = this.f11874k;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Context context = getContext();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), 2131231905);
        NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(context.getResources(), bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk(), new Rect(), null);
        int i16 = this.f11869f;
        ninePatchDrawable.setBounds(0, 0, i16, i13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i13, Bitmap.Config.ARGB_8888);
        ninePatchDrawable.draw(new Canvas(bitmapCreateBitmap));
        this.f11874k = bitmapCreateBitmap;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        int currentTab = this.f11866c.getCurrentTab();
        if (currentTab < 0 || currentTab >= this.f11865b.getAdapter().getCount()) {
            return;
        }
        this.f11865b.setCurrentItem(currentTab, true);
    }

    public void setup(ViewPager viewPager, TabHost tabHost, int i12) {
        this.f11865b = viewPager;
        this.f11866c = tabHost;
        if (viewPager == null || viewPager.getAdapter() == null || viewPager.getAdapter().getCount() <= 0 || tabHost == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance or adapter counts is <=0");
        }
        this.f11875l = viewPager.getAdapter() instanceof b;
        viewPager.addOnPageChangeListener(this.f11867d);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        d dVar = this.f11864a;
        adapter.registerDataSetObserver(dVar);
        dVar.f11878a = true;
        tabHost.setOnTabChangedListener(this);
        if (viewPager.getAdapter().getCount() <= 0) {
            throw new RuntimeException("ArrowTabWidget: Tab count can't be 0");
        }
        int count = viewPager.getAdapter().getCount();
        this.f11870g = count;
        int i13 = this.f11868e;
        float f12 = i13 / count;
        this.f11871h = f12;
        this.f11873j = (f12 / 2.0f) + (-i13);
        notifyDataSetChanged(i12);
    }
}
