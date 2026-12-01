package com.aliexpress.anc.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FooterHeaderHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView a;

    @Nullable
    public c b;

    @Nullable
    public RecyclerView.Adapter<?> c;

    @NotNull
    public final e d;

    @NotNull
    public final ut.c e;

    @NotNull
    public final e f;

    public static final class FooterHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RecyclerView a;

        @NotNull
        public final ut.c b;
        public boolean c;

        @NotNull
        public final e d;

        public FooterHelper(@NotNull RecyclerView recyclerView, @NotNull ut.c cVar) {
            i.f(recyclerView, "rv");
            i.f(cVar, "loadMoreHelper");
            this.a = recyclerView;
            this.b = cVar;
            this.d = f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.anc.recyclerview.FooterHeaderHelper$FooterHelper$mFooterLayoutView$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final LinearLayout m87invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1464201806")) {
                        return (LinearLayout) iSurgeon.surgeon$dispatch("1464201806", new Object[]{this});
                    }
                    LinearLayout linearLayout = new LinearLayout(this.this$0.a.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    return linearLayout;
                }
            });
        }

        public final void a(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603785433")) {
                iSurgeon.surgeon$dispatch("603785433", new Object[]{this, view});
            } else {
                d().addView(view);
                this.c = true;
            }
        }

        @Nullable
        public final RecyclerView.ViewHolder b(@NotNull ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1436610151")) {
                return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1436610151", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            if (!f(i)) {
                return null;
            }
            LinearLayout linearLayoutD = d();
            if (linearLayoutD.getParent() != null) {
                ViewParent parent = linearLayoutD.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(linearLayoutD);
                }
            }
            return new a(linearLayoutD).S("FooterHelper");
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "628226934")) {
                return ((Integer) iSurgeon.surgeon$dispatch("628226934", new Object[]{this})).intValue();
            }
            return (!this.c || d().getChildCount() <= 0) ? 0 : 1;
        }

        public final LinearLayout d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1447064474") ? (LinearLayout) iSurgeon.surgeon$dispatch("-1447064474", new Object[]{this}) : (LinearLayout) this.d.getValue();
        }

        public final boolean e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "759330373")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("759330373", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            if (this.c && d().getChildCount() > 0) {
                RecyclerView.Adapter adapter = this.a.getAdapter();
                if (i == ((adapter == null ? 0 : adapter.getItemCount()) - 1) - this.b.d()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean f(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "698433750")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("698433750", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            return i == 10003;
        }
    }

    public static final class HeaderHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @NotNull
        public final e b = f.b(new kv1.a<ArrayList<View>>() { // from class: com.aliexpress.anc.recyclerview.FooterHeaderHelper$HeaderHelper$mHeaderViews$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final ArrayList<View> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1259252934") ? (ArrayList) iSurgeon.surgeon$dispatch("1259252934", new Object[]{this}) : new ArrayList<>();
            }
        });

        @NotNull
        public final e c = f.b(new kv1.a<ArrayList<Integer>>() { // from class: com.aliexpress.anc.recyclerview.FooterHeaderHelper$HeaderHelper$mHeaderTypes$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final ArrayList<Integer> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2040488933") ? (ArrayList) iSurgeon.surgeon$dispatch("-2040488933", new Object[]{this}) : new ArrayList<>();
            }
        });

        public final void a(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2111306521")) {
                iSurgeon.surgeon$dispatch("2111306521", new Object[]{this, view});
                return;
            }
            f().add(Integer.valueOf(g().size() + SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_NETWORK_IS_NOT_OK));
            g().add(view);
            this.a = true;
        }

        @NotNull
        public final a b(@NotNull ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-627420391")) {
                return (a) iSurgeon.surgeon$dispatch("-627420391", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View view = g().get(i - 10004);
            i.e(view, "mHeaderViews[viewType - HEADER_INIT_INDEX]");
            View view2 = view;
            if (view2.getParent() != null) {
                ViewParent parent = view2.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(view2);
                }
            }
            return new a(view2);
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "373908221")) {
                return ((Integer) iSurgeon.surgeon$dispatch("373908221", new Object[]{this})).intValue();
            }
            if (this.a) {
                return g().size();
            }
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int d(boolean z) {
            int iIntValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1767191637")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1767191637", new Object[]{this, Boolean.valueOf(z)})).intValue();
            }
            int iC = c();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-31598390")) {
                iIntValue = z;
                iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-31598390", new Object[]{this, Boolean.valueOf(z)})).intValue();
            }
            iIntValue = z;
            return iC + iIntValue;
        }

        public final int e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1569311540")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1569311540", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            Integer num = f().get(i);
            i.e(num, "mHeaderTypes[position]");
            return num.intValue();
        }

        public final ArrayList<Integer> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1182124817") ? (ArrayList) iSurgeon.surgeon$dispatch("1182124817", new Object[]{this}) : (ArrayList) this.c.getValue();
        }

        public final ArrayList<View> g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-904551044") ? (ArrayList) iSurgeon.surgeon$dispatch("-904551044", new Object[]{this}) : (ArrayList) this.b.getValue();
        }

        public final boolean h(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1790244393")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1790244393", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            return this.a && i < c();
        }

        public final boolean i(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "783328639")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("783328639", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            return this.a && f().contains(Integer.valueOf(i));
        }
    }

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a S(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1524625871")) {
                return (a) iSurgeon.surgeon$dispatch("-1524625871", new Object[]{this, str});
            }
            h.a.b("footerHeader", i.l(str, "setTag: "));
            return this;
        }
    }

    public FooterHeaderHelper(@NotNull RecyclerView recyclerView) {
        i.f(recyclerView, "mRv");
        this.a = recyclerView;
        this.d = f.b(new kv1.a<HeaderHelper>() { // from class: com.aliexpress.anc.recyclerview.FooterHeaderHelper$mHeaderHelper$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FooterHeaderHelper.HeaderHelper m91invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2129828692") ? (FooterHeaderHelper.HeaderHelper) iSurgeon.surgeon$dispatch("-2129828692", new Object[]{this}) : new FooterHeaderHelper.HeaderHelper();
            }
        });
        this.e = new ut.c(recyclerView);
        this.f = f.b(new kv1.a<FooterHelper>() { // from class: com.aliexpress.anc.recyclerview.FooterHeaderHelper$mFooterHelper$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FooterHeaderHelper.FooterHelper m90invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-989389808")) {
                    return (FooterHeaderHelper.FooterHelper) iSurgeon.surgeon$dispatch("-989389808", new Object[]{this});
                }
                FooterHeaderHelper footerHeaderHelper = this.this$0;
                return new FooterHeaderHelper.FooterHelper(footerHeaderHelper.a, footerHeaderHelper.e);
            }
        });
    }

    public final void a(@NotNull View view) {
        RecyclerView.Adapter<?> adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886201423")) {
            iSurgeon.surgeon$dispatch("1886201423", new Object[]{this, view});
            return;
        }
        g().a(view);
        RecyclerView.Adapter<?> adapter2 = this.c;
        int iD = d() + (adapter2 == null ? -1 : adapter2.getItemCount());
        if (iD == -1 || (adapter = this.c) == null) {
            return;
        }
        adapter.notifyItemInserted(iD);
    }

    public final void b(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926140730")) {
            iSurgeon.surgeon$dispatch("-1926140730", new Object[]{this, view});
            return;
        }
        h().a(view);
        int iD = d() - 1;
        RecyclerView.Adapter<?> adapter = this.c;
        if (adapter == null) {
            return;
        }
        adapter.notifyItemInserted(iD);
    }

    @Nullable
    public final RecyclerView.ViewHolder c(@NotNull ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolderB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382536130")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1382536130", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        if (h().i(i)) {
            viewHolderB = h().b(viewGroup, i);
        } else if (g().f(i)) {
            viewHolderB = g().b(viewGroup, i);
        } else {
            ut.c cVar = this.e;
            viewHolderB = cVar.f(i) ? cVar.b(viewGroup, i) : null;
        }
        RecyclerView recyclerView = viewGroup instanceof RecyclerView ? (RecyclerView) viewGroup : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "834556804")) {
            iSurgeon2.surgeon$dispatch("834556804", new Object[]{this, recyclerView, viewHolderB});
            return viewHolderB;
        }
        if (recyclerView != null && viewHolderB != null && (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
            ViewGroup.LayoutParams layoutParams = viewHolderB.itemView.getLayoutParams();
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setFullSpan(true);
                return viewHolderB;
            }
            View view = viewHolderB.itemView;
            StaggeredGridLayoutManager.LayoutParams layoutParams3 = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
            layoutParams3.setFullSpan(true);
            l lVar = l.a;
            view.setLayoutParams(layoutParams3);
        }
        return viewHolderB;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026080146")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2026080146", new Object[]{this})).intValue();
        }
        c cVar = this.b;
        return h().d(cVar != null ? cVar.a() : false);
    }

    @Nullable
    public final Integer e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121844749")) {
            return (Integer) iSurgeon.surgeon$dispatch("-2121844749", new Object[]{this, Integer.valueOf(i)});
        }
        ut.c cVar = this.e;
        cVar.k(i);
        if (h().h(i)) {
            return Integer.valueOf(h().e(i));
        }
        if (g().e(i)) {
            return Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_ON_ACTIVITY_RESULT_PICK_ACCOUNT_FAILED);
        }
        if (cVar.e(i)) {
            return Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY);
        }
        return null;
    }

    @NotNull
    public final ut.c f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "290179799") ? (ut.c) iSurgeon.surgeon$dispatch("290179799", new Object[]{this}) : this.e;
    }

    public final FooterHelper g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1527242712") ? (FooterHelper) iSurgeon.surgeon$dispatch("-1527242712", new Object[]{this}) : (FooterHelper) this.f.getValue();
    }

    public final HeaderHelper h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1283739068") ? (HeaderHelper) iSurgeon.surgeon$dispatch("-1283739068", new Object[]{this}) : (HeaderHelper) this.d.getValue();
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748594383") ? ((Integer) iSurgeon.surgeon$dispatch("748594383", new Object[]{this})).intValue() : this.e.d() + g().c() + d();
    }

    public final boolean j(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917366650")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("917366650", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return h().h(i) || this.e.e(i) || g().e(i);
    }

    public final void k(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654780298")) {
            iSurgeon.surgeon$dispatch("1654780298", new Object[]{this, cVar});
        } else {
            this.b = cVar;
        }
    }

    public final void l(@Nullable RecyclerView.Adapter<?> adapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613368584")) {
            iSurgeon.surgeon$dispatch("613368584", new Object[]{this, adapter});
        } else {
            this.c = adapter;
        }
    }
}
