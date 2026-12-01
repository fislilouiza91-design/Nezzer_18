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
public final class b extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4451c = true;

    public b(int i10, int i11) {
        this.f4449a = i10;
        this.f4450b = i11;
    }

    public final void a(Rect rect, int i10, int i11, int i12, int i13, boolean z10) {
        if (i10 == 0) {
            rect.set(0, 0, 0, 0);
            return;
        }
        boolean z11 = i10 == i11 + (-1);
        int i14 = this.f4450b;
        boolean z12 = this.f4451c;
        int i15 = z12 ? i14 : 0;
        int i16 = z11 ? i15 : i14;
        int i17 = i11 % i13 == 0 ? i11 / i13 : (i11 / i13) + 1;
        int i18 = i12 == 0 ? i10 / i13 : i10 % i13;
        int i19 = i10 - 1;
        int i20 = i12 == 0 ? i19 % i13 : i19 / i13;
        boolean z13 = i18 == 0;
        boolean z14 = i20 == 0;
        boolean z15 = i12 != 0 ? i18 == i13 + (-1) : i18 == i17 + (-1);
        boolean z16 = i12 != 0 ? i20 == i17 - 1 : i20 == i13 + (-1);
        int i21 = z13 ? i15 : 0;
        if (z15) {
            i16 = i15;
        }
        int i22 = z14 ? i15 : 0;
        if (z16) {
            i14 = i15;
        }
        int i23 = this.f4449a;
        if (i12 == 0) {
            rect.left = z10 ? i16 : i21;
            rect.top = z12 ? ((i13 - i20) * i23) / i13 : (i23 * i20) / i13;
            if (!z10) {
                i21 = i16;
            }
            rect.right = i21;
            rect.bottom = z12 ? ((i20 + 1) * i23) / i13 : ((i13 - (i20 + 1)) * i23) / i13;
            return;
        }
        if (i12 != 1) {
            return;
        }
        rect.left = z12 ? ((i18 + 1) * i23) / i13 : ((i13 - (i18 + 1)) * i23) / i13;
        rect.top = z10 ? i14 : i22;
        rect.right = z12 ? ((i13 - i18) * i23) / i13 : (i23 * i18) / i13;
        if (!z10) {
            i22 = i14;
        }
        rect.bottom = i22;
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
        boolean z10 = childAdapterPosition == state.getItemCount() - 1;
        boolean z11 = childAdapterPosition == 0;
        int i10 = this.f4451c ? this.f4449a : 0;
        int i11 = z11 ? i10 : this.f4450b;
        int i12 = z10 ? i10 : 0;
        if (orientation == 0) {
            rect.left = stackFromEnd ? i12 : i11;
            rect.top = i10;
            if (!stackFromEnd) {
                i11 = i12;
            }
            rect.right = i11;
            rect.bottom = i10;
            return;
        }
        if (orientation != 1) {
            return;
        }
        rect.left = i10;
        rect.top = stackFromEnd ? i12 : i11;
        rect.right = i10;
        if (!stackFromEnd) {
            i11 = i12;
        }
        rect.bottom = i11;
    }
}
