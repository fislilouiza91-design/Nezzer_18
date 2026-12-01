package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEOptimizeFastTextWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeFastText extends AHENativeFastText {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHEOptimizeFastTextWidgetNode f5468d;

    public AHEOptimizeFastText(Context context) {
        super(context);
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFastText, android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213222707")) {
            iSurgeon.surgeon$dispatch("213222707", new Object[]{this, canvas});
            return;
        }
        this.staticLayout = this.f5468d.getStaticLayout();
        setTranslateY(this.f5468d.getFastTranslateY());
        setTranslateX(this.f5468d.getFastTranslateX());
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119905416")) {
            iSurgeon.surgeon$dispatch("119905416", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913946666")) {
            iSurgeon.surgeon$dispatch("-913946666", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        AHEOptimizeFastTextWidgetNode aHEOptimizeFastTextWidgetNode = this.f5468d;
        if (aHEOptimizeFastTextWidgetNode == null) {
            super.onMeasure(i10, i11);
        } else {
            aHEOptimizeFastTextWidgetNode.onMeasure(i10, i11);
            setMeasuredDimension(this.f5468d.getMeasuredWidthAndState(), this.f5468d.getMeasuredHeightAndState());
        }
    }

    public void setFastTextWidgetNode(AHEOptimizeFastTextWidgetNode aHEOptimizeFastTextWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114001292")) {
            iSurgeon.surgeon$dispatch("2114001292", new Object[]{this, aHEOptimizeFastTextWidgetNode});
        } else {
            this.f5468d = aHEOptimizeFastTextWidgetNode;
        }
    }

    public AHEOptimizeFastText(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEOptimizeFastText(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
