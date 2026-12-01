package com.alibaba.felin.optional.pager;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PagerSlidingImageTabStripVertical f12957b;

    public b(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, int i12) {
        this.f12957b = pagerSlidingImageTabStripVertical;
        this.f12956a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = this.f12957b;
        int currentItem = pagerSlidingImageTabStripVertical.f12898f.getCurrentItem();
        int i12 = this.f12956a;
        if (currentItem == i12) {
            PagerSlidingImageTabStripVertical.access$600(pagerSlidingImageTabStripVertical);
            return;
        }
        PagerSlidingImageTabStripVertical.access$300(pagerSlidingImageTabStripVertical);
        pagerSlidingImageTabStripVertical.c(pagerSlidingImageTabStripVertical.f12893a.getChildAt(pagerSlidingImageTabStripVertical.f12898f.getCurrentItem()));
        pagerSlidingImageTabStripVertical.f12898f.setCurrentItem(i12);
    }
}
