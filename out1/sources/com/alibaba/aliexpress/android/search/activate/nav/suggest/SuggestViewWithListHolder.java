package com.alibaba.aliexpress.android.search.activate.nav.suggest;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d8.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestViewWithListHolder;", "Lcom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestViewNativeHolder;", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SuggestViewWithListHolder extends SuggestViewNativeHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final RecyclerView f6702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final h f6703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f6706m;

    public static final class a extends RecyclerView.ItemDecoration {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-450793224")) {
                iSurgeon.surgeon$dispatch("-450793224", new Object[]{this, rect, view, recyclerView, state});
                return;
            }
            i.f(rect, "outRect");
            i.f(view, "view");
            i.f(recyclerView, "parent");
            i.f(state, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            SuggestViewWithListHolder suggestViewWithListHolder = SuggestViewWithListHolder.this;
            if (childAdapterPosition == 0) {
                if (suggestViewWithListHolder.f6706m) {
                    rect.right = 0;
                    return;
                } else {
                    rect.left = 0;
                    return;
                }
            }
            if (childAdapterPosition < state.getItemCount()) {
                if (suggestViewWithListHolder.f6706m) {
                    rect.right = suggestViewWithListHolder.f6705l;
                } else {
                    rect.left = suggestViewWithListHolder.f6705l;
                }
            }
        }
    }

    public SuggestViewWithListHolder(@NotNull View view, @Nullable a9.a aVar) {
        super(view, aVar);
        View viewFindViewById = view.findViewById(2131366156);
        i.d(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f6702i = recyclerView;
        this.f6705l = com.aliexpress.service.utils.a.a(view.getContext(), 6.0f);
        this.f6706m = com.aliexpress.service.utils.a.p(view.getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        Context context = view.getContext();
        i.e(context, "itemView.context");
        h hVar = new h(context);
        this.f6703j = hVar;
        recyclerView.setAdapter(hVar);
        recyclerView.addItemDecoration(new a());
        recyclerView.setHorizontalScrollBarEnabled(false);
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.suggest.SuggestViewNativeHolder
    public final void T(@NotNull NativeSuggestCellTypeBean nativeSuggestCellTypeBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839197534")) {
            iSurgeon.surgeon$dispatch("839197534", new Object[]{this, nativeSuggestCellTypeBean});
            return;
        }
        i.f(nativeSuggestCellTypeBean, "bean");
        JSONArray keywordReferList = nativeSuggestCellTypeBean.getKeywordReferList();
        RecyclerView recyclerView = this.f6702i;
        if (keywordReferList == null || keywordReferList.isEmpty() || keywordReferList.size() <= 2) {
            recyclerView.setVisibility(8);
            return;
        }
        recyclerView.setVisibility(0);
        h hVar = this.f6703j;
        if (hVar != null) {
            hVar.s(U(), this.f6704k);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.suggest.SuggestViewNativeHolder
    public final void bind(@Nullable dt.a aVar, int i10, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090437698")) {
            iSurgeon.surgeon$dispatch("2090437698", new Object[]{this, aVar, Integer.valueOf(i10), list});
            return;
        }
        this.f6704k = i10;
        if (aVar instanceof b) {
            V(((b) aVar).N0());
            S(U());
        }
    }
}
