package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingTabStrip f12959b;

    public c(PagerSlidingTabStrip pagerSlidingTabStrip, int i12) {
        this.f12959b = pagerSlidingTabStrip;
        this.f12958a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingTabStrip pagerSlidingTabStrip = this.f12959b;
        int currentItem = pagerSlidingTabStrip.f12927e.getCurrentItem();
        int i12 = this.f12958a;
        if (currentItem == i12) {
            PagerSlidingTabStrip.access$600(pagerSlidingTabStrip);
            return;
        }
        PagerSlidingTabStrip.access$300(pagerSlidingTabStrip);
        pagerSlidingTabStrip.c(pagerSlidingTabStrip.f12923a.getChildAt(pagerSlidingTabStrip.f12927e.getCurrentItem()));
        pagerSlidingTabStrip.f12927e.setCurrentItem(i12);
    }
}
