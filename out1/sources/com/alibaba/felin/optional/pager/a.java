package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingImageTabStrip f10846b;

    public a(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, int i10) {
        this.f10846b = pagerSlidingImageTabStrip;
        this.f10845a = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingImageTabStrip pagerSlidingImageTabStrip = this.f10846b;
        int currentItem = pagerSlidingImageTabStrip.f10759f.getCurrentItem();
        int i10 = this.f10845a;
        if (currentItem == i10) {
            PagerSlidingImageTabStrip.access$600(pagerSlidingImageTabStrip);
            return;
        }
        PagerSlidingImageTabStrip.access$300(pagerSlidingImageTabStrip);
        pagerSlidingImageTabStrip.c(pagerSlidingImageTabStrip.f10754a.getChildAt(pagerSlidingImageTabStrip.f10759f.getCurrentItem()));
        pagerSlidingImageTabStrip.f10759f.setCurrentItem(i10);
    }
}
