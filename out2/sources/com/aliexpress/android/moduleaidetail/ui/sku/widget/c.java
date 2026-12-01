package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public c(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100840909")) {
            iSurgeon.surgeon$dispatch("-1100840909", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        i.f(rect, "outRect");
        i.f(view, "view");
        i.f(recyclerView, "parent");
        i.f(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        boolean z = recyclerView.getLayoutDirection() == 1;
        if (childAdapterPosition > 0) {
            int i = this.a;
            if (z) {
                rect.right = i;
            } else {
                rect.left = i;
            }
        }
        int i2 = this.b;
        if (i2 > 0) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            if (itemCount <= 0 || childAdapterPosition != itemCount - 1) {
                return;
            }
            if (z) {
                rect.left = i2;
            } else {
                rect.right = i2;
            }
        }
    }
}
