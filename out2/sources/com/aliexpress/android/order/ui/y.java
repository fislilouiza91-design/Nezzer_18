package com.aliexpress.android.order.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y implements ut.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public LoadMoreState b = LoadMoreState.STATE_COMPLETE;

    @Nullable
    public FrameLayout c;

    @Nullable
    public FrameLayout d;

    public y(@NotNull Context context) {
        this.a = context;
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692746980")) {
            return (View) iSurgeon.surgeon$dispatch("1692746980", new Object[]{this, viewGroup});
        }
        FrameLayout frameLayout2 = this.c;
        if (frameLayout2 != null) {
            return frameLayout2;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-863568508")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("-863568508", new Object[]{this});
        } else {
            Context context = this.a;
            int iA = com.aliexpress.service.utils.a.a(context, 16.0f);
            int iA2 = com.aliexpress.service.utils.a.a(context, 22.0f);
            int iA3 = com.aliexpress.service.utils.a.a(context, 2.0f);
            View circularProgressIndicator = new CircularProgressIndicator(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            circularProgressIndicator.setLayoutParams(layoutParams);
            circularProgressIndicator.setIndeterminate(true);
            circularProgressIndicator.setIndicatorSize(iA2);
            circularProgressIndicator.setTrackThickness(iA3);
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            frameLayout3.setPadding(0, iA, 0, iA);
            frameLayout3.addView(circularProgressIndicator);
            this.d = frameLayout3;
            FrameLayout frameLayout4 = new FrameLayout(context);
            frameLayout4.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            frameLayout4.addView(frameLayout3);
            this.c = frameLayout4;
            frameLayout = frameLayout4;
        }
        e(this.b);
        return frameLayout;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628218481")) {
            iSurgeon.surgeon$dispatch("1628218481", new Object[]{this, loadMoreState, str});
            return;
        }
        kotlin.jvm.internal.i.f(loadMoreState, "state");
        this.b = loadMoreState;
        e(loadMoreState);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885180177")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("-885180177", new Object[]{this});
        }
        LoadMoreState loadMoreState = this.b;
        return loadMoreState == LoadMoreState.STATE_FAILURE ? LoadMoreState.STATE_COMPLETE : loadMoreState;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24228002")) {
            iSurgeon.surgeon$dispatch("24228002", new Object[]{this, aVar});
        }
    }

    public final void e(LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110399224")) {
            iSurgeon.surgeon$dispatch("110399224", new Object[]{this, loadMoreState});
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            return;
        }
        int i = (loadMoreState == LoadMoreState.STATE_DISABLE || loadMoreState == LoadMoreState.STATE_NO_MORE) ? 8 : 0;
        if (frameLayout.getVisibility() != i) {
            frameLayout.setVisibility(i);
        }
    }
}
