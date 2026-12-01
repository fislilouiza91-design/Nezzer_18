package com.aliexpress.anc.core.container;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m extends LinearSmoothScroller {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i, Context context) {
        super(context);
        this.a = i;
    }

    public final void onTargetFound(@NotNull View view, @NotNull RecyclerView.State state, @NotNull RecyclerView.SmoothScroller.Action action) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1807247146")) {
            iSurgeon.surgeon$dispatch("-1807247146", new Object[]{this, view, state, action});
            return;
        }
        kotlin.jvm.internal.i.f(view, "targetView");
        kotlin.jvm.internal.i.f(state, "state");
        kotlin.jvm.internal.i.f(action, "action");
        super.onTargetFound(view, state, action);
        int iCalculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
        int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, -1);
        int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDyToMakeVisible * iCalculateDyToMakeVisible) + (iCalculateDxToMakeVisible * iCalculateDxToMakeVisible)));
        if (iCalculateTimeForDeceleration > 0) {
            action.update(-iCalculateDxToMakeVisible, (-iCalculateDyToMakeVisible) - this.a, iCalculateTimeForDeceleration, ((LinearSmoothScroller) this).mDecelerateInterpolator);
        }
    }
}
