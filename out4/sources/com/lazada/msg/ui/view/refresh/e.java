package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SwipyRefreshLayout a;

    public e(SwipyRefreshLayout swipyRefreshLayout) {
        this.a = swipyRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014544718")) {
            iSurgeon.surgeon$dispatch("1014544718", new Object[]{this, Float.valueOf(f), transformation});
        } else {
            this.a.setAnimationProgress(f);
        }
    }
}
