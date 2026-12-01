package com.ahe.android.hybridengine.widget.recycler;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ScrollStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WaterfallLayout f5841a;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826164598")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1826164598", new Object[]{this, Integer.valueOf(i10), recycler, state})).intValue();
        }
        try {
            int iScrollVerticallyBy = super.scrollVerticallyBy(i10, recycler, state);
            WaterfallLayout waterfallLayout = this.f5841a;
            if (waterfallLayout != null) {
                if (iScrollVerticallyBy == 0) {
                    if (i10 > 0) {
                        waterfallLayout.p(true);
                        return iScrollVerticallyBy;
                    }
                    if (i10 < 0) {
                        waterfallLayout.q(true);
                        return iScrollVerticallyBy;
                    }
                } else if (i10 != 0) {
                    waterfallLayout.p(false);
                    waterfallLayout.q(false);
                }
            }
            return iScrollVerticallyBy;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return 0;
        }
    }
}
