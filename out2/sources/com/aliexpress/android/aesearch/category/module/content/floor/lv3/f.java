package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196070123")) {
            iSurgeon.surgeon$dispatch("-1196070123", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        i.f(rect, "outRect");
        i.f(view, "view");
        i.f(recyclerView, "parent");
        i.f(state, "state");
        Context context = view.getContext();
        wt.f.a aVar = wt.f.a;
        i.e(context, "context");
        rect.left = aVar.a(context, 4.0f);
        rect.right = aVar.a(context, 4.0f);
        rect.bottom = aVar.a(context, 6.0f);
    }
}
