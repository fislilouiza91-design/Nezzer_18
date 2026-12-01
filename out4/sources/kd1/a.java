package kd1;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.LoadSate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public LoadSate a = LoadSate.InitState;

    @NotNull
    public final ArrayList b = new ArrayList();

    @Nullable
    public String c;

    @SuppressLint({"NotifyDataSetChanged"})
    public final void A(@Nullable String str, @NotNull List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360725086")) {
            iSurgeon.surgeon$dispatch("-360725086", new Object[]{this, list, str});
            return;
        }
        if (str != null) {
            this.c = str;
        }
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        this.a = LoadSate.InitState;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list2);
        notifyDataSetChanged();
    }

    public final void B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425198284")) {
            iSurgeon.surgeon$dispatch("-425198284", new Object[]{this});
            return;
        }
        LoadSate loadSate = this.a;
        LoadSate loadSate2 = LoadSate.LoadEnd;
        if (loadSate != loadSate2) {
            this.a = loadSate2;
            p(s());
        }
    }

    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647086884")) {
            iSurgeon.surgeon$dispatch("-1647086884", new Object[]{this});
            return;
        }
        if (this.a == LoadSate.Loading) {
            ArrayList arrayList = this.b;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                arrayList.remove(size);
                notifyItemRemoved(size);
            }
        }
        this.a = LoadSate.LoadComplete;
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605540525")) {
            iSurgeon.surgeon$dispatch("605540525", new Object[]{this});
            return;
        }
        LoadSate loadSate = this.a;
        LoadSate loadSate2 = LoadSate.Loading;
        if (loadSate == loadSate2 || loadSate == LoadSate.LoadEnd) {
            return;
        }
        this.a = loadSate2;
        p(s());
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "692163374") ? ((Integer) iSurgeon.surgeon$dispatch("692163374", new Object[]{this})).intValue() : this.b.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52082987")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-52082987", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (i == getItemCount() - 1 && this.a == LoadSate.Loading) {
            return 2;
        }
        return (i == getItemCount() - 1 && this.a == LoadSate.LoadEnd) ? 3 : 1;
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989767499")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1989767499", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        if (i != 2) {
            return i != 3 ? v(viewGroup) : u(viewGroup);
        }
        return t(viewGroup);
    }

    public final void p(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1316868868")) {
            iSurgeon.surgeon$dispatch("1316868868", new Object[]{this, t});
            return;
        }
        ArrayList arrayList = this.b;
        arrayList.add(t);
        notifyItemInserted(arrayList.size() - 1);
    }

    public final void q(@NotNull List<? extends T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956430670")) {
            iSurgeon.surgeon$dispatch("-956430670", new Object[]{this, list});
            return;
        }
        List<? extends T> list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size() - 1;
        arrayList.addAll(list2);
        notifyItemRangeInserted(size, list.size());
    }

    public abstract BonusItemDTO s();

    @NotNull
    public abstract RecyclerView.ViewHolder t(@NotNull ViewGroup viewGroup);

    @NotNull
    public abstract RecyclerView.ViewHolder u(@NotNull ViewGroup viewGroup);

    @NotNull
    public abstract RecyclerView.ViewHolder v(@NotNull ViewGroup viewGroup);

    @NotNull
    public final LoadSate w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "472644989") ? (LoadSate) iSurgeon.surgeon$dispatch("472644989", new Object[]{this}) : this.a;
    }

    @NotNull
    public final LoadSate x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "644613870") ? (LoadSate) iSurgeon.surgeon$dispatch("644613870", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-632228528") ? (String) iSurgeon.surgeon$dispatch("-632228528", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<T> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "32617447") ? (List) iSurgeon.surgeon$dispatch("32617447", new Object[]{this}) : this.b;
    }
}
