package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f0a;

    public a(int i10) {
        this.f0a = i10;
    }

    public final void a(Rect rect, int i10, int i11, int i12, int i13, boolean z10) {
        boolean z11 = i10 == i11 + (-1);
        int i14 = this.f0a;
        int i15 = z11 ? 0 : i14;
        int i16 = i11 % i13 == 0 ? i11 / i13 : (i11 / i13) + 1;
        int i17 = i12 == 0 ? i10 / i13 : i10 % i13;
        int i18 = i12 == 0 ? i10 % i13 : i10 / i13;
        boolean z12 = i12 != 0 ? i17 == i13 + (-1) : i17 == i16 + (-1);
        boolean z13 = i12 != 0 ? i18 == i16 - 1 : i18 == i13 + (-1);
        if (z12) {
            i15 = 0;
        }
        int i19 = !z13 ? i14 : 0;
        if (i12 == 0) {
            rect.left = z10 ? i15 : 0;
            rect.top = (i14 * i18) / i13;
            rect.right = z10 ? 0 : i15;
            rect.bottom = ((i13 - (i18 + 1)) * i14) / i13;
            return;
        }
        if (i12 != 1) {
            return;
        }
        rect.left = (i14 * i17) / i13;
        rect.top = z10 ? i19 : 0;
        rect.right = ((i13 - (i17 + 1)) * i14) / i13;
        rect.bottom = z10 ? 0 : i19;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        i.f(rect, "outRect");
        i.f(view, "view");
        i.f(recyclerView, "parent");
        i.f(state, "state");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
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
        int orientation = linearLayoutManager.getOrientation();
        boolean stackFromEnd = linearLayoutManager.getStackFromEnd() ^ linearLayoutManager.getReverseLayout();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        state.getItemCount();
        int i10 = childAdapterPosition == 0 ? 0 : this.f0a;
        if (orientation != 0) {
            if (orientation != 1) {
                return;
            }
            rect.left = 0;
            rect.top = stackFromEnd ? 0 : i10;
            rect.right = 0;
            rect.bottom = stackFromEnd ? i10 : 0;
            return;
        }
        rect.left = stackFromEnd ? 0 : i10;
        rect.top = 0;
        if (!stackFromEnd) {
            i10 = 0;
        }
        rect.right = i10;
        rect.bottom = 0;
    }
}
