package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingTabStrip f10850b;

    public c(PagerSlidingTabStrip pagerSlidingTabStrip, int i10) {
        this.f10850b = pagerSlidingTabStrip;
        this.f10849a = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingTabStrip pagerSlidingTabStrip = this.f10850b;
        int currentItem = pagerSlidingTabStrip.f10818e.getCurrentItem();
        int i10 = this.f10849a;
        if (currentItem == i10) {
            PagerSlidingTabStrip.access$600(pagerSlidingTabStrip);
            return;
        }
        PagerSlidingTabStrip.access$300(pagerSlidingTabStrip);
        pagerSlidingTabStrip.c(pagerSlidingTabStrip.f10814a.getChildAt(pagerSlidingTabStrip.f10818e.getCurrentItem()));
        pagerSlidingTabStrip.f10818e.setCurrentItem(i10);
    }
}
