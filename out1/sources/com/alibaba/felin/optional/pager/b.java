package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingImageTabStripVertical f10848b;

    public b(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, int i10) {
        this.f10848b = pagerSlidingImageTabStripVertical;
        this.f10847a = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = this.f10848b;
        int currentItem = pagerSlidingImageTabStripVertical.f10789f.getCurrentItem();
        int i10 = this.f10847a;
        if (currentItem == i10) {
            PagerSlidingImageTabStripVertical.access$600(pagerSlidingImageTabStripVertical);
            return;
        }
        PagerSlidingImageTabStripVertical.access$300(pagerSlidingImageTabStripVertical);
        pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f10784a.getChildAt(pagerSlidingImageTabStripVertical.f10789f.getCurrentItem()));
        pagerSlidingImageTabStripVertical.f10789f.setCurrentItem(i10);
    }
}
