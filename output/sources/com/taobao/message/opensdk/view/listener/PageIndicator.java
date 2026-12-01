package com.taobao.message.opensdk.view.listener;

import androidx.annotation.Px;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PageIndicator extends ViewPager.h {
    void notifyDataSetChanged();

    @Override // androidx.viewpager.widget.ViewPager.h
    /* synthetic */ void onPageScrollStateChanged(int i12);

    @Override // androidx.viewpager.widget.ViewPager.h
    /* synthetic */ void onPageScrolled(int i12, float f12, @Px int i13);

    @Override // androidx.viewpager.widget.ViewPager.h
    /* synthetic */ void onPageSelected(int i12);

    void setCurrentItem(int i12);

    void setOnPageChangeListener(ViewPager.h hVar);

    void setViewPager(ViewPager viewPager);

    void setViewPager(ViewPager viewPager, int i12);
}
