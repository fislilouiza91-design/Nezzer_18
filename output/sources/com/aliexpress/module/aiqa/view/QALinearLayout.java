package com.aliexpress.module.aiqa.view;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.view.p1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class QALinearLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public QALinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672069697")) {
            return (WindowInsets) iSurgeon.surgeon$dispatch("672069697", new Object[]{this, windowInsets});
        }
        return Build.VERSION.SDK_INT >= 29 ? super.dispatchApplyWindowInsets(p1.a(windowInsets).setSystemWindowInsets(Insets.add(windowInsets.getSystemWindowInsets(), Insets.of(0, -windowInsets.getSystemWindowInsets().top, 0, 0))).build()) : super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066121727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1066121727", new Object[]{this, rect})).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 29) {
            rect.top = 0;
        }
        return super.fitSystemWindows(rect);
    }

    public QALinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public QALinearLayout(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    public QALinearLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
    }
}
