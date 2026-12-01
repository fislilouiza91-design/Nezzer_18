package com.alibaba.aliexpress.android.search.core.skeleton;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.android.search.core.ahe.holder.f;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.taobao.monitor.procedure.ViewToken;
import ka.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SearchSkeletonDelegate extends h<a, SrpSkeletonViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/skeleton/SearchSkeletonDelegate$SrpSkeletonViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SrpSkeletonViewHolder extends BaseViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ImageView f7181a;

        public SrpSkeletonViewHolder(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131366429);
            i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.f7181a = (ImageView) viewFindViewById;
            setStaggered(true);
        }

        public final void bind(@Nullable dt.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1165729884")) {
                iSurgeon.surgeon$dispatch("-1165729884", new Object[]{this, aVar});
                return;
            }
            a aVar2 = aVar instanceof a ? (a) aVar : null;
            b searchResult = aVar2 != null ? aVar2.getSearchResult() : null;
            c cVar = c.f14400a;
            if (cVar.i(searchResult != null ? searchResult.getBizType() : null)) {
                int iB = f.f6870a.b(this.itemView.getContext(), searchResult, searchResult != null ? searchResult.getRecyclerView() : null, this.itemView, false);
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                if (iB > 0) {
                    layoutParams.height = (int) (cVar.c() * iB);
                }
                this.itemView.setLayoutParams(layoutParams);
            }
            int i10 = ViewToken.APM_VIEW_TOKEN;
            ImageView imageView = this.f7181a;
            imageView.setTag(i10, "ignore_view");
            imageView.setBackgroundColor(0);
            if (!dh0.f.d()) {
                Resources resources = this.itemView.getContext().getResources();
                ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
                imageView.setImageDrawable(androidx.core.content.res.a.C0015a.a(resources, 2131232447, null));
            } else {
                dh0.f.j(imageView);
                Resources resources2 = this.itemView.getContext().getResources();
                ThreadLocal<TypedValue> threadLocal2 = androidx.core.content.res.a.f1827a;
                imageView.setImageDrawable(androidx.core.content.res.a.C0015a.a(resources2, 2131232448, null));
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/skeleton/SearchSkeletonDelegate$a;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends w9.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7182a;

        public final boolean N0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-713007738") ? ((Boolean) iSurgeon.surgeon$dispatch("-713007738", new Object[]{this})).booleanValue() : this.f7182a;
        }

        public final void O0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2122881694")) {
                iSurgeon.surgeon$dispatch("2122881694", new Object[]{this, Boolean.TRUE});
            } else {
                this.f7182a = true;
            }
        }

        @Override // w9.a
        @Nullable
        public final BaseSearchBean getBean() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "102018624")) {
                return (BaseSearchBean) iSurgeon.surgeon$dispatch("102018624", new Object[]{this});
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        SrpSkeletonViewHolder srpSkeletonViewHolder = (SrpSkeletonViewHolder) viewHolder;
        a aVar = (a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1497773949")) {
            iSurgeon.surgeon$dispatch("-1497773949", new Object[]{this, srpSkeletonViewHolder, aVar, Integer.valueOf(i10)});
            return;
        }
        i.f(srpSkeletonViewHolder, "holder");
        i.f(aVar, "item");
        srpSkeletonViewHolder.bind(aVar);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153070565")) {
            return (SrpSkeletonViewHolder) iSurgeon.surgeon$dispatch("-1153070565", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(2131559966, viewGroup, false);
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(viewInflate.getLayoutParams());
        layoutParams.setFullSpan(false);
        viewInflate.setLayoutParams(layoutParams);
        return new SrpSkeletonViewHolder(viewInflate);
    }
}
