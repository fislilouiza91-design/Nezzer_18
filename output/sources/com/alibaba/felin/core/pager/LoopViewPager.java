package com.alibaba.felin.core.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LoopViewPager extends ViewPagerFixed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.alibaba.felin.core.pager.a f11882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11883b;
    ViewPager.h mOuterPageChangeListener;

    public class a implements ViewPager.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f11884a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11885b = -1.0f;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            if (loopViewPager.f11882a != null) {
                int currentItem = LoopViewPager.super.getCurrentItem();
                int iF = loopViewPager.f11882a.f(currentItem);
                if (loopViewPager.f11882a.getCount() > 1 && i12 == 0 && (currentItem == 0 || currentItem == loopViewPager.f11882a.getCount() - 1)) {
                    loopViewPager.setCurrentItem(iF, false);
                }
            }
            ViewPager.h hVar = loopViewPager.mOuterPageChangeListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            if (loopViewPager.f11882a != null) {
                int iF = loopViewPager.f11882a.f(i12);
                if (loopViewPager.f11882a.getCount() > 1 && f12 == 0.0f && this.f11884a == 0.0f && (i12 == 0 || i12 == loopViewPager.f11882a.getCount() - 1)) {
                    loopViewPager.setCurrentItem(iF, false);
                }
                i12 = iF;
            }
            this.f11884a = f12;
            if (loopViewPager.mOuterPageChangeListener != null) {
                if (i12 != loopViewPager.f11882a.f11928c.getCount() - 1) {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(i12, f12, i13);
                } else if (f12 > 0.5d) {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(0, 0.0f, 0);
                } else {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(i12, 0.0f, 0);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            try {
                int iF = loopViewPager.f11882a.f(i12);
                float f12 = iF;
                if (this.f11885b != f12) {
                    this.f11885b = f12;
                    ViewPager.h hVar = loopViewPager.mOuterPageChangeListener;
                    if (hVar != null) {
                        hVar.onPageSelected(iF);
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public LoopViewPager(Context context) {
        super(context);
        this.f11883b = false;
        super.setOnPageChangeListener(new a());
    }

    public static int toRealPosition(int i12, int i13) {
        int i14 = i12 - 1;
        if (i14 < 0) {
            return i14 + i13;
        }
        return i13 != 0 ? i14 % i13 : i14;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public androidx.viewpager.widget.a getAdapter() {
        com.alibaba.felin.core.pager.a aVar = this.f11882a;
        return aVar != null ? aVar.f11928c : aVar;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        com.alibaba.felin.core.pager.a aVar = this.f11882a;
        if (aVar != null) {
            return aVar.f(super.getCurrentItem());
        }
        return 0;
    }

    public void notifyDataSetChanged() {
        com.alibaba.felin.core.pager.a aVar = this.f11882a;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException | Exception unused) {
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(androidx.viewpager.widget.a aVar) {
        com.alibaba.felin.core.pager.a aVar2 = new com.alibaba.felin.core.pager.a(getContext());
        aVar2.f11929d = new SparseArray<>();
        aVar2.f11928c = aVar;
        this.f11882a = aVar2;
        aVar2.f11930e = this.f11883b;
        super.setAdapter(aVar2);
        setCurrentItem(0, false);
    }

    public void setBoundaryCaching(boolean z12) {
        this.f11883b = z12;
        com.alibaba.felin.core.pager.a aVar = this.f11882a;
        if (aVar != null) {
            aVar.f11930e = z12;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i12, boolean z12) {
        this.f11882a.getClass();
        super.setCurrentItem(i12 + 1, z12);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mOuterPageChangeListener = hVar;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i12) {
        if (getCurrentItem() != i12) {
            setCurrentItem(i12, true);
        }
    }

    public LoopViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11883b = false;
        super.setOnPageChangeListener(new a());
    }
}
