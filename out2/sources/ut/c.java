package ut;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.FooterHeaderHelper;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView a;

    @Nullable
    public b b;
    public boolean c;
    public int d;

    @Nullable
    public d e;

    public c(@NotNull RecyclerView recyclerView) {
        i.f(recyclerView, "recyclerView");
        this.a = recyclerView;
    }

    public static void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897846248")) {
            iSurgeon.surgeon$dispatch("-1897846248", new Object[]{cVar});
            return;
        }
        i.f(cVar, "this$0");
        RecyclerView.Adapter adapter = cVar.a.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyItemChanged(adapter.getItemCount() - 1);
    }

    public static void j(c cVar, LoadMoreState loadMoreState) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672775472")) {
            iSurgeon.surgeon$dispatch("672775472", new Object[]{cVar, loadMoreState, null});
            return;
        }
        i.f(loadMoreState, "state");
        b bVar = cVar.b;
        if (bVar == null) {
            return;
        }
        bVar.b(loadMoreState, null);
    }

    @Nullable
    public final RecyclerView.ViewHolder b(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063519124")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("2063519124", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        if (!f(i)) {
            return null;
        }
        b bVar = this.b;
        View viewA = bVar == null ? null : bVar.a(viewGroup);
        if (viewA == null) {
            return new FooterHeaderHelper.a(new Space(viewGroup.getContext())).S("loadMoreSpace");
        }
        if (viewA.getParent() != null) {
            ViewParent parent = viewA.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewA);
            }
        }
        return new FooterHeaderHelper.a(viewA).S("loadMore");
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090765039")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2090765039", new Object[]{this})).intValue();
        }
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.getItemCount();
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850314176")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1850314176", new Object[]{this})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1484033123") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1484033123", new Object[]{this})).booleanValue() ? 1 : 0 : this.c ? 1 : 0;
    }

    public final boolean e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471184170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1471184170", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-1484033123") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1484033123", new Object[]{this})).booleanValue() : this.c) && i == c() - 1;
    }

    public final boolean f(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464268416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("464268416", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return i == 10001;
    }

    public final void g(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487162509")) {
            iSurgeon.surgeon$dispatch("-487162509", new Object[]{this, dVar});
        } else {
            this.e = dVar;
        }
    }

    public final void h(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336697582")) {
            iSurgeon.surgeon$dispatch("-1336697582", new Object[]{this, bVar});
            return;
        }
        this.b = bVar;
        this.c = bVar != null;
        if (bVar != null) {
            this.a.post(new androidx.activity.i(this, 10));
        }
    }

    public final void i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990189240")) {
            iSurgeon.surgeon$dispatch("-1990189240", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }

    public final void k(int i) {
        LoadMoreState loadMoreStateC;
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022830220")) {
            iSurgeon.surgeon$dispatch("1022830220", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        b bVar = this.b;
        if (bVar == null || i < (c() - this.d) - 1 || c() == 1 || (loadMoreStateC = bVar.c()) == LoadMoreState.STATE_LOADING || loadMoreStateC == LoadMoreState.STATE_NO_MORE || loadMoreStateC == LoadMoreState.STATE_FAILURE || loadMoreStateC == LoadMoreState.STATE_DISABLE || (dVar = this.e) == null) {
            return;
        }
        dVar.a(false);
    }
}
