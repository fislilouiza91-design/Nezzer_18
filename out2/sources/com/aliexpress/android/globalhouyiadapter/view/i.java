package com.aliexpress.android.globalhouyiadapter.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements dg0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ PopLayerIconView b;

    public i(PopLayerIconView popLayerIconView, boolean z) {
        this.b = popLayerIconView;
        this.a = z;
    }

    public final void a(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934037591")) {
            iSurgeon.surgeon$dispatch("-1934037591", new Object[]{this, motionEvent});
        } else if (this.a) {
            PopLayerIconView popLayerIconView = this.b;
            popLayerIconView.z.sendMessageDelayed(popLayerIconView.z.obtainMessage(0, popLayerIconView), 2000L);
        }
    }

    public final void b(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215127976")) {
            iSurgeon.surgeon$dispatch("1215127976", new Object[]{this, motionEvent});
        } else {
            PopLayerIconView popLayerIconView = this.b;
            popLayerIconView.z.sendMessageDelayed(popLayerIconView.z.obtainMessage(0, popLayerIconView), 2000L);
        }
    }

    public final void c(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214489793")) {
            iSurgeon.surgeon$dispatch("214489793", new Object[]{this, motionEvent});
            return;
        }
        PopLayerIconView popLayerIconView = this.b;
        popLayerIconView.z.removeMessages(0);
        PopLayerIconView.access$100(popLayerIconView, motionEvent);
    }
}
