package com.aliexpress.android.globalhouyi.layermanager.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopLayerViewContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f20453a;

    public PopLayerViewContainer(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997451304")) {
            iSurgeon.surgeon$dispatch("-1997451304", new Object[]{this, context});
            return;
        }
        this.f20453a = new Canvas(context);
        addView(this.f20453a, new FrameLayout.LayoutParams(-1, -1));
        f.f("PopLayerViewContainer.initialize.success?this=%s", this);
    }

    public Canvas getCanvas() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894989509") ? (Canvas) iSurgeon.surgeon$dispatch("-1894989509", new Object[]{this}) : this.f20453a;
    }

    public PopLayerViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public PopLayerViewContainer(Context context) {
        super(context);
        a(context);
    }
}
