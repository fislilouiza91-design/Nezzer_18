package com.ahe.android.hybridengine.widget.recycler;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5935e;

    public j(int i10, int i11, int i12, int i13, boolean z10) {
        this.f5931a = i10;
        this.f5932b = i11;
        this.f5933c = i12;
        this.f5934d = i13;
        this.f5935e = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135136983")) {
            iSurgeon.surgeon$dispatch("-2135136983", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            boolean zIsFullSpan = layoutParams2.isFullSpan();
            int i10 = this.f5933c;
            int i11 = this.f5932b;
            if (zIsFullSpan) {
                if (this.f5935e) {
                    rect.left = i11;
                    rect.right = i10;
                    return;
                }
                return;
            }
            int i12 = this.f5934d;
            if (i12 <= 0) {
                return;
            }
            int width = recyclerView.getWidth();
            int i13 = width / i12;
            int i14 = this.f5931a;
            int i15 = (((width - ((i12 - 1) * i14)) - i11) - i10) / i12;
            int spanIndex = layoutParams2.getSpanIndex();
            if (spanIndex == 0) {
                rect.left = i11;
            } else if (spanIndex == i12 - 1) {
                rect.left = (i13 - i10) - i15;
            } else {
                rect.left = i14 - ((((i13 - i15) * spanIndex) - ((spanIndex - 1) * i14)) - i11);
            }
        }
    }
}
