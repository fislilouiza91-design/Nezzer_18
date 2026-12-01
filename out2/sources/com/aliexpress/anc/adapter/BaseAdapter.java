package com.aliexpress.anc.adapter;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.BaseAdapter;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import ct.b;
import dt.a;
import java.util.List;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class BaseAdapter<T extends a, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements vt.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AsyncListDiffer<T> a;

    @Nullable
    public List<? extends List<? extends T>> b;

    @Nullable
    public RecyclerView c;

    @NotNull
    public final e d;

    public BaseAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback) {
        i.f(itemCallback, "diffItemCallback");
        this.a = new AsyncListDiffer<>(this, itemCallback);
        this.d = f.b(new kv1.a<Handler>() { // from class: com.aliexpress.anc.adapter.BaseAdapter$mainHandler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Handler m64invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "370159405") ? (Handler) iSurgeon.surgeon$dispatch("370159405", new Object[]{this}) : new Handler(Looper.getMainLooper());
            }
        });
    }

    public static void p(b bVar, List list, DataSourceCallbackManager dataSourceCallbackManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323815433")) {
            iSurgeon.surgeon$dispatch("-323815433", new Object[]{bVar, list, dataSourceCallbackManager});
            return;
        }
        i.f(bVar, "this$0");
        bVar.b = list;
        if (dataSourceCallbackManager == null) {
            return;
        }
        dataSourceCallbackManager.b();
    }

    public static void q(DataSourceCallbackManager dataSourceCallbackManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626616611")) {
            iSurgeon.surgeon$dispatch("1626616611", new Object[]{dataSourceCallbackManager});
        } else {
            if (dataSourceCallbackManager == null) {
                return;
            }
            dataSourceCallbackManager.b();
        }
    }

    @NotNull
    public final List A(@Nullable final List list, @NotNull List list2, @Nullable final DataSourceCallbackManager dataSourceCallbackManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1840526253")) {
            return (List) iSurgeon.surgeon$dispatch("-1840526253", new Object[]{this, list, list2, dataSourceCallbackManager});
        }
        i.f(list2, "compList");
        AsyncListDiffer<T> asyncListDiffer = this.a;
        if (list == null) {
            asyncListDiffer.submitList((List) null);
            this.b = null;
        }
        final b bVar = (b) this;
        asyncListDiffer.submitList(list2, new Runnable() { // from class: ct.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseAdapter.p(bVar, list, dataSourceCallbackManager);
            }
        });
        return list2;
    }

    @Override // vt.a
    public void b(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543262262")) {
            iSurgeon.surgeon$dispatch("543262262", new Object[]{this, viewHolder});
        } else {
            i.f(viewHolder, "viewHolder");
        }
    }

    @Override // vt.a
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "698082105") ? ((Integer) iSurgeon.surgeon$dispatch("698082105", new Object[]{this})).intValue() : this.a.getCurrentList().size();
    }

    @Override // vt.a
    public void i(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630382012")) {
            iSurgeon.surgeon$dispatch("-1630382012", new Object[]{this, viewHolder});
        }
    }

    @Override // vt.a
    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45742792")) {
            return ((Integer) iSurgeon.surgeon$dispatch("45742792", new Object[]{this})).intValue();
        }
        return 0;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221665523")) {
            iSurgeon.surgeon$dispatch("-1221665523", new Object[]{this, recyclerView});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.c = recyclerView;
    }

    public final void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115815370")) {
            iSurgeon.surgeon$dispatch("115815370", new Object[]{this, recyclerView});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.c = null;
    }

    @NotNull
    public final List<T> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126241474")) {
            return (List) iSurgeon.surgeon$dispatch("2126241474", new Object[]{this});
        }
        List<T> currentList = this.a.getCurrentList();
        i.e(currentList, "listDiffer.currentList");
        return currentList;
    }

    public final int t(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391655974")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1391655974", new Object[]{this, iAncItemModel})).intValue();
        }
        i.f(iAncItemModel, "model");
        return s().indexOf(iAncItemModel);
    }

    public final int u(int i) {
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487456207")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1487456207", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        List<? extends List<? extends T>> list = this.b;
        if (list == null) {
            numValueOf = null;
        } else {
            int size = i;
            for (List<? extends T> list2 : list) {
                if (!list2.isEmpty()) {
                    if (size < list2.size()) {
                        break;
                    }
                    size -= list2.size();
                }
            }
            numValueOf = Integer.valueOf(size);
        }
        return numValueOf == null ? i : numValueOf.intValue();
    }

    @Nullable
    public final RecyclerView v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "681175404") ? (RecyclerView) iSurgeon.surgeon$dispatch("681175404", new Object[]{this}) : this.c;
    }

    @NotNull
    public final T w(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472633734")) {
            return (T) iSurgeon.surgeon$dispatch("1472633734", new Object[]{this, Integer.valueOf(i)});
        }
        Object obj = this.a.getCurrentList().get(i);
        i.e(obj, "listDiffer.currentList[position]");
        return (T) obj;
    }

    @Nullable
    public final List<List<T>> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "246655284") ? (List) iSurgeon.surgeon$dispatch("246655284", new Object[]{this}) : this.b;
    }

    public final void y(@Nullable List<? extends List<? extends T>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003278928")) {
            iSurgeon.surgeon$dispatch("-2003278928", new Object[]{this, list});
        } else {
            this.b = list;
        }
    }

    public final void z(@Nullable DataSourceCallbackManager dataSourceCallbackManager, @Nullable List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721202718")) {
            iSurgeon.surgeon$dispatch("-1721202718", new Object[]{this, list, dataSourceCallbackManager});
        } else {
            this.a.submitList(list, new com.aliexpress.android.aeaicart.usecase.i(dataSourceCallbackManager, 1));
        }
    }
}
