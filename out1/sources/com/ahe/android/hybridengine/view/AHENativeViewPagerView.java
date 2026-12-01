package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeViewPagerView extends ViewPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p6.a f5466b;

    public AHENativeViewPagerView(Context context) {
        super(context);
        this.f5465a = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580176596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-580176596", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        boolean z10 = this.f5465a;
        return z10 ? super.canScrollHorizontally(i10) : z10;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i10, float f10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649516639")) {
            iSurgeon.surgeon$dispatch("1649516639", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
            return;
        }
        if (this.f5466b != null) {
            if (getCurrentItem() == i10) {
                int i12 = 1 + i10;
                if (this.f5466b.h(i12) && f10 >= 0.1f) {
                    this.f5466b.startUpdate((ViewGroup) this);
                    this.f5466b.j(this, i12);
                    this.f5466b.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i10 && this.f5466b.h(i10) && 1.0f - f10 >= 0.1f) {
                this.f5466b.startUpdate((ViewGroup) this);
                this.f5466b.j(this, i10);
                this.f5466b.finishUpdate((ViewGroup) this);
            }
        }
        super.onPageScrolled(i10, f10, i11);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(androidx.viewpager.widget.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045050435")) {
            iSurgeon.surgeon$dispatch("2045050435", new Object[]{this, aVar});
        } else {
            super.setAdapter(aVar);
            this.f5466b = aVar instanceof p6.a ? (p6.a) aVar : null;
        }
    }

    public void setScrollable(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133543148")) {
            iSurgeon.surgeon$dispatch("-2133543148", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5465a = z10;
        }
    }

    public AHENativeViewPagerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5465a = true;
    }
}
