package ut;

import aa0.e0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public LoadMoreState b = LoadMoreState.STATE_COMPLETE;

    @Nullable
    public View c;

    @Nullable
    public com.aliexpress.anc.recyclerview.a d;

    /* JADX INFO: renamed from: ut.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0220a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.STATE_LOADING.ordinal()] = 1;
            iArr[LoadMoreState.STATE_NO_MORE.ordinal()] = 2;
            iArr[LoadMoreState.STATE_FAILURE.ordinal()] = 3;
            iArr[LoadMoreState.STATE_COMPLETE.ordinal()] = 4;
            iArr[LoadMoreState.STATE_DISABLE.ordinal()] = 5;
            a = iArr;
        }
    }

    public a(@NotNull Context context) {
        this.a = context;
    }

    public static void e(a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1639315606")) {
            iSurgeon.surgeon$dispatch("1639315606", new Object[]{aVar, view});
            return;
        }
        i.f(aVar, "this$0");
        com.aliexpress.anc.recyclerview.a aVar2 = aVar.d;
        if (aVar2 == null) {
            return;
        }
        aVar2.onClick(view);
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889193315")) {
            return (View) iSurgeon.surgeon$dispatch("-889193315", new Object[]{this, viewGroup});
        }
        View view = this.c;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(this.a).inflate(2131558756, viewGroup, false);
        this.c = viewInflate;
        b(this.b, null);
        i.e(viewInflate, "from(context)\n          …dMoreState)\n            }");
        return viewInflate;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        xt.c aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024175656")) {
            iSurgeon.surgeon$dispatch("-2024175656", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.b = loadMoreState;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-206770311")) {
            aVar = (xt.c) iSurgeon2.surgeon$dispatch("-206770311", new Object[]{this});
        } else {
            View view = this.c;
            aVar = view == null ? null : new xt.a(view);
        }
        if (aVar == null) {
            return;
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        int i = C0220a.a[loadMoreState.ordinal()];
        if (i == 1) {
            aVar.setVisible(2131364744, true);
            aVar.setVisible(2131367633, false);
            aVar.setVisible(2131367599, false);
            return;
        }
        if (i == 2) {
            aVar.setVisible(2131364744, false);
            aVar.setVisible(2131367633, true);
            aVar.setVisible(2131367599, false);
            return;
        }
        if (i == 3) {
            aVar.setVisible(2131364744, false);
            aVar.setVisible(2131367633, false);
            aVar.setVisible(2131367599, true);
            View view3 = (View) aVar.getView(2131367599);
            if (view3 == null) {
                return;
            }
            view3.setOnClickListener(new e0(this, 6));
            return;
        }
        if (i == 4) {
            aVar.setVisible(2131364744, true);
            aVar.setVisible(2131367633, false);
            aVar.setVisible(2131367599, false);
            View view4 = this.c;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
            return;
        }
        if (i != 5) {
            return;
        }
        aVar.setVisible(2131364744, false);
        aVar.setVisible(2131367633, false);
        aVar.setVisible(2131367599, false);
        View view5 = this.c;
        if (view5 == null) {
            return;
        }
        view5.setVisibility(8);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146845416") ? (LoadMoreState) iSurgeon.surgeon$dispatch("1146845416", new Object[]{this}) : this.b;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627055899")) {
            iSurgeon.surgeon$dispatch("1627055899", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }
}
