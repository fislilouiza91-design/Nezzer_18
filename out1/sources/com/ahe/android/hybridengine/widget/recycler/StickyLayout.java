package com.ahe.android.hybridengine.widget.recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f5842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f5843b;

    public StickyLayout(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049769291")) {
            iSurgeon.surgeon$dispatch("2049769291", new Object[]{this, canvas});
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@NonNull View view, @NonNull View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324560197")) {
            iSurgeon.surgeon$dispatch("324560197", new Object[]{this, view, view2});
            return;
        }
        super.onDescendantInvalidated(view, view2);
        ViewGroup viewGroup = this.f5842a;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122298637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("122298637", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            ViewGroup viewGroup = this.f5842a;
            return viewGroup != null && viewGroup.onInterceptTouchEvent(motionEvent);
        } catch (Throwable th2) {
            n4.a.b(th2);
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302709499")) {
            iSurgeon.surgeon$dispatch("-1302709499", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.isLayoutRequested()) {
                childAt.layout(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425353619")) {
            iSurgeon.surgeon$dispatch("425353619", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        boolean z10 = false;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            int measuredHeight = childAt.getMeasuredHeight();
            childAt.measure(i10, View.MeasureSpec.makeMeasureSpec(0, 0));
            if (measuredHeight != childAt.getMeasuredHeight()) {
                z10 = true;
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        if (!z10 || (dVar = this.f5843b) == null) {
            return;
        }
        ((WaterfallLayout) dVar).h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1250145929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1250145929", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            ViewGroup viewGroup = this.f5842a;
            return viewGroup != null && viewGroup.dispatchTouchEvent(motionEvent);
        } catch (Throwable th2) {
            n4.a.b(th2);
            return super.onTouchEvent(motionEvent);
        }
    }

    public void setHeightUpdateListener(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "78654311")) {
            iSurgeon.surgeon$dispatch("78654311", new Object[]{this, dVar});
        } else {
            this.f5843b = dVar;
        }
    }

    public void setRecyclerView(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164992651")) {
            iSurgeon.surgeon$dispatch("1164992651", new Object[]{this, viewGroup});
        } else {
            this.f5842a = viewGroup;
        }
    }
}
