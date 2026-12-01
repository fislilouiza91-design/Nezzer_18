package td1;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final he1.a<String> a;

    @NotNull
    public final ArrayList b;

    @Nullable
    public String c;

    public a(@NotNull he1.a<String> aVar) {
        i.f(aVar, "itemClick");
        this.a = aVar;
        this.b = new ArrayList();
    }

    public static void p(a aVar, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643397378")) {
            iSurgeon.surgeon$dispatch("1643397378", new Object[]{aVar, str, view});
        } else {
            i.f(str, "$tx");
            aVar.a.onItemClick(str);
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369184279") ? ((Integer) iSurgeon.surgeon$dispatch("369184279", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        b bVar = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367012954")) {
            iSurgeon.surgeon$dispatch("367012954", new Object[]{this, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(bVar, "holder");
        String str = (String) this.b.get(i);
        bVar.S().b.setText("+" + str);
        String str2 = this.c;
        if (str2 == null || !str2.equals(str)) {
            bVar.S().a.setVisibility(4);
        } else {
            bVar.S().a.setVisibility(0);
        }
        ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new com.aliexpress.module.shippingmethod.v2.ui.view.c(1, str, this));
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67843556")) {
            return (b) iSurgeon.surgeon$dispatch("-67843556", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560072, viewGroup, viewGroup, "parent", false);
        i.e(viewB, AKPopConfig.ATTACH_MODE_VIEW);
        return new b(viewB);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(@NotNull List<String> list, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313758639")) {
            iSurgeon.surgeon$dispatch("313758639", new Object[]{this, list, str});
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
