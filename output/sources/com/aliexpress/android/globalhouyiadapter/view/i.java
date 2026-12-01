package com.aliexpress.android.globalhouyiadapter.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements dg0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PopLayerIconView f20705b;

    public i(PopLayerIconView popLayerIconView, boolean z12) {
        this.f20705b = popLayerIconView;
        this.f20704a = z12;
    }

    @Override // dg0.b
    public final void a(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934037591")) {
            iSurgeon.surgeon$dispatch("-1934037591", new Object[]{this, motionEvent});
        } else if (this.f20704a) {
            PopLayerIconView popLayerIconView = this.f20705b;
            popLayerIconView.f20666z.sendMessageDelayed(popLayerIconView.f20666z.obtainMessage(0, popLayerIconView), 2000L);
        }
    }

    @Override // dg0.b
    public final void b(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215127976")) {
            iSurgeon.surgeon$dispatch("1215127976", new Object[]{this, motionEvent});
        } else {
            PopLayerIconView popLayerIconView = this.f20705b;
            popLayerIconView.f20666z.sendMessageDelayed(popLayerIconView.f20666z.obtainMessage(0, popLayerIconView), 2000L);
        }
    }

    @Override // dg0.b
    public final void c(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214489793")) {
            iSurgeon.surgeon$dispatch("214489793", new Object[]{this, motionEvent});
            return;
        }
        PopLayerIconView popLayerIconView = this.f20705b;
        popLayerIconView.f20666z.removeMessages(0);
        PopLayerIconView.access$100(popLayerIconView, motionEvent);
    }
}
