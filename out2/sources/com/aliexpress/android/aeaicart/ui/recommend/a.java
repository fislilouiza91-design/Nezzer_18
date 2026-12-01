package com.aliexpress.android.aeaicart.ui.recommend;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public final boolean c = true;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final void a(Rect rect, int i, int i2, int i3, int i4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219941113")) {
            iSurgeon.surgeon$dispatch("-219941113", new Object[]{this, rect, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(z)});
            return;
        }
        if (i == 0) {
            rect.set(0, 0, 0, 0);
            return;
        }
        boolean z2 = i == i2 + (-1);
        int i5 = this.b;
        boolean z3 = this.c;
        int i6 = z3 ? i5 : 0;
        int i7 = z2 ? i6 : i5;
        int i8 = i2 % i4 == 0 ? i2 / i4 : (i2 / i4) + 1;
        int i9 = i3 == 0 ? i / i4 : i % i4;
        int i11 = i - 1;
        int i12 = i3 == 0 ? i11 % i4 : i11 / i4;
        boolean z4 = i9 == 0;
        boolean z5 = i12 == 0;
        boolean z6 = i3 != 0 ? i9 == i4 + (-1) : i9 == i8 + (-1);
        boolean z7 = i3 != 0 ? i12 == i8 - 1 : i12 == i4 + (-1);
        int i13 = z4 ? i6 : 0;
        if (z6) {
            i7 = i6;
        }
        int i14 = z5 ? i6 : 0;
        if (z7) {
            i5 = i6;
        }
        int i15 = this.a;
        if (i3 == 0) {
            rect.left = z ? i7 : i13;
            rect.top = z3 ? ((i4 - i12) * i15) / i4 : (i15 * i12) / i4;
            if (!z) {
                i13 = i7;
            }
            rect.right = i13;
            rect.bottom = z3 ? ((i12 + 1) * i15) / i4 : ((i4 - (i12 + 1)) * i15) / i4;
            return;
        }
        if (i3 != 1) {
            return;
        }
        rect.left = z3 ? ((1 + i9) * i15) / i4 : ((i4 - (1 + i9)) * i15) / i4;
        rect.top = z ? i5 : i14;
        rect.right = z3 ? ((i4 - i9) * i15) / i4 : (i15 * i9) / i4;
        if (!z) {
            i14 = i5;
        }
        rect.bottom = i14;
    }

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335486332")) {
            iSurgeon.surgeon$dispatch("-1335486332", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        i.f(rect, "outRect");
        i.f(view, "view");
        i.f(recyclerView, "parent");
        i.f(state, "state");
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
        if (InstrumentAPI.support(iSurgeon2, "634466751")) {
            iSurgeon2.surgeon$dispatch("634466751", new Object[]{this, rect, Integer.valueOf(childAdapterPosition), Integer.valueOf(itemCount), Integer.valueOf(orientation), Boolean.valueOf(reverseLayout)});
            return;
        }
        boolean z = childAdapterPosition == itemCount - 1;
        boolean z2 = childAdapterPosition == 0;
        int i = this.c ? this.a : 0;
        int i2 = z2 ? i : this.b;
        int i3 = z ? i : 0;
        if (orientation == 0) {
            rect.left = reverseLayout ? i3 : i2;
            rect.top = i;
            if (!reverseLayout) {
                i2 = i3;
            }
            rect.right = i2;
            rect.bottom = i;
            return;
        }
        if (orientation != 1) {
            return;
        }
        rect.left = i;
        rect.top = reverseLayout ? i3 : i2;
        rect.right = i;
        if (!reverseLayout) {
            i2 = i3;
        }
        rect.bottom = i2;
    }
}
