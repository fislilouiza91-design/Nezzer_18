package com.aliexpress.module.home.homev3.atmosphere;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.felin.core.pager.LoopViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class NoScrollLoopViewPager extends LoopViewPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public NoScrollLoopViewPager(Context context) {
        super(context);
    }

    @Override // com.alibaba.felin.core.pager.LoopViewPager, com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442598665")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-442598665", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    @Override // com.alibaba.felin.core.pager.LoopViewPager, com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807827021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1807827021", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    public NoScrollLoopViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
