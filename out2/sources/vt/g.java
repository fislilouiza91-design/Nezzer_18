package vt;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.BaseRecyclerView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseRecyclerView a;
    public int b = -1;

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<WeakHashMap<Integer, RecyclerView.ViewHolder>>() { // from class: com.aliexpress.anc.sticky.ViewHolderHelper$cache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakHashMap<Integer, RecyclerView.ViewHolder> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1736521534") ? (WeakHashMap) iSurgeon.surgeon$dispatch("1736521534", new Object[]{this}) : new WeakHashMap<>();
        }
    });

    public g(@NotNull BaseRecyclerView baseRecyclerView) {
        this.a = baseRecyclerView;
    }

    public final WeakHashMap<Integer, RecyclerView.ViewHolder> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1456469930") ? (WeakHashMap) iSurgeon.surgeon$dispatch("-1456469930", new Object[]{this}) : (WeakHashMap) this.c.getValue();
    }

    @Nullable
    public final RecyclerView.ViewHolder b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716747405")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-716747405", new Object[]{this, Integer.valueOf(i)});
        }
        RecyclerView recyclerView = this.a;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        RecyclerView.ViewHolder viewHolder = null;
        if (adapter == null) {
            return null;
        }
        int itemViewType = adapter.getItemViewType(i);
        this.b = itemViewType;
        RecyclerView.ViewHolder viewHolder2 = a().get(Integer.valueOf(itemViewType));
        if (viewHolder2 != null) {
            a().remove(Integer.valueOf(itemViewType));
            viewHolder = viewHolder2;
        }
        if (viewHolder != null) {
            return viewHolder;
        }
        ViewParent parent = recyclerView.getParent();
        if (parent != null) {
            return adapter.createViewHolder((ViewGroup) parent, this.b);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public final void c(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518880015")) {
            iSurgeon.surgeon$dispatch("1518880015", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if (adapter == null || i == -1 || i >= adapter.getItemCount()) {
            return;
        }
        int itemViewType = adapter.getItemViewType(i);
        if (a().get(Integer.valueOf(itemViewType)) != null) {
            a().put(Integer.valueOf(itemViewType), viewHolder);
        }
    }
}
