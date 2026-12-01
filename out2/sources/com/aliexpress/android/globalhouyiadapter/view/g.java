package com.aliexpress.android.globalhouyiadapter.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements dg0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ PopLayerAHEView b;

    public g(PopLayerAHEView popLayerAHEView, boolean z) {
        this.b = popLayerAHEView;
        this.a = z;
    }

    public final void a(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638484041")) {
            iSurgeon.surgeon$dispatch("-1638484041", new Object[]{this, motionEvent});
        } else if (this.a) {
            PopLayerAHEView popLayerAHEView = this.b;
            popLayerAHEView.J.sendMessageDelayed(popLayerAHEView.J.obtainMessage(0, popLayerAHEView), 2000L);
        }
    }

    public final void b(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743546186")) {
            iSurgeon.surgeon$dispatch("-743546186", new Object[]{this, motionEvent});
        } else {
            PopLayerAHEView popLayerAHEView = this.b;
            popLayerAHEView.J.sendMessageDelayed(popLayerAHEView.J.obtainMessage(0, popLayerAHEView), 2000L);
        }
    }

    public final void c(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875704241")) {
            iSurgeon.surgeon$dispatch("-875704241", new Object[]{this, motionEvent});
            return;
        }
        PopLayerAHEView popLayerAHEView = this.b;
        popLayerAHEView.J.removeMessages(0);
        PopLayerAHEView.access$400(popLayerAHEView, motionEvent);
    }
}
