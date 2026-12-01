package com.alibaba.felin.core.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LoopViewPager extends ViewPagerFixed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.alibaba.felin.core.pager.a f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9774b;
    ViewPager.h mOuterPageChangeListener;

    public class a implements ViewPager.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f9775a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f9776b = -1.0f;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            if (loopViewPager.f9773a != null) {
                int currentItem = LoopViewPager.super.getCurrentItem();
                int iF = loopViewPager.f9773a.f(currentItem);
                if (loopViewPager.f9773a.getCount() > 1 && i10 == 0 && (currentItem == 0 || currentItem == loopViewPager.f9773a.getCount() - 1)) {
                    loopViewPager.setCurrentItem(iF, false);
                }
            }
            ViewPager.h hVar = loopViewPager.mOuterPageChangeListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            if (loopViewPager.f9773a != null) {
                int iF = loopViewPager.f9773a.f(i10);
                if (loopViewPager.f9773a.getCount() > 1 && f10 == 0.0f && this.f9775a == 0.0f && (i10 == 0 || i10 == loopViewPager.f9773a.getCount() - 1)) {
                    loopViewPager.setCurrentItem(iF, false);
                }
                i10 = iF;
            }
            this.f9775a = f10;
            if (loopViewPager.mOuterPageChangeListener != null) {
                if (i10 != loopViewPager.f9773a.f9819c.getCount() - 1) {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(i10, f10, i11);
                } else if (f10 > 0.5d) {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(0, 0.0f, 0);
                } else {
                    loopViewPager.mOuterPageChangeListener.onPageScrolled(i10, 0.0f, 0);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            LoopViewPager loopViewPager = LoopViewPager.this;
            try {
                int iF = loopViewPager.f9773a.f(i10);
                float f10 = iF;
                if (this.f9776b != f10) {
                    this.f9776b = f10;
                    ViewPager.h hVar = loopViewPager.mOuterPageChangeListener;
                    if (hVar != null) {
                        hVar.onPageSelected(iF);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public LoopViewPager(Context context) {
        super(context);
        this.f9774b = false;
        super.setOnPageChangeListener(new a());
    }

    public static int toRealPosition(int i10, int i11) {
        int i12 = i10 - 1;
        if (i12 < 0) {
            return i12 + i11;
        }
        return i11 != 0 ? i12 % i11 : i12;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public androidx.viewpager.widget.a getAdapter() {
        com.alibaba.felin.core.pager.a aVar = this.f9773a;
        return aVar != null ? aVar.f9819c : aVar;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        com.alibaba.felin.core.pager.a aVar = this.f9773a;
        if (aVar != null) {
            return aVar.f(super.getCurrentItem());
        }
        return 0;
    }

    public void notifyDataSetChanged() {
        com.alibaba.felin.core.pager.a aVar = this.f9773a;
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
        aVar2.f9820d = new SparseArray<>();
        aVar2.f9819c = aVar;
        this.f9773a = aVar2;
        aVar2.f9821e = this.f9774b;
        super.setAdapter(aVar2);
        setCurrentItem(0, false);
    }

    public void setBoundaryCaching(boolean z10) {
        this.f9774b = z10;
        com.alibaba.felin.core.pager.a aVar = this.f9773a;
        if (aVar != null) {
            aVar.f9821e = z10;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10, boolean z10) {
        this.f9773a.getClass();
        super.setCurrentItem(i10 + 1, z10);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.mOuterPageChangeListener = hVar;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10) {
        if (getCurrentItem() != i10) {
            setCurrentItem(i10, true);
        }
    }

    public LoopViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9774b = false;
        super.setOnPageChangeListener(new a());
    }
}
