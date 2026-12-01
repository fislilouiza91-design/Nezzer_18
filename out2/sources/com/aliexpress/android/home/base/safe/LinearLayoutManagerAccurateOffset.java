package com.aliexpress.android.home.base.safe;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/home/base/safe/LinearLayoutManagerAccurateOffset;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LinearLayoutManagerAccurateOffset extends LinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int computeVerticalScrollOffset(@NotNull RecyclerView.State state) {
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422991364")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1422991364", new Object[]{this, state})).intValue();
        }
        i.f(state, "state");
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return 0;
        }
        int position = getPosition(childAt);
        int i = -((int) childAt.getY());
        if (position <= 0) {
            return i;
        }
        throw null;
    }

    public final void onLayoutCompleted(@Nullable RecyclerView.State state) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361602950")) {
            iSurgeon.surgeon$dispatch("1361602950", new Object[]{this, state});
            return;
        }
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        if (childCount <= 0) {
            return;
        }
        while (true) {
            int i2 = i + 1;
            View childAt = getChildAt(i);
            if (childAt != null) {
                getPosition(childAt);
                childAt.getHeight();
                throw null;
            }
            if (i2 >= childCount) {
                return;
            } else {
                i = i2;
            }
        }
    }
}
