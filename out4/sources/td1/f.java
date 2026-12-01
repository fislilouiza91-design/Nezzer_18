package td1;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.h;
import com.aliexpress.w.library.page.bonus.bean.FilterItem;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends RecyclerView.Adapter<g> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final he1.a<FilterItem> a;

    @NotNull
    public final ArrayList b;

    @Nullable
    public String c;

    public f(@NotNull he1.a<FilterItem> aVar) {
        i.f(aVar, "itemClick");
        this.a = aVar;
        this.b = new ArrayList();
    }

    public static void p(f fVar, FilterItem filterItem, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674937516")) {
            iSurgeon.surgeon$dispatch("-674937516", new Object[]{fVar, filterItem, view});
        } else {
            fVar.a.onItemClick(filterItem);
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297938931") ? ((Integer) iSurgeon.surgeon$dispatch("297938931", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        g gVar = (g) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764522956")) {
            iSurgeon.surgeon$dispatch("-1764522956", new Object[]{this, gVar, Integer.valueOf(i)});
            return;
        }
        i.f(gVar, "holder");
        FilterItem filterItem = (FilterItem) this.b.get(i);
        gVar.S().b.setText(filterItem.getDisplayText());
        String str = this.c;
        if (str == null || !str.equals(filterItem.getKey())) {
            gVar.S().a.setVisibility(4);
        } else {
            gVar.S().a.setVisibility(0);
        }
        ((RecyclerView.ViewHolder) gVar).itemView.setOnClickListener(new h(1, filterItem, this));
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111439550")) {
            return (g) iSurgeon.surgeon$dispatch("-111439550", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560072, viewGroup, viewGroup, "parent", false);
        i.e(viewB, AKPopConfig.ATTACH_MODE_VIEW);
        return new g(viewB);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(@NotNull List<FilterItem> list, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103665491")) {
            iSurgeon.surgeon$dispatch("103665491", new Object[]{this, list, str});
            return;
        }
        i.f(list, "data");
        i.f(str, "selectKey");
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list);
        this.c = str;
        notifyDataSetChanged();
    }
}
