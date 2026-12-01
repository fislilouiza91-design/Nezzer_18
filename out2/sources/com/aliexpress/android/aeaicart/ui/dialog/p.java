package com.aliexpress.android.aeaicart.ui.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    public p(int i) {
        this.a = i;
    }

    public final void a(Rect rect, int i, int i2, int i3, int i4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339954808")) {
            iSurgeon.surgeon$dispatch("-339954808", new Object[]{this, rect, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(z)});
            return;
        }
        boolean z2 = i == i2 + (-1);
        int i5 = this.a;
        int i6 = z2 ? 0 : i5;
        int i7 = i2 % i4 == 0 ? i2 / i4 : (i2 / i4) + 1;
        int i8 = i3 == 0 ? i / i4 : i % i4;
        int i9 = i3 == 0 ? i % i4 : i / i4;
        boolean z3 = i3 != 0 ? i8 == i4 + (-1) : i8 == i7 + (-1);
        boolean z4 = i3 != 0 ? i9 == i7 - 1 : i9 == i4 + (-1);
        if (z3) {
            i6 = 0;
        }
        int i11 = !z4 ? i5 : 0;
        if (i3 == 0) {
            rect.left = z ? i6 : 0;
            rect.top = (i5 * i9) / i4;
            rect.right = z ? 0 : i6;
            rect.bottom = ((i4 - (i9 + 1)) * i5) / i4;
            return;
        }
        if (i3 != 1) {
            return;
        }
        rect.left = (i5 * i8) / i4;
        rect.top = z ? i11 : 0;
        rect.right = ((i4 - (i8 + 1)) * i5) / i4;
        rect.bottom = z ? 0 : i11;
    }

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228679459")) {
            iSurgeon.surgeon$dispatch("1228679459", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(rect, "outRect");
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, "state");
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = layoutManager;
            a(rect, recyclerView.getChildAdapterPosition(view), state.getItemCount(), gridLayoutManager.getOrientation(), gridLayoutManager.getSpanCount(), gridLayoutManager.getReverseLayout());
            return;
        }
        if (!(layoutManager instanceof LinearLayoutManager)) {
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                a(rect, recyclerView.getChildAdapterPosition(view), state.getItemCount(), staggeredGridLayoutManager.getOrientation(), staggeredGridLayoutManager.getSpanCount(), staggeredGridLayoutManager.getReverseLayout());
                return;
            }
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        boolean reverseLayout = linearLayoutManager.getReverseLayout() ^ linearLayoutManager.getStackFromEnd();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemCount = state.getItemCount();
        int orientation = linearLayoutManager.getOrientation();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1209009502")) {
            iSurgeon2.surgeon$dispatch("1209009502", new Object[]{this, rect, Integer.valueOf(childAdapterPosition), Integer.valueOf(itemCount), Integer.valueOf(orientation), Boolean.valueOf(reverseLayout)});
            return;
        }
        int i = childAdapterPosition == 0 ? 0 : this.a;
        if (orientation != 0) {
            if (orientation != 1) {
                return;
            }
            rect.left = 0;
            rect.top = reverseLayout ? 0 : i;
            rect.right = 0;
            rect.bottom = reverseLayout ? i : 0;
            return;
        }
        rect.left = reverseLayout ? 0 : i;
        rect.top = 0;
        if (!reverseLayout) {
            i = 0;
        }
        rect.right = i;
        rect.bottom = 0;
    }
}
