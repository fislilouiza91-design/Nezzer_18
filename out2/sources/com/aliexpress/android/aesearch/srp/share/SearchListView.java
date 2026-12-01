package com.aliexpress.android.aesearch.srp.share;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchListView implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchListNestedScrollLayout a;

    @NotNull
    public final h b;

    @NotNull
    public final o10.a c;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.share.SearchListView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {InitSecurityBridge.BLANK_STRING, "<anonymous parameter 0>", InitSecurityBridge.BLANK_STRING, "<anonymous parameter 1>", "Lkotlin/l;", "invoke", "(IZ)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass1 extends Lambda implements p<Integer, Boolean, l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        public final void invoke(int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-334805211")) {
                iSurgeon.surgeon$dispatch("-334805211", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
            return l.a;
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.aesearch.srp.share.SearchListView$source$1] */
    public SearchListView(@NotNull Context context, @NotNull Lifecycle lifecycle, @NotNull e eVar, final boolean z, @NotNull kv1.a<l> aVar, @NotNull p<? super Integer, ? super Boolean, l> pVar) {
        kotlin.jvm.internal.i.f(lifecycle, "lifecycle");
        kotlin.jvm.internal.i.f(eVar, "itemDelegate");
        kotlin.jvm.internal.i.f(aVar, "onLoadMoreTriggered");
        kotlin.jvm.internal.i.f(pVar, "onScrolled");
        RecyclerView aNCContainerView = new ANCContainerView(context);
        SearchListNestedScrollLayout searchListNestedScrollLayout = new SearchListNestedScrollLayout(context);
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        searchListNestedScrollLayout.setScrollChild(recyclerView == null ? aNCContainerView : recyclerView);
        searchListNestedScrollLayout.addView((View) aNCContainerView, new FrameLayout.LayoutParams(-1, -1));
        this.a = searchListNestedScrollLayout;
        h hVar = new h(new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListView$source$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m598invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1638897208") ? (Boolean) iSurgeon.surgeon$dispatch("-1638897208", new Object[]{this}) : Boolean.valueOf(z);
            }
        }, aVar);
        this.b = hVar;
        o10.a aVar2 = new o10.a(context, null);
        this.c = aVar2;
        aNCContainerView.bindObserver(lifecycle);
        e0 e0Var = new e0();
        e0Var.m(hVar);
        aNCContainerView.setViewModel(new com.aliexpress.anc.core.container.vm.j(e0Var));
        aNCContainerView.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
        RecyclerView recyclerView2 = aNCContainerView.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        RecyclerView recyclerView3 = aNCContainerView.getRecyclerView();
        if (recyclerView3 != null) {
            Context context2 = aNCContainerView.getContext();
            kotlin.jvm.internal.i.e(context2, "container.context");
            recyclerView3.addItemDecoration(new tt.i(context2).i(6.0f).d().f().e(true).b());
        }
        aNCContainerView.getAdapterHelper().o(com.aliexpress.android.aesearch.common.floor.product.d.class, eVar);
        aNCContainerView.getAdapterHelper().n(new dy.a(null), "skeleton_card");
        aNCContainerView.setLoadMoreProvider(aVar2);
        aNCContainerView.setPreloadNumber(6);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890303194")) {
            iSurgeon.surgeon$dispatch("890303194", new Object[]{this, pVar});
            return;
        }
        RecyclerView recyclerView4 = aNCContainerView.getRecyclerView();
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.addOnScrollListener(new i(pVar));
    }

    @Override // com.aliexpress.android.aesearch.srp.share.j
    public final void a(@NotNull LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826827291")) {
            iSurgeon.surgeon$dispatch("826827291", new Object[]{this, loadMoreState});
        } else {
            kotlin.jvm.internal.i.f(loadMoreState, "state");
            d.a.b(this.c, loadMoreState);
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.share.j
    public final void b(@NotNull List<? extends IAncItemModel> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713966457")) {
            iSurgeon.surgeon$dispatch("-713966457", new Object[]{this, list, Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(list, "floors");
            d.a.a(this.b, list, z);
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.share.j
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "351203800") ? (View) iSurgeon.surgeon$dispatch("351203800", new Object[]{this}) : this.a;
    }
}
