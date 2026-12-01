package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingImageTabStrip f12955b;

    public a(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, int i12) {
        this.f12955b = pagerSlidingImageTabStrip;
        this.f12954a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingImageTabStrip pagerSlidingImageTabStrip = this.f12955b;
        int currentItem = pagerSlidingImageTabStrip.f12868f.getCurrentItem();
        int i12 = this.f12954a;
        if (currentItem == i12) {
            PagerSlidingImageTabStrip.access$600(pagerSlidingImageTabStrip);
            return;
        }
        PagerSlidingImageTabStrip.access$300(pagerSlidingImageTabStrip);
        pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f12863a.getChildAt(pagerSlidingImageTabStrip.f12868f.getCurrentItem()));
        pagerSlidingImageTabStrip.f12868f.setCurrentItem(i12);
    }
}
