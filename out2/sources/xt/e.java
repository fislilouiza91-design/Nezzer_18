package xt;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.view.ParentRecyclerView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ParentRecyclerView a;
    public final /* synthetic */ StaggeredGridLayoutManager b;

    public e(ParentRecyclerView parentRecyclerView, StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.a = parentRecyclerView;
        this.b = staggeredGridLayoutManager;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313075791")) {
            iSurgeon.surgeon$dispatch("1313075791", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 || this.a.u) {
            return;
        }
        this.b.invalidateSpanAssignments();
    }
}
