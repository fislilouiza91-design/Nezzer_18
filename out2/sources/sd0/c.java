package sd0;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ItemTouchHelper.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final float a = 1.1f;
    public final a b;

    public c(a aVar) {
        this.b = aVar;
    }

    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880864277")) {
            iSurgeon.surgeon$dispatch("880864277", new Object[]{this, recyclerView, viewHolder});
            return;
        }
        super.clearView(recyclerView, viewHolder);
        viewHolder.itemView.setAlpha(1.0f);
        if (viewHolder instanceof b) {
            ((b) viewHolder).a();
        }
    }

    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274164542")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1274164542", new Object[]{this, recyclerView, viewHolder})).intValue();
        }
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            return recyclerView.getLayoutManager().getOrientation() == 0 ? ItemTouchHelper.Callback.makeMovementFlags(12, 0) : ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }
        return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
    }

    public final boolean isItemViewSwipeEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255950227") ? ((Boolean) iSurgeon.surgeon$dispatch("-1255950227", new Object[]{this})).booleanValue() : ((ld0.b) this.b).q();
    }

    public final void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66666142")) {
            iSurgeon.surgeon$dispatch("66666142", new Object[]{this, canvas, recyclerView, viewHolder, Float.valueOf(f), Float.valueOf(f2), Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        if (i == 1) {
            viewHolder.itemView.setAlpha(1.0f - (Math.abs(f) / viewHolder.itemView.getWidth()));
            viewHolder.itemView.setTranslationX(f);
            return;
        }
        if (i != 2) {
            super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
            return;
        }
        if (z) {
            viewHolder.itemView.setAlpha(0.5f);
            View view = viewHolder.itemView;
            float f3 = this.a;
            view.setScaleX(f3);
            viewHolder.itemView.setScaleY(f3);
        } else {
            viewHolder.itemView.setAlpha(1.0f);
            viewHolder.itemView.setScaleX(1.0f);
            viewHolder.itemView.setScaleY(1.0f);
        }
        super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
    }

    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466125855")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1466125855", new Object[]{this, recyclerView, viewHolder, viewHolder2})).booleanValue();
        }
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        ((ld0.b) this.b).t(viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        return true;
    }

    public final void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021016589")) {
            iSurgeon.surgeon$dispatch("-1021016589", new Object[]{this, recyclerView, viewHolder, Integer.valueOf(i), viewHolder2, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onMoved(recyclerView, viewHolder, i, viewHolder2, i2, i3, i4);
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder2.itemView.setAlpha(1.0f);
    }

    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471422015")) {
            iSurgeon.surgeon$dispatch("-1471422015", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        if (i != 0 && (viewHolder instanceof b)) {
            ((b) viewHolder).b();
        }
        super.onSelectedChanged(viewHolder, i);
    }

    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483973546")) {
            iSurgeon.surgeon$dispatch("-1483973546", new Object[]{this, viewHolder, Integer.valueOf(i)});
        } else {
            ((ld0.b) this.b).s(viewHolder.getAdapterPosition());
        }
    }
}
