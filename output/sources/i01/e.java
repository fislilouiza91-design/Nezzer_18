package i01;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f55509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f55510b;

    public e(@NotNull c action) {
        kotlin.jvm.internal.i.f(action, "action");
        this.f55510b = action;
        this.f55509a = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-885115122") ? ((Integer) iSurgeon.surgeon$dispatch("-885115122", new Object[]{this})).intValue() : this.f55509a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        b viewHolder2 = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258370520")) {
            iSurgeon.surgeon$dispatch("258370520", new Object[]{this, viewHolder2, Integer.valueOf(i12)});
            return;
        }
        kotlin.jvm.internal.i.f(viewHolder2, "viewHolder");
        ArrayList arrayList = this.f55509a;
        zz0.c cVar = (zz0.c) arrayList.get(i12);
        viewHolder2.S((zz0.c) arrayList.get(i12));
        viewHolder2.itemView.setOnClickListener(new d(this, cVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36371042")) {
            return (b) iSurgeon.surgeon$dispatch("-36371042", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View view = c8.a.b(2131560024, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(view, "view");
        return new b(view);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void p(@NotNull List<zz0.c> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559810098")) {
            iSurgeon.surgeon$dispatch("-1559810098", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.f55509a;
        arrayList.clear();
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        notifyDataSetChanged();
    }
}
