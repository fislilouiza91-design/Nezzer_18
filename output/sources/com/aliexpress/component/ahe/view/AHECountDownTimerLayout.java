package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHECountDownTimerLayout extends AECountDownTimerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHECountDownTimerLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127480386")) {
            iSurgeon.surgeon$dispatch("2127480386", new Object[]{this, canvas});
        } else {
            if (bc0.f.f5785a.b() && (canvas instanceof z4.b) && getChildCount() > 0) {
                return;
            }
            super.dispatchDraw(canvas);
        }
    }

    public AHECountDownTimerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHECountDownTimerLayout(Context context) {
        super(context);
    }
}
