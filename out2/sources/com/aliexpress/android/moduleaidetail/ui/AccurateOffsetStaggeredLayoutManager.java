package com.aliexpress.android.moduleaidetail.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.sticky.StickyStaggeredLayoutManager;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/AccurateOffsetStaggeredLayoutManager;", "Lcom/aliexpress/anc/sticky/StickyStaggeredLayoutManager;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AccurateOffsetStaggeredLayoutManager extends StickyStaggeredLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap k;

    public AccurateOffsetStaggeredLayoutManager(@NotNull Context context) {
        super("sticky_type_replace");
        this.k = new LinkedHashMap();
    }

    public final int computeVerticalScrollOffset(@NotNull RecyclerView.State state) {
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79547609")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-79547609", new Object[]{this, state})).intValue();
        }
        kotlin.jvm.internal.i.f(state, "state");
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return 0;
        }
        int position = getPosition(childAt);
        int iIntValue = -((int) childAt.getY());
        for (int i = 0; i < position; i++) {
            Integer num = (Integer) this.k.get(Integer.valueOf(i));
            iIntValue += num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    public final void onLayoutCompleted(@Nullable RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031963543")) {
            iSurgeon.surgeon$dispatch("-1031963543", new Object[]{this, state});
            return;
        }
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
            LinkedHashMap linkedHashMap = this.k;
            if (layoutParams2 == null || !layoutParams2.isFullSpan()) {
                kotlin.jvm.internal.i.c(childAt);
                linkedHashMap.put(Integer.valueOf(getPosition(childAt)), Integer.valueOf(childAt.getHeight() / getSpanCount()));
            } else {
                linkedHashMap.put(Integer.valueOf(getPosition(childAt)), Integer.valueOf(childAt.getHeight()));
            }
        }
    }
}
