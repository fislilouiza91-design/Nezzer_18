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
    public final d f9755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f9756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TabHost f9757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f9758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f9765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9767m;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int currentPosition;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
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

    public interface b {
        void a();

        void b();

        View c();
    }

    public class c implements ViewPager.h {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            FelinArrowTabWidget felinArrowTabWidget = FelinArrowTabWidget.this;
            felinArrowTabWidget.f9767m = i10;
            if (felinArrowTabWidget.f9761g > 0) {
                felinArrowTabWidget.f9763i = (felinArrowTabWidget.f9762h * i10) + (i11 / felinArrowTabWidget.f9761g);
                felinArrowTabWidget.invalidate();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            FelinArrowTabWidget.access$600(FelinArrowTabWidget.this, i10);
        }
    }

    public class d extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9769a = false;

        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            FelinArrowTabWidget.this.notifyDataSetChanged(0);
        }
    }

    public FelinArrowTabWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9755a = new d();
        this.f9758d = new c();
        this.f9767m = 0;
        int i10 = context != null ? context.getResources().getDisplayMetrics().widthPixels : 0;
        this.f9759e = i10;
        this.f9760f = i10 * 2;
    }

    public static void access$600(FelinArrowTabWidget felinArrowTabWidget, int i10) {
        for (int i11 = 0; i11 < felinArrowTabWidget.f9761g; i11++) {
            View childAt = felinArrowTabWidget.getChildAt(i11);
            if (i11 == i10) {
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
            if (this.f9766l) {
                ((b) this.f9756b.getAdapter()).b();
            }
        }
    }

    public final void b(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(2131363365);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f9766l) {
                ((b) this.f9756b.getAdapter()).a();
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
        if (this.f9761g > 0) {
            canvas.drawBitmap(this.f9765k, this.f9764j + this.f9763i, 0.0f, (Paint) null);
        }
    }

    public void notifyDataSetChanged(int i10) {
        View viewInflate;
        TabHost tabHost = this.f9757c;
        if (tabHost != null) {
            tabHost.clearAllTabs();
        }
        this.f9761g = this.f9756b.getAdapter().getCount();
        for (int i11 = 0; i11 < this.f9761g; i11++) {
            if (this.f9766l) {
                viewInflate = ((b) this.f9756b.getAdapter()).c();
            } else {
                viewInflate = LayoutInflater.from(getContext()).inflate(2131559158, (ViewGroup) null, false);
                ((TextView) viewInflate.findViewById(2131363365)).setText(this.f9756b.getAdapter().getPageTitle(i11));
            }
            TabHost.TabSpec tabSpecNewTabSpec = this.f9757c.newTabSpec("tab" + i11);
            tabSpecNewTabSpec.setContent(this);
            tabSpecNewTabSpec.setIndicator(viewInflate);
            this.f9757c.addTab(tabSpecNewTabSpec);
        }
        invalidate();
        if (i10 >= this.f9756b.getAdapter().getCount()) {
            i10 = 0;
        }
        this.f9757c.setCurrentTab(i10);
        for (int i12 = 0; i12 < this.f9761g; i12++) {
            View childAt = getChildAt(i12);
            if (i12 == i10) {
                a(childAt);
            } else {
                b(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f9756b;
        if (viewPager != null) {
            d dVar = this.f9755a;
            if (dVar.f9769a) {
                return;
            }
            viewPager.getAdapter().registerDataSetObserver(dVar);
            dVar.f9769a = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f9756b;
        if (viewPager != null) {
            d dVar = this.f9755a;
            if (dVar.f9769a) {
                try {
                    viewPager.getAdapter().unregisterDataSetObserver(dVar);
                } catch (IllegalArgumentException e10) {
                    e10.getMessage();
                } catch (IllegalStateException e11) {
                    e11.getMessage();
                }
                dVar.f9769a = false;
                this.f9756b = null;
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.currentPosition;
        this.f9767m = i10;
        if (i10 != 0 && getChildCount() > 0) {
            b(getChildAt(0));
            a(getChildAt(this.f9767m));
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.f9767m;
        return savedState;
    }

    @Override // android.widget.TabWidget, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Bitmap bitmap = this.f9765k;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Context context = getContext();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), 2131231905);
        NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(context.getResources(), bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk(), new Rect(), null);
        int i14 = this.f9760f;
        ninePatchDrawable.setBounds(0, 0, i14, i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i11, Bitmap.Config.ARGB_8888);
        ninePatchDrawable.draw(new Canvas(bitmapCreateBitmap));
        this.f9765k = bitmapCreateBitmap;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        int currentTab = this.f9757c.getCurrentTab();
        if (currentTab < 0 || currentTab >= this.f9756b.getAdapter().getCount()) {
            return;
        }
        this.f9756b.setCurrentItem(currentTab, true);
    }

    public void setup(ViewPager viewPager, TabHost tabHost, int i10) {
        this.f9756b = viewPager;
        this.f9757c = tabHost;
        if (viewPager == null || viewPager.getAdapter() == null || viewPager.getAdapter().getCount() <= 0 || tabHost == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance or adapter counts is <=0");
        }
        this.f9766l = viewPager.getAdapter() instanceof b;
        viewPager.addOnPageChangeListener(this.f9758d);
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        d dVar = this.f9755a;
        adapter.registerDataSetObserver(dVar);
        dVar.f9769a = true;
        tabHost.setOnTabChangedListener(this);
        if (viewPager.getAdapter().getCount() <= 0) {
            throw new RuntimeException("ArrowTabWidget: Tab count can't be 0");
        }
        int count = viewPager.getAdapter().getCount();
        this.f9761g = count;
        int i11 = this.f9759e;
        float f10 = i11 / count;
        this.f9762h = f10;
        this.f9764j = (f10 / 2.0f) + (-i11);
        notifyDataSetChanged(i10);
    }
}
