package vb;

import android.view.ViewGroup;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vb.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<T, H extends b> extends RecyclerView.Adapter<H> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f16661a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16662b = true;

    @Nullable
    public final T getItem(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704305654")) {
            return (T) iSurgeon.surgeon$dispatch("1704305654", new Object[]{this, Integer.valueOf(i10)});
        }
        ArrayList arrayList = this.f16661a;
        if (arrayList.size() <= i10 || i10 < 0) {
            return null;
        }
        return (T) arrayList.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307810393")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1307810393", new Object[]{this})).intValue();
        }
        ArrayList arrayList = this.f16661a;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return this.f16662b ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        b bVar = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001725946")) {
            iSurgeon.surgeon$dispatch("-2001725946", new Object[]{this, bVar, Integer.valueOf(i10)});
            return;
        }
        i.f(bVar, "holder");
        if (!this.f16662b) {
            q(bVar, i10);
            return;
        }
        ArrayList arrayList = this.f16661a;
        if (arrayList.size() > 0) {
            q(bVar, i10 % arrayList.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759545360")) {
            return (b) iSurgeon.surgeon$dispatch("-1759545360", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        i.f(viewGroup, "parent");
        return p(viewGroup, i10);
    }

    @NotNull
    public abstract k.a p(@NotNull ViewGroup viewGroup, int i10);

    public abstract void q(@NotNull H h10, int i10);

    public final void s(@NotNull List<? extends T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805903979")) {
            iSurgeon.surgeon$dispatch("-1805903979", new Object[]{this, list});
            return;
        }
        i.f(list, AHEScrollableLayout.MSG_PROPERTY_data);
        ArrayList arrayList = this.f16661a;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
