package me1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$1;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$2;
import hd1.m;
import hd1.n;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends oe1.c<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenSetAddressFragment$adapter$1 b;

    @NotNull
    public final OpenSetAddressFragment$adapter$2 c;

    public b(@NotNull OpenSetAddressFragment$adapter$1 openSetAddressFragment$adapter$1, @NotNull OpenSetAddressFragment$adapter$2 openSetAddressFragment$adapter$2) {
        this.b = openSetAddressFragment$adapter$1;
        this.c = openSetAddressFragment$adapter$2;
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263335815")) {
            iSurgeon.surgeon$dispatch("-1263335815", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        if (viewHolder instanceof c) {
            ((c) viewHolder).T(p(i), this.c);
        } else if (viewHolder instanceof d) {
            ((d) viewHolder).T(p(i), this.b);
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939734429")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1939734429", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 1) {
            n nVarB = n.b(layoutInflaterFrom, viewGroup);
            i.e(nVarB, "inflate(inflater, parent, false)");
            return new c(nVarB);
        }
        if (i != 2) {
            return new oe1.a();
        }
        m mVarB = m.b(layoutInflaterFrom, viewGroup);
        i.e(mVarB, "inflate(inflater, parent, false)");
        return new d(mVarB);
    }
}
