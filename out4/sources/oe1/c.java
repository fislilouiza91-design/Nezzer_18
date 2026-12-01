package oe1;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import oe1.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nRadioRvBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioRvBase.kt\ncom/aliexpress/w/library/page/open/fragment/rvbase/RadioRvAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1855#2,2:46\n*S KotlinDebug\n*F\n+ 1 RadioRvBase.kt\ncom/aliexpress/w/library/page/open/fragment/rvbase/RadioRvAdapter\n*L\n36#1:46,2\n*E\n"})
public abstract class c<T extends b> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public List<? extends T> a = EmptyList.INSTANCE;

    @NotNull
    public final List<T> getCurrentList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1480171027") ? (List) iSurgeon.surgeon$dispatch("-1480171027", new Object[]{this}) : this.a;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2105131496") ? ((Integer) iSurgeon.surgeon$dispatch("2105131496", new Object[]{this})).intValue() : this.a.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "127109263") ? ((Integer) iSurgeon.surgeon$dispatch("127109263", new Object[]{this, Integer.valueOf(i)})).intValue() : p(i).a();
    }

    @NotNull
    public final T p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1029271869") ? (T) iSurgeon.surgeon$dispatch("-1029271869", new Object[]{this, Integer.valueOf(i)}) : this.a.get(i);
    }

    public final void q(@NotNull T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682905066")) {
            iSurgeon.surgeon$dispatch("1682905066", new Object[]{this, t});
            return;
        }
        i.f(t, "data");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!i.a(bVar, t) && bVar.b()) {
                notifyItemChanged(this.a.indexOf(bVar));
            }
        }
        notifyItemChanged(this.a.indexOf(t));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void submitList(@Nullable List<? extends T> list) {
        List<? extends T> listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707450006")) {
            iSurgeon.surgeon$dispatch("1707450006", new Object[]{this, list});
            return;
        }
        if (list == null || (listI0 = y.i0(list)) == null) {
            listI0 = EmptyList.INSTANCE;
        }
        this.a = listI0;
        notifyDataSetChanged();
    }
}
