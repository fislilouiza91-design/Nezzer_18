package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.ahe.android.hybridengine.widget.AHEOptimizeCheckBoxWidget;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeCheckBox extends AppCompatCheckBox {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEOptimizeCheckBoxWidget f5467a;

    public AHEOptimizeCheckBox(@NonNull Context context) {
        super(context);
    }

    public AHEOptimizeCheckBoxWidget getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "948937371") ? (AHEOptimizeCheckBoxWidget) iSurgeon.surgeon$dispatch("948937371", new Object[]{this}) : this.f5467a;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486746114")) {
            iSurgeon.surgeon$dispatch("1486746114", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onLayout(z10, i10, i11, i12, i13);
        AHEOptimizeCheckBoxWidget aHEOptimizeCheckBoxWidget = this.f5467a;
        if (aHEOptimizeCheckBoxWidget == null) {
            return;
        }
        if (aHEOptimizeCheckBoxWidget.getLayoutWidth() <= 0 || this.f5467a.getLayoutHeight() <= 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (measuredWidth <= 0 || measuredHeight <= 0) {
                setButtonDrawable((Drawable) null);
            } else {
                this.f5467a.setCheckDrawable(this, measuredWidth, measuredHeight);
            }
        }
    }

    public void setWidgetNode(AHEOptimizeCheckBoxWidget aHEOptimizeCheckBoxWidget) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500862513")) {
            iSurgeon.surgeon$dispatch("500862513", new Object[]{this, aHEOptimizeCheckBoxWidget});
        } else {
            this.f5467a = aHEOptimizeCheckBoxWidget;
        }
    }

    public AHEOptimizeCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEOptimizeCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
