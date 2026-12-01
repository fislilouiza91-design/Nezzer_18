package com.aliexpress.android.aesearch.common.floor.skeleton;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$1;
import com.taobao.monitor.procedure.ViewToken;
import dh0.f;
import dt.a;
import dy.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/skeleton/SkeletonFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Ldy/b;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SkeletonFloorHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final RcmdTabPageFragment$registerDelegate$1 a;

    @Nullable
    public final ImageView b;

    public SkeletonFloorHolder(@NotNull View view, @Nullable RcmdTabPageFragment$registerDelegate$1 rcmdTabPageFragment$registerDelegate$1) {
        super(view);
        this.a = rcmdTabPageFragment$registerDelegate$1;
        View viewFindViewById = view.findViewById(2131364407);
        this.b = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863924392")) {
            iSurgeon.surgeon$dispatch("863924392", new Object[]{this, bVar});
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setFullSpan(false);
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
        }
        if (f.d()) {
            f.j(((RecyclerView.ViewHolder) this).itemView);
            if (imageView != null) {
                imageView.setImageResource(2131232448);
            }
        } else if (imageView != null) {
            imageView.setImageResource(2131232447);
        }
        RcmdTabPageFragment$registerDelegate$1 rcmdTabPageFragment$registerDelegate$1 = this.a;
        float fFloatValue = rcmdTabPageFragment$registerDelegate$1 != null ? ((Number) rcmdTabPageFragment$registerDelegate$1.invoke()).floatValue() : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        if (fFloatValue <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = -2;
            return;
        }
        ky.a aVar2 = ky.a.a;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context, "itemView.context");
        ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = (int) (aVar2.a(context, null, false, false) * fFloatValue);
    }
}
