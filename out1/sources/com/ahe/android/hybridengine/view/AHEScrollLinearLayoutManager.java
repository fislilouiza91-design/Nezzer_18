package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEScrollLinearLayoutManager extends AHELinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5471c;

    public class a extends LinearSmoothScroller {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateDtToFit(int i10, int i11, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "122036935")) {
                return ((Integer) iSurgeon.surgeon$dispatch("122036935", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
            }
            if (i14 != -1 && i14 != 0) {
                if (i14 != 1) {
                    return 0;
                }
                return i13 - i11;
            }
            return i12 - i10;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1604865250") ? ((Float) iSurgeon.surgeon$dispatch("-1604865250", new Object[]{this, displayMetrics})).floatValue() : AHEScrollLinearLayoutManager.this.f5471c;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForScrolling(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-556957638") ? ((Integer) iSurgeon.surgeon$dispatch("-556957638", new Object[]{this, Integer.valueOf(i10)})).intValue() : super.calculateTimeForScrolling(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public final PointF computeScrollVectorForPosition(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1897359626") ? (PointF) iSurgeon.surgeon$dispatch("-1897359626", new Object[]{this, Integer.valueOf(i10)}) : AHEScrollLinearLayoutManager.this.computeScrollVectorForPosition(i10);
        }
    }

    public AHEScrollLinearLayoutManager(Context context, int i10) {
        super(context, i10, false);
        this.f5367a = true;
        this.f5470b = 160.0f;
        this.f5471c = 1.0f;
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933644303")) {
            iSurgeon.surgeon$dispatch("-1933644303", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 == 0) {
            this.f5471c = 1.0f;
        } else {
            this.f5471c = this.f5470b / i10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View view, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981269787")) {
            iSurgeon.surgeon$dispatch("-1981269787", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically()));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381039661")) {
            iSurgeon.surgeon$dispatch("-1381039661", new Object[]{this, recyclerView, state, Integer.valueOf(i10)});
            return;
        }
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i10);
        startSmoothScroll(aVar);
    }
}
