package ne1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$1;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$2;
import hd1.s;
import hd1.t;
import hd1.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends oe1.c<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenBindCardFragment$adapter$1 b;

    @NotNull
    public final OpenBindCardFragment$adapter$2 c;

    public d(@NotNull OpenBindCardFragment$adapter$1 openBindCardFragment$adapter$1, @NotNull OpenBindCardFragment$adapter$2 openBindCardFragment$adapter$2) {
        this.b = openBindCardFragment$adapter$1;
        this.c = openBindCardFragment$adapter$2;
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606651515")) {
            iSurgeon.surgeon$dispatch("-606651515", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(viewHolder, "holder");
        if (viewHolder instanceof f) {
            ((f) viewHolder).S(p(i));
            return;
        }
        if (viewHolder instanceof g) {
            ((g) viewHolder).T(p(i), this.c);
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).T(p(i), this.b);
        } else if (viewHolder instanceof j) {
            ((j) viewHolder).S(p(i));
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245411823")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-245411823", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 1) {
            u uVarB = u.b(layoutInflaterFrom, viewGroup);
            kotlin.jvm.internal.i.e(uVarB, "inflate(\n               …, false\n                )");
            return new f(uVarB);
        }
        if (i == 2) {
            s sVarB = s.b(layoutInflaterFrom, viewGroup);
            kotlin.jvm.internal.i.e(sVarB, "inflate(\n               …, false\n                )");
            return new g(sVarB);
        }
        if (i == 3) {
            hd1.k kVarB = hd1.k.b(layoutInflaterFrom, viewGroup);
            kotlin.jvm.internal.i.e(kVarB, "inflate(\n               …, false\n                )");
            return new a(kVarB);
        }
        if (i != 4) {
            return new oe1.a();
        }
        t tVarB = t.b(layoutInflaterFrom, viewGroup);
        kotlin.jvm.internal.i.e(tVarB, "inflate(\n               …, false\n                )");
        return new j(tVarB);
    }
}
