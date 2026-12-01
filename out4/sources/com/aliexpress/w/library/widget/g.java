package com.aliexpress.w.library.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a = 1;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public g(int i, int i2, int i3, int i4, boolean z) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = z;
    }

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254849513")) {
            iSurgeon.surgeon$dispatch("-1254849513", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(rect, "outRect");
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        boolean z = childAdapterPosition == 0;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        boolean z2 = childAdapterPosition == (adapter != null ? adapter.getItemCount() : 0) - 1;
        int i = this.c;
        int i2 = this.b;
        int i3 = this.d;
        int i4 = this.e;
        int i5 = this.a;
        if (i5 == 1) {
            if (recyclerView.getLayoutDirection() == 1) {
                rect.left = i4;
                rect.right = i3;
            } else {
                rect.left = i3;
                rect.right = i4;
            }
            rect.top = (this.f || !z) ? i2 : 0;
            rect.bottom = i;
            return;
        }
        if (i5 == 0) {
            if (recyclerView.getLayoutDirection() == 1) {
                if (z) {
                    rect.right = i3;
                }
                rect.left = z2 ? i4 : 0;
            } else {
                if (z) {
                    rect.left = i3;
                }
                rect.right = z2 ? i4 : 0;
            }
            rect.top = i2;
            rect.bottom = i;
        }
    }
}
