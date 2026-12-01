package com.aliexpress.android.aehome.page;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.sticky.StickyLinearLayoutManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aehome/page/ANCLinearLayoutManagerAccurateOffset;", "Lcom/aliexpress/anc/sticky/StickyLinearLayoutManager;", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ANCLinearLayoutManagerAccurateOffset extends StickyLinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int computeVerticalScrollOffset(@NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601642669")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-601642669", new Object[]{this, state})).intValue();
        }
        kotlin.jvm.internal.i.f(state, "state");
        if (getChildCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        kotlin.jvm.internal.i.c(childAt);
        int position = getPosition(childAt);
        int i = -((int) childAt.getY());
        if (position <= 0) {
            return i;
        }
        throw null;
    }

    public final void onLayoutCompleted(@Nullable RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139308949")) {
            iSurgeon.surgeon$dispatch("1139308949", new Object[]{this, state});
            return;
        }
        super.onLayoutCompleted(state);
        if (getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        kotlin.jvm.internal.i.c(childAt);
        getPosition(childAt);
        childAt.getHeight();
        throw null;
    }
}
