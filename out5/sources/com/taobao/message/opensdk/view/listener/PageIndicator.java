package com.taobao.message.opensdk.view.listener;

import androidx.annotation.Px;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PageIndicator extends ViewPager.h {
    void notifyDataSetChanged();

    /* synthetic */ void onPageScrollStateChanged(int i);

    /* synthetic */ void onPageScrolled(int i, float f, @Px int i2);

    /* synthetic */ void onPageSelected(int i);

    void setCurrentItem(int i);

    void setOnPageChangeListener(ViewPager.h hVar);

    void setViewPager(ViewPager viewPager);

    void setViewPager(ViewPager viewPager, int i);
}
