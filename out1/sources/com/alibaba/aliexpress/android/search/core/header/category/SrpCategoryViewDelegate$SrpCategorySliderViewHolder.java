package com.alibaba.aliexpress.android.search.core.header.category;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCCollapsibleHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/alibaba/aliexpress/android/search/core/header/category/SrpCategoryViewDelegate$SrpCategorySliderViewHolder", "Lcom/aliexpress/anc/core/container/vh/ANCCollapsibleHolder;", "Lcom/alibaba/aliexpress/android/search/core/header/category/b;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SrpCategoryViewDelegate$SrpCategorySliderViewHolder extends ANCCollapsibleHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int getMaxHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948589824")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1948589824", new Object[]{this})).intValue();
        }
        throw null;
    }

    public final int getMinHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871951406")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1871951406", new Object[]{this})).intValue();
        }
        throw null;
    }

    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709158575")) {
            return (View) iSurgeon.surgeon$dispatch("1709158575", new Object[]{this});
        }
        View view = this.itemView;
        i.e(view, "itemView");
        return view;
    }

    public final void onBind(dt.a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1314909582")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("-1314909582", new Object[]{this, bVar});
    }

    public final void onOffsetChange(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "395289347")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("395289347", new Object[]{this, Integer.valueOf(i10)});
    }
}
