package com.alibaba.aliexpress.android.search.core.skeleton;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import dt.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/alibaba/aliexpress/android/search/core/skeleton/SpacePlaceholderDelegate$SpaceViewHolder", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpacePlaceholderDelegate$SpaceViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void bind(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739812612")) {
            iSurgeon.surgeon$dispatch("739812612", new Object[]{this, aVar});
            return;
        }
        i.d(aVar, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.skeleton.SpacePlaceholderDelegate.SpacePlaceHolderViewModel");
        ta.a aVar2 = (ta.a) aVar;
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(aVar2.O0(), aVar2.N0());
        layoutParams.setFullSpan(aVar2.P0());
        this.itemView.setLayoutParams(layoutParams);
    }
}
