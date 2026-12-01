package com.aliexpress.component.ahe.view.ai;

import android.os.CountDownTimer;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CountdownView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CountdownView countdownView, long j) {
        super(j, 1000L);
        this.a = countdownView;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818392357")) {
            iSurgeon.surgeon$dispatch("-1818392357", new Object[]{this});
            return;
        }
        CountdownView countdownView = this.a;
        CountdownView.access$updateTimeDisplay(countdownView, 0L);
        kv1.a aVar = countdownView.g;
        if (aVar != null) {
            aVar.invoke();
        }
        AHEWidgetNode aHEWidgetNode = countdownView.h;
        if (aHEWidgetNode == null) {
            return;
        }
        aHEWidgetNode.requestLayout();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021548269")) {
            iSurgeon.surgeon$dispatch("-2021548269", new Object[]{this, Long.valueOf(j)});
        } else {
            CountdownView.access$updateTimeDisplay(this.a, j);
        }
    }
}
