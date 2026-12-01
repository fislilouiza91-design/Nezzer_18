package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.util.AttributeSet;
import com.ahe.android.hybridengine.widget.AHEOptimizeSwitchWidget;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeNativeSwitch extends AHENativeSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEOptimizeSwitchWidget f5469a;

    public AHEOptimizeNativeSwitch(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042083722")) {
            iSurgeon.surgeon$dispatch("1042083722", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onLayout(z10, i10, i11, i12, i13);
        AHEOptimizeSwitchWidget aHEOptimizeSwitchWidget = this.f5469a;
        if (aHEOptimizeSwitchWidget != null && aHEOptimizeSwitchWidget.getLayoutHeight() <= 0) {
            this.f5469a.setBackground(getContext(), this, getMeasuredHeight());
        }
    }

    public void setWidgetNode(AHEOptimizeSwitchWidget aHEOptimizeSwitchWidget) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589264696")) {
            iSurgeon.surgeon$dispatch("1589264696", new Object[]{this, aHEOptimizeSwitchWidget});
        } else {
            this.f5469a = aHEOptimizeSwitchWidget;
        }
    }

    public AHEOptimizeNativeSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEOptimizeNativeSwitch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
