package com.alibaba.aliexpress.android.search.util.widget.loop;

import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/util/widget/loop/LoopLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "module-search-util_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LoopLinearLayoutManager extends LinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends LinearSmoothScroller {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(@NotNull DisplayMetrics displayMetrics) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1691657303")) {
                return ((Float) iSurgeon.surgeon$dispatch("1691657303", new Object[]{this, displayMetrics})).floatValue();
            }
            i.f(displayMetrics, "displayMetrics");
            return 1000.0f / displayMetrics.densityDpi;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362801123")) {
            iSurgeon.surgeon$dispatch("1362801123", new Object[]{this, recyclerView, state, Integer.valueOf(i10)});
            return;
        }
        i.f(recyclerView, "recyclerView");
        i.f(state, "state");
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i10);
        startSmoothScroll(aVar);
    }
}
