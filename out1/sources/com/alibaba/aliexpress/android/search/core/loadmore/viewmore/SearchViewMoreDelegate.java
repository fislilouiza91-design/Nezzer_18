package com.alibaba.aliexpress.android.search.core.loadmore.viewmore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import be1.n;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SearchViewMoreDelegate extends h<a, SearchViewMoreViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/loadmore/viewmore/SearchViewMoreDelegate$SearchViewMoreViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SearchViewMoreViewHolder extends BaseViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void bind(@Nullable dt.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-134209925")) {
                iSurgeon.surgeon$dispatch("-134209925", new Object[]{this, aVar});
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/loadmore/viewmore/SearchViewMoreDelegate$a;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends w9.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // w9.a
        @Nullable
        public final BaseSearchBean getBean() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "841973577")) {
                return (BaseSearchBean) iSurgeon.surgeon$dispatch("841973577", new Object[]{this});
            }
            return null;
        }
    }

    public static void s(a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702694053")) {
            iSurgeon.surgeon$dispatch("702694053", new Object[]{aVar, view});
            return;
        }
        i.f(aVar, "$item");
        l<d, kotlin.l> format = aVar.getFormat();
        if (format != null) {
            format.invoke(new d(SearchEventType.SEARCH_LOAD_MORE, null, null, new Object[0], 6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.alibaba.aliexpress.android.search.core.loadmore.viewmore.SearchViewMoreDelegate$SearchViewMoreViewHolder, java.lang.Object] */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        ?? r6 = (SearchViewMoreViewHolder) viewHolder;
        a aVar = (a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878281252")) {
            iSurgeon.surgeon$dispatch("-1878281252", new Object[]{this, r6, aVar, Integer.valueOf(i10)});
            return;
        }
        i.f((Object) r6, "holder");
        i.f(aVar, "item");
        r6.bind(aVar);
        r6.itemView.setOnClickListener(new n(aVar, 3));
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611497508")) {
            return (SearchViewMoreViewHolder) iSurgeon.surgeon$dispatch("-611497508", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(2131560618, viewGroup, false);
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(viewInflate.getLayoutParams());
        layoutParams.setFullSpan(true);
        viewInflate.setLayoutParams(layoutParams);
        BaseViewHolder searchViewMoreViewHolder = new SearchViewMoreViewHolder(viewInflate);
        searchViewMoreViewHolder.setStaggered(false);
        return searchViewMoreViewHolder;
    }
}
