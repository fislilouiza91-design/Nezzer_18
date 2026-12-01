package tt;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i c;

    public h(@NotNull i iVar) {
        super(iVar);
        this.c = iVar;
    }

    @Override // tt.a
    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339981603")) {
            iSurgeon.surgeon$dispatch("-1339981603", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(rect, "outRect");
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, "state");
        i iVar = this.c;
        if (!g0.b(iVar)) {
            iVar = null;
        }
        if (iVar == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        int iC = iVar.c(false);
        int iC2 = iVar.c(true);
        if (recyclerView.getChildAdapterPosition(view) > adapter.getItemCount() - 1) {
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams;
        int spanIndex = layoutParams2.getSpanIndex();
        boolean zIsFullSpan = layoutParams2.isFullSpan();
        kotlin.jvm.internal.i.c(layoutManager);
        int spanCount = layoutManager.getSpanCount();
        int i = spanCount / (zIsFullSpan ? spanCount : 1);
        int orientation = layoutManager.getOrientation();
        if (iVar.h()) {
            if (zIsFullSpan && iVar.g()) {
                return;
            }
            if (orientation == 1) {
                rect.left = iC - ((spanIndex * iC) / i);
                rect.right = ((spanIndex + 1) * iC) / i;
            } else {
                rect.top = iC2 - ((spanIndex * iC2) / i);
                rect.bottom = ((spanIndex + 1) * iC2) / i;
            }
            if (orientation == 1) {
                rect.bottom = iC2;
                return;
            } else {
                rect.left = iC;
                return;
            }
        }
        if (zIsFullSpan && iVar.g()) {
            return;
        }
        if (orientation == 1) {
            rect.left = (spanIndex * iC) / i;
            rect.right = iC - (((spanIndex + 1) * iC) / i);
        } else {
            rect.top = (spanIndex * iC2) / i;
            rect.bottom = iC2 - (((spanIndex + 1) * iC2) / i);
        }
        if (orientation == 1) {
            rect.bottom = iC2;
        } else {
            rect.left = iC;
        }
    }

    @Override // tt.a
    public final void onDraw(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726978381")) {
            iSurgeon.surgeon$dispatch("-1726978381", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "c");
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, "state");
        super.onDraw(canvas, recyclerView, state);
    }
}
